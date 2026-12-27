// default package

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class kf5 extends BiometricPrompt$AuthenticationCallback {
    public final /* synthetic */ mf5 a;

    public kf5(mf5 mf5Var) {
        this.a = mf5Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        mf5 mf5Var = this.a;
        if (!mf5Var.f() || mf5Var.f) {
            return;
        }
        if (i == 10 || i == 5) {
            mf5Var.c("AUTH_CANCELED");
        } else {
            mf5Var.a();
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}
