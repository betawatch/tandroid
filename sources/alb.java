// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class alb extends ey2 implements ru4 {
    private final int arity;

    public alb(int i, dy2 dy2Var) {
        super(dy2Var);
        this.arity = i;
    }

    @Override // ru4
    public int getArity() {
        return this.arity;
    }

    @Override // ag0
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        ld9.a.getClass();
        return md9.a(this);
    }
}
