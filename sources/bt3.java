// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class bt3 implements oz2 {
    public final /* synthetic */ oz2 a;
    public final Throwable b;

    public bt3(oz2 oz2Var, Throwable th) {
        this.a = oz2Var;
        this.b = th;
    }

    @Override // oz2
    public final Object fold(Object obj, ov4 ov4Var) {
        return this.a.fold(obj, ov4Var);
    }

    @Override // oz2
    public final mz2 get(nz2 nz2Var) {
        return this.a.get(nz2Var);
    }

    @Override // oz2
    public final oz2 minusKey(nz2 nz2Var) {
        return this.a.minusKey(nz2Var);
    }

    @Override // oz2
    public final oz2 plus(oz2 oz2Var) {
        return this.a.plus(oz2Var);
    }
}
