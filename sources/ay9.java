// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class ay9 extends c2 implements hy2 {
    public final kx2 e;

    public ay9(kx2 kx2Var, xx2 xx2Var) {
        super(xx2Var, true);
        this.e = kx2Var;
    }

    @Override // wx5
    public final boolean A() {
        return true;
    }

    @Override // wx5
    public void f(Object obj) {
        pbc.c(pue.a(this.e), d3e.a(obj));
    }

    @Override // wx5
    public void g(Object obj) {
        this.e.resumeWith(d3e.a(obj));
    }

    @Override // hy2
    public final hy2 getCallerFrame() {
        kx2 kx2Var = this.e;
        if (kx2Var instanceof hy2) {
            return (hy2) kx2Var;
        }
        return null;
    }
}
