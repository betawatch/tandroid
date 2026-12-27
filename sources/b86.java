// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class b86 extends n86 {
    public final boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b86() {
        super(true);
        boolean z = true;
        y(null);
        Unsafe unsafe = cz.a;
        long j = n86.a;
        el2 el2Var = (el2) unsafe.getObjectVolatile(this, j);
        fl2 fl2Var = el2Var instanceof fl2 ? (fl2) el2Var : null;
        if (fl2Var != null) {
            n86 j2 = fl2Var.j();
            while (!j2.s()) {
                el2 el2Var2 = (el2) cz.a.getObjectVolatile(j2, j);
                fl2 fl2Var2 = el2Var2 instanceof fl2 ? (fl2) el2Var2 : null;
                if (fl2Var2 != null) {
                    j2 = fl2Var2.j();
                }
            }
            this.d = z;
        }
        z = false;
        this.d = z;
    }

    @Override // n86
    public final boolean s() {
        return this.d;
    }

    @Override // n86
    public final boolean t() {
        return true;
    }
}
