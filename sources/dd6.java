// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class dd6 extends y1 {
    public final cd6 a = new cd6();
    public final int b;
    public boolean c;

    public dd6(int i) {
        this.b = i;
    }

    @Override // y1
    public final boolean b(ql0 ql0Var) {
        if (!this.c) {
            return true;
        }
        return true;
    }

    @Override // y1
    public final ql0 e() {
        return this.a;
    }

    @Override // y1
    public final boolean f() {
        return true;
    }

    @Override // y1
    public final qm2 h(xr3 xr3Var) {
        if (xr3Var.h) {
            if (((vo6) this.a.c) == null) {
                return null;
            }
            ql0 e = xr3Var.h().e();
            this.c = (e instanceof v58) || (e instanceof cd6);
            return qm2.a(xr3Var.e);
        }
        int i = xr3Var.g;
        int i2 = this.b;
        if (i >= i2) {
            return new qm2(-1, xr3Var.c + i2, false);
        }
        return null;
    }
}
