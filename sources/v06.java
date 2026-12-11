// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class v06 extends h16 {
    public final boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v06() {
        super(true);
        boolean z = true;
        y(null);
        Unsafe unsafe = ay.a;
        long j = h16.a;
        vi2 vi2Var = (vi2) unsafe.getObjectVolatile(this, j);
        wi2 wi2Var = vi2Var instanceof wi2 ? (wi2) vi2Var : null;
        if (wi2Var != null) {
            h16 j2 = wi2Var.j();
            while (!j2.s()) {
                vi2 vi2Var2 = (vi2) ay.a.getObjectVolatile(j2, j);
                wi2 wi2Var2 = vi2Var2 instanceof wi2 ? (wi2) vi2Var2 : null;
                if (wi2Var2 != null) {
                    j2 = wi2Var2.j();
                }
            }
            this.d = z;
        }
        z = false;
        this.d = z;
    }

    @Override // h16
    public final boolean s() {
        return this.d;
    }

    @Override // h16
    public final boolean t() {
        return true;
    }
}
