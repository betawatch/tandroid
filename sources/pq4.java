// default package

import android.hardware.fingerprint.FingerprintManager;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class pq4 extends FingerprintManager.AuthenticationCallback {
    public final /* synthetic */ xef a;

    public pq4(xef xefVar) {
        this.a = xefVar;
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        ((n70) this.a.b).c.a(i, charSequence);
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationFailed() {
        WeakReference weakReference = ((n70) this.a.b).c.a;
        if (weakReference.get() == null || !((em0) weakReference.get()).l) {
            return;
        }
        em0 em0Var = (em0) weakReference.get();
        xw7 xw7Var = em0Var.s;
        if (xw7Var == null) {
            xw7Var = new xw7();
            em0Var.s = xw7Var;
        }
        em0.f(xw7Var, Boolean.TRUE);
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationHelp(int i, CharSequence charSequence) {
        WeakReference weakReference = ((n70) this.a.b).c.a;
        if (weakReference.get() != null) {
            em0 em0Var = (em0) weakReference.get();
            xw7 xw7Var = em0Var.r;
            if (xw7Var == null) {
                xw7Var = new xw7();
                em0Var.r = xw7Var;
            }
            em0.f(xw7Var, charSequence);
        }
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
        xef xefVar = this.a;
        s63 f = qq4.f(qq4.b(authenticationResult));
        xefVar.getClass();
        zl0 zl0Var = null;
        if (f != null) {
            Cipher cipher = (Cipher) f.c;
            if (cipher != null) {
                zl0Var = new zl0(cipher);
            } else {
                Signature signature = (Signature) f.b;
                if (signature != null) {
                    zl0Var = new zl0(signature);
                } else {
                    Mac mac = (Mac) f.d;
                    if (mac != null) {
                        zl0Var = new zl0(mac);
                    }
                }
            }
        }
        ((n70) xefVar.b).c.b(new yl0(zl0Var, 2));
    }
}
