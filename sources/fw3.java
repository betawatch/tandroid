// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class fw3 extends x1 {
    public final /* synthetic */ byte a;
    public final in0 b;

    public fw3(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new u7c();
                break;
            default:
                this.b = new ew3();
                break;
        }
    }

    @Override // x1
    public final void a(CharSequence charSequence) {
        byte b = this.a;
    }

    @Override // x1
    public final boolean b(in0 in0Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.b(in0Var);
        }
    }

    @Override // x1
    public final in0 e() {
        byte b = this.a;
        in0 in0Var = this.b;
        switch (b) {
            case 0:
                return (ew3) in0Var;
            default:
                return (u7c) in0Var;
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
    public final hp2 h(iw3 iw3Var) {
        switch (this.a) {
            case 0:
                return hp2.a(iw3Var.b);
            default:
                return null;
        }
    }

    private final void i(CharSequence charSequence) {
    }
}
