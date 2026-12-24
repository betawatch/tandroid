// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class i0c extends y13 implements a25 {
    private final int arity;

    public i0c(int i, x13 x13Var) {
        super(x13Var);
        this.arity = i;
    }

    @Override // a25
    public int getArity() {
        return this.arity;
    }

    @Override // ki0
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        iq9.a.getClass();
        return jq9.a(this);
    }
}
