// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class rva implements s84, mia {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oxa b;

    public /* synthetic */ rva(oxa oxaVar, byte b) {
        this.a = b;
        this.b = oxaVar;
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        byte b = this.a;
        oxa oxaVar = this.b;
        switch (b) {
            case 0:
                oxaVar.A1();
                break;
            case 1:
                oxaVar.A1();
                break;
            default:
                oxaVar.a0.setAlpha(f);
                break;
        }
    }

    @Override // mia
    public final int b() {
        return this.b.e0;
    }

    @Override // s84
    public final void f0(float f, int i) {
        byte b = this.a;
    }

    private final void a(float f, int i) {
    }

    private final void c(float f, int i) {
    }

    private final void d(float f, int i) {
    }
}
