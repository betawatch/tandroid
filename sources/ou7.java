// default package

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ou7 extends sh9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ su7 b;
    public final /* synthetic */ tu7 c;
    public final /* synthetic */ xu7 d;

    public ou7(xu7 xu7Var, int i, su7 su7Var, tu7 tu7Var) {
        this.d = xu7Var;
        this.a = i;
        this.b = su7Var;
        this.c = tu7Var;
    }

    @Override // sh9
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            xu7 xu7Var = this.d;
            pu7[] pu7VarArr = xu7Var.b0;
            int i2 = this.a;
            pu7VarArr[i2] = null;
            if (i2 == 2) {
                if (xu7Var.getParentActivity() != null) {
                    nm.x1(xu7Var.getParentActivity().getCurrentFocus());
                }
            } else if (xu7Var.Q && TextUtils.isEmpty(xu7Var.U)) {
                xu7Var.E0();
            }
        }
    }

    @Override // sh9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        xu7 xu7Var = this.d;
        an5 an5Var = xu7Var.F0;
        if (an5Var != null) {
            an5Var.invalidate();
        }
        int i3 = this.a;
        if (i3 == 0) {
            xu7Var.B1();
        }
        if (i3 != 2) {
            xu7Var.m2();
            xu7Var.d2(i3);
            xu7Var.j2(i3, true);
        }
        tu7 tu7Var = this.c;
        if (i2 >= 0) {
            if (this.b.i3.M0() >= r2.j3.H.size() - 5 && !tu7Var.w) {
                xu7Var.y1(i3, false);
            }
        }
        if (i3 == 1) {
            xu7Var.z1(tu7Var);
        }
        if (xu7Var.c1()) {
            return;
        }
        xu7Var.e2(i3);
        xu7Var.l2(i3);
        xu7Var.J1(i3);
        xu7Var.H1(i3);
    }
}
