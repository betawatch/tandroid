// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class bb2 extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ kb2 b;

    public bb2(kb2 kb2Var, Context context) {
        this.b = kb2Var;
        this.a = context;
    }

    @Override // d6
    public final void b(int i) {
        kb2 kb2Var = this.b;
        if (i == -1) {
            kb2Var.finishFragment();
            return;
        }
        if (i == 1) {
            era eraVar = kb2Var.r;
            if (eraVar == null || !eraVar.y.f) {
                String K = oe2.K(kb2Var.Y, false);
                if (!kb2Var.W || TextUtils.isEmpty(K)) {
                    kb2Var.e0();
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kb2Var.getResourceProvider(), this.a);
                String M0 = qf6.M0(kb2Var.b0 ? 2131748445 : 2131748443, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = pl.U2(qf6.a0(null, null, kb2Var.b0 ? 2131748446 : 2131748444, x07.o(kb2Var.getMessagesController().P2, "/", K, new StringBuilder())));
                alertDialog$Builder.j(qf6.M0(2131751728, null), new se1(this, (byte) 22));
                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                kb2Var.showDialog(qdVar);
            }
        }
    }
}
