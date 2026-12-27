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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class is6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ms6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ TLObject f;

    public /* synthetic */ is6(ms6 ms6Var, TLRPC.TL_error tL_error, String str, String str2, TLObject tLObject) {
        this.b = ms6Var;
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
        ms6 ms6Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    ms6Var.s = password;
                    TwoStepVerificationActivity.n0(password);
                    ms6Var.n(str2, str);
                    break;
                }
                break;
            default:
                vu6 vu6Var = ms6Var.K;
                byte b2 = 1;
                if (tL_error != null && ("SRP_ID_INVALID".equals(tL_error.text) || "NEW_SALT_INVALID".equals(tL_error.text))) {
                    hrc hrcVar = new hrc();
                    i = ((e) vu6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(hrcVar, new ls6(ms6Var, str2, str, b2), 8);
                    break;
                } else {
                    vu6Var.O1(false, true);
                    if (!(tLObject instanceof TLRPC.auth_Authorization)) {
                        if (tL_error != null) {
                            ms6Var.x = false;
                            if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                                vu6Var.P1(oo6.M0(2131745632, null), tL_error.text);
                                break;
                            } else {
                                int intValue = Utilities.z(tL_error.text).intValue();
                                vu6Var.P1(oo6.M0(2131745632, null), oo6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? oo6.G(intValue, "Seconds", new Object[0]) : oo6.G(intValue / 60, "Minutes", new Object[0])));
                                break;
                            }
                        }
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vu6Var.getParentActivity());
                        alertDialog$Builder.j(oo6.M0(2131751694, null), new i04(ms6Var, tLObject, (byte) 27));
                        boolean isEmpty = TextUtils.isEmpty(str2);
                        df dfVar = alertDialog$Builder.a;
                        if (isEmpty) {
                            dfVar.X = oo6.M0(2131742145, null);
                        } else {
                            dfVar.X = oo6.M0(2131742150, null);
                        }
                        dfVar.V = oo6.M0(2131743380, null);
                        Dialog showDialog = vu6Var.showDialog(dfVar);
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

    public /* synthetic */ is6(ms6 ms6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, String str2) {
        this.b = ms6Var;
        this.c = tL_error;
        this.f = tLObject;
        this.d = str;
        this.e = str2;
    }
}
