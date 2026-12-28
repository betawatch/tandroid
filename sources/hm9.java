// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class hm9 extends oh0 implements ux4 {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public hm9(int i, uy2 uy2Var) {
        super(uy2Var);
        if (uy2Var == null || uy2Var.getContext() == z54.a) {
            this.a = i;
        } else {
            ji6.l("Coroutines with restricted suspension must have EmptyCoroutineContext");
            throw null;
        }
    }

    @Override // ux4
    public final int getArity() {
        return this.a;
    }

    @Override // uy2
    public final hz2 getContext() {
        return z54.a;
    }

    @Override // oh0
    public final String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        xg9.a.getClass();
        return yg9.a(this);
    }
}
