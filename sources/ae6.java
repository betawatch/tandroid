// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ae6 extends y1 {
    public final zd6 a = new zd6();
    public final int b;
    public boolean c;

    public ae6(int i) {
        this.b = i;
    }

    @Override // y1
    public final boolean b(rl0 rl0Var) {
        if (!this.c) {
            return true;
        }
        return true;
    }

    @Override // y1
    public final rl0 e() {
        return this.a;
    }

    @Override // y1
    public final boolean f() {
        return true;
    }

    @Override // y1
    public final cn2 h(ls3 ls3Var) {
        if (ls3Var.h) {
            if (((rp6) this.a.c) == null) {
                return null;
            }
            rl0 e = ls3Var.h().e();
            this.c = (e instanceof o68) || (e instanceof zd6);
            return cn2.a(ls3Var.e);
        }
        int i = ls3Var.g;
        int i2 = this.b;
        if (i >= i2) {
            return new cn2(-1, ls3Var.c + i2, false);
        }
        return null;
    }
}
