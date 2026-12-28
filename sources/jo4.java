// default package

import java.io.Serializable;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class jo4 {
    public long a;
    public Serializable c = new ArrayList();
    public Object d = new ArrayList();
    public Object b = new ArrayList();

    public final void a(o46 o46Var, boolean z) {
        xy5 xy5Var = (xy5) this.d;
        if (((o46) this.c) != o46Var) {
            nm.r(xy5Var);
            this.c = o46Var;
            if (z) {
                ((tkf) this.b).a(o46Var);
            }
            if (o46Var == o46.b || o46Var == o46.c) {
                nm.i3(xy5Var, this.a);
            }
        }
    }
}
