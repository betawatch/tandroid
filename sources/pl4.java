// default package

import java.io.Serializable;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class pl4 {
    public long a;
    public Object b;
    public Serializable c;
    public Object d;

    public final void a(t06 t06Var, boolean z) {
        tb5 tb5Var = (tb5) this.d;
        if (((t06) this.c) != t06Var) {
            gl.r(tb5Var);
            this.c = t06Var;
            if (z) {
                ((n8d) this.b).a(t06Var);
            }
            if (t06Var == t06.b || t06Var == t06.c) {
                gl.e3(tb5Var, this.a);
            }
        }
    }
}
