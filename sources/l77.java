// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class l77 extends d97 {
    public final String a;
    public final k77 b;

    public l77(String str, k77 k77Var) {
        this.a = str;
        this.b = k77Var;
    }

    @Override // d97
    public final void f(int i) {
        k77 k77Var;
        String str = this.a;
        if (str == null || (k77Var = this.b) == null) {
            return;
        }
        k77Var.q(i, str);
    }

    @Override // d97
    public final void i(int i) {
        k77 k77Var;
        String str = this.a;
        if (str == null || (k77Var = this.b) == null) {
            return;
        }
        k77Var.r(i, str);
    }
}
