// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
