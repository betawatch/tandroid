// default package

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nl6 implements h03, OnSuccessListener, OnFailureListener {
    public final /* synthetic */ sl6 a;

    public /* synthetic */ nl6(sl6 sl6Var) {
        this.a = sl6Var;
    }

    @Override // h03
    public final void k(e03 e03Var) {
        sl6 sl6Var = this.a;
        sl6Var.L = true;
        String str = e03Var.c;
        sl6Var.a.setText(str);
        sl6Var.u(str, e03Var);
        sl6Var.G = e03Var;
        sl6Var.F = (byte) 0;
        sl6Var.L = false;
        ah7.e1().edit().putString("phone_code_last_matched_" + e03Var.c, e03Var.d).apply();
        pl.f3(new hl6(sl6Var, (byte) 4), 300L);
        pl6 pl6Var = sl6Var.b;
        pl6Var.requestFocus();
        pl6Var.setSelection(pl6Var.length());
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        int i;
        sl6 sl6Var = this.a;
        tl6 tl6Var = sl6Var.h0;
        if (sl6Var.a0) {
            return;
        }
        byte b = 1;
        if (exc instanceof ConnectionsManager.RequestException) {
            String message = exc.getMessage();
            if (message != null) {
                if (message.contains("SESSION_PASSWORD_NEEDED")) {
                    TL_account.getPassword getpassword = new TL_account.getPassword();
                    i = ((e) tl6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new ml6(sl6Var, b), 10);
                    return;
                }
                boolean z = e21.a;
                new c41(tl6Var.a0, null).f0(message, false);
            }
        } else if (!(exc instanceof CancellationException)) {
            ve4.g(exc, true);
        }
        if (sl6Var.o()) {
            sl6Var.t(false);
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
        sl6 sl6Var = this.a;
        tl6 tl6Var = sl6Var.h0;
        if (sl6Var.a0) {
            return;
        }
        if (auth_authorization instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
            TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) auth_authorization).terms_of_service;
            if (tL_help_termsOfService != null) {
                tl6Var.s0 = tL_help_termsOfService;
            }
            tl6Var.J1(5, true, zt2.k("fromFirebasePhoneNumberVerification", true), false);
            return;
        }
        if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
            tl6Var.C1((TLRPC.TL_auth_authorization) auth_authorization, false);
        } else {
            sl6Var.t(false);
        }
    }
}
