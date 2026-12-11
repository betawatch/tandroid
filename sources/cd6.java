// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class cd6 extends y1 {
    public final bd6 a = new bd6();
    public final int b;
    public boolean c;

    public cd6(int i) {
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
    public final qm2 h(vr3 vr3Var) {
        if (vr3Var.h) {
            if (((uo6) this.a.c) == null) {
                return null;
            }
            rl0 e = vr3Var.h().e();
            this.c = (e instanceof k58) || (e instanceof bd6);
            return qm2.a(vr3Var.e);
        }
        int i = vr3Var.g;
        int i2 = this.b;
        if (i >= i2) {
            return new qm2(-1, vr3Var.c + i2, false);
        }
        return null;
    }
}
