// default package

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class l65 extends BiometricPrompt$AuthenticationCallback {
    public final /* synthetic */ n65 a;

    public l65(n65 n65Var) {
        this.a = n65Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        n65 n65Var = this.a;
        if (!n65Var.f() || n65Var.f) {
            return;
        }
        if (i == 10 || i == 5) {
            n65Var.c("AUTH_CANCELED");
        } else {
            n65Var.a();
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}
