// default package

import java.io.Serializable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class es4 {
    public long a;
    public Object b;
    public Serializable c;
    public Object d;

    public final void a(ja6 ja6Var, boolean z) {
        k46 k46Var = (k46) this.d;
        if (((ja6) this.c) != ja6Var) {
            an.r(k46Var);
            this.c = ja6Var;
            if (z) {
                ((sse) this.b).a(ja6Var);
            }
            if (ja6Var == ja6.b || ja6Var == ja6.c) {
                an.i3(k46Var, this.a);
            }
        }
    }
}
