// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class d2 implements oy2 {
    public final py2 a;

    public d2(py2 py2Var) {
        this.a = py2Var;
    }

    @Override // qy2
    public final Object fold(Object obj, hu4 hu4Var) {
        return hu4Var.invoke(obj, this);
    }

    @Override // qy2
    public oy2 get(py2 py2Var) {
        return kje.a(this, py2Var);
    }

    @Override // oy2
    public final py2 getKey() {
        return this.a;
    }

    @Override // qy2
    public qy2 minusKey(py2 py2Var) {
        return kje.b(this, py2Var);
    }

    @Override // qy2
    public final qy2 plus(qy2 qy2Var) {
        return kje.c(this, qy2Var);
    }
}
