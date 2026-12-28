// default package

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class gb5 extends BiometricPrompt$AuthenticationCallback {
    public final /* synthetic */ ib5 a;

    public gb5(ib5 ib5Var) {
        this.a = ib5Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        ib5 ib5Var = this.a;
        if (!ib5Var.f() || ib5Var.f) {
            return;
        }
        if (i == 10 || i == 5) {
            ib5Var.c("AUTH_CANCELED");
        } else {
            ib5Var.a();
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}
