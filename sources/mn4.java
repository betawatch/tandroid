// default package

import java.io.Serializable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class mn4 {
    public long a;
    public Object b;
    public Serializable c;
    public Object d;

    public final void a(c46 c46Var, boolean z) {
        ub5 ub5Var = (ub5) this.d;
        if (((c46) this.c) != c46Var) {
            bm.r(ub5Var);
            this.c = c46Var;
            if (z) {
                ((x7d) this.b).a(c46Var);
            }
            if (c46Var == c46.b || c46Var == c46.c) {
                bm.g3(ub5Var, this.a);
            }
        }
    }
}
