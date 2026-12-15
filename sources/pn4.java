// default package

import java.io.Serializable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class pn4 {
    public long a;
    public Object b;
    public Serializable c;
    public Object d;

    public final void a(f46 f46Var, boolean z) {
        xb5 xb5Var = (xb5) this.d;
        if (((f46) this.c) != f46Var) {
            bm.r(xb5Var);
            this.c = f46Var;
            if (z) {
                ((s3d) this.b).a(f46Var);
            }
            if (f46Var == f46.b || f46Var == f46.c) {
                bm.g3(xb5Var, this.a);
            }
        }
    }
}
