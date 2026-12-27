// default package

import java.io.Serializable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class fs4 {
    public long a;
    public Object b;
    public Serializable c;
    public Object d;

    public final void a(la6 la6Var, boolean z) {
        m46 m46Var = (m46) this.d;
        if (((la6) this.c) != la6Var) {
            an.r(m46Var);
            this.c = la6Var;
            if (z) {
                ((gue) this.b).a(la6Var);
            }
            if (la6Var == la6.b || la6Var == la6.c) {
                an.i3(m46Var, this.a);
            }
        }
    }
}
