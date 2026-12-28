// default package

import android.app.Dialog;
import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cm6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ gm6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ TLObject f;

    public /* synthetic */ cm6(gm6 gm6Var, TLRPC.TL_error tL_error, String str, String str2, TLObject tLObject) {
        this.b = gm6Var;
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
        gm6 gm6Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    p3d p3dVar = (p3d) tLObject;
                    gm6Var.s = p3dVar;
                    TwoStepVerificationActivity.n0(p3dVar);
                    gm6Var.n(str2, str);
                    break;
                }
                break;
            default:
                po6 po6Var = gm6Var.K;
                byte b2 = 1;
                if (tL_error != null && ("SRP_ID_INVALID".equals(tL_error.text) || "NEW_SALT_INVALID".equals(tL_error.text))) {
                    wkd wkdVar = new wkd();
                    i = ((e) po6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(wkdVar, new fm6(gm6Var, str2, str, b2), 8);
                    break;
                } else {
                    po6Var.O1(false, true);
                    if (!(tLObject instanceof i5d)) {
                        if (tL_error != null) {
                            gm6Var.x = false;
                            if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                                po6Var.P1(ki6.M0(2131745632, null), tL_error.text);
                                break;
                            } else {
                                int intValue = Utilities.A(tL_error.text).intValue();
                                po6Var.P1(ki6.M0(2131745632, null), ki6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? ki6.G(intValue, "Seconds", new Object[0]) : ki6.G(intValue / 60, "Minutes", new Object[0])));
                                break;
                            }
                        }
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(po6Var.getParentActivity());
                        alertDialog$Builder.j(ki6.M0(2131751694, null), new ix3(gm6Var, tLObject, (byte) 27));
                        boolean isEmpty = TextUtils.isEmpty(str2);
                        ze zeVar = alertDialog$Builder.a;
                        if (isEmpty) {
                            zeVar.X = ki6.M0(2131742145, null);
                        } else {
                            zeVar.X = ki6.M0(2131742150, null);
                        }
                        zeVar.V = ki6.M0(2131743380, null);
                        Dialog showDialog = po6Var.showDialog(zeVar);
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

    public /* synthetic */ cm6(gm6 gm6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, String str2) {
        this.b = gm6Var;
        this.c = tL_error;
        this.f = tLObject;
        this.d = str;
        this.e = str2;
    }
}
