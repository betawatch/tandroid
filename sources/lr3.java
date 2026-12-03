// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class lr3 extends y1 {
    public final /* synthetic */ byte a;
    public final fl0 b;

    public lr3(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new gtb();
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
                return (gtb) fl0Var;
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
    public final im2 h(or3 or3Var) {
        switch (this.a) {
            case 0:
                return im2.a(or3Var.b);
            default:
                return null;
        }
    }

    private final void i(CharSequence charSequence) {
    }
}
