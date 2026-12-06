// default package

import android.hardware.fingerprint.FingerprintManager;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class hl4 extends FingerprintManager.AuthenticationCallback {
    public final /* synthetic */ mhd a;

    public hl4(mhd mhdVar) {
        this.a = mhdVar;
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        ((y50) this.a.a).c.a(i, charSequence);
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationFailed() {
        WeakReference weakReference = ((y50) this.a.a).c.a;
        if (weakReference.get() == null || !((qk0) weakReference.get()).l) {
            return;
        }
        qk0 qk0Var = (qk0) weakReference.get();
        jo7 jo7Var = qk0Var.s;
        if (jo7Var == null) {
            jo7Var = new jo7();
            qk0Var.s = jo7Var;
        }
        qk0.f(jo7Var, Boolean.TRUE);
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationHelp(int i, CharSequence charSequence) {
        WeakReference weakReference = ((y50) this.a.a).c.a;
        if (weakReference.get() != null) {
            qk0 qk0Var = (qk0) weakReference.get();
            jo7 jo7Var = qk0Var.r;
            if (jo7Var == null) {
                jo7Var = new jo7();
                qk0Var.r = jo7Var;
            }
            qk0.f(jo7Var, charSequence);
        }
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
        mhd mhdVar = this.a;
        uo3 f = il4.f(il4.b(authenticationResult));
        mhdVar.getClass();
        lk0 lk0Var = null;
        if (f != null) {
            Cipher cipher = (Cipher) f.c;
            if (cipher != null) {
                lk0Var = new lk0(cipher);
            } else {
                Signature signature = (Signature) f.b;
                if (signature != null) {
                    lk0Var = new lk0(signature);
                } else {
                    Mac mac = (Mac) f.d;
                    if (mac != null) {
                        lk0Var = new lk0(mac);
                    }
                }
            }
        }
        ((y50) mhdVar.a).c.b(new kk0(lk0Var, 2));
    }
}
