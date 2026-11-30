// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ekb implements ena, b94 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ikb b;

    public /* synthetic */ ekb(ikb ikbVar, byte b) {
        this.a = b;
        this.b = ikbVar;
    }

    @Override // ena
    public final int b() {
        return this.b.b0;
    }

    @Override // b94
    public final void t(int i, float f, float f2, c94 c94Var) {
        byte b = this.a;
        ikb ikbVar = this.b;
        switch (b) {
            case 1:
                ikbVar.G0();
                break;
            case 2:
                ikbVar.G0();
                break;
            default:
                ikbVar.X.setAlpha(f);
                break;
        }
    }

    @Override // b94
    public final void v0(float f, int i) {
        byte b = this.a;
    }

    private final void a(float f, int i) {
    }

    private final void c(float f, int i) {
    }

    private final void d(float f, int i) {
    }
}
