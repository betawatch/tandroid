// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class tb6 extends y1 {
    public final sb6 a = new sb6();
    public final int b;
    public boolean c;

    public tb6(int i) {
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
    public final hm2 h(pr3 pr3Var) {
        if (pr3Var.h) {
            if (((jn6) this.a.c) == null) {
                return null;
            }
            fl0 e = pr3Var.h().e();
            this.c = (e instanceof h48) || (e instanceof sb6);
            return hm2.a(pr3Var.e);
        }
        int i = pr3Var.g;
        int i2 = this.b;
        if (i >= i2) {
            return new hm2(-1, pr3Var.c + i2, false);
        }
        return null;
    }
}
