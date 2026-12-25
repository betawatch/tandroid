// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class jh1 implements nzc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r95 b;

    public /* synthetic */ jh1(r95 r95Var, byte b) {
        this.a = b;
        this.b = r95Var;
    }

    @Override // nzc
    public final void run() {
        byte b = this.a;
        r95 r95Var = this.b;
        switch (b) {
            case 0:
                r95Var.flush();
                break;
            default:
                r95Var.b();
                break;
        }
    }
}
