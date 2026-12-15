// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class de6 extends y1 {
    public final ce6 a = new ce6();
    public final int b;
    public boolean c;

    public de6(int i) {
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
    public final cn2 h(ms3 ms3Var) {
        if (ms3Var.h) {
            if (((up6) this.a.c) == null) {
                return null;
            }
            rl0 e = ms3Var.h().e();
            this.c = (e instanceof r68) || (e instanceof ce6);
            return cn2.a(ms3Var.e);
        }
        int i = ms3Var.g;
        int i2 = this.b;
        if (i >= i2) {
            return new cn2(-1, ms3Var.c + i2, false);
        }
        return null;
    }
}
