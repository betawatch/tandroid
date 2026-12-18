// default package

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class je5 extends BiometricPrompt$AuthenticationCallback {
    public final /* synthetic */ le5 a;

    public je5(le5 le5Var) {
        this.a = le5Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        le5 le5Var = this.a;
        if (!le5Var.f() || le5Var.f) {
            return;
        }
        if (i == 10 || i == 5) {
            le5Var.c("AUTH_CANCELED");
        } else {
            le5Var.a();
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}
