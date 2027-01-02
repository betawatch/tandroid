// default package

import android.hardware.fingerprint.FingerprintManager;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qi4 extends FingerprintManager.AuthenticationCallback {
    public final /* synthetic */ mm9 a;

    public qi4(mm9 mm9Var) {
        this.a = mm9Var;
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        ((r60) this.a.b).c.a(i, charSequence);
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationFailed() {
        WeakReference weakReference = ((r60) this.a.b).c.a;
        if (weakReference.get() == null || !((cl0) weakReference.get()).l) {
            return;
        }
        cl0 cl0Var = (cl0) weakReference.get();
        sk7 sk7Var = cl0Var.s;
        if (sk7Var == null) {
            sk7Var = new sk7();
            cl0Var.s = sk7Var;
        }
        cl0.f(sk7Var, Boolean.TRUE);
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationHelp(int i, CharSequence charSequence) {
        WeakReference weakReference = ((r60) this.a.b).c.a;
        if (weakReference.get() != null) {
            cl0 cl0Var = (cl0) weakReference.get();
            sk7 sk7Var = cl0Var.r;
            if (sk7Var == null) {
                sk7Var = new sk7();
                cl0Var.r = sk7Var;
            }
            cl0.f(sk7Var, charSequence);
        }
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
        mm9 mm9Var = this.a;
        qg2 f = ri4.f(ri4.b(authenticationResult));
        mm9Var.getClass();
        xk0 xk0Var = null;
        if (f != null) {
            Cipher cipher = (Cipher) f.c;
            if (cipher != null) {
                xk0Var = new xk0(cipher);
            } else {
                Signature signature = (Signature) f.b;
                if (signature != null) {
                    xk0Var = new xk0(signature);
                } else {
                    Mac mac = (Mac) f.d;
                    if (mac != null) {
                        xk0Var = new xk0(mac);
                    }
                }
            }
        }
        ((r60) mm9Var.b).c.b(new wk0(xk0Var, 2));
    }
}
