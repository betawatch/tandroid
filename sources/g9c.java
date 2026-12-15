// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g9c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h9c b;

    public /* synthetic */ g9c(h9c h9cVar, byte b) {
        this.a = b;
        this.b = h9cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h9c h9cVar = this.b;
        switch (b) {
            case 0:
                h9cVar.F = null;
                if (h9cVar.G != -1) {
                    h9cVar.H.getNotificationCenter().j(h9cVar.G);
                    h9cVar.G = -1;
                    break;
                }
                break;
            default:
                h9cVar.F = null;
                if (h9cVar.G != -1) {
                    h9cVar.H.getNotificationCenter().j(h9cVar.G);
                    h9cVar.G = -1;
                    break;
                }
                break;
        }
    }
}
