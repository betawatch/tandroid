// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class fe6 extends x1 {
    public final ee6 a = new ee6();
    public final int b;
    public boolean c;

    public fe6(int i) {
        this.b = i;
    }

    @Override // x1
    public final boolean b(im0 im0Var) {
        if (!this.c) {
            return true;
        }
        return true;
    }

    @Override // x1
    public final im0 e() {
        return this.a;
    }

    @Override // x1
    public final boolean f() {
        return true;
    }

    @Override // x1
    public final km2 h(bt3 bt3Var) {
        if (bt3Var.h) {
            if (((wp6) this.a.c) == null) {
                return null;
            }
            im0 e = bt3Var.h().e();
            this.c = (e instanceof v68) || (e instanceof ee6);
            return km2.a(bt3Var.e);
        }
        int i = bt3Var.g;
        int i2 = this.b;
        if (i >= i2) {
            return new km2(-1, bt3Var.c + i2, false);
        }
        return null;
    }
}
