// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class c96 extends y1 {
    public final a96 a;
    public boolean b;
    public int c;

    public c96(a96 a96Var) {
        this.a = a96Var;
    }

    @Override // y1
    public final boolean b(hl0 hl0Var) {
        if (!(hl0Var instanceof h96)) {
            return false;
        }
        if (this.b && this.c == 1) {
            this.b = false;
        }
        return true;
    }

    @Override // y1
    public final hl0 e() {
        return this.a;
    }

    @Override // y1
    public final boolean f() {
        return true;
    }

    @Override // y1
    public final xl2 h(tq3 tq3Var) {
        if (tq3Var.h) {
            this.b = true;
            this.c = 0;
        } else if (this.b) {
            this.c++;
        }
        return xl2.a(tq3Var.b);
    }
}
