// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class cz9 extends c2 implements az2 {
    public final dy2 e;

    public cz9(dy2 dy2Var, qy2 qy2Var) {
        super(qy2Var, true);
        this.e = dy2Var;
    }

    @Override // vy5
    public final boolean A() {
        return true;
    }

    @Override // vy5
    public void f(Object obj) {
        ucc.c(sve.a(this.e), m4e.a(obj));
    }

    @Override // vy5
    public void g(Object obj) {
        this.e.resumeWith(m4e.a(obj));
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
