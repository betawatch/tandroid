// default package

import android.app.KeyguardManager;
import android.graphics.Typeface;
import android.security.keystore.KeyPermanentlyInvalidatedException;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import javax.crypto.Cipher;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class o9f {
    public static KeyStore a;
    public static KeyPairGenerator b;
    public static Boolean c;

    public static boolean a() {
        Boolean bool = c;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding").init(2, a.getKey("tmessages_passcode", null));
            c = Boolean.FALSE;
            return false;
        } catch (KeyPermanentlyInvalidatedException unused) {
            c = Boolean.TRUE;
            return true;
        } catch (Exception e) {
            rk4.g(e, true);
            c = Boolean.FALSE;
            return false;
        }
    }

    public static void b(boolean z) {
        if (d()) {
            return;
        }
        Typeface typeface = cn.a;
        if (((KeyguardManager) a.b.getSystemService("keyguard")).isKeyguardSecure() && ar4.b(a.b) && ar4.a(a.b)) {
            Utilities.e.b(new ns3((byte) 1, z));
        }
    }

    public static KeyStore c() {
        KeyStore keyStore = a;
        if (keyStore != null) {
            return keyStore;
        }
        try {
            KeyStore keyStore2 = KeyStore.getInstance("AndroidKeyStore");
            a = keyStore2;
            keyStore2.load(null);
            return a;
        } catch (Exception e) {
            rk4.g(e, true);
            return null;
        }
    }

    public static boolean d() {
        try {
            return c().containsAlias("tmessages_passcode");
        } catch (KeyStoreException e) {
            rk4.g(e, true);
            return false;
        }
    }
}
