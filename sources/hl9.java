// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class hl9 extends tg0 implements yv4 {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public hl9(int i, bz2 bz2Var) {
        super(bz2Var);
        if (bz2Var == null || bz2Var.getContext() == c54.a) {
            this.a = i;
        } else {
            eg6.i("Coroutines with restricted suspension must have EmptyCoroutineContext");
            throw null;
        }
    }

    @Override // yv4
    public final int getArity() {
        return this.a;
    }

    @Override // bz2
    public final oz2 getContext() {
        return c54.a;
    }

    @Override // tg0
    public final String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        rf9.a.getClass();
        return sf9.a(this);
    }
}
