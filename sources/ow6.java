// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ow6 extends gy6 {
    public final String a;
    public final nw6 b;

    public ow6(String str, nw6 nw6Var) {
        this.a = str;
        this.b = nw6Var;
    }

    @Override // gy6
    public final void f(int i) {
        nw6 nw6Var;
        String str = this.a;
        if (str == null || (nw6Var = this.b) == null) {
            return;
        }
        nw6Var.q(i, str);
    }

    @Override // gy6
    public final void i(int i) {
        nw6 nw6Var;
        String str = this.a;
        if (str == null || (nw6Var = this.b) == null) {
            return;
        }
        nw6Var.r(i, str);
    }
}
