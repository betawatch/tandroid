// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class qx2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ConnectionsManager b;
    public final /* synthetic */ int c;

    public /* synthetic */ qx2(ConnectionsManager connectionsManager, int i, byte b) {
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
                connectionsManager.lambda$failNotRunningRequest$0(i);
                break;
            case 1:
                connectionsManager.lambda$cancelRequestsForGuid$10(i);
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
