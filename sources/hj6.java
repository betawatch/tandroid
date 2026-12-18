// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class hj6 extends x1 {
    public final gj6 a = new gj6();
    public final int b;
    public boolean c;

    public hj6(int i) {
        this.b = i;
    }

    @Override // x1
    public final boolean b(hm0 hm0Var) {
        if (!this.c) {
            return true;
        }
        return true;
    }

    @Override // x1
    public final hm0 e() {
        return this.a;
    }

    @Override // x1
    public final boolean f() {
        return true;
    }

    @Override // x1
    public final fo2 h(bv3 bv3Var) {
        if (bv3Var.h) {
            if (((bv6) this.a.c) == null) {
                return null;
            }
            hm0 e = bv3Var.h().e();
            this.c = (e instanceof fd8) || (e instanceof gj6);
            return fo2.a(bv3Var.e);
        }
        int i = bv3Var.g;
        int i2 = this.b;
        if (i >= i2) {
            return new fo2(-1, bv3Var.c + i2, false);
        }
        return null;
    }
}
