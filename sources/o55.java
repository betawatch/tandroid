// default package

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class o55 extends BiometricPrompt$AuthenticationCallback {
    public final /* synthetic */ q55 a;

    public o55(q55 q55Var) {
        this.a = q55Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        q55 q55Var = this.a;
        if (!q55Var.f() || q55Var.f) {
            return;
        }
        if (i == 10 || i == 5) {
            q55Var.c("AUTH_CANCELED");
        } else {
            q55Var.a();
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}
