// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class kr3 extends y1 {
    public final /* synthetic */ byte a;
    public final el0 b;

    public kr3(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new gtb();
                break;
            default:
                this.b = new jr3();
                break;
        }
    }

    @Override // y1
    public final void a(CharSequence charSequence) {
        byte b = this.a;
    }

    @Override // y1
    public final boolean b(el0 el0Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.b(el0Var);
        }
    }

    @Override // y1
    public final el0 e() {
        byte b = this.a;
        el0 el0Var = this.b;
        switch (b) {
            case 0:
                return (jr3) el0Var;
            default:
                return (gtb) el0Var;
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
    public final hm2 h(nr3 nr3Var) {
        switch (this.a) {
            case 0:
                return hm2.a(nr3Var.b);
            default:
                return null;
        }
    }

    private final void i(CharSequence charSequence) {
    }
}
