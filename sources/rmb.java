// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rmb implements spa, z94 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vmb b;

    public /* synthetic */ rmb(vmb vmbVar, byte b) {
        this.a = b;
        this.b = vmbVar;
    }

    @Override // z94
    public final void D(float f, int i) {
        byte b = this.a;
    }

    @Override // spa
    public final int b() {
        return this.b.b0;
    }

    @Override // z94
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        byte b = this.a;
        vmb vmbVar = this.b;
        switch (b) {
            case 1:
                vmbVar.G0();
                break;
            case 2:
                vmbVar.G0();
                break;
            default:
                vmbVar.X.setAlpha(f);
                break;
        }
    }

    private final void a(float f, int i) {
    }

    private final void c(float f, int i) {
    }

    private final void d(float f, int i) {
    }
}
