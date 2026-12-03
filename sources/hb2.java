// default package

import android.view.View;
import android.widget.ScrollView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class hb2 implements ac9 {
    public final /* synthetic */ jb2 a;

    public hb2(jb2 jb2Var) {
        this.a = jb2Var;
    }

    @Override // ac9
    public final void c(int i, View view) {
        TLRPC.TL_username tL_username;
        jb2 jb2Var = this.a;
        kb2 kb2Var = jb2Var.i3;
        if (!(view instanceof tf1) || (tL_username = ((tf1) view).w) == null) {
            return;
        }
        if (tL_username.editable) {
            if (kb2Var.fragmentView instanceof ScrollView) {
                kb2Var.a.smoothScrollTo(0, kb2Var.E.getTop() - pl.M(128.0f));
            }
            kb2Var.b.requestFocus();
            pl.G3(kb2Var.b);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kb2Var.getResourceProvider(), jb2Var.getContext());
        String M0 = qf6.M0(tL_username.active ? 2131743302 : 2131743309, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = qf6.M0(tL_username.active ? 2131743301 : 2131743308, null);
        alertDialog$Builder.j(qf6.M0(tL_username.active ? 2131749071 : 2131745065, null), new qe((Object) this, (Object) tL_username, (Object) view, (byte) 27));
        alertDialog$Builder.g(qf6.M0(2131752562, null), new l32((byte) 9));
        alertDialog$Builder.o();
    }
}
