// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class dqb extends rz2 implements rw4 {
    private final int arity;

    public dqb(int i, qz2 qz2Var) {
        super(qz2Var);
        this.arity = i;
    }

    @Override // rw4
    public int getArity() {
        return this.arity;
    }

    @Override // yg0
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        sh9.a.getClass();
        return th9.a(this);
    }
}
