// default package

import java.io.Serializable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class hr4 {
    public long a;
    public Object b;
    public Serializable c;
    public Object d;

    public final void a(l96 l96Var, boolean z) {
        ff5 ff5Var = (ff5) this.d;
        if (((l96) this.c) != l96Var) {
            cm.r(ff5Var);
            this.c = l96Var;
            if (z) {
                ((pdd) this.b).a(l96Var);
            }
            if (l96Var == l96.b || l96Var == l96.c) {
                cm.g3(ff5Var, this.a);
            }
        }
    }
}
