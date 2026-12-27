// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class b0c extends q13 implements u15 {
    private final int arity;

    public b0c(int i, p13 p13Var) {
        super(p13Var);
        this.arity = i;
    }

    @Override // u15
    public int getArity() {
        return this.arity;
    }

    @Override // hi0
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        cq9.a.getClass();
        return dq9.a(this);
    }
}
