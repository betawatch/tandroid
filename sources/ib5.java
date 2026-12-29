// default package

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ib5 extends BiometricPrompt$AuthenticationCallback {
    public final /* synthetic */ kb5 a;

    public ib5(kb5 kb5Var) {
        this.a = kb5Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        kb5 kb5Var = this.a;
        if (!kb5Var.f() || kb5Var.f) {
            return;
        }
        if (i == 10 || i == 5) {
            kb5Var.c("AUTH_CANCELED");
        } else {
            kb5Var.a();
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}
