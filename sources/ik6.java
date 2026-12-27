// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ik6 extends x1 {
    public final hk6 a = new hk6();
    public final int b;
    public boolean c;

    public ik6(int i) {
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
    public final yo2 h(bw3 bw3Var) {
        if (bw3Var.h) {
            if (((cw6) this.a.c) == null) {
                return null;
            }
            en0 e = bw3Var.h().e();
            this.c = (e instanceof pd8) || (e instanceof hk6);
            return yo2.a(bw3Var.e);
        }
        int i = bw3Var.g;
        int i2 = this.b;
        if (i >= i2) {
            return new yo2(-1, bw3Var.c + i2, false);
        }
        return null;
    }
}
