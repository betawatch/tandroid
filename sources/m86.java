// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class m86 extends x1 {
    public final k86 a;
    public boolean b;
    public int c;

    public m86(k86 k86Var) {
        this.a = k86Var;
    }

    @Override // x1
    public final boolean b(zl0 zl0Var) {
        if (!(zl0Var instanceof r86)) {
            return false;
        }
        if (this.b && this.c == 1) {
            this.b = false;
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
            this.b = true;
            this.c = 0;
        } else if (this.b) {
            this.c++;
        }
        return ck2.a(cq3Var.b);
    }
}
