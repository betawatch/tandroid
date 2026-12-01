// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class aj9 extends ag0 implements ru4 {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public aj9(int i, dy2 dy2Var) {
        super(dy2Var);
        if (dy2Var == null || dy2Var.getContext() == d44.a) {
            this.a = i;
        } else {
            ue6.j("Coroutines with restricted suspension must have EmptyCoroutineContext");
            throw null;
        }
    }

    @Override // ru4
    public final int getArity() {
        return this.a;
    }

    @Override // dy2
    public final qy2 getContext() {
        return d44.a;
    }

    @Override // ag0
    public final String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        ld9.a.getClass();
        return md9.a(this);
    }
}
