// default package

import android.view.View;
import android.widget.ScrollView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ob2 implements me9 {
    public final /* synthetic */ qb2 a;

    public ob2(qb2 qb2Var) {
        this.a = qb2Var;
    }

    @Override // me9
    public final void d(int i, View view) {
        TLRPC.TL_username tL_username;
        qb2 qb2Var = this.a;
        rb2 rb2Var = qb2Var.j3;
        if (!(view instanceof ag1) || (tL_username = ((ag1) view).w) == null) {
            return;
        }
        if (tL_username.editable) {
            if (rb2Var.fragmentView instanceof ScrollView) {
                rb2Var.a.smoothScrollTo(0, rb2Var.E.getTop() - am.M(128.0f));
            }
            rb2Var.b.requestFocus();
            am.H3(rb2Var.b);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rb2Var.getResourceProvider(), qb2Var.getContext());
        String M0 = jh6.M0(tL_username.active ? 2131743238 : 2131743245, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = jh6.M0(tL_username.active ? 2131743237 : 2131743244, null);
        alertDialog$Builder.j(jh6.M0(tL_username.active ? 2131749055 : 2131745003, null), new bf((Object) this, (Object) tL_username, (Object) view, (byte) 27));
        alertDialog$Builder.g(jh6.M0(2131752564, null), new p32((byte) 9));
        alertDialog$Builder.o();
    }
}
