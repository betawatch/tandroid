// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class ulb extends yy2 implements lv4 {
    private final int arity;

    public ulb(int i, xy2 xy2Var) {
        super(xy2Var);
        this.arity = i;
    }

    @Override // lv4
    public int getArity() {
        return this.arity;
    }

    @Override // og0
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        ce9.a.getClass();
        return de9.a(this);
    }
}
