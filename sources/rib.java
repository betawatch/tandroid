// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rib implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xjb b;

    public /* synthetic */ rib(xjb xjbVar, byte b) {
        this.a = b;
        this.b = xjbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xjb xjbVar = this.b;
        switch (b) {
            case 0:
                xjbVar.j0(false);
                xjbVar.i2 = null;
                break;
            case 1:
                xjbVar.j0(false);
                xjbVar.i2 = null;
                break;
            default:
                xjbVar.T();
                break;
        }
    }
}
