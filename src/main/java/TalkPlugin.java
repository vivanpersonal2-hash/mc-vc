import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.java.JavaPlugin;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;

public class TalkPlugin extends JavaPlugin {
    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (cmd.getName().equalsIgnoreCase("talk")) {
            Bukkit.getScheduler().runTaskAsynchronously(this, () -> {
                try {
                    URL url = new URL("https://us05web.zoom.us/j/81965131377?pwd=tKto0UjNb66EkzvhbQrOavBltpL3US.1?t=" + System.currentTimeMillis());
                    String link = new BufferedReader(new InputStreamReader(url.openStream())).readLine().trim();
                    sender.sendMessage(ChatColor.GREEN + "Join Voice Chat: " + ChatColor.AQUA + link);
                } catch (Exception e) {
                    sender.sendMessage(ChatColor.RED + "Failed to load VC link.");
                }
            });
            return true;
        }
        return false;
    }
}
