// default package

import android.view.View;
import android.widget.ScrollView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class lb2 implements ye9 {
    public final /* synthetic */ mb2 a;

    public lb2(mb2 mb2Var) {
        this.a = mb2Var;
    }

    @Override // ye9
    public final void f(int i, View view) {
        g1d g1dVar;
        mb2 mb2Var = this.a;
        nb2 nb2Var = mb2Var.l3;
        if (!(view instanceof ig1) || (g1dVar = ((ig1) view).w) == null) {
            return;
        }
        if (g1dVar.editable) {
            if (nb2Var.fragmentView instanceof ScrollView) {
                nb2Var.a.smoothScrollTo(0, nb2Var.H.getTop() - nm.M(128.0f));
            }
            nb2Var.b.requestFocus();
            nm.J3(nb2Var.b);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nb2Var.getResourceProvider(), mb2Var.getContext());
        String M0 = ki6.M0(g1dVar.active ? 2131743113 : 2131743120, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = ki6.M0(g1dVar.active ? 2131743112 : 2131743119, null);
        alertDialog$Builder.j(ki6.M0(g1dVar.active ? 2131748967 : 2131744909, null), new ag((Object) this, (Object) g1dVar, (Object) view, (byte) 27));
        alertDialog$Builder.g(ki6.M0(2131752532, null), new zx1((byte) 12));
        alertDialog$Builder.o();
    }
}
