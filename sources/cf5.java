// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class cf5 extends rg9 {
    public final /* synthetic */ sf5 a;

    public cf5(sf5 sf5Var) {
        this.a = sf5Var;
    }

    @Override // rg9
    public final void a(RecyclerView recyclerView, int i) {
        kf9 kf9Var;
        sf5 sf5Var = this.a;
        bf5 bf5Var = sf5Var.F1;
        if (i != 0) {
            tm5 tm5Var = sf5Var.b2;
            if (tm5Var != null) {
                tm5Var.a();
            }
            tm5 tm5Var2 = sf5Var.c2;
            if (tm5Var2 != null) {
                tm5Var2.a();
                return;
            }
            return;
        }
        float M = sf5Var.o2 - bm.M(74.0f);
        bf5Var.getChildAt(0);
        if (M + sf5Var.r0 >= a.getCurrentActionBarHeight() || !bf5Var.canScrollVertically(1) || (kf9Var = (kf9) bf5Var.M(0)) == null) {
            return;
        }
        View view = kf9Var.a;
        if (view.getTop() > 0) {
            bf5Var.B0(0, view.getTop(), null);
        }
    }

    @Override // rg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ze2 ze2Var;
        sf5 sf5Var = this.a;
        if (sf5Var.F1.getChildCount() <= 0 || (ze2Var = sf5Var.P2) == null) {
            return;
        }
        if (!ze2Var.u && !ze2Var.t && sf5Var.N1.M0() > sf5Var.E1.G - 5) {
            sf5Var.P2.l(false);
        }
        sf5Var.A1();
        sf5Var.b.invalidate();
    }
}
