// default package

import java.io.Serializable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class pl4 {
    public long a;
    public Object b;
    public Serializable c;
    public Object d;

    public final void a(u06 u06Var, boolean z) {
        kc5 kc5Var = (kc5) this.d;
        if (((u06) this.c) != u06Var) {
            gl.r(kc5Var);
            this.c = u06Var;
            if (z) {
                ((m8d) this.b).a(u06Var);
            }
            if (u06Var == u06.b || u06Var == u06.c) {
                gl.e3(kc5Var, this.a);
            }
        }
    }
}
