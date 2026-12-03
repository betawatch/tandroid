// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class t24 extends kp {
    public final /* synthetic */ r44 c;

    public t24(r44 r44Var) {
        this.c = r44Var;
    }

    @Override // kp
    public final int i(int i) {
        r44 r44Var = this.c;
        b34 b34Var = r44Var.S;
        s24 s24Var = r44Var.R;
        rc9 adapter = r44Var.Q.getAdapter();
        r34 r34Var = r44Var.T;
        if (adapter == r34Var) {
            int d = r34Var.d(i);
            if (d == 1 || d == 3 || d == 2 || d == 4 || d == 5) {
                return s24Var.J;
            }
        } else if ((r44Var.e0 && i == 0) || i == b34Var.d || i == b34Var.c || i == b34Var.f || b34Var.r.indexOfKey(i) >= 0 || b34Var.w.indexOfKey(i) >= 0) {
            return s24Var.J;
        }
        return 1;
    }
}
