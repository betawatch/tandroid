// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class sq3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wq3 b;

    public /* synthetic */ sq3(wq3 wq3Var, byte b) {
        this.a = b;
        this.b = wq3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wq3 wq3Var = this.b;
        switch (b) {
            case 0:
                wq3Var.X(false);
                break;
            default:
                wq3Var.O(true);
                break;
        }
    }
}
