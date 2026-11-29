// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class qq3 extends y1 {
    public final /* synthetic */ byte a;
    public final hl0 b;

    public qq3(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new jqb();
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
    public final boolean b(hl0 hl0Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.b(hl0Var);
        }
    }

    @Override // y1
    public final hl0 e() {
        byte b = this.a;
        hl0 hl0Var = this.b;
        switch (b) {
            case 0:
                return (pq3) hl0Var;
            default:
                return (jqb) hl0Var;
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
    public final xl2 h(tq3 tq3Var) {
        switch (this.a) {
            case 0:
                return xl2.a(tq3Var.b);
            default:
                return null;
        }
    }

    private final void i(CharSequence charSequence) {
    }
}
