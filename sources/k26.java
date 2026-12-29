// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class k26 extends w26 {
    public final boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k26() {
        super(true);
        boolean z = true;
        y(null);
        Unsafe unsafe = ny.a;
        long j = w26.a;
        si2 si2Var = (si2) unsafe.getObjectVolatile(this, j);
        ti2 ti2Var = si2Var instanceof ti2 ? (ti2) si2Var : null;
        if (ti2Var != null) {
            w26 j2 = ti2Var.j();
            while (!j2.s()) {
                si2 si2Var2 = (si2) ny.a.getObjectVolatile(j2, j);
                ti2 ti2Var2 = si2Var2 instanceof ti2 ? (ti2) si2Var2 : null;
                if (ti2Var2 != null) {
                    j2 = ti2Var2.j();
                }
            }
            this.d = z;
        }
        z = false;
        this.d = z;
    }

    @Override // w26
    public final boolean s() {
        return this.d;
    }

    @Override // w26
    public final boolean t() {
        return true;
    }
}
