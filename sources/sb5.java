// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class sb5 extends pc9 {
    public final /* synthetic */ jc5 a;

    public sb5(jc5 jc5Var) {
        this.a = jc5Var;
    }

    @Override // pc9
    public final void a(RecyclerView recyclerView, int i) {
        eb9 eb9Var;
        jc5 jc5Var = this.a;
        rb5 rb5Var = jc5Var.F1;
        if (i != 0) {
            lj5 lj5Var = jc5Var.b2;
            if (lj5Var != null) {
                lj5Var.a();
            }
            lj5 lj5Var2 = jc5Var.c2;
            if (lj5Var2 != null) {
                lj5Var2.a();
                return;
            }
            return;
        }
        float M = jc5Var.o2 - gl.M(74.0f);
        rb5Var.getChildAt(0);
        if (M + jc5Var.r0 >= a.getCurrentActionBarHeight() || !rb5Var.canScrollVertically(1) || (eb9Var = (eb9) rb5Var.L(0)) == null) {
            return;
        }
        View view = eb9Var.a;
        if (view.getTop() > 0) {
            rb5Var.A0(0, view.getTop(), null);
        }
    }

    @Override // pc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        yd2 yd2Var;
        jc5 jc5Var = this.a;
        if (jc5Var.F1.getChildCount() <= 0 || (yd2Var = jc5Var.P2) == null) {
            return;
        }
        if (!yd2Var.u && !yd2Var.t && jc5Var.N1.M0() > jc5Var.E1.G - 5) {
            jc5Var.P2.l(false);
        }
        jc5Var.A1();
        jc5Var.b.invalidate();
    }
}
