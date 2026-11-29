// default package

import android.hardware.fingerprint.FingerprintManager;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class hj4 extends FingerprintManager.AuthenticationCallback {
    public final /* synthetic */ jcd a;

    public hj4(jcd jcdVar) {
        this.a = jcdVar;
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        ((v50) this.a.b).c.a(i, charSequence);
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationFailed() {
        WeakReference weakReference = ((v50) this.a.b).c.a;
        if (weakReference.get() == null || !((mk0) weakReference.get()).l) {
            return;
        }
        mk0 mk0Var = (mk0) weakReference.get();
        vl7 vl7Var = mk0Var.s;
        if (vl7Var == null) {
            vl7Var = new vl7();
            mk0Var.s = vl7Var;
        }
        mk0.f(vl7Var, Boolean.TRUE);
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationHelp(int i, CharSequence charSequence) {
        WeakReference weakReference = ((v50) this.a.b).c.a;
        if (weakReference.get() != null) {
            mk0 mk0Var = (mk0) weakReference.get();
            vl7 vl7Var = mk0Var.r;
            if (vl7Var == null) {
                vl7Var = new vl7();
                mk0Var.r = vl7Var;
            }
            mk0.f(vl7Var, charSequence);
        }
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
        jcd jcdVar = this.a;
        wn3 f = ij4.f(ij4.b(authenticationResult));
        jcdVar.getClass();
        hk0 hk0Var = null;
        if (f != null) {
            Cipher cipher = (Cipher) f.c;
            if (cipher != null) {
                hk0Var = new hk0(cipher);
            } else {
                Signature signature = (Signature) f.b;
                if (signature != null) {
                    hk0Var = new hk0(signature);
                } else {
                    Mac mac = (Mac) f.d;
                    if (mac != null) {
                        hk0Var = new hk0(mac);
                    }
                }
            }
        }
        ((v50) jcdVar.b).c.b(new gk0(hk0Var, 2));
    }
}
