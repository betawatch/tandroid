// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ib2 extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ rb2 b;

    public ib2(rb2 rb2Var, Context context) {
        this.b = rb2Var;
        this.a = context;
    }

    @Override // d6
    public final void b(int i) {
        rb2 rb2Var = this.b;
        if (i == -1) {
            rb2Var.finishFragment();
            return;
        }
        if (i == 1) {
            tta ttaVar = rb2Var.r;
            if (ttaVar == null || !ttaVar.y.f) {
                String K = ve2.K(rb2Var.Y, false);
                if (!rb2Var.W || TextUtils.isEmpty(K)) {
                    rb2Var.f0();
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rb2Var.getResourceProvider(), this.a);
                String M0 = jh6.M0(rb2Var.b0 ? 2131748429 : 2131748427, null);
                ce ceVar = alertDialog$Builder.a;
                ceVar.S = M0;
                ceVar.U = am.V2(jh6.a0(null, null, rb2Var.b0 ? 2131748430 : 2131748428, xz6.o(rb2Var.getMessagesController().P2, "/", K, new StringBuilder())));
                alertDialog$Builder.j(jh6.M0(2131751730, null), new bf1(this, (byte) 22));
                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                rb2Var.showDialog(ceVar);
            }
        }
    }
}
