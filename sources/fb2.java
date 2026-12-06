// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class fb2 extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ ob2 b;

    public fb2(ob2 ob2Var, Context context) {
        this.b = ob2Var;
        this.a = context;
    }

    @Override // d6
    public final void b(int i) {
        ob2 ob2Var = this.b;
        if (i == -1) {
            ob2Var.finishFragment();
            return;
        }
        if (i == 1) {
            dta dtaVar = ob2Var.r;
            if (dtaVar == null || !dtaVar.y.f) {
                String K = se2.K(ob2Var.Y, false);
                if (!ob2Var.W || TextUtils.isEmpty(K)) {
                    ob2Var.e0();
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ob2Var.getResourceProvider(), this.a);
                String M0 = fg6.M0(ob2Var.b0 ? 2131748446 : 2131748444, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = M0;
                wdVar.U = ul.U2(fg6.a0(null, null, ob2Var.b0 ? 2131748447 : 2131748445, ez6.o(ob2Var.getMessagesController().P2, "/", K, new StringBuilder())));
                alertDialog$Builder.j(fg6.M0(2131751729, null), new gf1(this, (byte) 21));
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                ob2Var.showDialog(wdVar);
            }
        }
    }
}
