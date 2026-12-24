// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
