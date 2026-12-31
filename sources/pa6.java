// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class pa6 extends x1 {
    public final na6 a;
    public boolean b;
    public int c;

    public pa6(na6 na6Var) {
        this.a = na6Var;
    }

    @Override // x1
    public final boolean b(cm0 cm0Var) {
        if (!(cm0Var instanceof ua6)) {
            return false;
        }
        if (this.b && this.c == 1) {
            this.b = false;
        }
        return true;
    }

    @Override // x1
    public final cm0 e() {
        return this.a;
    }

    @Override // x1
    public final boolean f() {
        return true;
    }

    @Override // x1
    public final yk2 h(mr3 mr3Var) {
        if (mr3Var.h) {
            this.b = true;
            this.c = 0;
        } else if (this.b) {
            this.c++;
        }
        return yk2.a(mr3Var.b);
    }
}
