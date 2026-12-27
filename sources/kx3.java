// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class kx3 implements b23 {
    public final /* synthetic */ b23 a;
    public final Throwable b;

    public kx3(b23 b23Var, Throwable th) {
        this.a = b23Var;
        this.b = th;
    }

    @Override // b23
    public final Object fold(Object obj, j15 j15Var) {
        return this.a.fold(obj, j15Var);
    }

    @Override // b23
    public final z13 get(a23 a23Var) {
        return this.a.get(a23Var);
    }

    @Override // b23
    public final b23 minusKey(a23 a23Var) {
        return this.a.minusKey(a23Var);
    }

    @Override // b23
    public final b23 plus(b23 b23Var) {
        return this.a.plus(b23Var);
    }
}
