// default package

import android.hardware.fingerprint.FingerprintManager;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class cm4 extends FingerprintManager.AuthenticationCallback {
    public final /* synthetic */ ckd a;

    public cm4(ckd ckdVar) {
        this.a = ckdVar;
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        ((e60) this.a.a).c.a(i, charSequence);
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationFailed() {
        WeakReference weakReference = ((e60) this.a.a).c.a;
        if (weakReference.get() == null || !((wk0) weakReference.get()).l) {
            return;
        }
        wk0 wk0Var = (wk0) weakReference.get();
        dq7 dq7Var = wk0Var.s;
        if (dq7Var == null) {
            dq7Var = new dq7();
            wk0Var.s = dq7Var;
        }
        wk0.f(dq7Var, Boolean.TRUE);
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationHelp(int i, CharSequence charSequence) {
        WeakReference weakReference = ((e60) this.a.a).c.a;
        if (weakReference.get() != null) {
            wk0 wk0Var = (wk0) weakReference.get();
            dq7 dq7Var = wk0Var.r;
            if (dq7Var == null) {
                dq7Var = new dq7();
                wk0Var.r = dq7Var;
            }
            wk0.f(dq7Var, charSequence);
        }
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
        ckd ckdVar = this.a;
        lp3 f = dm4.f(dm4.b(authenticationResult));
        ckdVar.getClass();
        rk0 rk0Var = null;
        if (f != null) {
            Cipher cipher = (Cipher) f.c;
            if (cipher != null) {
                rk0Var = new rk0(cipher);
            } else {
                Signature signature = (Signature) f.b;
                if (signature != null) {
                    rk0Var = new rk0(signature);
                } else {
                    Mac mac = (Mac) f.d;
                    if (mac != null) {
                        rk0Var = new rk0(mac);
                    }
                }
            }
        }
        ((e60) ckdVar.a).c.b(new qk0(rk0Var, 2));
    }
}
