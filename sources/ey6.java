// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
