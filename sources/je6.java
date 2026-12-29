// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class je6 extends x1 {
    public final ie6 a = new ie6();
    public final int b;
    public boolean c;

    public je6(int i) {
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
    public final lm2 h(ct3 ct3Var) {
        if (ct3Var.h) {
            if (((rq6) this.a.c) == null) {
                return null;
            }
            im0 e = ct3Var.h().e();
            this.c = (e instanceof n88) || (e instanceof ie6);
            return lm2.a(ct3Var.e);
        }
        int i = ct3Var.g;
        int i2 = this.b;
        if (i >= i2) {
            return new lm2(-1, ct3Var.c + i2, false);
        }
        return null;
    }
}
