// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class lr3 extends y1 {
    public final /* synthetic */ byte a;
    public final fl0 b;

    public lr3(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new uub();
                break;
            default:
                this.b = new kr3();
                break;
        }
    }

    @Override // y1
    public final void a(CharSequence charSequence) {
        byte b = this.a;
    }

    @Override // y1
    public final boolean b(fl0 fl0Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.b(fl0Var);
        }
    }

    @Override // y1
    public final fl0 e() {
        byte b = this.a;
        fl0 fl0Var = this.b;
        switch (b) {
            case 0:
                return (kr3) fl0Var;
            default:
                return (uub) fl0Var;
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
    public final hm2 h(pr3 pr3Var) {
        switch (this.a) {
            case 0:
                return hm2.a(pr3Var.b);
            default:
                return null;
        }
    }

    private final void i(CharSequence charSequence) {
    }
}
