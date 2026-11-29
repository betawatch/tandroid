// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class kf0 extends rr5 {
    public final /* synthetic */ byte e;

    @Override // rr5
    public final yk6 b() {
        switch (this.e) {
            case 0:
                int i = this.d + 1;
                this.d = i;
                fn6 fn6Var = this.a;
                fn6Var.g = i;
                if (fn6Var.d() != '[') {
                    return null;
                }
                this.d++;
                rnb e = e("![");
                fn6 fn6Var2 = this.a;
                a01 a01Var = fn6Var2.i;
                a01 a01Var2 = new a01(e, i, a01Var, fn6Var2.h, true);
                if (a01Var != null) {
                    a01Var.d = true;
                }
                fn6Var2.i = a01Var2;
                return e;
            default:
                int i2 = this.d;
                this.d = i2 + 1;
                rnb e2 = e("[");
                fn6 fn6Var3 = this.a;
                a01 a01Var3 = fn6Var3.i;
                a01 a01Var4 = new a01(e2, i2, a01Var3, fn6Var3.h, false);
                if (a01Var3 != null) {
                    a01Var3.d = true;
                }
                fn6Var3.i = a01Var4;
                return e2;
        }
    }

    @Override // rr5
    public final char c() {
        switch (this.e) {
            case 0:
                return '!';
            default:
                return '[';
        }
    }
}
