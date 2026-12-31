// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class us3 implements ux2 {
    public final /* synthetic */ ux2 a;
    public final Throwable b;

    public us3(ux2 ux2Var, Throwable th) {
        this.a = ux2Var;
        this.b = th;
    }

    @Override // ux2
    public final Object fold(Object obj, vu4 vu4Var) {
        return this.a.fold(obj, vu4Var);
    }

    @Override // ux2
    public final sx2 get(tx2 tx2Var) {
        return this.a.get(tx2Var);
    }

    @Override // ux2
    public final ux2 minusKey(tx2 tx2Var) {
        return this.a.minusKey(tx2Var);
    }

    @Override // ux2
    public final ux2 plus(ux2 ux2Var) {
        return this.a.plus(ux2Var);
    }
}
