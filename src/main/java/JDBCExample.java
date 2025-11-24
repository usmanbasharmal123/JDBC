import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.sql.*;

public class JDBCExample {
    public static void main(String[] args) {
        WebDriverManager.firefoxdriver().setup();
        WebDriver driver = new FirefoxDriver();

        String url = "jdbc:mysql://localhost:3306/demo";
        String user = "root";
        String password = "B@omar.123";

        String query = "SELECT username, password FROM credentials WHERE scenario = ?";

        try (
                Connection con = DriverManager.getConnection(url, user, password);
                PreparedStatement ps = con.prepareStatement(query)
        ) {
            ps.setString(1, "zerobalancecard");   // safer than hardcoding in SQL
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String username = rs.getString("username");
                    String pwd = rs.getString("password");

                    driver.findElement(By.id("txtUsername")).sendKeys(username);
                    driver.findElement(By.id("txtPassword")).sendKeys(pwd);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}
