// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class kt8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ot8 b;

    public /* synthetic */ kt8(ot8 ot8Var, byte b) {
        this.a = b;
        this.b = ot8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ot8 ot8Var = this.b;
        switch (b) {
            case 0:
                ot8Var.d();
                break;
            default:
                ot8Var.f();
                break;
        }
    }
}
