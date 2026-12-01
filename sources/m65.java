// default package

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class m65 extends BiometricPrompt$AuthenticationCallback {
    public final /* synthetic */ o65 a;

    public m65(o65 o65Var) {
        this.a = o65Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        o65 o65Var = this.a;
        if (!o65Var.f() || o65Var.f) {
            return;
        }
        if (i == 10 || i == 5) {
            o65Var.c("AUTH_CANCELED");
        } else {
            o65Var.a();
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}
