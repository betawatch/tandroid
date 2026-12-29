// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class ao9 extends oh0 implements vx4 {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public ao9(int i, wy2 wy2Var) {
        super(wy2Var);
        if (wy2Var == null || wy2Var.getContext() == a64.a) {
            this.a = i;
        } else {
            ej6.j("Coroutines with restricted suspension must have EmptyCoroutineContext");
            throw null;
        }
    }

    @Override // vx4
    public final int getArity() {
        return this.a;
    }

    @Override // wy2
    public final jz2 getContext() {
        return a64.a;
    }

    @Override // oh0
    public final String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        pi9.a.getClass();
        return qi9.a(this);
    }
}
