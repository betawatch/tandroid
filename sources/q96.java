// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class q96 extends y1 {
    public final p96 a = new p96();
    public final int b;
    public boolean c;

    public q96(int i) {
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
    public final al2 h(zp3 zp3Var) {
        if (zp3Var.h) {
            if (((hl6) this.a.c) == null) {
                return null;
            }
            hk0 e = zp3Var.h().e();
            this.c = (e instanceof e18) || (e instanceof p96);
            return al2.a(zp3Var.e);
        }
        int i = zp3Var.g;
        int i2 = this.b;
        if (i >= i2) {
            return new al2(-1, zp3Var.c + i2, false);
        }
        return null;
    }
}
