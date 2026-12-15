// default package

import java.io.Serializable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class pn4 {
    public long a;
    public Object b;
    public Serializable c;
    public Object d;

    public final void a(h46 h46Var, boolean z) {
        ra5 ra5Var = (ra5) this.d;
        if (((h46) this.c) != h46Var) {
            bm.r(ra5Var);
            this.c = h46Var;
            if (z) {
                ((u3d) this.b).a(h46Var);
            }
            if (h46Var == h46.b || h46Var == h46.c) {
                bm.g3(ra5Var, this.a);
            }
        }
    }
}
