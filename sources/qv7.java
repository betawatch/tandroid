// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class qv7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wv7 b;

    public /* synthetic */ qv7(wv7 wv7Var, byte b) {
        this.a = b;
        this.b = wv7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wv7 wv7Var = this.b;
        switch (b) {
            case 0:
                wv7Var.dismiss();
                break;
            case 1:
                wv7Var.X0(true, false);
                break;
            default:
                wv7Var.X0(true, false);
                break;
        }
    }
}
