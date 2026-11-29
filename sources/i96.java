// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class i96 extends y1 {
    public final h96 a = new h96();
    public final int b;
    public boolean c;

    public i96(int i) {
        this.b = i;
    }

    @Override // y1
    public final boolean b(hl0 hl0Var) {
        if (!this.c) {
            return true;
        }
        return true;
    }

    @Override // y1
    public final hl0 e() {
        return this.a;
    }

    @Override // y1
    public final boolean f() {
        return true;
    }

    @Override // y1
    public final xl2 h(tq3 tq3Var) {
        if (tq3Var.h) {
            if (((yk6) this.a.c) == null) {
                return null;
            }
            hl0 e = tq3Var.h().e();
            this.c = (e instanceof j08) || (e instanceof h96);
            return xl2.a(tq3Var.e);
        }
        int i = tq3Var.g;
        int i2 = this.b;
        if (i >= i2) {
            return new xl2(-1, tq3Var.c + i2, false);
        }
        return null;
    }
}
