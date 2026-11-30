// default package

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uj6 implements uy2, OnSuccessListener, OnFailureListener {
    public final /* synthetic */ zj6 a;

    public /* synthetic */ uj6(zj6 zj6Var) {
        this.a = zj6Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        int i;
        zj6 zj6Var = this.a;
        ak6 ak6Var = zj6Var.h0;
        if (zj6Var.a0) {
            return;
        }
        byte b = 1;
        if (exc instanceof ConnectionsManager.RequestException) {
            String message = exc.getMessage();
            if (message != null) {
                if (message.contains("SESSION_PASSWORD_NEEDED")) {
                    TL_account.getPassword getpassword = new TL_account.getPassword();
                    i = ((e) ak6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new tj6(zj6Var, b), 10);
                    return;
                }
                boolean z = g11.a;
                new e31(ak6Var.a0, null).f0(message, false);
            }
        } else if (!(exc instanceof CancellationException)) {
            ed4.g(exc, true);
        }
        if (zj6Var.o()) {
            zj6Var.t(false);
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
        zj6 zj6Var = this.a;
        ak6 ak6Var = zj6Var.h0;
        if (zj6Var.a0) {
            return;
        }
        if (auth_authorization instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
            TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) auth_authorization).terms_of_service;
            if (tL_help_termsOfService != null) {
                ak6Var.s0 = tL_help_termsOfService;
            }
            ak6Var.I1(5, true, ls2.l("fromFirebasePhoneNumberVerification", true), false);
            return;
        }
        if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
            ak6Var.B1((TLRPC.TL_auth_authorization) auth_authorization, false);
        } else {
            zj6Var.t(false);
        }
    }

    @Override // uy2
    public final void v(ry2 ry2Var) {
        zj6 zj6Var = this.a;
        zj6Var.L = true;
        String str = ry2Var.c;
        zj6Var.a.setText(str);
        zj6Var.u(str, ry2Var);
        zj6Var.G = ry2Var;
        zj6Var.F = (byte) 0;
        zj6Var.L = false;
        ef7.e1().edit().putString("phone_code_last_matched_" + ry2Var.c, ry2Var.d).apply();
        hl.e3(new pj6(zj6Var, (byte) 4), 300L);
        wj6 wj6Var = zj6Var.b;
        wj6Var.requestFocus();
        wj6Var.setSelection(wj6Var.length());
    }
}
