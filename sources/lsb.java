// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
