// default package

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class h6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p6a b;
    public final /* synthetic */ long c;

    public /* synthetic */ h6a(p6a p6aVar, long j, byte b) {
        this.a = b;
        this.b = p6aVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        long j = this.c;
        byte b3 = 1;
        p6a p6aVar = this.b;
        switch (b) {
            case 0:
                ro6 ro6Var = p6aVar.getMessagesController().T;
                long j2 = this.c;
                TLRPC.Dialog dialog = (TLRPC.Dialog) ro6Var.f(j2);
                if (dialog != null) {
                    dialog.unread_count = 0;
                    p6aVar.getMessagesController().U.l(dialog.id);
                }
                p6aVar.getMessagesStorage().a.b(new h6a(p6aVar, j2, b3));
                wl7 messagesStorage = p6aVar.getMessagesStorage();
                messagesStorage.a.b(new bk7(messagesStorage, 1, j2, (byte) 0));
                p6aVar.getNotificationCenter().k(3, new Object[0]);
                p6aVar.getNotificationCenter().k(44, Long.valueOf(j2), Boolean.FALSE, null);
                break;
            case 1:
                bm.f3(new h6a(p6aVar, j, b2));
                break;
            case 2:
                mx7 notificationsController = p6aVar.getNotificationsController();
                long j3 = this.c;
                notificationsController.L(null, j3, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                p6aVar.getNotificationsController().J(longSparseIntArray);
                break;
            default:
                p6aVar.getMessagesController().V(0, j, false);
                break;
        }
    }
}
