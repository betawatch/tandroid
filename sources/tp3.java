// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class tp3 extends y1 {
    public final /* synthetic */ byte a;
    public final hk0 b;

    public tp3(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new ypb();
                break;
            default:
                this.b = new sp3();
                break;
        }
    }

    @Override // y1
    public final void a(CharSequence charSequence) {
        byte b = this.a;
    }

    @Override // y1
    public final boolean b(hk0 hk0Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.b(hk0Var);
        }
    }

    @Override // y1
    public final hk0 e() {
        byte b = this.a;
        hk0 hk0Var = this.b;
        switch (b) {
            case 0:
                return (sp3) hk0Var;
            default:
                return (ypb) hk0Var;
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
    public final zk2 h(wp3 wp3Var) {
        switch (this.a) {
            case 0:
                return zk2.a(wp3Var.b);
            default:
                return null;
        }
    }

    private final void i(CharSequence charSequence) {
    }
}
