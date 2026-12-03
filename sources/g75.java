// default package

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class g75 extends BiometricPrompt$AuthenticationCallback {
    public final /* synthetic */ i75 a;

    public g75(i75 i75Var) {
        this.a = i75Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        i75 i75Var = this.a;
        if (!i75Var.f() || i75Var.f) {
            return;
        }
        if (i == 10 || i == 5) {
            i75Var.c("AUTH_CANCELED");
        } else {
            i75Var.a();
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}
