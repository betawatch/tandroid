// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class hf5 extends xg9 {
    public final /* synthetic */ xf5 a;

    public hf5(xf5 xf5Var) {
        this.a = xf5Var;
    }

    @Override // xg9
    public final void a(RecyclerView recyclerView, int i) {
        qf9 qf9Var;
        xf5 xf5Var = this.a;
        gf5 gf5Var = xf5Var.F1;
        if (i != 0) {
            ym5 ym5Var = xf5Var.b2;
            if (ym5Var != null) {
                ym5Var.a();
            }
            ym5 ym5Var2 = xf5Var.c2;
            if (ym5Var2 != null) {
                ym5Var2.a();
                return;
            }
            return;
        }
        float M = xf5Var.o2 - bm.M(74.0f);
        gf5Var.getChildAt(0);
        if (M + xf5Var.r0 >= a.getCurrentActionBarHeight() || !gf5Var.canScrollVertically(1) || (qf9Var = (qf9) gf5Var.M(0)) == null) {
            return;
        }
        View view = qf9Var.a;
        if (view.getTop() > 0) {
            gf5Var.B0(0, view.getTop(), null);
        }
    }

    @Override // xg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ze2 ze2Var;
        xf5 xf5Var = this.a;
        if (xf5Var.F1.getChildCount() <= 0 || (ze2Var = xf5Var.P2) == null) {
            return;
        }
        if (!ze2Var.u && !ze2Var.t && xf5Var.N1.M0() > xf5Var.E1.G - 5) {
            xf5Var.P2.l(false);
        }
        xf5Var.A1();
        xf5Var.b.invalidate();
    }
}
