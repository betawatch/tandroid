// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class oc5 extends fd9 {
    public final /* synthetic */ fd5 a;

    public oc5(fd5 fd5Var) {
        this.a = fd5Var;
    }

    @Override // fd9
    public final void a(RecyclerView recyclerView, int i) {
        wb9 wb9Var;
        fd5 fd5Var = this.a;
        nc5 nc5Var = fd5Var.F1;
        if (i != 0) {
            hk5 hk5Var = fd5Var.b2;
            if (hk5Var != null) {
                hk5Var.a();
            }
            hk5 hk5Var2 = fd5Var.c2;
            if (hk5Var2 != null) {
                hk5Var2.a();
                return;
            }
            return;
        }
        float M = fd5Var.o2 - pl.M(74.0f);
        nc5Var.getChildAt(0);
        if (M + fd5Var.r0 >= a.getCurrentActionBarHeight() || !nc5Var.canScrollVertically(1) || (wb9Var = (wb9) nc5Var.L(0)) == null) {
            return;
        }
        View view = wb9Var.a;
        if (view.getTop() > 0) {
            nc5Var.A0(0, view.getTop(), null);
        }
    }

    @Override // fd9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        me2 me2Var;
        fd5 fd5Var = this.a;
        if (fd5Var.F1.getChildCount() <= 0 || (me2Var = fd5Var.P2) == null) {
            return;
        }
        if (!me2Var.u && !me2Var.t && fd5Var.N1.M0() > fd5Var.E1.G - 5) {
            fd5Var.P2.l(false);
        }
        fd5Var.A1();
        fd5Var.b.invalidate();
    }
}
