// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class gs5 extends v2 {
    public final is5 d;

    public gs5(is5 is5Var, int i) {
        super(is5Var.size(), i);
        this.d = is5Var;
    }

    @Override // v2
    public final Object a(int i) {
        return this.d.get(i);
    }
}
