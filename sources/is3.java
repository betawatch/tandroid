// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class is3 extends y1 {
    public final /* synthetic */ byte a;
    public final rl0 b;

    public is3(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new mxb();
                break;
            default:
                this.b = new hs3();
                break;
        }
    }

    @Override // y1
    public final void a(CharSequence charSequence) {
        byte b = this.a;
    }

    @Override // y1
    public final boolean b(rl0 rl0Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.b(rl0Var);
        }
    }

    @Override // y1
    public final rl0 e() {
        byte b = this.a;
        rl0 rl0Var = this.b;
        switch (b) {
            case 0:
                return (hs3) rl0Var;
            default:
                return (mxb) rl0Var;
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
    public final cn2 h(ls3 ls3Var) {
        switch (this.a) {
            case 0:
                return cn2.a(ls3Var.b);
            default:
                return null;
        }
    }

    private final void i(CharSequence charSequence) {
    }
}
