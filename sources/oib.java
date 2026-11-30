// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class oib extends jx2 implements pt4 {
    private final int arity;

    public oib(int i, ix2 ix2Var) {
        super(ix2Var);
        this.arity = i;
    }

    @Override // pt4
    public int getArity() {
        return this.arity;
    }

    @Override // qf0
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        ab9.a.getClass();
        return bb9.a(this);
    }
}
