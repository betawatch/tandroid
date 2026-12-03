// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class dy6 extends wz6 {
    public final String a;
    public final cy6 b;

    public dy6(String str, cy6 cy6Var) {
        this.a = str;
        this.b = cy6Var;
    }

    @Override // wz6
    public final void f(int i) {
        cy6 cy6Var;
        String str = this.a;
        if (str == null || (cy6Var = this.b) == null) {
            return;
        }
        cy6Var.q(i, str);
    }

    @Override // wz6
    public final void i(int i) {
        cy6 cy6Var;
        String str = this.a;
        if (str == null || (cy6Var = this.b) == null) {
            return;
        }
        cy6Var.r(i, str);
    }
}
