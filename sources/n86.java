// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class n86 extends y1 {
    public final m86 a = new m86();
    public final int b;
    public boolean c;

    public n86(int i) {
        this.b = i;
    }

    @Override // y1
    public final boolean b(hk0 hk0Var) {
        if (!this.c) {
            return true;
        }
        return true;
    }

    @Override // y1
    public final hk0 e() {
        return this.a;
    }

    @Override // y1
    public final boolean f() {
        return true;
    }

    @Override // y1
    public final zk2 h(wp3 wp3Var) {
        if (wp3Var.h) {
            if (((dk6) this.a.c) == null) {
                return null;
            }
            hk0 e = wp3Var.h().e();
            this.c = (e instanceof xz7) || (e instanceof m86);
            return zk2.a(wp3Var.e);
        }
        int i = wp3Var.g;
        int i2 = this.b;
        if (i >= i2) {
            return new zk2(-1, wp3Var.c + i2, false);
        }
        return null;
    }
}
