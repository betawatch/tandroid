// default package

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
import android.os.Build;
import android.security.identity.IdentityCredential;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class n60 extends BiometricPrompt$AuthenticationCallback {
    public final /* synthetic */ q60 a;

    public n60(q60 q60Var) {
        this.a = q60Var;
    }

    public void onAuthenticationError(int i, CharSequence charSequence) {
        this.a.a(i, charSequence);
    }

    public void onAuthenticationFailed() {
        WeakReference weakReference = ((al0) this.a).a;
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

    public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        BiometricPrompt.CryptoObject cryptoObject;
        IdentityCredential b;
        xk0 xk0Var = null;
        if (authenticationResult != null && (cryptoObject = authenticationResult.getCryptoObject()) != null) {
            Cipher d = o33.d(cryptoObject);
            if (d != null) {
                xk0Var = new xk0(d);
            } else {
                Signature f = o33.f(cryptoObject);
                if (f != null) {
                    xk0Var = new xk0(f);
                } else {
                    Mac e = o33.e(cryptoObject);
                    if (e != null) {
                        xk0Var = new xk0(e);
                    } else if (Build.VERSION.SDK_INT >= 30 && (b = p33.b(cryptoObject)) != null) {
                        xk0Var = new xk0(b);
                    }
                }
            }
        }
        int i = Build.VERSION.SDK_INT;
        int i2 = -1;
        if (i >= 30) {
            if (authenticationResult != null) {
                i2 = p60.a(authenticationResult);
            }
        } else if (i != 29) {
            i2 = 2;
        }
        this.a.b(new wk0(xk0Var, i2));
    }

    public void onAuthenticationHelp(int i, CharSequence charSequence) {
    }
}
