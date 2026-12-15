// default package

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class s95 extends BiometricPrompt$AuthenticationCallback {
    public final /* synthetic */ u95 a;

    public s95(u95 u95Var) {
        this.a = u95Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        u95 u95Var = this.a;
        if (!u95Var.f() || u95Var.f) {
            return;
        }
        if (i == 10 || i == 5) {
            u95Var.c("AUTH_CANCELED");
        } else {
            u95Var.a();
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}
