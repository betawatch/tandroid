// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class he5 extends pf9 {
    public final /* synthetic */ xe5 a;

    public he5(xe5 xe5Var) {
        this.a = xe5Var;
    }

    @Override // pf9
    public final void a(RecyclerView recyclerView, int i) {
        ie9 ie9Var;
        xe5 xe5Var = this.a;
        ge5 ge5Var = xe5Var.F1;
        if (i != 0) {
            yl5 yl5Var = xe5Var.b2;
            if (yl5Var != null) {
                yl5Var.a();
            }
            yl5 yl5Var2 = xe5Var.c2;
            if (yl5Var2 != null) {
                yl5Var2.a();
                return;
            }
            return;
        }
        float M = xe5Var.o2 - am.M(74.0f);
        ge5Var.getChildAt(0);
        if (M + xe5Var.r0 >= a.getCurrentActionBarHeight() || !ge5Var.canScrollVertically(1) || (ie9Var = (ie9) ge5Var.L(0)) == null) {
            return;
        }
        View view = ie9Var.a;
        if (view.getTop() > 0) {
            ge5Var.A0(0, view.getTop(), null);
        }
    }

    @Override // pf9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        te2 te2Var;
        xe5 xe5Var = this.a;
        if (xe5Var.F1.getChildCount() <= 0 || (te2Var = xe5Var.P2) == null) {
            return;
        }
        if (!te2Var.u && !te2Var.t && xe5Var.N1.M0() > xe5Var.E1.G - 5) {
            xe5Var.P2.l(false);
        }
        xe5Var.A1();
        xe5Var.b.invalidate();
    }
}
