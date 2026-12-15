// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class js3 extends y1 {
    public final /* synthetic */ byte a;
    public final rl0 b;

    public js3(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new qxb();
                break;
            default:
                this.b = new is3();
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
                return (is3) rl0Var;
            default:
                return (qxb) rl0Var;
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
    public final cn2 h(ms3 ms3Var) {
        switch (this.a) {
            case 0:
                return cn2.a(ms3Var.b);
            default:
                return null;
        }
    }

    private final void i(CharSequence charSequence) {
    }
}
