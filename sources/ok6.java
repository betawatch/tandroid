// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ok6 extends x1 {
    public final nk6 a = new nk6();
    public final int b;
    public boolean c;

    public ok6(int i) {
        this.b = i;
    }

    @Override // x1
    public final boolean b(hn0 hn0Var) {
        if (!this.c) {
            return true;
        }
        return true;
    }

    @Override // x1
    public final hn0 e() {
        return this.a;
    }

    @Override // x1
    public final boolean f() {
        return true;
    }

    @Override // x1
    public final fp2 h(gw3 gw3Var) {
        if (gw3Var.h) {
            if (((iw6) this.a.c) == null) {
                return null;
            }
            hn0 e = gw3Var.h().e();
            this.c = (e instanceof ud8) || (e instanceof nk6);
            return fp2.a(gw3Var.e);
        }
        int i = gw3Var.g;
        int i2 = this.b;
        if (i >= i2) {
            return new fp2(-1, gw3Var.c + i2, false);
        }
        return null;
    }
}
