// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class blb extends ey2 implements qu4 {
    private final int arity;

    public blb(int i, dy2 dy2Var) {
        super(dy2Var);
        this.arity = i;
    }

    @Override // qu4
    public int getArity() {
        return this.arity;
    }

    @Override // ag0
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        md9.a.getClass();
        return nd9.a(this);
    }
}
