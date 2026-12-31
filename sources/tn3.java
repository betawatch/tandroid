// default package

import android.content.res.Configuration;
import android.content.res.Resources;
import android.security.keystore.KeyGenParameterSpec;
import java.io.File;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPairGenerator;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.OpusDred;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class tn3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ tn3(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CountDownLatch e;
        byte b = this.a;
        KeyPairGenerator keyPairGenerator = null;
        byte b2 = 2;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (DictationAsr.X()) {
                    if (np3.d() && (e = np3.e()) != null) {
                        try {
                            e.await(20000L, TimeUnit.MILLISECONDS);
                        } catch (InterruptedException unused) {
                        }
                    }
                    y1d f = np3.f(np3.a(), "tinypar");
                    if (f != null) {
                        DictationAsr.D().mkdirs();
                        if (np3.c(f, new File(DictationAsr.D(), "tinypar.tpar"), z, null) > 0) {
                            for (io3 io3Var : DictationAsr.k0()) {
                                synchronized (io3Var) {
                                    DictationAsr.u0(io3Var);
                                }
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                KeyPairGenerator keyPairGenerator2 = axh.b;
                if (keyPairGenerator2 == null) {
                    try {
                        keyPairGenerator2 = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
                        axh.b = keyPairGenerator2;
                    } catch (Exception e2) {
                        qe4.g(e2, true);
                    }
                }
                keyPairGenerator = keyPairGenerator2;
                if (keyPairGenerator != null) {
                    try {
                        Locale locale = Locale.getDefault();
                        Locale locale2 = Locale.ENGLISH;
                        Locale.setDefault(locale2);
                        Resources resources = a.b.getResources();
                        Configuration configuration = resources.getConfiguration();
                        configuration.setLocale(locale2);
                        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
                        keyPairGenerator.initialize(new KeyGenParameterSpec.Builder("tmessages_passcode", 3).setDigests("SHA-256", "SHA-512").setEncryptionPaddings("OAEPPadding").setUserAuthenticationRequired(true).build());
                        keyPairGenerator.generateKeyPair();
                        Locale.setDefault(locale);
                        Resources resources2 = a.b.getResources();
                        Configuration configuration2 = resources2.getConfiguration();
                        configuration2.setLocale(locale);
                        resources2.updateConfiguration(configuration2, resources2.getDisplayMetrics());
                        pm.h3(new tn3(b2, z));
                        return;
                    } catch (InvalidAlgorithmParameterException e3) {
                        qe4.g(e3, true);
                        return;
                    } catch (Exception e4) {
                        if (e4.getClass().getName().equals("android.security.KeyStoreException")) {
                            return;
                        }
                        qe4.g(e4, true);
                        return;
                    }
                }
                return;
            case 2:
                ws7.e().k(ws7.S1, Boolean.valueOf(z));
                return;
            case 3:
                Iterator it = a3i.n.iterator();
                while (it.hasNext()) {
                    yjf yjfVar = (yjf) it.next();
                    if (yjfVar != null) {
                        yjfVar.a(Boolean.valueOf(z));
                    }
                }
                return;
            case 4:
                OpusDred.lambda$loadDocument$9(z);
                return;
            default:
                ws7.e().k(ws7.w4, Boolean.FALSE, Boolean.valueOf(z));
                return;
        }
    }
}
