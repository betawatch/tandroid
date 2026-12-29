// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class de6 extends x1 {
    public final be6 a;
    public boolean b;
    public int c;

    public de6(be6 be6Var) {
        this.a = be6Var;
    }

    @Override // x1
    public final boolean b(im0 im0Var) {
        if (!(im0Var instanceof ie6)) {
            return false;
        }
        if (this.b && this.c == 1) {
            this.b = false;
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
            this.b = true;
            this.c = 0;
        } else if (this.b) {
            this.c++;
        }
        return lm2.a(ct3Var.b);
    }
}
