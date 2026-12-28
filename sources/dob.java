// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class dob extends vy2 implements ux4 {
    private final int arity;

    public dob(int i, uy2 uy2Var) {
        super(uy2Var);
        this.arity = i;
    }

    @Override // ux4
    public int getArity() {
        return this.arity;
    }

    @Override // oh0
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        xg9.a.getClass();
        return yg9.a(this);
    }
}
