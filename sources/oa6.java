// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
    public final tl2 h(uq3 uq3Var) {
        if (uq3Var.h) {
            if (((fm6) this.a.c) == null) {
                return null;
            }
            sk0 e = uq3Var.h().e();
            this.c = (e instanceof i28) || (e instanceof na6);
            return tl2.a(uq3Var.e);
        }
        int i = uq3Var.g;
        int i2 = this.b;
        if (i >= i2) {
            return new tl2(-1, uq3Var.c + i2, false);
        }
        return null;
    }
}
