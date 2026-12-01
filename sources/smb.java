// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class smb implements tpa, y94 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wmb b;

    public /* synthetic */ smb(wmb wmbVar, byte b) {
        this.a = b;
        this.b = wmbVar;
    }

    @Override // y94
    public final void D(float f, int i) {
        byte b = this.a;
    }

    @Override // tpa
    public final int c() {
        return this.b.b0;
    }

    @Override // y94
    public final void v(int i, float f, float f2, z94 z94Var) {
        byte b = this.a;
        wmb wmbVar = this.b;
        switch (b) {
            case 1:
                wmbVar.H0();
                break;
            case 2:
                wmbVar.H0();
                break;
            default:
                wmbVar.X.setAlpha(f);
                break;
        }
    }

    private final void a(float f, int i) {
    }

    private final void b(float f, int i) {
    }

    private final void d(float f, int i) {
    }
}
