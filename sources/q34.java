// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class q34 extends yp {
    public final /* synthetic */ o54 c;

    public q34(o54 o54Var) {
        this.c = o54Var;
    }

    @Override // yp
    public final int i(int i) {
        o54 o54Var = this.c;
        y34 y34Var = o54Var.S;
        p34 p34Var = o54Var.R;
        ig9 adapter = o54Var.Q.getAdapter();
        o44 o44Var = o54Var.T;
        if (adapter == o44Var) {
            int d = o44Var.d(i);
            if (d == 1 || d == 3 || d == 2 || d == 4 || d == 5) {
                return p34Var.J;
            }
        } else if ((o54Var.e0 && i == 0) || i == y34Var.d || i == y34Var.c || i == y34Var.f || y34Var.r.indexOfKey(i) >= 0 || y34Var.w.indexOfKey(i) >= 0) {
            return p34Var.J;
        }
        return 1;
    }
}
