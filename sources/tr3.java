// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class tr3 extends y1 {
    public final /* synthetic */ byte a;
    public final ql0 b;

    public tr3(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new wvb();
                break;
            default:
                this.b = new sr3();
                break;
        }
    }

    @Override // y1
    public final void a(CharSequence charSequence) {
        byte b = this.a;
    }

    @Override // y1
    public final boolean b(ql0 ql0Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.b(ql0Var);
        }
    }

    @Override // y1
    public final ql0 e() {
        byte b = this.a;
        ql0 ql0Var = this.b;
        switch (b) {
            case 0:
                return (sr3) ql0Var;
            default:
                return (wvb) ql0Var;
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
    public final qm2 h(xr3 xr3Var) {
        switch (this.a) {
            case 0:
                return qm2.a(xr3Var.b);
            default:
                return null;
        }
    }

    private final void i(CharSequence charSequence) {
    }
}
