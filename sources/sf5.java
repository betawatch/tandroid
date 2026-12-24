// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class sf5 extends si9 {
    public final /* synthetic */ jg5 a;

    public sf5(jg5 jg5Var) {
        this.a = jg5Var;
    }

    @Override // si9
    public final void a(RecyclerView recyclerView, int i) {
        lh9 lh9Var;
        jg5 jg5Var = this.a;
        rf5 rf5Var = jg5Var.F1;
        if (i != 0) {
            jn5 jn5Var = jg5Var.b2;
            if (jn5Var != null) {
                jn5Var.a();
            }
            jn5 jn5Var2 = jg5Var.c2;
            if (jn5Var2 != null) {
                jn5Var2.a();
                return;
            }
            return;
        }
        float M = jg5Var.o2 - bm.M(74.0f);
        rf5Var.getChildAt(0);
        if (M + jg5Var.r0 >= a.getCurrentActionBarHeight() || !rf5Var.canScrollVertically(1) || (lh9Var = (lh9) rf5Var.N(0)) == null) {
            return;
        }
        View view = lh9Var.a;
        if (view.getTop() > 0) {
            rf5Var.C0(0, view.getTop(), null);
        }
    }

    @Override // si9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ze2 ze2Var;
        jg5 jg5Var = this.a;
        if (jg5Var.F1.getChildCount() <= 0 || (ze2Var = jg5Var.P2) == null) {
            return;
        }
        if (!ze2Var.u && !ze2Var.t && jg5Var.N1.M0() > jg5Var.E1.G - 5) {
            jg5Var.P2.l(false);
        }
        jg5Var.B1();
        jg5Var.b.invalidate();
    }
}
