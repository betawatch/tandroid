// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
