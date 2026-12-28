// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oja implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zja b;

    public /* synthetic */ oja(zja zjaVar, byte b) {
        this.a = b;
        this.b = zjaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zja zjaVar = this.b;
        switch (b) {
            case 0:
                zjaVar.k0();
                break;
            case 1:
                e21.u(zjaVar.getParentActivity(), ki6.M0(2131752077, null));
                break;
            default:
                zjaVar.c.j3.O(true);
                break;
        }
    }
}
