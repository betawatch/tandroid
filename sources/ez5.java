// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public class ez5 extends qz5 {
    public final boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ez5() {
        super(true);
        boolean z = true;
        y(null);
        Unsafe unsafe = rx.a;
        long j = qz5.a;
        ni2 ni2Var = (ni2) unsafe.getObjectVolatile(this, j);
        oi2 oi2Var = ni2Var instanceof oi2 ? (oi2) ni2Var : null;
        if (oi2Var != null) {
            qz5 j2 = oi2Var.j();
            while (!j2.s()) {
                ni2 ni2Var2 = (ni2) rx.a.getObjectVolatile(j2, j);
                oi2 oi2Var2 = ni2Var2 instanceof oi2 ? (oi2) ni2Var2 : null;
                if (oi2Var2 != null) {
                    j2 = oi2Var2.j();
                }
            }
            this.d = z;
        }
        z = false;
        this.d = z;
    }

    @Override // qz5
    public final boolean s() {
        return this.d;
    }

    @Override // qz5
    public final boolean t() {
        return true;
    }
}
