// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
