// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qv6 extends hx6 {
    public final String a;
    public final pv6 b;

    public qv6(String str, pv6 pv6Var) {
        this.a = str;
        this.b = pv6Var;
    }

    @Override // hx6
    public final void f(int i) {
        pv6 pv6Var;
        String str = this.a;
        if (str == null || (pv6Var = this.b) == null) {
            return;
        }
        pv6Var.q(i, str);
    }

    @Override // hx6
    public final void i(int i) {
        pv6 pv6Var;
        String str = this.a;
        if (str == null || (pv6Var = this.b) == null) {
            return;
        }
        pv6Var.r(i, str);
    }
}
