// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lva implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nva b;

    public /* synthetic */ lva(nva nvaVar, byte b) {
        this.a = b;
        this.b = nvaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nva nvaVar = this.b;
        switch (b) {
            case 0:
                nvaVar.X0 = false;
                if (!nvaVar.a1 && nvaVar.Y0) {
                    nvaVar.y(true);
                    break;
                }
                break;
            case 1:
                nvaVar.X0 = false;
                break;
            case 2:
                nvaVar.a1 = false;
                if (!nvaVar.X0 && nvaVar.Y0) {
                    nvaVar.y(true);
                    break;
                }
                break;
            default:
                nvaVar.a1 = false;
                break;
        }
    }
}
