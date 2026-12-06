// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class d2 implements mz2 {
    public final nz2 a;

    public d2(nz2 nz2Var) {
        this.a = nz2Var;
    }

    @Override // oz2
    public final Object fold(Object obj, ov4 ov4Var) {
        return ov4Var.invoke(obj, this);
    }

    @Override // oz2
    public mz2 get(nz2 nz2Var) {
        return eme.a(this, nz2Var);
    }

    @Override // mz2
    public final nz2 getKey() {
        return this.a;
    }

    @Override // oz2
    public oz2 minusKey(nz2 nz2Var) {
        return eme.b(this, nz2Var);
    }

    @Override // oz2
    public final oz2 plus(oz2 oz2Var) {
        return eme.c(this, oz2Var);
    }
}
