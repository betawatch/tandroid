// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pkb implements nna, v94 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tkb b;

    public /* synthetic */ pkb(tkb tkbVar, byte b) {
        this.a = b;
        this.b = tkbVar;
    }

    @Override // v94
    public final void B(int i, float f, float f2, w94 w94Var) {
        byte b = this.a;
        tkb tkbVar = this.b;
        switch (b) {
            case 1:
                tkbVar.H0();
                break;
            case 2:
                tkbVar.H0();
                break;
            default:
                tkbVar.X.setAlpha(f);
                break;
        }
    }

    @Override // v94
    public final void X(float f, int i) {
        byte b = this.a;
    }

    @Override // nna
    public final int b() {
        return this.b.b0;
    }

    private final void a(float f, int i) {
    }

    private final void c(float f, int i) {
    }

    private final void d(float f, int i) {
    }
}
