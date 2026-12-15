// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class spb extends rz2 implements ow4 {
    private final int arity;

    public spb(int i, qz2 qz2Var) {
        super(qz2Var);
        this.arity = i;
    }

    @Override // ow4
    public int getArity() {
        return this.arity;
    }

    @Override // yg0
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        oh9.a.getClass();
        return ph9.a(this);
    }
}
