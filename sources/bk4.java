// default package

import android.hardware.fingerprint.FingerprintManager;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class bk4 extends FingerprintManager.AuthenticationCallback {
    public final /* synthetic */ sed a;

    public bk4(sed sedVar) {
        this.a = sedVar;
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        ((f50) this.a.a).c.a(i, charSequence);
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationFailed() {
        WeakReference weakReference = ((f50) this.a.a).c.a;
        if (weakReference.get() == null || !((xj0) weakReference.get()).l) {
            return;
        }
        xj0 xj0Var = (xj0) weakReference.get();
        cn7 cn7Var = xj0Var.s;
        if (cn7Var == null) {
            cn7Var = new cn7();
            xj0Var.s = cn7Var;
        }
        xj0.f(cn7Var, Boolean.TRUE);
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationHelp(int i, CharSequence charSequence) {
        WeakReference weakReference = ((f50) this.a.a).c.a;
        if (weakReference.get() != null) {
            xj0 xj0Var = (xj0) weakReference.get();
            cn7 cn7Var = xj0Var.r;
            if (cn7Var == null) {
                cn7Var = new cn7();
                xj0Var.r = cn7Var;
            }
            xj0.f(cn7Var, charSequence);
        }
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
        sed sedVar = this.a;
        un3 f = ck4.f(ck4.b(authenticationResult));
        sedVar.getClass();
        sj0 sj0Var = null;
        if (f != null) {
            Cipher cipher = (Cipher) f.c;
            if (cipher != null) {
                sj0Var = new sj0(cipher);
            } else {
                Signature signature = (Signature) f.b;
                if (signature != null) {
                    sj0Var = new sj0(signature);
                } else {
                    Mac mac = (Mac) f.d;
                    if (mac != null) {
                        sj0Var = new sj0(mac);
                    }
                }
            }
        }
        ((f50) sedVar.a).c.b(new rj0(sj0Var, 2));
    }
}
