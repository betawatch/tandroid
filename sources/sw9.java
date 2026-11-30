// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class sw9 extends c2 implements fy2 {
    public final ix2 e;

    public sw9(ix2 ix2Var, vx2 vx2Var) {
        super(vx2Var, true);
        this.e = ix2Var;
    }

    @Override // tw5
    public final boolean A() {
        return true;
    }

    @Override // tw5
    public void f(Object obj) {
        iac.c(use.a(this.e), m0e.a(obj));
    }

    @Override // tw5
    public void g(Object obj) {
        this.e.resumeWith(m0e.a(obj));
    }

    @Override // fy2
    public final fy2 getCallerFrame() {
        ix2 ix2Var = this.e;
        if (ix2Var instanceof fy2) {
            return (fy2) ix2Var;
        }
        return null;
    }
}
