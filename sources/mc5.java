// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class mc5 extends ed9 {
    public final /* synthetic */ dd5 a;

    public mc5(dd5 dd5Var) {
        this.a = dd5Var;
    }

    @Override // ed9
    public final void a(RecyclerView recyclerView, int i) {
        vb9 vb9Var;
        dd5 dd5Var = this.a;
        lc5 lc5Var = dd5Var.F1;
        if (i != 0) {
            fk5 fk5Var = dd5Var.b2;
            if (fk5Var != null) {
                fk5Var.a();
            }
            fk5 fk5Var2 = dd5Var.c2;
            if (fk5Var2 != null) {
                fk5Var2.a();
                return;
            }
            return;
        }
        float M = dd5Var.o2 - ol.M(74.0f);
        lc5Var.getChildAt(0);
        if (M + dd5Var.r0 >= a.getCurrentActionBarHeight() || !lc5Var.canScrollVertically(1) || (vb9Var = (vb9) lc5Var.L(0)) == null) {
            return;
        }
        View view = vb9Var.a;
        if (view.getTop() > 0) {
            lc5Var.A0(0, view.getTop(), null);
        }
    }

    @Override // ed9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        le2 le2Var;
        dd5 dd5Var = this.a;
        if (dd5Var.F1.getChildCount() <= 0 || (le2Var = dd5Var.P2) == null) {
            return;
        }
        if (!le2Var.u && !le2Var.t && dd5Var.N1.M0() > dd5Var.E1.G - 5) {
            dd5Var.P2.l(false);
        }
        dd5Var.A1();
        dd5Var.b.invalidate();
    }
}
