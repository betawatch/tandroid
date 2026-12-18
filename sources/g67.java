// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class g67 extends z77 {
    public final String a;
    public final f67 b;

    public g67(String str, f67 f67Var) {
        this.a = str;
        this.b = f67Var;
    }

    @Override // z77
    public final void f(int i) {
        f67 f67Var;
        String str = this.a;
        if (str == null || (f67Var = this.b) == null) {
            return;
        }
        f67Var.q(i, str);
    }

    @Override // z77
    public final void i(int i) {
        f67 f67Var;
        String str = this.a;
        if (str == null || (f67Var = this.b) == null) {
            return;
        }
        f67Var.r(i, str);
    }
}
