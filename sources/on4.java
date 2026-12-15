// default package

import java.io.Serializable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class on4 {
    public long a;
    public Object b;
    public Serializable c;
    public Object d;

    public final void a(e46 e46Var, boolean z) {
        wb5 wb5Var = (wb5) this.d;
        if (((e46) this.c) != e46Var) {
            bm.r(wb5Var);
            this.c = e46Var;
            if (z) {
                ((q3d) this.b).a(e46Var);
            }
            if (e46Var == e46.b || e46Var == e46.c) {
                bm.g3(wb5Var, this.a);
            }
        }
    }
}
