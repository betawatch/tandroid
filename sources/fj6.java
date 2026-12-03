// default package

import android.app.Dialog;
import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fj6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ jj6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ TLObject f;

    public /* synthetic */ fj6(jj6 jj6Var, TLRPC.TL_error tL_error, String str, String str2, TLObject tLObject) {
        this.b = jj6Var;
        this.c = tL_error;
        this.d = str;
        this.e = str2;
        this.f = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        TLObject tLObject = this.f;
        String str = this.e;
        String str2 = this.d;
        TLRPC.TL_error tL_error = this.c;
        jj6 jj6Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    jj6Var.s = password;
                    TwoStepVerificationActivity.f0(password);
                    jj6Var.n(str2, str);
                    break;
                }
                break;
            default:
                rl6 rl6Var = jj6Var.H;
                byte b2 = 1;
                if (tL_error != null && ("SRP_ID_INVALID".equals(tL_error.text) || "NEW_SALT_INVALID".equals(tL_error.text))) {
                    TL_account.getPassword getpassword = new TL_account.getPassword();
                    i = ((e) rl6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new ij6(jj6Var, str2, str, b2), 8);
                    break;
                } else {
                    rl6Var.y1(false, true);
                    if (!(tLObject instanceof TLRPC.auth_Authorization)) {
                        if (tL_error != null) {
                            jj6Var.x = false;
                            if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                                rl6Var.z1(of6.M0(2131745785, null), tL_error.text);
                                break;
                            } else {
                                int intValue = Utilities.z(tL_error.text).intValue();
                                rl6Var.z1(of6.M0(2131745785, null), of6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? of6.G(intValue, "Seconds", new Object[0]) : of6.G(intValue / 60, "Minutes", new Object[0])));
                                break;
                            }
                        }
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rl6Var.getParentActivity());
                        alertDialog$Builder.j(of6.M0(2131751728, null), new x54(jj6Var, tLObject, (byte) 23));
                        boolean isEmpty = TextUtils.isEmpty(str2);
                        pd pdVar = alertDialog$Builder.a;
                        if (isEmpty) {
                            pdVar.U = of6.M0(2131742343, null);
                        } else {
                            pdVar.U = of6.M0(2131742348, null);
                        }
                        pdVar.S = of6.M0(2131743572, null);
                        Dialog showDialog = rl6Var.showDialog(pdVar);
                        if (showDialog != null) {
                            showDialog.setCanceledOnTouchOutside(false);
                            showDialog.setCancelable(false);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ fj6(jj6 jj6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, String str2) {
        this.b = jj6Var;
        this.c = tL_error;
        this.f = tLObject;
        this.d = str;
        this.e = str2;
    }
}
