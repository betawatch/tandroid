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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class li6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ pi6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ TLObject f;

    public /* synthetic */ li6(pi6 pi6Var, TLRPC.TL_error tL_error, String str, String str2, TLObject tLObject) {
        this.b = pi6Var;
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
        pi6 pi6Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    pi6Var.s = password;
                    TwoStepVerificationActivity.f0(password);
                    pi6Var.n(str2, str);
                    break;
                }
                break;
            default:
                xk6 xk6Var = pi6Var.H;
                byte b2 = 1;
                if (tL_error != null && ("SRP_ID_INVALID".equals(tL_error.text) || "NEW_SALT_INVALID".equals(tL_error.text))) {
                    TL_account.getPassword getpassword = new TL_account.getPassword();
                    i = ((e) xk6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new oi6(pi6Var, str2, str, b2), 8);
                    break;
                } else {
                    xk6Var.y1(false, true);
                    if (!(tLObject instanceof TLRPC.auth_Authorization)) {
                        if (tL_error != null) {
                            pi6Var.x = false;
                            if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                                xk6Var.z1(ue6.M0(2131745788, null), tL_error.text);
                                break;
                            } else {
                                int intValue = Utilities.z(tL_error.text).intValue();
                                xk6Var.z1(ue6.M0(2131745788, null), ue6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? ue6.G(intValue, "Seconds", new Object[0]) : ue6.G(intValue / 60, "Minutes", new Object[0])));
                                break;
                            }
                        }
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xk6Var.getParentActivity());
                        alertDialog$Builder.j(ue6.M0(2131751728, null), new c54(pi6Var, tLObject, (byte) 23));
                        boolean isEmpty = TextUtils.isEmpty(str2);
                        hd hdVar = alertDialog$Builder.a;
                        if (isEmpty) {
                            hdVar.U = ue6.M0(2131742347, null);
                        } else {
                            hdVar.U = ue6.M0(2131742352, null);
                        }
                        hdVar.S = ue6.M0(2131743576, null);
                        Dialog showDialog = xk6Var.showDialog(hdVar);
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

    public /* synthetic */ li6(pi6 pi6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, String str2) {
        this.b = pi6Var;
        this.c = tL_error;
        this.f = tLObject;
        this.d = str;
        this.e = str2;
    }
}
