// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class lsb extends oz2 implements yw4 {
    private final int arity;

    public lsb(int i, nz2 nz2Var) {
        super(nz2Var);
        this.arity = i;
    }

    @Override // yw4
    public int getArity() {
        return this.arity;
    }

    @Override // yg0
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        pj9.a.getClass();
        return qj9.a(this);
    }
}
