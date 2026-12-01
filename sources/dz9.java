// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
