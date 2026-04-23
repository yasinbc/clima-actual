import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class ClimaActual {
    public static void main(String[] args) {
        try {
            // Obtener la hora actual en la zona horaria local
            ZoneId zonaHoraria = ZoneId.systemDefault();
            ZonedDateTime ahora = ZonedDateTime.now(zonaHoraria);
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(
                "EEEE, dd 'de' MMMM 'de' yyyy 'a las' HH:mm:ss z"
            );
            String tiempoFormateado = ahora.format(formatter);

            System.out.println("╔══════════════════════════════════════╗");
            System.out.println("║         HORA Y CLIMA ACTUAL          ║");
            System.out.println("╚══════════════════════════════════════╝");
            System.out.println();
            System.out.println("Zona horaria: " + zonaHoraria.getId());
            System.out.println("Fecha y hora: " + tiempoFormateado);
            System.out.println();
            
            // Intentar obtener información del clima usando wttr.in (servicio gratuito sin API key)
            System.out.println("Obteniendo información del clima...");
            String clima = obtenerClima();
            System.out.println(clima);
            
        } catch (Exception e) {
            System.err.println("Error al obtener la información: " + e.getMessage());
        }
    }
    
    private static String obtenerClima() {
        try {
            // Usar wttr.in con formato JSON ligero
            URL url = new URL("https://wttr.in/?format=%l:+%C+%t+(%f),+Viento:+%w,+Humedad:+%h");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setConnectTimeout(5000);
            conn.setReadTimeout(5000);
            conn.setRequestProperty("User-Agent", "curl/7.68.0");
            
            BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder contenido = new StringBuilder();
            String linea;
            
            while ((linea = in.readLine()) != null) {
                contenido.append(linea);
            }
            in.close();
            
            return "\n" + contenido.toString() + "\n";
            
        } catch (Exception e) {
            return "\nNo se pudo obtener el clima. Verifica tu conexión a internet.\n";
        }
    }
}
