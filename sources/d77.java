// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class d77 extends v87 {
    public final String a;
    public final c77 b;

    public d77(String str, c77 c77Var) {
        this.a = str;
        this.b = c77Var;
    }

    @Override // v87
    public final void f(int i) {
        c77 c77Var;
        String str = this.a;
        if (str == null || (c77Var = this.b) == null) {
            return;
        }
        c77Var.q(i, str);
    }

    @Override // v87
    public final void i(int i) {
        c77 c77Var;
        String str = this.a;
        if (str == null || (c77Var = this.b) == null) {
            return;
        }
        c77Var.r(i, str);
    }
}
