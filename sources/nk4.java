// default package

import java.io.Serializable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class nk4 {
    public long a;
    public Object b;
    public Serializable c;
    public Object d;

    public final void a(ty5 ty5Var, boolean z) {
        ib5 ib5Var = (ib5) this.d;
        if (((ty5) this.c) != ty5Var) {
            gl.r(ib5Var);
            this.c = ty5Var;
            if (z) {
                ((q5d) this.b).a(ty5Var);
            }
            if (ty5Var == ty5.b || ty5Var == ty5.c) {
                gl.e3(ib5Var, this.a);
            }
        }
    }
}
