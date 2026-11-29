// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class cx9 extends c2 implements cz2 {
    public final fy2 e;

    public cx9(fy2 fy2Var, sy2 sy2Var) {
        super(sy2Var, true);
        this.e = fy2Var;
    }

    @Override // ox5
    public final boolean A() {
        return true;
    }

    @Override // ox5
    public void f(Object obj) {
        tac.c(hte.a(this.e), r1e.a(obj));
    }

    @Override // ox5
    public void g(Object obj) {
        this.e.resumeWith(r1e.a(obj));
    }

    @Override // cz2
    public final cz2 getCallerFrame() {
        fy2 fy2Var = this.e;
        if (fy2Var instanceof cz2) {
            return (cz2) fy2Var;
        }
        return null;
    }
}
