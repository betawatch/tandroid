// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class tf0 extends iw5 {
    public final /* synthetic */ byte e;

    @Override // iw5
    public final up6 b() {
        switch (this.e) {
            case 0:
                int i = this.d + 1;
                this.d = i;
                bs6 bs6Var = this.a;
                bs6Var.g = i;
                if (bs6Var.d() != '[') {
                    return null;
                }
                this.d++;
                yub e = e("![");
                bs6 bs6Var2 = this.a;
                j01 j01Var = bs6Var2.i;
                j01 j01Var2 = new j01(e, i, j01Var, bs6Var2.h, true);
                if (j01Var != null) {
                    j01Var.d = true;
                }
                bs6Var2.i = j01Var2;
                return e;
            default:
                int i2 = this.d;
                this.d = i2 + 1;
                yub e2 = e("[");
                bs6 bs6Var3 = this.a;
                j01 j01Var3 = bs6Var3.i;
                j01 j01Var4 = new j01(e2, i2, j01Var3, bs6Var3.h, false);
                if (j01Var3 != null) {
                    j01Var3.d = true;
                }
                bs6Var3.i = j01Var4;
                return e2;
        }
    }

    @Override // iw5
    public final char c() {
        switch (this.e) {
            case 0:
                return '!';
            default:
                return '[';
        }
    }
}
