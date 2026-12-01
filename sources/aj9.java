// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class aj9 extends ag0 implements qu4 {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public aj9(int i, dy2 dy2Var) {
        super(dy2Var);
        if (dy2Var == null || dy2Var.getContext() == c44.a) {
            this.a = i;
        } else {
            te6.i("Coroutines with restricted suspension must have EmptyCoroutineContext");
            throw null;
        }
    }

    @Override // qu4
    public final int getArity() {
        return this.a;
    }

    @Override // dy2
    public final qy2 getContext() {
        return c44.a;
    }

    @Override // ag0
    public final String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        md9.a.getClass();
        return nd9.a(this);
    }
}
