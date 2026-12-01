// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
