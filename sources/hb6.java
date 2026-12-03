// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class hb6 extends y1 {
    public final gb6 a = new gb6();
    public final int b;
    public boolean c;

    public hb6(int i) {
        this.b = i;
    }

    @Override // y1
    public final boolean b(el0 el0Var) {
        if (!this.c) {
            return true;
        }
        return true;
    }

    @Override // y1
    public final el0 e() {
        return this.a;
    }

    @Override // y1
    public final boolean f() {
        return true;
    }

    @Override // y1
    public final hm2 h(nr3 nr3Var) {
        if (nr3Var.h) {
            if (((xm6) this.a.c) == null) {
                return null;
            }
            el0 e = nr3Var.h().e();
            this.c = (e instanceof y28) || (e instanceof gb6);
            return hm2.a(nr3Var.e);
        }
        int i = nr3Var.g;
        int i2 = this.b;
        if (i >= i2) {
            return new hm2(-1, nr3Var.c + i2, false);
        }
        return null;
    }
}
