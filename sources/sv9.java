// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class sv9 extends ki0 implements a25 {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public sv9(int i, x13 x13Var) {
        super(x13Var);
        if (x13Var == null || x13Var.getContext() == v94.a) {
            this.a = i;
        } else {
            wo6.j("Coroutines with restricted suspension must have EmptyCoroutineContext");
            throw null;
        }
    }

    @Override // a25
    public final int getArity() {
        return this.a;
    }

    @Override // x13
    public final k23 getContext() {
        return v94.a;
    }

    @Override // ki0
    public final String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        iq9.a.getClass();
        return jq9.a(this);
    }
}
