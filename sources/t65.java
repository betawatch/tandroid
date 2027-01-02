// default package

import android.app.AlertDialog;
import android.hardware.fingerprint.FingerprintManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class t65 extends FingerprintManager.AuthenticationCallback {
    public final /* synthetic */ u65 a;

    public t65(u65 u65Var) {
        this.a = u65Var;
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        if (this.a.f()) {
            u65 u65Var = this.a;
            if (u65Var.f) {
                return;
            }
            if (i == 5) {
                u65Var.c("AUTH_CANCELED");
            } else {
                u65Var.a();
            }
        }
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationFailed() {
        AlertDialog alertDialog;
        if (!this.a.f() || (alertDialog = this.a.i) == null) {
            return;
        }
        alertDialog.setMessage(md6.M0(2131742460, null));
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationHelp(int i, CharSequence charSequence) {
        AlertDialog alertDialog;
        if (!this.a.f() || (alertDialog = this.a.i) == null) {
            return;
        }
        alertDialog.setMessage(charSequence);
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
        u65 u65Var = this.a;
        if (u65Var.f) {
            return;
        }
        u65Var.c(null);
    }
}
