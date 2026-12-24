// default package

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ba5 extends BiometricPrompt$AuthenticationCallback {
    public final /* synthetic */ da5 a;

    public ba5(da5 da5Var) {
        this.a = da5Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        da5 da5Var = this.a;
        if (!da5Var.f() || da5Var.f) {
            return;
        }
        if (i == 10 || i == 5) {
            da5Var.c("AUTH_CANCELED");
        } else {
            da5Var.a();
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}
