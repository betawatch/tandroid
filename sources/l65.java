// default package

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
