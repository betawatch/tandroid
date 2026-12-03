// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class sz9 extends c2 implements tz2 {
    public final wy2 e;

    public sz9(wy2 wy2Var, jz2 jz2Var) {
        super(jz2Var, true);
        this.e = wy2Var;
    }

    @Override // oz5
    public final boolean A() {
        return true;
    }

    @Override // oz5
    public void f(Object obj) {
        qdc.c(qwe.a(this.e), l5e.a(obj));
    }

    @Override // oz5
    public void g(Object obj) {
        this.e.resumeWith(l5e.a(obj));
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
