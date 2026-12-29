// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class lqb extends xy2 implements vx4 {
    private final int arity;

    public lqb(int i, wy2 wy2Var) {
        super(wy2Var);
        this.arity = i;
    }

    @Override // vx4
    public int getArity() {
        return this.arity;
    }

    @Override // oh0
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        pi9.a.getClass();
        return qi9.a(this);
    }
}
