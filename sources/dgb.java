// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class dgb implements fg4, o2b {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eib b;

    public /* synthetic */ dgb(eib eibVar, byte b) {
        this.a = b;
        this.b = eibVar;
    }

    @Override // o2b
    public final int b() {
        return this.b.e0;
    }

    @Override // fg4
    public final void u0(float f, int i) {
        byte b = this.a;
    }

    @Override // fg4
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        byte b = this.a;
        eib eibVar = this.b;
        switch (b) {
            case 0:
                eibVar.A1();
                break;
            case 1:
                eibVar.A1();
                break;
            default:
                eibVar.a0.setAlpha(f);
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
