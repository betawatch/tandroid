// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ue0 extends ws5 {
    public final /* synthetic */ byte e;

    @Override // ws5
    public final fm6 b() {
        switch (this.e) {
            case 0:
                int i = this.d + 1;
                this.d = i;
                mo6 mo6Var = this.a;
                mo6Var.g = i;
                if (mo6Var.d() != '[') {
                    return null;
                }
                this.d++;
                tpb e = e("![");
                mo6 mo6Var2 = this.a;
                mz0 mz0Var = mo6Var2.i;
                mz0 mz0Var2 = new mz0(e, i, mz0Var, mo6Var2.h, true);
                if (mz0Var != null) {
                    mz0Var.d = true;
                }
                mo6Var2.i = mz0Var2;
                return e;
            default:
                int i2 = this.d;
                this.d = i2 + 1;
                tpb e2 = e("[");
                mo6 mo6Var3 = this.a;
                mz0 mz0Var3 = mo6Var3.i;
                mz0 mz0Var4 = new mz0(e2, i2, mz0Var3, mo6Var3.h, false);
                if (mz0Var3 != null) {
                    mz0Var3.d = true;
                }
                mo6Var3.i = mz0Var4;
                return e2;
        }
    }

    @Override // ws5
    public final char c() {
        switch (this.e) {
            case 0:
                return '!';
            default:
                return '[';
        }
    }
}
