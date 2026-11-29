// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class fw6 extends yx6 {
    public final String a;
    public final ew6 b;

    public fw6(String str, ew6 ew6Var) {
        this.a = str;
        this.b = ew6Var;
    }

    @Override // yx6
    public final void f(int i) {
        ew6 ew6Var;
        String str = this.a;
        if (str == null || (ew6Var = this.b) == null) {
            return;
        }
        ew6Var.q(i, str);
    }

    @Override // yx6
    public final void i(int i) {
        ew6 ew6Var;
        String str = this.a;
        if (str == null || (ew6Var = this.b) == null) {
            return;
        }
        ew6Var.r(i, str);
    }
}
