// default package

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class s65 extends BiometricPrompt$AuthenticationCallback {
    public final /* synthetic */ u65 a;

    public s65(u65 u65Var) {
        this.a = u65Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        u65 u65Var = this.a;
        if (!u65Var.f() || u65Var.f) {
            return;
        }
        if (i == 10 || i == 5) {
            u65Var.c("AUTH_CANCELED");
        } else {
            u65Var.a();
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}
