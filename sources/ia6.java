// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
