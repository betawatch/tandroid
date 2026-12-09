// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class a07 extends t17 {
    public final String a;
    public final zz6 b;

    public a07(String str, zz6 zz6Var) {
        this.a = str;
        this.b = zz6Var;
    }

    @Override // t17
    public final void f(int i) {
        zz6 zz6Var;
        String str = this.a;
        if (str == null || (zz6Var = this.b) == null) {
            return;
        }
        zz6Var.q(i, str);
    }

    @Override // t17
    public final void i(int i) {
        zz6 zz6Var;
        String str = this.a;
        if (str == null || (zz6Var = this.b) == null) {
            return;
        }
        zz6Var.r(i, str);
    }
}
