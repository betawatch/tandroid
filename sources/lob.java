// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class lob extends hz2 implements dw4 {
    private final int arity;

    public lob(int i, gz2 gz2Var) {
        super(gz2Var);
        this.arity = i;
    }

    @Override // dw4
    public int getArity() {
        return this.arity;
    }

    @Override // yg0
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        vg9.a.getClass();
        return wg9.a(this);
    }
}
