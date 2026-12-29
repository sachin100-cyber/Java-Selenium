package pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {
    public LoginPage(WebDriver driver)
    {
        super(driver);
    }

    @FindBy(xpath="//input[@placeholder='E-Mail Address']")
    WebElement txtEmailAddress;

    @FindBy(xpath="//input[@placeholder='Password']")
    WebElement txtPassword;

    @FindBy(xpath="//input[@type='submit']")
    WebElement btnLogin;


public void setEmailAddress(String emailaddress)
{
    txtEmailAddress.sendKeys(emailaddress);
}

public void setPassword(String password)
{
    txtPassword.sendKeys(password);
}

public void clickLogin()
{
    btnLogin.click();
}


}
