// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class qr3 extends y1 {
    public final /* synthetic */ byte a;
    public final ll0 b;

    public qr3(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new bvb();
                break;
            default:
                this.b = new pr3();
                break;
        }
    }

    @Override // y1
    public final void a(CharSequence charSequence) {
        byte b = this.a;
    }

    @Override // y1
    public final boolean b(ll0 ll0Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.b(ll0Var);
        }
    }

    @Override // y1
    public final ll0 e() {
        byte b = this.a;
        ll0 ll0Var = this.b;
        switch (b) {
            case 0:
                return (pr3) ll0Var;
            default:
                return (bvb) ll0Var;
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
    public final lm2 h(tr3 tr3Var) {
        switch (this.a) {
            case 0:
                return lm2.a(tr3Var.b);
            default:
                return null;
        }
    }

    private final void i(CharSequence charSequence) {
    }
}
