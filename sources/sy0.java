// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sy0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vta b;

    public /* synthetic */ sy0(vta vtaVar, byte b) {
        this.a = b;
        this.b = vtaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vta vtaVar = this.b;
        switch (b) {
            case 0:
                vtaVar.a(true);
                break;
            case 1:
                vtaVar.a(true);
                break;
            case 2:
                vtaVar.a(true);
                break;
            case 3:
                if (!vtaVar.L && vtaVar.c0) {
                    vtaVar.e();
                    break;
                }
                break;
            default:
                vtaVar.a(true);
                break;
        }
    }
}
