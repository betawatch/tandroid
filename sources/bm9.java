// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class bm9 extends yg0 implements dw4 {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public bm9(int i, gz2 gz2Var) {
        super(gz2Var);
        if (gz2Var == null || gz2Var.getContext() == g54.a) {
            this.a = i;
        } else {
            jh6.j("Coroutines with restricted suspension must have EmptyCoroutineContext");
            throw null;
        }
    }

    @Override // dw4
    public final int getArity() {
        return this.a;
    }

    @Override // gz2
    public final tz2 getContext() {
        return g54.a;
    }

    @Override // yg0
    public final String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        vg9.a.getClass();
        return wg9.a(this);
    }
}
