// default package

import java.io.Serializable;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ln4 {
    public long a;
    public Object b;
    public Serializable c;
    public Object d;

    public final void a(s46 s46Var, boolean z) {
        ya5 ya5Var = (ya5) this.d;
        if (((s46) this.c) != s46Var) {
            bm.r(ya5Var);
            this.c = s46Var;
            if (z) {
                ((wxc) this.b).a(s46Var);
            }
            if (s46Var == s46.b || s46Var == s46.c) {
                bm.h3(ya5Var, this.a);
            }
        }
    }
}
