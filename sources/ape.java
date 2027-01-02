// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class ape implements mia, s84 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ epe b;

    public /* synthetic */ ape(epe epeVar, byte b) {
        this.a = b;
        this.b = epeVar;
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        byte b = this.a;
        epe epeVar = this.b;
        switch (b) {
            case 1:
                epeVar.P0();
                break;
            case 2:
                epeVar.P0();
                break;
            default:
                epeVar.a0.setAlpha(f);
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
