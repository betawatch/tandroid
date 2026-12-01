// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class oa6 extends y1 {
    public final na6 a = new na6();
    public final int b;
    public boolean c;

    public oa6(int i) {
        this.b = i;
    }

    @Override // y1
    public final boolean b(sk0 sk0Var) {
        if (!this.c) {
            return true;
        }
        return true;
    }

    @Override // y1
    public final sk0 e() {
        return this.a;
    }

    @Override // y1
    public final boolean f() {
        return true;
    }

    @Override // y1
    public final tl2 h(tq3 tq3Var) {
        if (tq3Var.h) {
            if (((em6) this.a.c) == null) {
                return null;
            }
            sk0 e = tq3Var.h().e();
            this.c = (e instanceof j28) || (e instanceof na6);
            return tl2.a(tq3Var.e);
        }
        int i = tq3Var.g;
        int i2 = this.b;
        if (i >= i2) {
            return new tl2(-1, tq3Var.c + i2, false);
        }
        return null;
    }
}
