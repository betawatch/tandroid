// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class px3 implements i23 {
    public final /* synthetic */ i23 a;
    public final Throwable b;

    public px3(i23 i23Var, Throwable th) {
        this.a = i23Var;
        this.b = th;
    }

    @Override // i23
    public final Object fold(Object obj, o15 o15Var) {
        return this.a.fold(obj, o15Var);
    }

    @Override // i23
    public final g23 get(h23 h23Var) {
        return this.a.get(h23Var);
    }

    @Override // i23
    public final i23 minusKey(h23 h23Var) {
        return this.a.minusKey(h23Var);
    }

    @Override // i23
    public final i23 plus(i23 i23Var) {
        return this.a.plus(i23Var);
    }
}
