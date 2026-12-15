// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class fqb extends rz2 implements tw4 {
    private final int arity;

    public fqb(int i, qz2 qz2Var) {
        super(qz2Var);
        this.arity = i;
    }

    @Override // tw4
    public int getArity() {
        return this.arity;
    }

    @Override // yg0
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        uh9.a.getClass();
        return vh9.a(this);
    }
}
