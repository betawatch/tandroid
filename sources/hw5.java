// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class hw5 extends tw5 {
    public final boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hw5() {
        super(true);
        boolean z = true;
        y(null);
        Unsafe unsafe = ex.a;
        long j = tw5.a;
        fh2 fh2Var = (fh2) unsafe.getObjectVolatile(this, j);
        gh2 gh2Var = fh2Var instanceof gh2 ? (gh2) fh2Var : null;
        if (gh2Var != null) {
            tw5 j2 = gh2Var.j();
            while (!j2.s()) {
                fh2 fh2Var2 = (fh2) ex.a.getObjectVolatile(j2, j);
                gh2 gh2Var2 = fh2Var2 instanceof gh2 ? (gh2) fh2Var2 : null;
                if (gh2Var2 != null) {
                    j2 = gh2Var2.j();
                }
            }
            this.d = z;
        }
        z = false;
        this.d = z;
    }

    @Override // tw5
    public final boolean s() {
        return this.d;
    }

    @Override // tw5
    public final boolean t() {
        return true;
    }
}
