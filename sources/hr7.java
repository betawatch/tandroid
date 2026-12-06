// default package

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class hr7 extends ue9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ mr7 b;
    public final /* synthetic */ nr7 c;
    public final /* synthetic */ rr7 d;

    public hr7(rr7 rr7Var, int i, mr7 mr7Var, nr7 nr7Var) {
        this.d = rr7Var;
        this.a = i;
        this.b = mr7Var;
        this.c = nr7Var;
    }

    @Override // ue9
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            rr7 rr7Var = this.d;
            jr7[] jr7VarArr = rr7Var.Y;
            int i2 = this.a;
            jr7VarArr[i2] = null;
            if (i2 == 2) {
                if (rr7Var.getParentActivity() != null) {
                    ul.v1(rr7Var.getParentActivity().getCurrentFocus());
                }
            } else if (rr7Var.N && TextUtils.isEmpty(rr7Var.R)) {
                rr7Var.v0();
            }
        }
    }

    @Override // ue9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        rr7 rr7Var = this.d;
        uk5 uk5Var = rr7Var.z0;
        if (uk5Var != null) {
            uk5Var.invalidate();
        }
        int i3 = this.a;
        if (i3 != 2) {
            rr7Var.b2();
            rr7Var.S1(i3);
            rr7Var.Y1(i3, true);
        }
        nr7 nr7Var = this.c;
        if (i2 >= 0) {
            if (this.b.g3.M0() >= r2.h3.E.size() - 5 && !nr7Var.v) {
                rr7Var.q1(i3, false);
            }
        }
        if (i3 == 1) {
            rr7Var.r1(nr7Var);
        }
        if (rr7Var.U0()) {
            return;
        }
        rr7Var.T1(i3);
        rr7Var.a2(i3);
        rr7Var.A1(i3);
        rr7Var.y1(i3);
    }
}
