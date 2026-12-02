// default package

import java.io.Serializable;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
