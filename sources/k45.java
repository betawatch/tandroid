// default package

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class k45 extends BiometricPrompt$AuthenticationCallback {
    public final /* synthetic */ m45 a;

    public k45(m45 m45Var) {
        this.a = m45Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        m45 m45Var = this.a;
        if (!m45Var.f() || m45Var.f) {
            return;
        }
        if (i == 10 || i == 5) {
            m45Var.c("AUTH_CANCELED");
        } else {
            m45Var.a();
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}
