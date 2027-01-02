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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class km3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ km3(byte b, boolean z) {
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
                if (DictationAsr.W()) {
                    if (eo3.d() && (e = eo3.e()) != null) {
                        try {
                            e.await(20000L, TimeUnit.MILLISECONDS);
                        } catch (InterruptedException unused) {
                        }
                    }
                    c2d f = eo3.f(eo3.a(), "tinypar");
                    if (f != null) {
                        DictationAsr.D().mkdirs();
                        if (eo3.c(f, new File(DictationAsr.D(), "tinypar.tpar"), z, null) > 0) {
                            for (ym3 ym3Var : DictationAsr.k0()) {
                                synchronized (ym3Var) {
                                    DictationAsr.u0(ym3Var);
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
                KeyPairGenerator keyPairGenerator2 = bxh.b;
                if (keyPairGenerator2 == null) {
                    try {
                        keyPairGenerator2 = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
                        bxh.b = keyPairGenerator2;
                    } catch (Exception e2) {
                        xc4.g(e2, true);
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
                        pm.h3(new km3(b2, z));
                        return;
                    } catch (InvalidAlgorithmParameterException e3) {
                        xc4.g(e3, true);
                        return;
                    } catch (Exception e4) {
                        if (e4.getClass().getName().equals("android.security.KeyStoreException")) {
                            return;
                        }
                        xc4.g(e4, true);
                        return;
                    }
                }
                return;
            case 2:
                jq7.e().k(jq7.S1, Boolean.valueOf(z));
                return;
            case 3:
                Iterator it = a3i.n.iterator();
                while (it.hasNext()) {
                    xjf xjfVar = (xjf) it.next();
                    if (xjfVar != null) {
                        xjfVar.a(Boolean.valueOf(z));
                    }
                }
                return;
            case 4:
                OpusDred.lambda$loadDocument$9(z);
                return;
            default:
                jq7.e().k(jq7.w4, Boolean.FALSE, Boolean.valueOf(z));
                return;
        }
    }
}
