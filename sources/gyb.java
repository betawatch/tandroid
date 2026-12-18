// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class gyb extends w03 implements v05 {
    private final int arity;

    public gyb(int i, v03 v03Var) {
        super(v03Var);
        this.arity = i;
    }

    @Override // v05
    public int getArity() {
        return this.arity;
    }

    @Override // jh0
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        po9.a.getClass();
        return qo9.a(this);
    }
}
