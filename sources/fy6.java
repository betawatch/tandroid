// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class fy6 extends xz6 {
    public final String a;
    public final ey6 b;

    public fy6(String str, ey6 ey6Var) {
        this.a = str;
        this.b = ey6Var;
    }

    @Override // xz6
    public final void f(int i) {
        ey6 ey6Var;
        String str = this.a;
        if (str == null || (ey6Var = this.b) == null) {
            return;
        }
        ey6Var.q(i, str);
    }

    @Override // xz6
    public final void i(int i) {
        ey6 ey6Var;
        String str = this.a;
        if (str == null || (ey6Var = this.b) == null) {
            return;
        }
        ey6Var.r(i, str);
    }
}
