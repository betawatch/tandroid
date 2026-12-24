// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class r17 extends k37 {
    public final String a;
    public final q17 b;

    public r17(String str, q17 q17Var) {
        this.a = str;
        this.b = q17Var;
    }

    @Override // k37
    public final void f(int i) {
        q17 q17Var;
        String str = this.a;
        if (str == null || (q17Var = this.b) == null) {
            return;
        }
        q17Var.q(i, str);
    }

    @Override // k37
    public final void i(int i) {
        q17 q17Var;
        String str = this.a;
        if (str == null || (q17Var = this.b) == null) {
            return;
        }
        q17Var.r(i, str);
    }
}
