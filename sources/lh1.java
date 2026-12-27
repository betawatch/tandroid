// default package

import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class lh1 implements dn9 {
    public final /* synthetic */ th1 a;

    public lh1(th1 th1Var) {
        this.a = th1Var;
    }

    @Override // dn9
    public final void e(int i, View view) {
        boolean z = view instanceof ph1;
        th1 th1Var = this.a;
        if (!z) {
            if (view instanceof nh1) {
                th1Var.l0(true);
                return;
            }
            return;
        }
        ph1 ph1Var = (ph1) view;
        uec uecVar = ph1Var.w;
        if (uecVar == null || ph1Var.r) {
            return;
        }
        if (uecVar.editable && th1Var.y == 0) {
            th1Var.b.E0(0);
            th1Var.l0(true);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, th1Var.getResourceProvider(), th1Var.getParentActivity());
        String M0 = oo6.M0(uecVar.active ? 2131743113 : 2131743120, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = oo6.M0(uecVar.active ? 2131743111 : 2131743118, null);
        alertDialog$Builder.j(oo6.M0(uecVar.active ? 2131748967 : 2131744909, null), new ap((Object) this, (Object) uecVar, i, (Object) view, (byte) 2));
        alertDialog$Builder.g(oo6.M0(2131752532, null), new lo0((byte) 22));
        alertDialog$Builder.o();
    }
}
