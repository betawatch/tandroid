// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class lx3 implements c23 {
    public final /* synthetic */ c23 a;
    public final Throwable b;

    public lx3(c23 c23Var, Throwable th) {
        this.a = c23Var;
        this.b = th;
    }

    @Override // c23
    public final Object fold(Object obj, k15 k15Var) {
        return this.a.fold(obj, k15Var);
    }

    @Override // c23
    public final a23 get(b23 b23Var) {
        return this.a.get(b23Var);
    }

    @Override // c23
    public final c23 minusKey(b23 b23Var) {
        return this.a.minusKey(b23Var);
    }

    @Override // c23
    public final c23 plus(c23 c23Var) {
        return this.a.plus(c23Var);
    }
}
