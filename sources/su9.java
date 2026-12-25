// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class su9 extends ki0 implements y15 {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public su9(int i, v13 v13Var) {
        super(v13Var);
        if (v13Var == null || v13Var.getContext() == t94.a) {
            this.a = i;
        } else {
            to6.k("Coroutines with restricted suspension must have EmptyCoroutineContext");
            throw null;
        }
    }

    @Override // y15
    public final int getArity() {
        return this.a;
    }

    @Override // v13
    public final i23 getContext() {
        return t94.a;
    }

    @Override // ki0
    public final String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        ip9.a.getClass();
        return jp9.a(this);
    }
}
