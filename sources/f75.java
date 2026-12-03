// default package

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class f75 extends BiometricPrompt$AuthenticationCallback {
    public final /* synthetic */ h75 a;

    public f75(h75 h75Var) {
        this.a = h75Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        h75 h75Var = this.a;
        if (!h75Var.f() || h75Var.f) {
            return;
        }
        if (i == 10 || i == 5) {
            h75Var.c("AUTH_CANCELED");
        } else {
            h75Var.a();
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}
