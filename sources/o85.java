// default package

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class o85 extends BiometricPrompt$AuthenticationCallback {
    public final /* synthetic */ q85 a;

    public o85(q85 q85Var) {
        this.a = q85Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        q85 q85Var = this.a;
        if (!q85Var.f() || q85Var.f) {
            return;
        }
        if (i == 10 || i == 5) {
            q85Var.c("AUTH_CANCELED");
        } else {
            q85Var.a();
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}
