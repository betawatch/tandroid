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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bl6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ fl6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ TLObject f;

    public /* synthetic */ bl6(fl6 fl6Var, TLRPC.TL_error tL_error, String str, String str2, TLObject tLObject) {
        this.b = fl6Var;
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
        fl6 fl6Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    fl6Var.s = password;
                    TwoStepVerificationActivity.f0(password);
                    fl6Var.n(str2, str);
                    break;
                }
                break;
            default:
                nn6 nn6Var = fl6Var.H;
                byte b2 = 1;
                if (tL_error != null && ("SRP_ID_INVALID".equals(tL_error.text) || "NEW_SALT_INVALID".equals(tL_error.text))) {
                    TL_account.getPassword getpassword = new TL_account.getPassword();
                    i = ((e) nn6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new el6(fl6Var, str2, str, b2), 8);
                    break;
                } else {
                    nn6Var.y1(false, true);
                    if (!(tLObject instanceof TLRPC.auth_Authorization)) {
                        if (tL_error != null) {
                            fl6Var.x = false;
                            if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                                nn6Var.z1(kh6.M0(2131745734, null), tL_error.text);
                                break;
                            } else {
                                int intValue = Utilities.z(tL_error.text).intValue();
                                nn6Var.z1(kh6.M0(2131745734, null), kh6.a0("FloodWaitTime", null, 2131750639, intValue < 60 ? kh6.G(intValue, "Seconds", new Object[0]) : kh6.G(intValue / 60, "Minutes", new Object[0])));
                                break;
                            }
                        }
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nn6Var.getParentActivity());
                        alertDialog$Builder.j(kh6.M0(2131751729, null), new g64(fl6Var, tLObject, (byte) 23));
                        boolean isEmpty = TextUtils.isEmpty(str2);
                        de deVar = alertDialog$Builder.a;
                        if (isEmpty) {
                            deVar.U = kh6.M0(2131742290, null);
                        } else {
                            deVar.U = kh6.M0(2131742295, null);
                        }
                        deVar.S = kh6.M0(2131743519, null);
                        Dialog showDialog = nn6Var.showDialog(deVar);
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

    public /* synthetic */ bl6(fl6 fl6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, String str2) {
        this.b = fl6Var;
        this.c = tL_error;
        this.f = tLObject;
        this.d = str;
        this.e = str2;
    }
}
