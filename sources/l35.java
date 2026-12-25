// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class l35 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o35 b;

    public /* synthetic */ l35(o35 o35Var, byte b) {
        this.a = b;
        this.b = o35Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        o35 o35Var = this.b;
        switch (b) {
            case 0:
                o35Var.dismiss();
                break;
            default:
                o35Var.A0();
                break;
        }
    }
}
