// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class be6 extends y1 {
    public final ae6 a = new ae6();
    public final int b;
    public boolean c;

    public be6(int i) {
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
            if (((sp6) this.a.c) == null) {
                return null;
            }
            rl0 e = ms3Var.h().e();
            this.c = (e instanceof p68) || (e instanceof ae6);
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
