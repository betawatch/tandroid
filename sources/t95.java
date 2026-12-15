// default package

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class t95 extends BiometricPrompt$AuthenticationCallback {
    public final /* synthetic */ v95 a;

    public t95(v95 v95Var) {
        this.a = v95Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        v95 v95Var = this.a;
        if (!v95Var.f() || v95Var.f) {
            return;
        }
        if (i == 10 || i == 5) {
            v95Var.c("AUTH_CANCELED");
        } else {
            v95Var.a();
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}
