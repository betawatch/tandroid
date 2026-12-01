// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class lx6 extends dz6 {
    public final String a;
    public final kx6 b;

    public lx6(String str, kx6 kx6Var) {
        this.a = str;
        this.b = kx6Var;
    }

    @Override // dz6
    public final void f(int i) {
        kx6 kx6Var;
        String str = this.a;
        if (str == null || (kx6Var = this.b) == null) {
            return;
        }
        kx6Var.q(i, str);
    }

    @Override // dz6
    public final void i(int i) {
        kx6 kx6Var;
        String str = this.a;
        if (str == null || (kx6Var = this.b) == null) {
            return;
        }
        kx6Var.r(i, str);
    }
}
