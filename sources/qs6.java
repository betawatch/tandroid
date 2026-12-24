// default package

import android.app.Dialog;
import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qs6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ us6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ TLObject f;

    public /* synthetic */ qs6(us6 us6Var, TLRPC.TL_error tL_error, String str, String str2, TLObject tLObject) {
        this.b = us6Var;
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
        us6 us6Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    us6Var.s = password;
                    TwoStepVerificationActivity.m0(password);
                    us6Var.n(str2, str);
                    break;
                }
                break;
            default:
                ev6 ev6Var = us6Var.K;
                byte b2 = 1;
                if (tL_error != null && ("SRP_ID_INVALID".equals(tL_error.text) || "NEW_SALT_INVALID".equals(tL_error.text))) {
                    TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                    i = ((e) ev6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getPassword, new ts6(us6Var, str2, str, b2), 8);
                    break;
                } else {
                    ev6Var.O1(false, true);
                    if (!(tLObject instanceof TLRPC.auth_Authorization)) {
                        if (tL_error != null) {
                            us6Var.x = false;
                            if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                                ev6Var.P1(xo6.M0(2131745629, null), tL_error.text);
                                break;
                            } else {
                                int intValue = Utilities.z(tL_error.text).intValue();
                                ev6Var.P1(xo6.M0(2131745629, null), xo6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? xo6.G(intValue, "Seconds", new Object[0]) : xo6.G(intValue / 60, "Minutes", new Object[0])));
                                break;
                            }
                        }
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ev6Var.getParentActivity());
                        alertDialog$Builder.j(xo6.M0(2131751694, null), new x44(us6Var, tLObject, (byte) 26));
                        boolean isEmpty = TextUtils.isEmpty(str2);
                        ef efVar = alertDialog$Builder.a;
                        if (isEmpty) {
                            efVar.X = xo6.M0(2131742142, null);
                        } else {
                            efVar.X = xo6.M0(2131742147, null);
                        }
                        efVar.V = xo6.M0(2131743377, null);
                        Dialog showDialog = ev6Var.showDialog(efVar);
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

    public /* synthetic */ qs6(us6 us6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, String str2) {
        this.b = us6Var;
        this.c = tL_error;
        this.f = tLObject;
        this.d = str;
        this.e = str2;
    }
}
