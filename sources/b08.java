// default package

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class b08 extends go9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ f08 b;
    public final /* synthetic */ g08 c;
    public final /* synthetic */ k08 d;

    public b08(k08 k08Var, int i, f08 f08Var, g08 g08Var) {
        this.d = k08Var;
        this.a = i;
        this.b = f08Var;
        this.c = g08Var;
    }

    @Override // go9
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            k08 k08Var = this.d;
            c08[] c08VarArr = k08Var.b0;
            int i2 = this.a;
            c08VarArr[i2] = null;
            if (i2 == 2) {
                if (k08Var.getParentActivity() != null) {
                    an.x1(k08Var.getParentActivity().getCurrentFocus());
                }
            } else if (k08Var.Q && TextUtils.isEmpty(k08Var.U)) {
                k08Var.E0();
            }
        }
    }

    @Override // go9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        k08 k08Var = this.d;
        ls5 ls5Var = k08Var.F0;
        if (ls5Var != null) {
            ls5Var.invalidate();
        }
        int i3 = this.a;
        if (i3 == 0) {
            k08Var.B1();
        }
        if (i3 != 2) {
            k08Var.m2();
            k08Var.d2(i3);
            k08Var.j2(i3, true);
        }
        g08 g08Var = this.c;
        if (i2 >= 0) {
            if (this.b.i3.M0() >= r2.j3.H.size() - 5 && !g08Var.w) {
                k08Var.y1(i3, false);
            }
        }
        if (i3 == 1) {
            k08Var.z1(g08Var);
        }
        if (k08Var.c1()) {
            return;
        }
        k08Var.e2(i3);
        k08Var.l2(i3);
        k08Var.J1(i3);
        k08Var.H1(i3);
    }
}
