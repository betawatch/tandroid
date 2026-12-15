// default package

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class gt7 extends xg9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ kt7 b;
    public final /* synthetic */ lt7 c;
    public final /* synthetic */ pt7 d;

    public gt7(pt7 pt7Var, int i, kt7 kt7Var, lt7 lt7Var) {
        this.d = pt7Var;
        this.a = i;
        this.b = kt7Var;
        this.c = lt7Var;
    }

    @Override // xg9
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            pt7 pt7Var = this.d;
            ht7[] ht7VarArr = pt7Var.Y;
            int i2 = this.a;
            ht7VarArr[i2] = null;
            if (i2 == 2) {
                if (pt7Var.getParentActivity() != null) {
                    bm.w1(pt7Var.getParentActivity().getCurrentFocus());
                }
            } else if (pt7Var.N && TextUtils.isEmpty(pt7Var.R)) {
                pt7Var.y0();
            }
        }
    }

    @Override // xg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        pt7 pt7Var = this.d;
        xm5 xm5Var = pt7Var.z0;
        if (xm5Var != null) {
            xm5Var.invalidate();
        }
        int i3 = this.a;
        if (i3 != 2) {
            pt7Var.f2();
            pt7Var.W1(i3);
            pt7Var.c2(i3, true);
        }
        lt7 lt7Var = this.c;
        if (i2 >= 0) {
            if (this.b.g3.M0() >= r2.h3.E.size() - 5 && !lt7Var.v) {
                pt7Var.t1(i3, false);
            }
        }
        if (i3 == 1) {
            pt7Var.v1(lt7Var);
        }
        if (pt7Var.Y0()) {
            return;
        }
        pt7Var.X1(i3);
        pt7Var.e2(i3);
        pt7Var.E1(i3);
        pt7Var.C1(i3);
    }
}
