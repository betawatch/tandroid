// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class pq3 extends y1 {
    public final /* synthetic */ byte a;
    public final sk0 b;

    public pq3(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new nsb();
                break;
            default:
                this.b = new oq3();
                break;
        }
    }

    @Override // y1
    public final void a(CharSequence charSequence) {
        byte b = this.a;
    }

    @Override // y1
    public final boolean b(sk0 sk0Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.b(sk0Var);
        }
    }

    @Override // y1
    public final sk0 e() {
        byte b = this.a;
        sk0 sk0Var = this.b;
        switch (b) {
            case 0:
                return (oq3) sk0Var;
            default:
                return (nsb) sk0Var;
        }
    }

    @Override // y1
    public final boolean f() {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.f();
        }
    }

    @Override // y1
    public final tl2 h(tq3 tq3Var) {
        switch (this.a) {
            case 0:
                return tl2.a(tq3Var.b);
            default:
                return null;
        }
    }

    private final void i(CharSequence charSequence) {
    }
}
