// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class hf0 extends qt5 {
    public final /* synthetic */ byte e;

    @Override // qt5
    public final ym6 b() {
        switch (this.e) {
            case 0:
                int i = this.d + 1;
                this.d = i;
                fp6 fp6Var = this.a;
                fp6Var.g = i;
                if (fp6Var.d() != '[') {
                    return null;
                }
                this.d++;
                oqb e = e("![");
                fp6 fp6Var2 = this.a;
                yz0 yz0Var = fp6Var2.i;
                yz0 yz0Var2 = new yz0(e, i, yz0Var, fp6Var2.h, true);
                if (yz0Var != null) {
                    yz0Var.d = true;
                }
                fp6Var2.i = yz0Var2;
                return e;
            default:
                int i2 = this.d;
                this.d = i2 + 1;
                oqb e2 = e("[");
                fp6 fp6Var3 = this.a;
                yz0 yz0Var3 = fp6Var3.i;
                yz0 yz0Var4 = new yz0(e2, i2, yz0Var3, fp6Var3.h, false);
                if (yz0Var3 != null) {
                    yz0Var3.d = true;
                }
                fp6Var3.i = yz0Var4;
                return e2;
        }
    }

    @Override // qt5
    public final char c() {
        switch (this.e) {
            case 0:
                return '!';
            default:
                return '[';
        }
    }
}
