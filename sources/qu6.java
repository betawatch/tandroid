// default package

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qu6 implements y23, OnSuccessListener, OnFailureListener {
    public final /* synthetic */ uu6 a;

    public /* synthetic */ qu6(uu6 uu6Var) {
        this.a = uu6Var;
    }

    @Override // y23
    public final void D0(v23 v23Var) {
        uu6 uu6Var = this.a;
        uu6Var.O = true;
        String str = v23Var.c;
        uu6Var.a.setText(str);
        uu6Var.u(str, v23Var);
        uu6Var.J = v23Var;
        uu6Var.I = (byte) 0;
        uu6Var.O = false;
        wp7.g1().edit().putString("phone_code_last_matched_" + v23Var.c, v23Var.d).apply();
        an.i3(new lu6(uu6Var, (byte) 3), 300L);
        su6 su6Var = uu6Var.b;
        su6Var.requestFocus();
        su6Var.setSelection(su6Var.length());
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        int i;
        uu6 uu6Var = this.a;
        vu6 vu6Var = uu6Var.m0;
        if (uu6Var.f0) {
            return;
        }
        if (exc instanceof ConnectionsManager.RequestException) {
            String message = exc.getMessage();
            if (message != null) {
                if (message.contains("SESSION_PASSWORD_NEEDED")) {
                    hrc hrcVar = new hrc();
                    i = ((e) vu6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(hrcVar, new pu6(uu6Var, (byte) 1), 10);
                    return;
                }
                boolean z = z31.a;
                new w51(vu6Var.d0, null).f0(message, false);
            }
        } else if (!(exc instanceof CancellationException)) {
            lk4.g(exc, true);
        }
        if (uu6Var.o()) {
            uu6Var.t(false);
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
        uu6 uu6Var = this.a;
        vu6 vu6Var = uu6Var.m0;
        if (uu6Var.f0) {
            return;
        }
        if (!(auth_authorization instanceof TLRPC.TL_auth_authorizationSignUpRequired)) {
            if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
                vu6Var.S1((TLRPC.TL_auth_authorization) auth_authorization, false);
                return;
            } else {
                uu6Var.t(false);
                return;
            }
        }
        TLRPC.TL_auth_authorizationSignUpRequired tL_auth_authorizationSignUpRequired = (TLRPC.TL_auth_authorizationSignUpRequired) auth_authorization;
        vu6Var.v0 = tL_auth_authorizationSignUpRequired.sim_check_required;
        TLRPC.TL_help_termsOfService tL_help_termsOfService = tL_auth_authorizationSignUpRequired.terms_of_service;
        if (tL_help_termsOfService != null) {
            vu6Var.y0 = tL_help_termsOfService;
        }
        vu6Var.a2(5, true, rw2.m("fromFirebasePhoneNumberVerification", true), false);
    }
}
