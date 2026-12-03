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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hj6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ lj6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ TLObject f;

    public /* synthetic */ hj6(lj6 lj6Var, TLRPC.TL_error tL_error, String str, String str2, TLObject tLObject) {
        this.b = lj6Var;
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
        lj6 lj6Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    lj6Var.s = password;
                    TwoStepVerificationActivity.f0(password);
                    lj6Var.n(str2, str);
                    break;
                }
                break;
            default:
                tl6 tl6Var = lj6Var.H;
                byte b2 = 1;
                if (tL_error != null && ("SRP_ID_INVALID".equals(tL_error.text) || "NEW_SALT_INVALID".equals(tL_error.text))) {
                    TL_account.getPassword getpassword = new TL_account.getPassword();
                    i = ((e) tl6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new kj6(lj6Var, str2, str, b2), 8);
                    break;
                } else {
                    tl6Var.y1(false, true);
                    if (!(tLObject instanceof TLRPC.auth_Authorization)) {
                        if (tL_error != null) {
                            lj6Var.x = false;
                            if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                                tl6Var.z1(qf6.M0(2131745782, null), tL_error.text);
                                break;
                            } else {
                                int intValue = Utilities.z(tL_error.text).intValue();
                                tl6Var.z1(qf6.M0(2131745782, null), qf6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? qf6.G(intValue, "Seconds", new Object[0]) : qf6.G(intValue / 60, "Minutes", new Object[0])));
                                break;
                            }
                        }
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tl6Var.getParentActivity());
                        alertDialog$Builder.j(qf6.M0(2131751728, null), new y54(lj6Var, tLObject, (byte) 23));
                        boolean isEmpty = TextUtils.isEmpty(str2);
                        qd qdVar = alertDialog$Builder.a;
                        if (isEmpty) {
                            qdVar.U = qf6.M0(2131742340, null);
                        } else {
                            qdVar.U = qf6.M0(2131742345, null);
                        }
                        qdVar.S = qf6.M0(2131743569, null);
                        Dialog showDialog = tl6Var.showDialog(qdVar);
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

    public /* synthetic */ hj6(lj6 lj6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, String str2) {
        this.b = lj6Var;
        this.c = tL_error;
        this.f = tLObject;
        this.d = str;
        this.e = str2;
    }
}
