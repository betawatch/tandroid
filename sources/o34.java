// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class o34 extends yp {
    public final /* synthetic */ m54 c;

    public o34(m54 m54Var) {
        this.c = m54Var;
    }

    @Override // yp
    public final int i(int i) {
        m54 m54Var = this.c;
        w34 w34Var = m54Var.S;
        n34 n34Var = m54Var.R;
        fg9 adapter = m54Var.Q.getAdapter();
        m44 m44Var = m54Var.T;
        if (adapter == m44Var) {
            int d = m44Var.d(i);
            if (d == 1 || d == 3 || d == 2 || d == 4 || d == 5) {
                return n34Var.J;
            }
        } else if ((m54Var.e0 && i == 0) || i == w34Var.d || i == w34Var.c || i == w34Var.f || w34Var.r.indexOfKey(i) >= 0 || w34Var.w.indexOfKey(i) >= 0) {
            return n34Var.J;
        }
        return 1;
    }
}
