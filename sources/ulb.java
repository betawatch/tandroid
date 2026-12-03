// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class ulb extends xy2 implements kv4 {
    private final int arity;

    public ulb(int i, wy2 wy2Var) {
        super(wy2Var);
        this.arity = i;
    }

    @Override // kv4
    public int getArity() {
        return this.arity;
    }

    @Override // ng0
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        ce9.a.getClass();
        return de9.a(this);
    }
}
