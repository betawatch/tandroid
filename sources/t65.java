// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class t65 implements kz3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w65 b;

    public /* synthetic */ t65(w65 w65Var, byte b) {
        this.a = b;
        this.b = w65Var;
    }

    @Override // kz3
    public final void a(h8b h8bVar, float f, float f2) {
        byte b = this.a;
        w65 w65Var = this.b;
        switch (b) {
            case 0:
                w65Var.b(f / 1000.0f);
                break;
            default:
                w65Var.b(Math.max(0.0f, f / 1000.0f));
                break;
        }
    }
}
