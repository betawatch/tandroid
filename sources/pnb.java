// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class pnb extends cz2 implements yv4 {
    private final int arity;

    public pnb(int i, bz2 bz2Var) {
        super(bz2Var);
        this.arity = i;
    }

    @Override // yv4
    public int getArity() {
        return this.arity;
    }

    @Override // tg0
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        rf9.a.getClass();
        return sf9.a(this);
    }
}
