// default package

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class if5 extends BiometricPrompt$AuthenticationCallback {
    public final /* synthetic */ kf5 a;

    public if5(kf5 kf5Var) {
        this.a = kf5Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        kf5 kf5Var = this.a;
        if (!kf5Var.f() || kf5Var.f) {
            return;
        }
        if (i == 10 || i == 5) {
            kf5Var.c("AUTH_CANCELED");
        } else {
            kf5Var.a();
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}
