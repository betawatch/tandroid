// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class qk6 extends x1 {
    public final pk6 a = new pk6();
    public final int b;
    public boolean c;

    public qk6(int i) {
        this.b = i;
    }

    @Override // x1
    public final boolean b(in0 in0Var) {
        if (!this.c) {
            return true;
        }
        return true;
    }

    @Override // x1
    public final in0 e() {
        return this.a;
    }

    @Override // x1
    public final boolean f() {
        return true;
    }

    @Override // x1
    public final hp2 h(iw3 iw3Var) {
        if (iw3Var.h) {
            if (((lw6) this.a.c) == null) {
                return null;
            }
            in0 e = iw3Var.h().e();
            this.c = (e instanceof ue8) || (e instanceof pk6);
            return hp2.a(iw3Var.e);
        }
        int i = iw3Var.g;
        int i2 = this.b;
        if (i >= i2) {
            return new hp2(-1, iw3Var.c + i2, false);
        }
        return null;
    }
}
