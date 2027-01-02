// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class aq3 extends x1 {
    public final /* synthetic */ byte a;
    public final zl0 b;

    public aq3(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new oue();
                break;
            default:
                this.b = new zp3();
                break;
        }
    }

    @Override // x1
    public final void a(CharSequence charSequence) {
        byte b = this.a;
    }

    @Override // x1
    public final boolean b(zl0 zl0Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.b(zl0Var);
        }
    }

    @Override // x1
    public final zl0 e() {
        byte b = this.a;
        zl0 zl0Var = this.b;
        switch (b) {
            case 0:
                return (zp3) zl0Var;
            default:
                return (oue) zl0Var;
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
    public final ck2 h(cq3 cq3Var) {
        switch (this.a) {
            case 0:
                return ck2.a(cq3Var.b);
            default:
                return null;
        }
    }

    private final void i(CharSequence charSequence) {
    }
}
