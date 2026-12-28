// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hz4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kz4 b;

    public /* synthetic */ hz4(kz4 kz4Var, byte b) {
        this.a = b;
        this.b = kz4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kz4 kz4Var = this.b;
        switch (b) {
            case 0:
                kz4Var.dismiss();
                break;
            default:
                kz4Var.A0();
                break;
        }
    }
}
