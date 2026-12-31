// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class c2 implements sx2 {
    public final tx2 a;

    public c2(tx2 tx2Var) {
        this.a = tx2Var;
    }

    @Override // ux2
    public final Object fold(Object obj, vu4 vu4Var) {
        return vu4Var.invoke(obj, this);
    }

    @Override // ux2
    public sx2 get(tx2 tx2Var) {
        return rqh.a(this, tx2Var);
    }

    @Override // sx2
    public final tx2 getKey() {
        return this.a;
    }

    @Override // ux2
    public ux2 minusKey(tx2 tx2Var) {
        return rqh.b(this, tx2Var);
    }

    @Override // ux2
    public final ux2 plus(ux2 ux2Var) {
        return rqh.c(this, ux2Var);
    }
}
