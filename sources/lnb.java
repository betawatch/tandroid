// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class lnb implements jqa, ta4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pnb b;

    public /* synthetic */ lnb(pnb pnbVar, byte b) {
        this.a = b;
        this.b = pnbVar;
    }

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        byte b = this.a;
        pnb pnbVar = this.b;
        switch (b) {
            case 1:
                pnbVar.H0();
                break;
            case 2:
                pnbVar.H0();
                break;
            default:
                pnbVar.X.setAlpha(f);
                break;
        }
    }

    @Override // ta4
    public final void G(float f, int i) {
        byte b = this.a;
    }

    @Override // jqa
    public final int c() {
        return this.b.b0;
    }

    private final void a(float f, int i) {
    }

    private final void b(float f, int i) {
    }

    private final void d(float f, int i) {
    }
}
