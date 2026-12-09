// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class gv2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ConnectionsManager b;
    public final /* synthetic */ int c;

    public /* synthetic */ gv2(ConnectionsManager connectionsManager, int i, byte b) {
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
