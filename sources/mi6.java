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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mi6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ qi6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ TLObject f;

    public /* synthetic */ mi6(qi6 qi6Var, TLRPC.TL_error tL_error, String str, String str2, TLObject tLObject) {
        this.b = qi6Var;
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
        qi6 qi6Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    qi6Var.s = password;
                    TwoStepVerificationActivity.e0(password);
                    qi6Var.n(str2, str);
                    break;
                }
                break;
            default:
                yk6 yk6Var = qi6Var.H;
                byte b2 = 1;
                if (tL_error != null && ("SRP_ID_INVALID".equals(tL_error.text) || "NEW_SALT_INVALID".equals(tL_error.text))) {
                    TL_account.getPassword getpassword = new TL_account.getPassword();
                    i = ((e) yk6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new pi6(qi6Var, str2, str, b2), 8);
                    break;
                } else {
                    yk6Var.x1(false, true);
                    if (!(tLObject instanceof TLRPC.auth_Authorization)) {
                        if (tL_error != null) {
                            qi6Var.x = false;
                            if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                                yk6Var.y1(ve6.M0(2131745790, null), tL_error.text);
                                break;
                            } else {
                                int intValue = Utilities.z(tL_error.text).intValue();
                                yk6Var.y1(ve6.M0(2131745790, null), ve6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? ve6.G(intValue, "Seconds", new Object[0]) : ve6.G(intValue / 60, "Minutes", new Object[0])));
                                break;
                            }
                        }
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yk6Var.getParentActivity());
                        alertDialog$Builder.j(ve6.M0(2131751728, null), new d54(qi6Var, tLObject, (byte) 23));
                        boolean isEmpty = TextUtils.isEmpty(str2);
                        hd hdVar = alertDialog$Builder.a;
                        if (isEmpty) {
                            hdVar.U = ve6.M0(2131742349, null);
                        } else {
                            hdVar.U = ve6.M0(2131742354, null);
                        }
                        hdVar.S = ve6.M0(2131743578, null);
                        Dialog showDialog = yk6Var.showDialog(hdVar);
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

    public /* synthetic */ mi6(qi6 qi6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, String str2) {
        this.b = qi6Var;
        this.c = tL_error;
        this.f = tLObject;
        this.d = str;
        this.e = str2;
    }
}
