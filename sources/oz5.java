// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class oz5 extends a06 {
    public final boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oz5() {
        super(true);
        boolean z = true;
        y(null);
        Unsafe unsafe = rx.a;
        long j = a06.a;
        mi2 mi2Var = (mi2) unsafe.getObjectVolatile(this, j);
        ni2 ni2Var = mi2Var instanceof ni2 ? (ni2) mi2Var : null;
        if (ni2Var != null) {
            a06 j2 = ni2Var.j();
            while (!j2.s()) {
                mi2 mi2Var2 = (mi2) rx.a.getObjectVolatile(j2, j);
                ni2 ni2Var2 = mi2Var2 instanceof ni2 ? (ni2) mi2Var2 : null;
                if (ni2Var2 != null) {
                    j2 = ni2Var2.j();
                }
            }
            this.d = z;
        }
        z = false;
        this.d = z;
    }

    @Override // a06
    public final boolean s() {
        return this.d;
    }

    @Override // a06
    public final boolean t() {
        return true;
    }
}
