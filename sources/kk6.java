// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class kk6 extends x1 {
    public final jk6 a = new jk6();
    public final int b;
    public boolean c;

    public kk6(int i) {
        this.b = i;
    }

    @Override // x1
    public final boolean b(en0 en0Var) {
        if (!this.c) {
            return true;
        }
        return true;
    }

    @Override // x1
    public final en0 e() {
        return this.a;
    }

    @Override // x1
    public final boolean f() {
        return true;
    }

    @Override // x1
    public final zo2 h(cw3 cw3Var) {
        if (cw3Var.h) {
            if (((ew6) this.a.c) == null) {
                return null;
            }
            en0 e = cw3Var.h().e();
            this.c = (e instanceof pe8) || (e instanceof jk6);
            return zo2.a(cw3Var.e);
        }
        int i = cw3Var.g;
        int i2 = this.b;
        if (i >= i2) {
            return new zo2(-1, cw3Var.c + i2, false);
        }
        return null;
    }
}
