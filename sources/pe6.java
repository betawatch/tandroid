// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class pe6 extends y1 {
    public final oe6 a = new oe6();
    public final int b;
    public boolean c;

    public pe6(int i) {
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
    public final an2 h(ps3 ps3Var) {
        if (ps3Var.h) {
            if (((jq6) this.a.c) == null) {
                return null;
            }
            ql0 e = ps3Var.h().e();
            this.c = (e instanceof i88) || (e instanceof oe6);
            return an2.a(ps3Var.e);
        }
        int i = ps3Var.g;
        int i2 = this.b;
        if (i >= i2) {
            return new an2(-1, ps3Var.c + i2, false);
        }
        return null;
    }
}
