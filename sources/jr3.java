// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class jr3 extends x1 {
    public final /* synthetic */ byte a;
    public final cm0 b;

    public jr3(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new kue();
                break;
            default:
                this.b = new ir3();
                break;
        }
    }

    @Override // x1
    public final void a(CharSequence charSequence) {
        byte b = this.a;
    }

    @Override // x1
    public final boolean b(cm0 cm0Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.b(cm0Var);
        }
    }

    @Override // x1
    public final cm0 e() {
        byte b = this.a;
        cm0 cm0Var = this.b;
        switch (b) {
            case 0:
                return (ir3) cm0Var;
            default:
                return (kue) cm0Var;
        }
    }

    @Override // x1
    public final boolean f() {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.f();
        }
    }

    @Override // x1
    public final yk2 h(mr3 mr3Var) {
        switch (this.a) {
            case 0:
                return yk2.a(mr3Var.b);
            default:
                return null;
        }
    }

    private final void i(CharSequence charSequence) {
    }
}
