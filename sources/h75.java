// default package

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class h75 extends BiometricPrompt$AuthenticationCallback {
    public final /* synthetic */ j75 a;

    public h75(j75 j75Var) {
        this.a = j75Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        j75 j75Var = this.a;
        if (!j75Var.f() || j75Var.f) {
            return;
        }
        if (i == 10 || i == 5) {
            j75Var.c("AUTH_CANCELED");
        } else {
            j75Var.a();
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}
