// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class dw3 extends x1 {
    public final /* synthetic */ byte a;
    public final hn0 b;

    public dw3(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new n6c();
                break;
            default:
                this.b = new cw3();
                break;
        }
    }

    @Override // x1
    public final void a(CharSequence charSequence) {
        byte b = this.a;
    }

    @Override // x1
    public final boolean b(hn0 hn0Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.b(hn0Var);
        }
    }

    @Override // x1
    public final hn0 e() {
        byte b = this.a;
        hn0 hn0Var = this.b;
        switch (b) {
            case 0:
                return (cw3) hn0Var;
            default:
                return (n6c) hn0Var;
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
    public final fp2 h(gw3 gw3Var) {
        switch (this.a) {
            case 0:
                return fp2.a(gw3Var.b);
            default:
                return null;
        }
    }

    private final void i(CharSequence charSequence) {
    }
}
