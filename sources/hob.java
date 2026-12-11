// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class hob extends ez2 implements bw4 {
    private final int arity;

    public hob(int i, dz2 dz2Var) {
        super(dz2Var);
        this.arity = i;
    }

    @Override // bw4
    public int getArity() {
        return this.arity;
    }

    @Override // yg0
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        mg9.a.getClass();
        return ng9.a(this);
    }
}
