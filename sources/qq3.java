// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class qq3 extends y1 {
    public final /* synthetic */ byte a;
    public final sk0 b;

    public qq3(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new lsb();
                break;
            default:
                this.b = new pq3();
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
                return (pq3) sk0Var;
            default:
                return (lsb) sk0Var;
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
    public final tl2 h(uq3 uq3Var) {
        switch (this.a) {
            case 0:
                return tl2.a(uq3Var.b);
            default:
                return null;
        }
    }

    private final void i(CharSequence charSequence) {
    }
}
