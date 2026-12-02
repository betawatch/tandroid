// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class d2 implements oy2 {
    public final py2 a;

    public d2(py2 py2Var) {
        this.a = py2Var;
    }

    @Override // qy2
    public final Object fold(Object obj, gu4 gu4Var) {
        return gu4Var.invoke(obj, this);
    }

    @Override // qy2
    public oy2 get(py2 py2Var) {
        return lje.a(this, py2Var);
    }

    @Override // oy2
    public final py2 getKey() {
        return this.a;
    }

    @Override // qy2
    public qy2 minusKey(py2 py2Var) {
        return lje.b(this, py2Var);
    }

    @Override // qy2
    public final qy2 plus(qy2 qy2Var) {
        return lje.c(this, qy2Var);
    }
}
