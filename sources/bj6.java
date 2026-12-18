// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class bj6 extends x1 {
    public final zi6 a;
    public boolean b;
    public int c;

    public bj6(zi6 zi6Var) {
        this.a = zi6Var;
    }

    @Override // x1
    public final boolean b(hm0 hm0Var) {
        if (!(hm0Var instanceof gj6)) {
            return false;
        }
        if (this.b && this.c == 1) {
            this.b = false;
        }
        return true;
    }

    @Override // x1
    public final hm0 e() {
        return this.a;
    }

    @Override // x1
    public final boolean f() {
        return true;
    }

    @Override // x1
    public final fo2 h(bv3 bv3Var) {
        if (bv3Var.h) {
            this.b = true;
            this.c = 0;
        } else if (this.b) {
            this.c++;
        }
        return fo2.a(bv3Var.b);
    }
}
