// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class s86 extends x1 {
    public final r86 a = new r86();
    public final int b;
    public boolean c;

    public s86(int i) {
        this.b = i;
    }

    @Override // x1
    public final boolean b(zl0 zl0Var) {
        if (!this.c) {
            return true;
        }
        return true;
    }

    @Override // x1
    public final zl0 e() {
        return this.a;
    }

    @Override // x1
    public final boolean f() {
        return true;
    }

    @Override // x1
    public final ck2 h(cq3 cq3Var) {
        if (cq3Var.h) {
            if (((wk6) this.a.c) == null) {
                return null;
            }
            zl0 e = cq3Var.h().e();
            this.c = (e instanceof n18) || (e instanceof r86);
            return ck2.a(cq3Var.e);
        }
        int i = cq3Var.g;
        int i2 = this.b;
        if (i >= i2) {
            return new ck2(-1, cq3Var.c + i2, false);
        }
        return null;
    }
}
