// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class n07 extends f27 {
    public final String a;
    public final m07 b;

    public n07(String str, m07 m07Var) {
        this.a = str;
        this.b = m07Var;
    }

    @Override // f27
    public final void f(int i) {
        m07 m07Var;
        String str = this.a;
        if (str == null || (m07Var = this.b) == null) {
            return;
        }
        m07Var.q(i, str);
    }

    @Override // f27
    public final void i(int i) {
        m07 m07Var;
        String str = this.a;
        if (str == null || (m07Var = this.b) == null) {
            return;
        }
        m07Var.r(i, str);
    }
}
