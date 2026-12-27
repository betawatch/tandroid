// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ch0 extends a26 {
    public final /* synthetic */ byte e;

    @Override // a26
    public final cw6 b() {
        switch (this.e) {
            case 0:
                int i = this.d + 1;
                this.d = i;
                ky6 ky6Var = this.a;
                ky6Var.g = i;
                if (ky6Var.d() != '[') {
                    return null;
                }
                this.d++;
                wmd e = e("![");
                ky6 ky6Var2 = this.a;
                s11 s11Var = ky6Var2.i;
                s11 s11Var2 = new s11(e, i, s11Var, ky6Var2.h, true);
                if (s11Var != null) {
                    s11Var.d = true;
                }
                ky6Var2.i = s11Var2;
                return e;
            default:
                int i2 = this.d;
                this.d = i2 + 1;
                wmd e2 = e("[");
                ky6 ky6Var3 = this.a;
                s11 s11Var3 = ky6Var3.i;
                s11 s11Var4 = new s11(e2, i2, s11Var3, ky6Var3.h, false);
                if (s11Var3 != null) {
                    s11Var3.d = true;
                }
                ky6Var3.i = s11Var4;
                return e2;
        }
    }

    @Override // a26
    public final char c() {
        switch (this.e) {
            case 0:
                return '!';
            default:
                return '[';
        }
    }
}
