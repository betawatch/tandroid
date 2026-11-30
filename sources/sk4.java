// default package

import java.io.Serializable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class sk4 {
    public long a;
    public Object b;
    public Serializable c;
    public Object d;

    public final void a(wz5 wz5Var, boolean z) {
        ub5 ub5Var = (ub5) this.d;
        if (((wz5) this.c) != wz5Var) {
            hl.r(ub5Var);
            this.c = wz5Var;
            if (z) {
                ((i7d) this.b).a(wz5Var);
            }
            if (wz5Var == wz5.b || wz5Var == wz5.c) {
                hl.e3(ub5Var, this.a);
            }
        }
    }
}
