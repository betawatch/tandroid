// default package

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sk6 implements nz2, OnSuccessListener, OnFailureListener {
    public final /* synthetic */ xk6 a;

    public /* synthetic */ sk6(xk6 xk6Var) {
        this.a = xk6Var;
    }

    @Override // nz2
    public final void l(kz2 kz2Var) {
        xk6 xk6Var = this.a;
        xk6Var.L = true;
        String str = kz2Var.c;
        xk6Var.a.setText(str);
        xk6Var.u(str, kz2Var);
        xk6Var.G = kz2Var;
        xk6Var.F = (byte) 0;
        xk6Var.L = false;
        fg7.e1().edit().putString("phone_code_last_matched_" + kz2Var.c, kz2Var.d).apply();
        gl.e3(new mk6(xk6Var, (byte) 4), 300L);
        uk6 uk6Var = xk6Var.b;
        uk6Var.requestFocus();
        uk6Var.setSelection(uk6Var.length());
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        int i;
        xk6 xk6Var = this.a;
        yk6 yk6Var = xk6Var.h0;
        if (xk6Var.a0) {
            return;
        }
        byte b = 1;
        if (exc instanceof ConnectionsManager.RequestException) {
            String message = exc.getMessage();
            if (message != null) {
                if (message.contains("SESSION_PASSWORD_NEEDED")) {
                    TL_account.getPassword getpassword = new TL_account.getPassword();
                    i = ((e) yk6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new rk6(xk6Var, b), 10);
                    return;
                }
                boolean z = r11.a;
                new p31(yk6Var.a0, null).f0(message, false);
            }
        } else if (!(exc instanceof CancellationException)) {
            ae4.g(exc, true);
        }
        if (xk6Var.o()) {
            xk6Var.t(false);
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
        xk6 xk6Var = this.a;
        yk6 yk6Var = xk6Var.h0;
        if (xk6Var.a0) {
            return;
        }
        if (auth_authorization instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
            TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) auth_authorization).terms_of_service;
            if (tL_help_termsOfService != null) {
                yk6Var.s0 = tL_help_termsOfService;
            }
            yk6Var.I1(5, true, et2.l("fromFirebasePhoneNumberVerification", true), false);
            return;
        }
        if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
            yk6Var.B1((TLRPC.TL_auth_authorization) auth_authorization, false);
        } else {
            xk6Var.t(false);
        }
    }
}
