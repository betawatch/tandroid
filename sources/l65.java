// default package

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
