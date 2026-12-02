// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ue0 extends vs5 {
    public final /* synthetic */ byte e;

    @Override // vs5
    public final em6 b() {
        switch (this.e) {
            case 0:
                int i = this.d + 1;
                this.d = i;
                lo6 lo6Var = this.a;
                lo6Var.g = i;
                if (lo6Var.d() != '[') {
                    return null;
                }
                this.d++;
                vpb e = e("![");
                lo6 lo6Var2 = this.a;
                mz0 mz0Var = lo6Var2.i;
                mz0 mz0Var2 = new mz0(e, i, mz0Var, lo6Var2.h, true);
                if (mz0Var != null) {
                    mz0Var.d = true;
                }
                lo6Var2.i = mz0Var2;
                return e;
            default:
                int i2 = this.d;
                this.d = i2 + 1;
                vpb e2 = e("[");
                lo6 lo6Var3 = this.a;
                mz0 mz0Var3 = lo6Var3.i;
                mz0 mz0Var4 = new mz0(e2, i2, mz0Var3, lo6Var3.h, false);
                if (mz0Var3 != null) {
                    mz0Var3.d = true;
                }
                lo6Var3.i = mz0Var4;
                return e2;
        }
    }

    @Override // vs5
    public final char c() {
        switch (this.e) {
            case 0:
                return '!';
            default:
                return '[';
        }
    }
}
