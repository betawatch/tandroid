// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class cd5 extends ue9 {
    public final /* synthetic */ td5 a;

    public cd5(td5 td5Var) {
        this.a = td5Var;
    }

    @Override // ue9
    public final void a(RecyclerView recyclerView, int i) {
        md9 md9Var;
        td5 td5Var = this.a;
        bd5 bd5Var = td5Var.F1;
        if (i != 0) {
            vk5 vk5Var = td5Var.b2;
            if (vk5Var != null) {
                vk5Var.a();
            }
            vk5 vk5Var2 = td5Var.c2;
            if (vk5Var2 != null) {
                vk5Var2.a();
                return;
            }
            return;
        }
        float M = td5Var.o2 - ul.M(74.0f);
        bd5Var.getChildAt(0);
        if (M + td5Var.r0 >= a.getCurrentActionBarHeight() || !bd5Var.canScrollVertically(1) || (md9Var = (md9) bd5Var.L(0)) == null) {
            return;
        }
        View view = md9Var.a;
        if (view.getTop() > 0) {
            bd5Var.A0(0, view.getTop(), null);
        }
    }

    @Override // ue9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        qe2 qe2Var;
        td5 td5Var = this.a;
        if (td5Var.F1.getChildCount() <= 0 || (qe2Var = td5Var.P2) == null) {
            return;
        }
        if (!qe2Var.u && !qe2Var.t && td5Var.N1.M0() > td5Var.E1.G - 5) {
            td5Var.P2.l(false);
        }
        td5Var.A1();
        td5Var.b.invalidate();
    }
}
