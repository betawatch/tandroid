// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class i4a extends b2 implements tz2 {
    public final wy2 e;

    public i4a(wy2 wy2Var, jz2 jz2Var) {
        super(jz2Var, true);
        this.e = wy2Var;
    }

    @Override // w26
    public final boolean A() {
        return true;
    }

    @Override // w26
    public void f(Object obj) {
        k6f.c(ish.a(this.e), ggh.a(obj));
    }

    @Override // w26
    public void g(Object obj) {
        this.e.resumeWith(ggh.a(obj));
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
