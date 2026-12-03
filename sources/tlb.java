// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class tlb extends xy2 implements jv4 {
    private final int arity;

    public tlb(int i, wy2 wy2Var) {
        super(wy2Var);
        this.arity = i;
    }

    @Override // jv4
    public int getArity() {
        return this.arity;
    }

    @Override // ng0
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        be9.a.getClass();
        return ce9.a(this);
    }
}
