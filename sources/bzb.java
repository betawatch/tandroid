// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class bzb extends w13 implements y15 {
    private final int arity;

    public bzb(int i, v13 v13Var) {
        super(v13Var);
        this.arity = i;
    }

    @Override // y15
    public int getArity() {
        return this.arity;
    }

    @Override // ki0
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        ip9.a.getClass();
        return jp9.a(this);
    }
}
