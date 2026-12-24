// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ms3 extends y1 {
    public final /* synthetic */ byte a;
    public final ql0 b;

    public ms3(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new xzb();
                break;
            default:
                this.b = new ls3();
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
                return (ls3) ql0Var;
            default:
                return (xzb) ql0Var;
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
    public final an2 h(ps3 ps3Var) {
        switch (this.a) {
            case 0:
                return an2.a(ps3Var.b);
            default:
                return null;
        }
    }

    private final void i(CharSequence charSequence) {
    }
}
