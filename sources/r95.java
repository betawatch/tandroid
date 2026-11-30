// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class r95 extends da9 {
    public final /* synthetic */ ha5 a;

    public r95(ha5 ha5Var) {
        this.a = ha5Var;
    }

    @Override // da9
    public final void a(RecyclerView recyclerView, int i) {
        v89 v89Var;
        ha5 ha5Var = this.a;
        q95 q95Var = ha5Var.J1;
        if (i != 0) {
            kh5 kh5Var = ha5Var.f2;
            if (kh5Var != null) {
                kh5Var.a();
            }
            kh5 kh5Var2 = ha5Var.g2;
            if (kh5Var2 != null) {
                kh5Var2.a();
                return;
            }
            return;
        }
        float M = ha5Var.s2 - gl.M(74.0f);
        q95Var.getChildAt(0);
        if (M + ha5Var.t0 >= a.getCurrentActionBarHeight() || !q95Var.canScrollVertically(1) || (v89Var = (v89) q95Var.L(0)) == null) {
            return;
        }
        View view = v89Var.a;
        if (view.getTop() > 0) {
            q95Var.z0(0, view.getTop(), null);
        }
    }

    @Override // da9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        dd2 dd2Var;
        ha5 ha5Var = this.a;
        if (ha5Var.J1.getChildCount() <= 0 || (dd2Var = ha5Var.T2) == null) {
            return;
        }
        if (!dd2Var.u && !dd2Var.t && ha5Var.R1.M0() > ha5Var.I1.G - 5) {
            ha5Var.T2.l(false);
        }
        ha5Var.G1();
        ha5Var.b.invalidate();
    }
}
