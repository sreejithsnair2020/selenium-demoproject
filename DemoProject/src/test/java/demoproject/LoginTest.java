package demoproject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class LoginTest extends Base{
	@Test
	public void loginBothCorrect()
	{
		WebElement username=driver.findElement(By.xpath("//input[@placeholder='Username']"));
		String user="admin";
		username.sendKeys(user);
		 
		WebElement password=driver.findElement(By.xpath("//input[@placeholder='Password']"));
		String pass="admin";
		password.sendKeys(pass);
		
		WebElement sigin=driver.findElement(By.xpath("//button[@type='submit']"));
		sigin.click();
		 
	}
@Test
	public void usernameCorrectPasswordIncorrect()
	{
		WebElement username=driver.findElement(By.xpath("//input[@placeholder='Username']"));
		String user="admin";
		username.sendKeys(user);
		 
		WebElement password=driver.findElement(By.xpath("//input[@placeholder='Password']"));
		String pass="123";
		password.sendKeys(pass);
		
		WebElement sigin=driver.findElement(By.xpath("//button[@type='submit']"));
		sigin.click();
	}
@Test
public void usernameIncorrectPasswordCorrect()
{
	WebElement username=driver.findElement(By.xpath("//input[@placeholder='Username']"));
	String user="123";
	username.sendKeys(user);
	 
	WebElement password=driver.findElement(By.xpath("//input[@placeholder='Password']"));
	String pass="admin";
	password.sendKeys(pass);
	
	WebElement sigin=driver.findElement(By.xpath("//button[@type='submit']"));
	sigin.click();
}	 
@Test
public void usernameIncorrectPasswordInCorrect()
{
	WebElement username=driver.findElement(By.xpath("//input[@placeholder='Username']"));
	String user="123";
	username.sendKeys(user);
	 
	WebElement password=driver.findElement(By.xpath("//input[@placeholder='Password']"));
	String pass="123";
	password.sendKeys(pass);
	
	WebElement sigin=driver.findElement(By.xpath("//button[@type='submit']"));
	sigin.click();
}	 
@Test
public void loginWithNoCredentials()
{
	WebElement sigin=driver.findElement(By.xpath("//button[@type='submit']"));
	sigin.click();
}
}
