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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rj6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ vj6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ TLObject f;

    public /* synthetic */ rj6(vj6 vj6Var, TLRPC.TL_error tL_error, String str, String str2, TLObject tLObject) {
        this.b = vj6Var;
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
        vj6 vj6Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    vj6Var.s = password;
                    TwoStepVerificationActivity.f0(password);
                    vj6Var.n(str2, str);
                    break;
                }
                break;
            default:
                dm6 dm6Var = vj6Var.H;
                byte b2 = 1;
                if (tL_error != null && ("SRP_ID_INVALID".equals(tL_error.text) || "NEW_SALT_INVALID".equals(tL_error.text))) {
                    TL_account.getPassword getpassword = new TL_account.getPassword();
                    i = ((e) dm6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new uj6(vj6Var, str2, str, b2), 8);
                    break;
                } else {
                    dm6Var.y1(false, true);
                    if (!(tLObject instanceof TLRPC.auth_Authorization)) {
                        if (tL_error != null) {
                            vj6Var.x = false;
                            if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                                dm6Var.z1(ag6.M0(2131745742, null), tL_error.text);
                                break;
                            } else {
                                int intValue = Utilities.z(tL_error.text).intValue();
                                dm6Var.z1(ag6.M0(2131745742, null), ag6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? ag6.G(intValue, "Seconds", new Object[0]) : ag6.G(intValue / 60, "Minutes", new Object[0])));
                                break;
                            }
                        }
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dm6Var.getParentActivity());
                        alertDialog$Builder.j(ag6.M0(2131751728, null), new y54(vj6Var, tLObject, (byte) 23));
                        boolean isEmpty = TextUtils.isEmpty(str2);
                        qd qdVar = alertDialog$Builder.a;
                        if (isEmpty) {
                            qdVar.U = ag6.M0(2131742298, null);
                        } else {
                            qdVar.U = ag6.M0(2131742303, null);
                        }
                        qdVar.S = ag6.M0(2131743527, null);
                        Dialog showDialog = dm6Var.showDialog(qdVar);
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

    public /* synthetic */ rj6(vj6 vj6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, String str2) {
        this.b = vj6Var;
        this.c = tL_error;
        this.f = tLObject;
        this.d = str;
        this.e = str2;
    }
}
