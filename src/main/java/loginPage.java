import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class loginPage {
    public static void main(String[] args) throws InterruptedException {
        //launch chrome
        WebDriver driver = new ChromeDriver();
        // Open login page
        driver.get("https://test3-app.brototype.com/signIn");
        // Maximize window
        Thread.sleep(3000); //to controll exicution speed
        driver.manage().window().maximize();
        Thread.sleep(3000);
        // Locate username field and enter value
        WebElement username = driver.findElement(By.id(":r0:"));
        username.sendKeys("8137064887");
        // Locate password field and enter value
        WebElement password = driver.findElement(By.id(":r2:"));
        password.sendKeys("Sana@123");
        //click
        driver.findElement(By.xpath("/html/body/div[1]/div[1]/form/button")).click();
    }
}
