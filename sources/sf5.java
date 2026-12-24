// default package

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class sf5 extends BiometricPrompt$AuthenticationCallback {
    public final /* synthetic */ uf5 a;

    public sf5(uf5 uf5Var) {
        this.a = uf5Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        uf5 uf5Var = this.a;
        if (!uf5Var.f() || uf5Var.f) {
            return;
        }
        if (i == 10 || i == 5) {
            uf5Var.c("AUTH_CANCELED");
        } else {
            uf5Var.a();
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}
