// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ey6 extends xz6 {
    public final String a;
    public final dy6 b;

    public ey6(String str, dy6 dy6Var) {
        this.a = str;
        this.b = dy6Var;
    }

    @Override // xz6
    public final void f(int i) {
        dy6 dy6Var;
        String str = this.a;
        if (str == null || (dy6Var = this.b) == null) {
            return;
        }
        dy6Var.q(i, str);
    }

    @Override // xz6
    public final void i(int i) {
        dy6 dy6Var;
        String str = this.a;
        if (str == null || (dy6Var = this.b) == null) {
            return;
        }
        dy6Var.r(i, str);
    }
}
