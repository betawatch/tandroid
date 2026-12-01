// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class tb5 extends oc9 {
    public final /* synthetic */ jc5 a;

    public tb5(jc5 jc5Var) {
        this.a = jc5Var;
    }

    @Override // oc9
    public final void a(RecyclerView recyclerView, int i) {
        db9 db9Var;
        jc5 jc5Var = this.a;
        sb5 sb5Var = jc5Var.F1;
        if (i != 0) {
            mj5 mj5Var = jc5Var.b2;
            if (mj5Var != null) {
                mj5Var.a();
            }
            mj5 mj5Var2 = jc5Var.c2;
            if (mj5Var2 != null) {
                mj5Var2.a();
                return;
            }
            return;
        }
        float M = jc5Var.o2 - gl.M(74.0f);
        sb5Var.getChildAt(0);
        if (M + jc5Var.r0 >= a.getCurrentActionBarHeight() || !sb5Var.canScrollVertically(1) || (db9Var = (db9) sb5Var.L(0)) == null) {
            return;
        }
        View view = db9Var.a;
        if (view.getTop() > 0) {
            sb5Var.A0(0, view.getTop(), null);
        }
    }

    @Override // oc9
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
