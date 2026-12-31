// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class ajb extends ix2 implements fv4 {
    private final int arity;

    public ajb(int i, hx2 hx2Var) {
        super(hx2Var);
        this.arity = i;
    }

    @Override // fv4
    public int getArity() {
        return this.arity;
    }

    @Override // ih0
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        fd9.a.getClass();
        return gd9.a(this);
    }
}
