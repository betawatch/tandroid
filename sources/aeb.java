// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class aeb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ceb b;

    public /* synthetic */ aeb(ceb cebVar, byte b) {
        this.a = b;
        this.b = cebVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ceb cebVar = this.b;
        switch (b) {
            case 0:
                cebVar.e();
                break;
            default:
                cebVar.b();
                break;
        }
    }
}
