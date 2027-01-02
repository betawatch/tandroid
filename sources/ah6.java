// default package

import android.app.Dialog;
import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ah6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ eh6 b;
    public final /* synthetic */ bvb c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ TLObject f;

    public /* synthetic */ ah6(eh6 eh6Var, bvb bvbVar, String str, String str2, TLObject tLObject) {
        this.b = eh6Var;
        this.c = bvbVar;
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
        bvb bvbVar = this.c;
        eh6 eh6Var = this.b;
        switch (b) {
            case 0:
                if (bvbVar == null) {
                    oed oedVar = (oed) tLObject;
                    eh6Var.s = oedVar;
                    TwoStepVerificationActivity.l0(oedVar);
                    eh6Var.n(str2, str);
                    break;
                }
                break;
            default:
                pj6 pj6Var = eh6Var.K;
                byte b2 = 1;
                if (bvbVar != null && ("SRP_ID_INVALID".equals(bvbVar.text) || "NEW_SALT_INVALID".equals(bvbVar.text))) {
                    ywd ywdVar = new ywd();
                    i = ((e) pj6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(ywdVar, new dh6(eh6Var, str2, str, b2), 8);
                    break;
                } else {
                    pj6Var.O1(false, true);
                    if (!(tLObject instanceof hgd)) {
                        if (bvbVar != null) {
                            eh6Var.x = false;
                            if (!bvbVar.text.startsWith("FLOOD_WAIT")) {
                                pj6Var.P1(md6.M0(2131745599, null), bvbVar.text);
                                break;
                            } else {
                                int intValue = Utilities.A(bvbVar.text).intValue();
                                pj6Var.P1(md6.M0(2131745599, null), md6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? md6.G(intValue, "Seconds", new Object[0]) : md6.G(intValue / 60, "Minutes", new Object[0])));
                                break;
                            }
                        }
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pj6Var.getParentActivity());
                        alertDialog$Builder.j(md6.M0(2131751694, null), new ju3(eh6Var, tLObject, (byte) 28));
                        boolean isEmpty = TextUtils.isEmpty(str2);
                        bf bfVar = alertDialog$Builder.a;
                        if (isEmpty) {
                            bfVar.X = md6.M0(2131742046, null);
                        } else {
                            bfVar.X = md6.M0(2131742051, null);
                        }
                        bfVar.V = md6.M0(2131743282, null);
                        Dialog showDialog = pj6Var.showDialog(bfVar);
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

    public /* synthetic */ ah6(eh6 eh6Var, bvb bvbVar, TLObject tLObject, String str, String str2) {
        this.b = eh6Var;
        this.c = bvbVar;
        this.f = tLObject;
        this.d = str;
        this.e = str2;
    }
}
