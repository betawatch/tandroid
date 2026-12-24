// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dub implements xva, nb4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hub b;

    public /* synthetic */ dub(hub hubVar, byte b) {
        this.a = b;
        this.b = hubVar;
    }

    @Override // xva
    public final int b() {
        return this.b.b0;
    }

    @Override // nb4
    public final void o0(float f, int i) {
        byte b = this.a;
    }

    @Override // nb4
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        byte b = this.a;
        hub hubVar = this.b;
        switch (b) {
            case 1:
                hubVar.I0();
                break;
            case 2:
                hubVar.I0();
                break;
            default:
                hubVar.X.setAlpha(f);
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
