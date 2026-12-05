// default package

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class p75 extends BiometricPrompt$AuthenticationCallback {
    public final /* synthetic */ r75 a;

    public p75(r75 r75Var) {
        this.a = r75Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        r75 r75Var = this.a;
        if (!r75Var.f() || r75Var.f) {
            return;
        }
        if (i == 10 || i == 5) {
            r75Var.c("AUTH_CANCELED");
        } else {
            r75Var.a();
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}
