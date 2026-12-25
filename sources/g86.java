// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class g86 extends s86 {
    public final boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g86() {
        super(true);
        boolean z = true;
        y(null);
        Unsafe unsafe = ez.a;
        long j = s86.a;
        ll2 ll2Var = (ll2) unsafe.getObjectVolatile(this, j);
        ml2 ml2Var = ll2Var instanceof ml2 ? (ml2) ll2Var : null;
        if (ml2Var != null) {
            s86 j2 = ml2Var.j();
            while (!j2.s()) {
                ll2 ll2Var2 = (ll2) ez.a.getObjectVolatile(j2, j);
                ml2 ml2Var2 = ll2Var2 instanceof ml2 ? (ml2) ll2Var2 : null;
                if (ml2Var2 != null) {
                    j2 = ml2Var2.j();
                }
            }
            this.d = z;
        }
        z = false;
        this.d = z;
    }

    @Override // s86
    public final boolean s() {
        return this.d;
    }

    @Override // s86
    public final boolean t() {
        return true;
    }
}
