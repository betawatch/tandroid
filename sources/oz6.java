// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class oz6 extends h17 {
    public final String a;
    public final nz6 b;

    public oz6(String str, nz6 nz6Var) {
        this.a = str;
        this.b = nz6Var;
    }

    @Override // h17
    public final void f(int i) {
        nz6 nz6Var;
        String str = this.a;
        if (str == null || (nz6Var = this.b) == null) {
            return;
        }
        nz6Var.q(i, str);
    }

    @Override // h17
    public final void i(int i) {
        nz6 nz6Var;
        String str = this.a;
        if (str == null || (nz6Var = this.b) == null) {
            return;
        }
        nz6Var.r(i, str);
    }
}
