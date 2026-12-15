// default package

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class q95 extends BiometricPrompt$AuthenticationCallback {
    public final /* synthetic */ s95 a;

    public q95(s95 s95Var) {
        this.a = s95Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        s95 s95Var = this.a;
        if (!s95Var.f() || s95Var.f) {
            return;
        }
        if (i == 10 || i == 5) {
            s95Var.c("AUTH_CANCELED");
        } else {
            s95Var.a();
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}
