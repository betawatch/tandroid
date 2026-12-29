// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class sfe implements bua, lc4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wfe b;

    public /* synthetic */ sfe(wfe wfeVar, byte b) {
        this.a = b;
        this.b = wfeVar;
    }

    @Override // lc4
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        byte b = this.a;
        wfe wfeVar = this.b;
        switch (b) {
            case 1:
                wfeVar.P0();
                break;
            case 2:
                wfeVar.P0();
                break;
            default:
                wfeVar.a0.setAlpha(f);
                break;
        }
    }

    @Override // lc4
    public final void V(float f, int i) {
        byte b = this.a;
    }

    @Override // bua
    public final int b() {
        return this.b.e0;
    }

    private final void a(float f, int i) {
    }

    private final void c(float f, int i) {
    }

    private final void d(float f, int i) {
    }
}
