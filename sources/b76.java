// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class b76 extends n76 {
    public final boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b76() {
        super(true);
        boolean z = true;
        y(null);
        Unsafe unsafe = ey.a;
        long j = n76.a;
        kk2 kk2Var = (kk2) unsafe.getObjectVolatile(this, j);
        lk2 lk2Var = kk2Var instanceof lk2 ? (lk2) kk2Var : null;
        if (lk2Var != null) {
            n76 j2 = lk2Var.j();
            while (!j2.s()) {
                kk2 kk2Var2 = (kk2) ey.a.getObjectVolatile(j2, j);
                lk2 lk2Var2 = kk2Var2 instanceof lk2 ? (lk2) kk2Var2 : null;
                if (lk2Var2 != null) {
                    j2 = lk2Var2.j();
                }
            }
            this.d = z;
        }
        z = false;
        this.d = z;
    }

    @Override // n76
    public final boolean s() {
        return this.d;
    }

    @Override // n76
    public final boolean t() {
        return true;
    }
}
