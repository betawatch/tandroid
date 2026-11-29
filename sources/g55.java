// default package

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class g55 extends BiometricPrompt$AuthenticationCallback {
    public final /* synthetic */ i55 a;

    public g55(i55 i55Var) {
        this.a = i55Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        i55 i55Var = this.a;
        if (!i55Var.f() || i55Var.f) {
            return;
        }
        if (i == 10 || i == 5) {
            i55Var.c("AUTH_CANCELED");
        } else {
            i55Var.a();
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}
