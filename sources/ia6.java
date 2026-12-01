// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ia6 extends y1 {
    public final ga6 a;
    public boolean b;
    public int c;

    public ia6(ga6 ga6Var) {
        this.a = ga6Var;
    }

    @Override // y1
    public final boolean b(sk0 sk0Var) {
        if (!(sk0Var instanceof na6)) {
            return false;
        }
        if (this.b && this.c == 1) {
            this.b = false;
        }
        return true;
    }

    @Override // y1
    public final sk0 e() {
        return this.a;
    }

    @Override // y1
    public final boolean f() {
        return true;
    }

    @Override // y1
    public final tl2 h(tq3 tq3Var) {
        if (tq3Var.h) {
            this.b = true;
            this.c = 0;
        } else if (this.b) {
            this.c++;
        }
        return tl2.a(tq3Var.b);
    }
}
