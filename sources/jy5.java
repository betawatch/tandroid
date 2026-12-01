// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class jy5 extends vy5 {
    public final boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jy5() {
        super(true);
        boolean z = true;
        y(null);
        Unsafe unsafe = dx.a;
        long j = vy5.a;
        zh2 zh2Var = (zh2) unsafe.getObjectVolatile(this, j);
        ai2 ai2Var = zh2Var instanceof ai2 ? (ai2) zh2Var : null;
        if (ai2Var != null) {
            vy5 j2 = ai2Var.j();
            while (!j2.s()) {
                zh2 zh2Var2 = (zh2) dx.a.getObjectVolatile(j2, j);
                ai2 ai2Var2 = zh2Var2 instanceof ai2 ? (ai2) zh2Var2 : null;
                if (ai2Var2 != null) {
                    j2 = ai2Var2.j();
                }
            }
            this.d = z;
        }
        z = false;
        this.d = z;
    }

    @Override // vy5
    public final boolean s() {
        return this.d;
    }

    @Override // vy5
    public final boolean t() {
        return true;
    }
}
