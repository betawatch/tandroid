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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oh6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ sh6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ TLObject f;

    public /* synthetic */ oh6(sh6 sh6Var, TLRPC.TL_error tL_error, String str, String str2, TLObject tLObject) {
        this.b = sh6Var;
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
        sh6 sh6Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    sh6Var.s = password;
                    TwoStepVerificationActivity.e0(password);
                    sh6Var.n(str2, str);
                    break;
                }
                break;
            default:
                ak6 ak6Var = sh6Var.H;
                byte b2 = 1;
                if (tL_error != null && ("SRP_ID_INVALID".equals(tL_error.text) || "NEW_SALT_INVALID".equals(tL_error.text))) {
                    TL_account.getPassword getpassword = new TL_account.getPassword();
                    i = ((e) ak6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new rh6(sh6Var, str2, str, b2), 8);
                    break;
                } else {
                    ak6Var.x1(false, true);
                    if (!(tLObject instanceof TLRPC.auth_Authorization)) {
                        if (tL_error != null) {
                            sh6Var.x = false;
                            if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                                ak6Var.y1(xd6.M0(2131745790, null), tL_error.text);
                                break;
                            } else {
                                int intValue = Utilities.z(tL_error.text).intValue();
                                ak6Var.y1(xd6.M0(2131745790, null), xd6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? xd6.G(intValue, "Seconds", new Object[0]) : xd6.G(intValue / 60, "Minutes", new Object[0])));
                                break;
                            }
                        }
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ak6Var.getParentActivity());
                        alertDialog$Builder.j(xd6.M0(2131751728, null), new g44(sh6Var, tLObject, (byte) 23));
                        boolean isEmpty = TextUtils.isEmpty(str2);
                        id idVar = alertDialog$Builder.a;
                        if (isEmpty) {
                            idVar.U = xd6.M0(2131742349, null);
                        } else {
                            idVar.U = xd6.M0(2131742354, null);
                        }
                        idVar.S = xd6.M0(2131743578, null);
                        Dialog showDialog = ak6Var.showDialog(idVar);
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

    public /* synthetic */ oh6(sh6 sh6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, String str2) {
        this.b = sh6Var;
        this.c = tL_error;
        this.f = tLObject;
        this.d = str;
        this.e = str2;
    }
}
