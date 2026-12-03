// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class pj9 extends ng0 implements jv4 {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public pj9(int i, wy2 wy2Var) {
        super(wy2Var);
        if (wy2Var == null || wy2Var.getContext() == x44.a) {
            this.a = i;
        } else {
            nf6.i("Coroutines with restricted suspension must have EmptyCoroutineContext");
            throw null;
        }
    }

    @Override // jv4
    public final int getArity() {
        return this.a;
    }

    @Override // wy2
    public final jz2 getContext() {
        return x44.a;
    }

    @Override // ng0
    public final String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        be9.a.getClass();
        return ce9.a(this);
    }
}
