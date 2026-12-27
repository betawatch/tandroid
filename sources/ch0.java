// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ch0 extends c26 {
    public final /* synthetic */ byte e;

    @Override // c26
    public final ew6 b() {
        switch (this.e) {
            case 0:
                int i = this.d + 1;
                this.d = i;
                yy6 yy6Var = this.a;
                yy6Var.g = i;
                if (yy6Var.d() != '[') {
                    return null;
                }
                this.d++;
                fod e = e("![");
                yy6 yy6Var2 = this.a;
                t11 t11Var = yy6Var2.i;
                t11 t11Var2 = new t11(e, i, t11Var, yy6Var2.h, true);
                if (t11Var != null) {
                    t11Var.d = true;
                }
                yy6Var2.i = t11Var2;
                return e;
            default:
                int i2 = this.d;
                this.d = i2 + 1;
                fod e2 = e("[");
                yy6 yy6Var3 = this.a;
                t11 t11Var3 = yy6Var3.i;
                t11 t11Var4 = new t11(e2, i2, t11Var3, yy6Var3.h, false);
                if (t11Var3 != null) {
                    t11Var3.d = true;
                }
                yy6Var3.i = t11Var4;
                return e2;
        }
    }

    @Override // c26
    public final char c() {
        switch (this.e) {
            case 0:
                return '!';
            default:
                return '[';
        }
    }
}
