// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class jt2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ConnectionsManager b;
    public final /* synthetic */ int c;

    public /* synthetic */ jt2(ConnectionsManager connectionsManager, int i, byte b) {
        this.a = b;
        this.b = connectionsManager;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ConnectionsManager connectionsManager = this.b;
        switch (b) {
            case 0:
                connectionsManager.lambda$failNotRunningRequest$1(i);
                break;
            case 1:
                connectionsManager.lambda$cancelRequestsForGuid$11(i);
                break;
            case 2:
                connectionsManager.cancelRequest(i, true);
                break;
            case 3:
                connectionsManager.cancelRequest(i, true);
                break;
            case 4:
                connectionsManager.cancelRequest(i, true);
                break;
            default:
                connectionsManager.cancelRequest(i, true);
                break;
        }
    }
}
