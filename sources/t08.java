// default package

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class t08 extends lp9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ x08 b;
    public final /* synthetic */ y08 c;
    public final /* synthetic */ c18 d;

    public t08(c18 c18Var, int i, x08 x08Var, y08 y08Var) {
        this.d = c18Var;
        this.a = i;
        this.b = x08Var;
        this.c = y08Var;
    }

    @Override // lp9
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            c18 c18Var = this.d;
            u08[] u08VarArr = c18Var.b0;
            int i2 = this.a;
            u08VarArr[i2] = null;
            if (i2 == 2) {
                if (c18Var.getParentActivity() != null) {
                    cn.x1(c18Var.getParentActivity().getCurrentFocus());
                }
            } else if (c18Var.Q && TextUtils.isEmpty(c18Var.U)) {
                c18Var.E0();
            }
        }
    }

    @Override // lp9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        c18 c18Var = this.d;
        ws5 ws5Var = c18Var.E0;
        if (ws5Var != null) {
            ws5Var.invalidate();
        }
        int i3 = this.a;
        if (i3 == 0) {
            c18Var.B1();
        }
        if (i3 != 2) {
            c18Var.m2();
            c18Var.d2(i3);
            c18Var.j2(i3, true);
        }
        y08 y08Var = this.c;
        if (i2 >= 0) {
            if (this.b.i3.M0() >= r2.j3.H.size() - 5 && !y08Var.w) {
                c18Var.y1(i3, false);
            }
        }
        if (i3 == 1) {
            c18Var.z1(y08Var);
        }
        if (c18Var.c1()) {
            return;
        }
        c18Var.e2(i3);
        c18Var.l2(i3);
        c18Var.J1(i3);
        c18Var.H1(i3);
    }
}
