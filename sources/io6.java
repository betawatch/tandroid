// default package

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class io6 implements a13, OnSuccessListener, OnFailureListener {
    public final /* synthetic */ mo6 a;

    public /* synthetic */ io6(mo6 mo6Var) {
        this.a = mo6Var;
    }

    @Override // a13
    public final void m(x03 x03Var) {
        mo6 mo6Var = this.a;
        mo6Var.L = true;
        String str = x03Var.c;
        mo6Var.a.setText(str);
        mo6Var.u(str, x03Var);
        mo6Var.G = x03Var;
        mo6Var.F = (byte) 0;
        mo6Var.L = false;
        oj7.e1().edit().putString("phone_code_last_matched_" + x03Var.c, x03Var.d).apply();
        bm.g3(new do6(mo6Var, (byte) 4), 300L);
        ko6 ko6Var = mo6Var.b;
        ko6Var.requestFocus();
        ko6Var.setSelection(ko6Var.length());
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        int i;
        mo6 mo6Var = this.a;
        no6 no6Var = mo6Var.h0;
        if (mo6Var.a0) {
            return;
        }
        byte b = 1;
        if (exc instanceof ConnectionsManager.RequestException) {
            String message = exc.getMessage();
            if (message != null) {
                if (message.contains("SESSION_PASSWORD_NEEDED")) {
                    TL_account.getPassword getpassword = new TL_account.getPassword();
                    i = ((e) no6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new ho6(mo6Var, b), 10);
                    return;
                }
                boolean z = o21.a;
                new m41(no6Var.a0, null).f0(message, false);
            }
        } else if (!(exc instanceof CancellationException)) {
            cg4.g(exc, true);
        }
        if (mo6Var.o()) {
            mo6Var.t(false);
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
        mo6 mo6Var = this.a;
        no6 no6Var = mo6Var.h0;
        if (mo6Var.a0) {
            return;
        }
        if (auth_authorization instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
            TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) auth_authorization).terms_of_service;
            if (tL_help_termsOfService != null) {
                no6Var.u0 = tL_help_termsOfService;
            }
            no6Var.L1(5, true, zu2.j("fromFirebasePhoneNumberVerification", true), false);
            return;
        }
        if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
            no6Var.D1((TLRPC.TL_auth_authorization) auth_authorization, false);
        } else {
            mo6Var.t(false);
        }
    }
}
