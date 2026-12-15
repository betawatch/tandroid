// default package

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class do6 implements a13, OnSuccessListener, OnFailureListener {
    public final /* synthetic */ ho6 a;

    public /* synthetic */ do6(ho6 ho6Var) {
        this.a = ho6Var;
    }

    @Override // a13
    public final void m(x03 x03Var) {
        ho6 ho6Var = this.a;
        ho6Var.L = true;
        String str = x03Var.c;
        ho6Var.a.setText(str);
        ho6Var.u(str, x03Var);
        ho6Var.G = x03Var;
        ho6Var.F = (byte) 0;
        ho6Var.L = false;
        ij7.e1().edit().putString("phone_code_last_matched_" + x03Var.c, x03Var.d).apply();
        bm.g3(new yn6(ho6Var, (byte) 4), 300L);
        fo6 fo6Var = ho6Var.b;
        fo6Var.requestFocus();
        fo6Var.setSelection(fo6Var.length());
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        int i;
        ho6 ho6Var = this.a;
        io6 io6Var = ho6Var.h0;
        if (ho6Var.a0) {
            return;
        }
        byte b = 1;
        if (exc instanceof ConnectionsManager.RequestException) {
            String message = exc.getMessage();
            if (message != null) {
                if (message.contains("SESSION_PASSWORD_NEEDED")) {
                    TL_account.getPassword getpassword = new TL_account.getPassword();
                    i = ((e) io6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new co6(ho6Var, b), 10);
                    return;
                }
                boolean z = o21.a;
                new m41(io6Var.a0, null).f0(message, false);
            }
        } else if (!(exc instanceof CancellationException)) {
            zf4.g(exc, true);
        }
        if (ho6Var.o()) {
            ho6Var.t(false);
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
        ho6 ho6Var = this.a;
        io6 io6Var = ho6Var.h0;
        if (ho6Var.a0) {
            return;
        }
        if (auth_authorization instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
            TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) auth_authorization).terms_of_service;
            if (tL_help_termsOfService != null) {
                io6Var.u0 = tL_help_termsOfService;
            }
            io6Var.L1(5, true, zu2.j("fromFirebasePhoneNumberVerification", true), false);
            return;
        }
        if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
            io6Var.D1((TLRPC.TL_auth_authorization) auth_authorization, false);
        } else {
            ho6Var.t(false);
        }
    }
}
