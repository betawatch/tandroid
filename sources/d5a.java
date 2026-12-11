// default package

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class d5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l5a b;
    public final /* synthetic */ long c;

    public /* synthetic */ d5a(l5a l5aVar, long j, byte b) {
        this.a = b;
        this.b = l5aVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        long j = this.c;
        byte b3 = 1;
        l5a l5aVar = this.b;
        switch (b) {
            case 0:
                vn6 vn6Var = l5aVar.getMessagesController().T;
                long j2 = this.c;
                TLRPC.Dialog dialog = (TLRPC.Dialog) vn6Var.f(j2);
                if (dialog != null) {
                    dialog.unread_count = 0;
                    l5aVar.getMessagesController().U.l(dialog.id);
                }
                l5aVar.getMessagesStorage().a.b(new d5a(l5aVar, j2, b3));
                zk7 messagesStorage = l5aVar.getMessagesStorage();
                messagesStorage.a.b(new bj7(messagesStorage, 1, j2, (byte) 0));
                l5aVar.getNotificationCenter().k(3, new Object[0]);
                l5aVar.getNotificationCenter().k(44, Long.valueOf(j2), Boolean.FALSE, null);
                break;
            case 1:
                am.f3(new d5a(l5aVar, j, b2));
                break;
            case 2:
                pw7 notificationsController = l5aVar.getNotificationsController();
                long j3 = this.c;
                notificationsController.L(null, j3, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                l5aVar.getNotificationsController().J(longSparseIntArray);
                break;
            default:
                l5aVar.getMessagesController().V(0, j, false);
                break;
        }
    }
}
