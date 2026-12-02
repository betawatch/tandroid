// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public class dz9 extends c2 implements az2 {
    public final dy2 e;

    public dz9(dy2 dy2Var, qy2 qy2Var) {
        super(qy2Var, true);
        this.e = dy2Var;
    }

    @Override // uy5
    public final boolean A() {
        return true;
    }

    @Override // uy5
    public void f(Object obj) {
        wcc.c(tve.a(this.e), n4e.a(obj));
    }

    @Override // uy5
    public void g(Object obj) {
        this.e.resumeWith(n4e.a(obj));
    }

    @Override // az2
    public final az2 getCallerFrame() {
        dy2 dy2Var = this.e;
        if (dy2Var instanceof az2) {
            return (az2) dy2Var;
        }
        return null;
    }
}
