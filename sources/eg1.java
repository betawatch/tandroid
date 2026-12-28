// default package

import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class eg1 implements ye9 {
    public final /* synthetic */ mg1 a;

    public eg1(mg1 mg1Var) {
        this.a = mg1Var;
    }

    @Override // ye9
    public final void f(int i, View view) {
        boolean z = view instanceof ig1;
        mg1 mg1Var = this.a;
        if (!z) {
            if (view instanceof gg1) {
                mg1Var.l0(true);
                return;
            }
            return;
        }
        ig1 ig1Var = (ig1) view;
        g1d g1dVar = ig1Var.w;
        if (g1dVar == null || ig1Var.r) {
            return;
        }
        if (g1dVar.editable && mg1Var.y == 0) {
            mg1Var.b.E0(0);
            mg1Var.l0(true);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, mg1Var.getResourceProvider(), mg1Var.getParentActivity());
        String M0 = ki6.M0(g1dVar.active ? 2131743113 : 2131743120, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = ki6.M0(g1dVar.active ? 2131743111 : 2131743118, null);
        alertDialog$Builder.j(ki6.M0(g1dVar.active ? 2131748967 : 2131744909, null), new no((Object) this, (Object) g1dVar, i, (Object) view, (byte) 2));
        alertDialog$Builder.g(ki6.M0(2131752532, null), new pn0((byte) 22));
        alertDialog$Builder.o();
    }
}
