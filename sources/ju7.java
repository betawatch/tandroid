// default package

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ju7 extends si9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ nu7 b;
    public final /* synthetic */ ou7 c;
    public final /* synthetic */ su7 d;

    public ju7(su7 su7Var, int i, nu7 nu7Var, ou7 ou7Var) {
        this.d = su7Var;
        this.a = i;
        this.b = nu7Var;
        this.c = ou7Var;
    }

    @Override // si9
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            su7 su7Var = this.d;
            ku7[] ku7VarArr = su7Var.Y;
            int i2 = this.a;
            ku7VarArr[i2] = null;
            if (i2 == 2) {
                if (su7Var.getParentActivity() != null) {
                    bm.x1(su7Var.getParentActivity().getCurrentFocus());
                }
            } else if (su7Var.N && TextUtils.isEmpty(su7Var.R)) {
                su7Var.x0();
            }
        }
    }

    @Override // si9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        su7 su7Var = this.d;
        in5 in5Var = su7Var.B0;
        if (in5Var != null) {
            in5Var.invalidate();
        }
        int i3 = this.a;
        if (i3 == 0) {
            su7Var.u1();
        }
        if (i3 != 2) {
            su7Var.f2();
            su7Var.W1(i3);
            su7Var.c2(i3, true);
        }
        ou7 ou7Var = this.c;
        if (i2 >= 0) {
            if (this.b.f3.M0() >= r2.g3.E.size() - 5 && !ou7Var.w) {
                su7Var.r1(i3, false);
            }
        }
        if (i3 == 1) {
            su7Var.s1(ou7Var);
        }
        if (su7Var.V0()) {
            return;
        }
        su7Var.X1(i3);
        su7Var.e2(i3);
        su7Var.C1(i3);
        su7Var.A1(i3);
    }
}
