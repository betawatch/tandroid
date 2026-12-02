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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gj6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ kj6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ TLObject f;

    public /* synthetic */ gj6(kj6 kj6Var, TLRPC.TL_error tL_error, String str, String str2, TLObject tLObject) {
        this.b = kj6Var;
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
        kj6 kj6Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    kj6Var.s = password;
                    TwoStepVerificationActivity.f0(password);
                    kj6Var.n(str2, str);
                    break;
                }
                break;
            default:
                sl6 sl6Var = kj6Var.H;
                byte b2 = 1;
                if (tL_error != null && ("SRP_ID_INVALID".equals(tL_error.text) || "NEW_SALT_INVALID".equals(tL_error.text))) {
                    TL_account.getPassword getpassword = new TL_account.getPassword();
                    i = ((e) sl6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new jj6(kj6Var, str2, str, b2), 8);
                    break;
                } else {
                    sl6Var.y1(false, true);
                    if (!(tLObject instanceof TLRPC.auth_Authorization)) {
                        if (tL_error != null) {
                            kj6Var.x = false;
                            if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                                sl6Var.z1(pf6.M0(2131745785, null), tL_error.text);
                                break;
                            } else {
                                int intValue = Utilities.z(tL_error.text).intValue();
                                sl6Var.z1(pf6.M0(2131745785, null), pf6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? pf6.G(intValue, "Seconds", new Object[0]) : pf6.G(intValue / 60, "Minutes", new Object[0])));
                                break;
                            }
                        }
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(sl6Var.getParentActivity());
                        alertDialog$Builder.j(pf6.M0(2131751728, null), new x54(kj6Var, tLObject, (byte) 23));
                        boolean isEmpty = TextUtils.isEmpty(str2);
                        pd pdVar = alertDialog$Builder.a;
                        if (isEmpty) {
                            pdVar.U = pf6.M0(2131742343, null);
                        } else {
                            pdVar.U = pf6.M0(2131742348, null);
                        }
                        pdVar.S = pf6.M0(2131743572, null);
                        Dialog showDialog = sl6Var.showDialog(pdVar);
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

    public /* synthetic */ gj6(kj6 kj6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, String str2) {
        this.b = kj6Var;
        this.c = tL_error;
        this.f = tLObject;
        this.d = str;
        this.e = str2;
    }
}
