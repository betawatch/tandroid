// default package

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class a95 extends BiometricPrompt$AuthenticationCallback {
    public final /* synthetic */ c95 a;

    public a95(c95 c95Var) {
        this.a = c95Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        c95 c95Var = this.a;
        if (!c95Var.f() || c95Var.f) {
            return;
        }
        if (i == 10 || i == 5) {
            c95Var.c("AUTH_CANCELED");
        } else {
            c95Var.a();
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}
