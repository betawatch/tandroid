// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
