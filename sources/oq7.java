// default package

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class oq7 extends fd9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ tq7 b;
    public final /* synthetic */ uq7 c;
    public final /* synthetic */ xq7 d;

    public oq7(xq7 xq7Var, int i, tq7 tq7Var, uq7 uq7Var) {
        this.d = xq7Var;
        this.a = i;
        this.b = tq7Var;
        this.c = uq7Var;
    }

    @Override // fd9
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            xq7 xq7Var = this.d;
            qq7[] qq7VarArr = xq7Var.Y;
            int i2 = this.a;
            qq7VarArr[i2] = null;
            if (i2 == 2) {
                if (xq7Var.getParentActivity() != null) {
                    ol.u1(xq7Var.getParentActivity().getCurrentFocus());
                }
            } else if (xq7Var.N && TextUtils.isEmpty(xq7Var.R)) {
                xq7Var.n0();
            }
        }
    }

    @Override // fd9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        xq7 xq7Var = this.d;
        int i3 = this.a;
        if (i3 != 2) {
            xq7Var.x1();
            xq7Var.p1(i3);
            xq7Var.u1(i3, true);
        }
        uq7 uq7Var = this.c;
        if (i2 >= 0) {
            if (this.b.f3.M0() >= r2.g3.E.size() - 5 && !uq7Var.v) {
                xq7Var.S0(i3, false);
            }
        }
        if (i3 == 1) {
            xq7Var.T0(uq7Var);
        }
        if (xq7Var.H0()) {
            return;
        }
        xq7Var.w1(i3);
        xq7Var.b1(i3);
        xq7Var.Z0(i3);
    }
}
