// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class tt9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yt9 b;

    public /* synthetic */ tt9(yt9 yt9Var, byte b) {
        this.a = b;
        this.b = yt9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yt9 yt9Var = this.b;
        switch (b) {
            case 0:
                yt9Var.U0();
                break;
            default:
                yt9Var.g2.O(true);
                cn.h3(new tt9(yt9Var, (byte) 0), 150L);
                break;
        }
    }
}
