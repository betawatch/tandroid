// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class mx6 extends ez6 {
    public final String a;
    public final lx6 b;

    public mx6(String str, lx6 lx6Var) {
        this.a = str;
        this.b = lx6Var;
    }

    @Override // ez6
    public final void f(int i) {
        lx6 lx6Var;
        String str = this.a;
        if (str == null || (lx6Var = this.b) == null) {
            return;
        }
        lx6Var.q(i, str);
    }

    @Override // ez6
    public final void i(int i) {
        lx6 lx6Var;
        String str = this.a;
        if (str == null || (lx6Var = this.b) == null) {
            return;
        }
        lx6Var.r(i, str);
    }
}
