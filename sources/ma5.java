// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ma5 extends na9 {
    public final /* synthetic */ db5 a;

    public ma5(db5 db5Var) {
        this.a = db5Var;
    }

    @Override // na9
    public final void a(RecyclerView recyclerView, int i) {
        e99 e99Var;
        db5 db5Var = this.a;
        la5 la5Var = db5Var.J1;
        if (i != 0) {
            fi5 fi5Var = db5Var.f2;
            if (fi5Var != null) {
                fi5Var.a();
            }
            fi5 fi5Var2 = db5Var.g2;
            if (fi5Var2 != null) {
                fi5Var2.a();
                return;
            }
            return;
        }
        float L = db5Var.s2 - hm.L(74.0f);
        la5Var.getChildAt(0);
        if (L + db5Var.t0 >= a.getCurrentActionBarHeight() || !la5Var.canScrollVertically(1) || (e99Var = (e99) la5Var.L(0)) == null) {
            return;
        }
        View view = e99Var.a;
        if (view.getTop() > 0) {
            la5Var.y0(0, view.getTop(), null);
        }
    }

    @Override // na9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        be2 be2Var;
        db5 db5Var = this.a;
        if (db5Var.J1.getChildCount() <= 0 || (be2Var = db5Var.T2) == null) {
            return;
        }
        if (!be2Var.u && !be2Var.t && db5Var.R1.M0() > db5Var.I1.G - 5) {
            db5Var.T2.l(false);
        }
        db5Var.G1();
        db5Var.b.invalidate();
    }
}
