// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class of1 implements ac9 {
    public final /* synthetic */ xf1 a;

    public of1(xf1 xf1Var) {
        this.a = xf1Var;
    }

    @Override // ac9
    public final void c(int i, View view) {
        boolean z = view instanceof tf1;
        xf1 xf1Var = this.a;
        if (!z) {
            if (view instanceof rf1) {
                xf1Var.d0(true);
                return;
            }
            return;
        }
        tf1 tf1Var = (tf1) view;
        TLRPC.TL_username tL_username = tf1Var.w;
        if (tL_username == null || tf1Var.r) {
            return;
        }
        if (tL_username.editable && xf1Var.y == 0) {
            xf1Var.b.C0(0);
            xf1Var.d0(true);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, xf1Var.getResourceProvider(), xf1Var.getParentActivity());
        String M0 = qf6.M0(tL_username.active ? 2131743303 : 2131743310, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = qf6.M0(tL_username.active ? 2131743301 : 2131743308, null);
        alertDialog$Builder.j(qf6.M0(tL_username.active ? 2131749071 : 2131745066, null), new nn((Object) this, (Object) tL_username, i, (Object) view, (byte) 2));
        alertDialog$Builder.g(qf6.M0(2131752562, null), new pn0((byte) 20));
        alertDialog$Builder.o();
    }
}
