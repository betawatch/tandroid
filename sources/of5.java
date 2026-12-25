// default package

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class of5 extends BiometricPrompt$AuthenticationCallback {
    public final /* synthetic */ qf5 a;

    public of5(qf5 qf5Var) {
        this.a = qf5Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        qf5 qf5Var = this.a;
        if (!qf5Var.f() || qf5Var.f) {
            return;
        }
        if (i == 10 || i == 5) {
            qf5Var.c("AUTH_CANCELED");
        } else {
            qf5Var.a();
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}
