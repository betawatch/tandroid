// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ju3 implements hz2 {
    public final /* synthetic */ hz2 a;
    public final Throwable b;

    public ju3(hz2 hz2Var, Throwable th) {
        this.a = hz2Var;
        this.b = th;
    }

    @Override // hz2
    public final Object fold(Object obj, kx4 kx4Var) {
        return this.a.fold(obj, kx4Var);
    }

    @Override // hz2
    public final fz2 get(gz2 gz2Var) {
        return this.a.get(gz2Var);
    }

    @Override // hz2
    public final hz2 minusKey(gz2 gz2Var) {
        return this.a.minusKey(gz2Var);
    }

    @Override // hz2
    public final hz2 plus(hz2 hz2Var) {
        return this.a.plus(hz2Var);
    }
}
