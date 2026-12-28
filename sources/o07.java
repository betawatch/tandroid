// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class o07 extends f27 {
    public final String a;
    public final n07 b;

    public o07(String str, n07 n07Var) {
        this.a = str;
        this.b = n07Var;
    }

    @Override // f27
    public final void f(int i) {
        n07 n07Var;
        String str = this.a;
        if (str == null || (n07Var = this.b) == null) {
            return;
        }
        n07Var.q(i, str);
    }

    @Override // f27
    public final void i(int i) {
        n07 n07Var;
        String str = this.a;
        if (str == null || (n07Var = this.b) == null) {
            return;
        }
        n07Var.r(i, str);
    }
}
