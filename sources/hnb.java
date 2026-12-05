// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class hnb extends xy2 implements tv4 {
    private final int arity;

    public hnb(int i, wy2 wy2Var) {
        super(wy2Var);
        this.arity = i;
    }

    @Override // tv4
    public int getArity() {
        return this.arity;
    }

    @Override // og0
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        hf9.a.getClass();
        return if9.a(this);
    }
}
