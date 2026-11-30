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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class aqe {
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
            ed4.g(e, true);
            c = Boolean.FALSE;
            return false;
        }
    }

    public static void b(boolean z) {
        if (d()) {
            return;
        }
        Typeface typeface = hl.a;
        if (((KeyguardManager) a.b.getSystemService("keyguard")).isKeyguardSecure() && hj4.b(a.b) && hj4.a(a.b)) {
            Utilities.e.c(new aj4((byte) 0, z));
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
            ed4.g(e, true);
            return null;
        }
    }

    public static boolean d() {
        try {
            return c().containsAlias("tmessages_passcode");
        } catch (KeyStoreException e) {
            ed4.g(e, true);
            return false;
        }
    }
}
