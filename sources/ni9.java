// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class ni9 extends ih0 implements fv4 {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public ni9(int i, hx2 hx2Var) {
        super(hx2Var);
        if (hx2Var == null || hx2Var.getContext() == c44.a) {
            this.a = i;
        } else {
            qf6.j("Coroutines with restricted suspension must have EmptyCoroutineContext");
            throw null;
        }
    }

    @Override // fv4
    public final int getArity() {
        return this.a;
    }

    @Override // hx2
    public final ux2 getContext() {
        return c44.a;
    }

    @Override // ih0
    public final String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        fd9.a.getClass();
        return gd9.a(this);
    }
}
