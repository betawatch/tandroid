// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class p07 extends h27 {
    public final String a;
    public final o07 b;

    public p07(String str, o07 o07Var) {
        this.a = str;
        this.b = o07Var;
    }

    @Override // h27
    public final void f(int i) {
        o07 o07Var;
        String str = this.a;
        if (str == null || (o07Var = this.b) == null) {
            return;
        }
        o07Var.q(i, str);
    }

    @Override // h27
    public final void i(int i) {
        o07 o07Var;
        String str = this.a;
        if (str == null || (o07Var = this.b) == null) {
            return;
        }
        o07Var.r(i, str);
    }
}
