// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class fca extends b2 implements m23 {
    public final p13 e;

    public fca(p13 p13Var, c23 c23Var) {
        super(c23Var, true);
        this.e = p13Var;
    }

    @Override // n86
    public final boolean A() {
        return true;
    }

    @Override // n86
    public void f(Object obj) {
        ace.c(uxg.a(this.e), hlg.a(obj));
    }

    @Override // n86
    public void g(Object obj) {
        this.e.resumeWith(hlg.a(obj));
    }

    @Override // m23
    public final m23 getCallerFrame() {
        p13 p13Var = this.e;
        if (p13Var instanceof m23) {
            return (m23) p13Var;
        }
        return null;
    }
}
