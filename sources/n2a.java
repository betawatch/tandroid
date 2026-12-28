// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class n2a extends b2 implements rz2 {
    public final uy2 e;

    public n2a(uy2 uy2Var, hz2 hz2Var) {
        super(hz2Var, true);
        this.e = uy2Var;
    }

    @Override // v26
    public final boolean A() {
        return true;
    }

    @Override // v26
    public void f(Object obj) {
        l1g.a(dph.a(this.e), sch.a(obj));
    }

    @Override // v26
    public void g(Object obj) {
        this.e.resumeWith(sch.a(obj));
    }

    @Override // rz2
    public final rz2 getCallerFrame() {
        uy2 uy2Var = this.e;
        if (uy2Var instanceof rz2) {
            return (rz2) uy2Var;
        }
        return null;
    }
}
