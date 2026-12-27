// default package

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class su6 implements z23, OnSuccessListener, OnFailureListener {
    public final /* synthetic */ wu6 a;

    public /* synthetic */ su6(wu6 wu6Var) {
        this.a = wu6Var;
    }

    @Override // z23
    public final void D0(w23 w23Var) {
        wu6 wu6Var = this.a;
        wu6Var.O = true;
        String str = w23Var.c;
        wu6Var.a.setText(str);
        wu6Var.u(str, w23Var);
        wu6Var.J = w23Var;
        wu6Var.I = (byte) 0;
        wu6Var.O = false;
        kq7.g1().edit().putString("phone_code_last_matched_" + w23Var.c, w23Var.d).apply();
        an.i3(new nu6(wu6Var, (byte) 3), 300L);
        uu6 uu6Var = wu6Var.b;
        uu6Var.requestFocus();
        uu6Var.setSelection(uu6Var.length());
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        int i;
        wu6 wu6Var = this.a;
        xu6 xu6Var = wu6Var.m0;
        if (wu6Var.f0) {
            return;
        }
        if (exc instanceof ConnectionsManager.RequestException) {
            String message = exc.getMessage();
            if (message != null) {
                if (message.contains("SESSION_PASSWORD_NEEDED")) {
                    psc pscVar = new psc();
                    i = ((e) xu6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(pscVar, new ru6(wu6Var, (byte) 1), 10);
                    return;
                }
                boolean z = a41.a;
                new x51(xu6Var.d0, null).f0(message, false);
            }
        } else if (!(exc instanceof CancellationException)) {
            mk4.g(exc, true);
        }
        if (wu6Var.o()) {
            wu6Var.t(false);
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
        wu6 wu6Var = this.a;
        xu6 xu6Var = wu6Var.m0;
        if (wu6Var.f0) {
            return;
        }
        if (!(auth_authorization instanceof TLRPC.TL_auth_authorizationSignUpRequired)) {
            if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
                xu6Var.S1((TLRPC.TL_auth_authorization) auth_authorization, false);
                return;
            } else {
                wu6Var.t(false);
                return;
            }
        }
        TLRPC.TL_auth_authorizationSignUpRequired tL_auth_authorizationSignUpRequired = (TLRPC.TL_auth_authorizationSignUpRequired) auth_authorization;
        xu6Var.v0 = tL_auth_authorizationSignUpRequired.sim_check_required;
        TLRPC.TL_help_termsOfService tL_help_termsOfService = tL_auth_authorizationSignUpRequired.terms_of_service;
        if (tL_help_termsOfService != null) {
            xu6Var.y0 = tL_help_termsOfService;
        }
        xu6Var.a2(5, true, sw2.m("fromFirebasePhoneNumberVerification", true), false);
    }
}
