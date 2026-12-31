// default package

import android.app.Dialog;
import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class fj6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ jj6 b;
    public final /* synthetic */ jxb c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ TLObject f;

    public /* synthetic */ fj6(jj6 jj6Var, jxb jxbVar, String str, String str2, TLObject tLObject) {
        this.b = jj6Var;
        this.c = jxbVar;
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
        jxb jxbVar = this.c;
        jj6 jj6Var = this.b;
        switch (b) {
            case 0:
                if (jxbVar == null) {
                    led ledVar = (led) tLObject;
                    jj6Var.s = ledVar;
                    TwoStepVerificationActivity.m0(ledVar);
                    jj6Var.n(str2, str);
                    break;
                }
                break;
            default:
                tl6 tl6Var = jj6Var.K;
                byte b2 = 1;
                if (jxbVar != null && ("SRP_ID_INVALID".equals(jxbVar.text) || "NEW_SALT_INVALID".equals(jxbVar.text))) {
                    twd twdVar = new twd();
                    i = ((e) tl6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(twdVar, new ij6(jj6Var, str2, str, b2), 8);
                    break;
                } else {
                    tl6Var.O1(false, true);
                    if (!(tLObject instanceof egd)) {
                        if (jxbVar != null) {
                            jj6Var.x = false;
                            if (!jxbVar.text.startsWith("FLOOD_WAIT")) {
                                tl6Var.P1(rf6.M0(2131745599, null), jxbVar.text);
                                break;
                            } else {
                                int intValue = Utilities.A(jxbVar.text).intValue();
                                tl6Var.P1(rf6.M0(2131745599, null), rf6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? rf6.G(intValue, "Seconds", new Object[0]) : rf6.G(intValue / 60, "Minutes", new Object[0])));
                                break;
                            }
                        }
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tl6Var.getParentActivity());
                        alertDialog$Builder.j(rf6.M0(2131751694, null), new sv3(jj6Var, tLObject, (byte) 28));
                        boolean isEmpty = TextUtils.isEmpty(str2);
                        bf bfVar = alertDialog$Builder.a;
                        if (isEmpty) {
                            bfVar.X = rf6.M0(2131742108, null);
                        } else {
                            bfVar.X = rf6.M0(2131742113, null);
                        }
                        bfVar.V = rf6.M0(2131743344, null);
                        Dialog showDialog = tl6Var.showDialog(bfVar);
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

    public /* synthetic */ fj6(jj6 jj6Var, jxb jxbVar, TLObject tLObject, String str, String str2) {
        this.b = jj6Var;
        this.c = jxbVar;
        this.f = tLObject;
        this.d = str;
        this.e = str2;
    }
}
