// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class qj9 extends ng0 implements kv4 {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public qj9(int i, wy2 wy2Var) {
        super(wy2Var);
        if (wy2Var == null || wy2Var.getContext() == x44.a) {
            this.a = i;
        } else {
            of6.i("Coroutines with restricted suspension must have EmptyCoroutineContext");
            throw null;
        }
    }

    @Override // kv4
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
        ce9.a.getClass();
        return de9.a(this);
    }
}
