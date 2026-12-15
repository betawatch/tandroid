// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class cn9 extends yg0 implements tw4 {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public cn9(int i, qz2 qz2Var) {
        super(qz2Var);
        if (qz2Var == null || qz2Var.getContext() == v54.a) {
            this.a = i;
        } else {
            ji6.j("Coroutines with restricted suspension must have EmptyCoroutineContext");
            throw null;
        }
    }

    @Override // tw4
    public final int getArity() {
        return this.a;
    }

    @Override // qz2
    public final d03 getContext() {
        return v54.a;
    }

    @Override // yg0
    public final String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        uh9.a.getClass();
        return vh9.a(this);
    }
}
