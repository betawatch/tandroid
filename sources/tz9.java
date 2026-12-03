// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public class tz9 extends c2 implements tz2 {
    public final wy2 e;

    public tz9(wy2 wy2Var, jz2 jz2Var) {
        super(jz2Var, true);
        this.e = wy2Var;
    }

    @Override // pz5
    public final boolean A() {
        return true;
    }

    @Override // pz5
    public void f(Object obj) {
        rdc.c(rwe.a(this.e), m5e.a(obj));
    }

    @Override // pz5
    public void g(Object obj) {
        this.e.resumeWith(m5e.a(obj));
    }

    @Override // tz2
    public final tz2 getCallerFrame() {
        wy2 wy2Var = this.e;
        if (wy2Var instanceof tz2) {
            return (tz2) wy2Var;
        }
        return null;
    }
}
