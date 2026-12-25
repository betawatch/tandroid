// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class tc implements fl6, ly2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;

    public /* synthetic */ tc(float f, byte b) {
        this.a = b;
        this.b = f;
    }

    @Override // ly2
    public final void accept(Object obj) {
        byte b = this.a;
        float f = this.b;
        pw8 pw8Var = (pw8) obj;
        switch (b) {
            case 3:
                pw8Var.e(f);
                break;
            default:
                pw8Var.R(f);
                break;
        }
    }

    @Override // fl6
    public final void invoke(Object obj) {
        ((cw8) obj).r(this.b);
    }
}
