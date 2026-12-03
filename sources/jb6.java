// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class jb6 extends y1 {
    public final ib6 a = new ib6();
    public final int b;
    public boolean c;

    public jb6(int i) {
        this.b = i;
    }

    @Override // y1
    public final boolean b(fl0 fl0Var) {
        if (!this.c) {
            return true;
        }
        return true;
    }

    @Override // y1
    public final fl0 e() {
        return this.a;
    }

    @Override // y1
    public final boolean f() {
        return true;
    }

    @Override // y1
    public final im2 h(or3 or3Var) {
        if (or3Var.h) {
            if (((zm6) this.a.c) == null) {
                return null;
            }
            fl0 e = or3Var.h().e();
            this.c = (e instanceof z28) || (e instanceof ib6);
            return im2.a(or3Var.e);
        }
        int i = or3Var.g;
        int i2 = this.b;
        if (i >= i2) {
            return new im2(-1, or3Var.c + i2, false);
        }
        return null;
    }
}
