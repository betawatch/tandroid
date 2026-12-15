// default package

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class l6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t6a b;
    public final /* synthetic */ long c;

    public /* synthetic */ l6a(t6a t6aVar, long j, byte b) {
        this.a = b;
        this.b = t6aVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        long j = this.c;
        byte b3 = 1;
        t6a t6aVar = this.b;
        switch (b) {
            case 0:
                uo6 uo6Var = t6aVar.getMessagesController().T;
                long j2 = this.c;
                TLRPC.Dialog dialog = (TLRPC.Dialog) uo6Var.f(j2);
                if (dialog != null) {
                    dialog.unread_count = 0;
                    t6aVar.getMessagesController().U.l(dialog.id);
                }
                t6aVar.getMessagesStorage().a.b(new l6a(t6aVar, j2, b3));
                am7 messagesStorage = t6aVar.getMessagesStorage();
                messagesStorage.a.b(new dk7(messagesStorage, 1, j2, (byte) 0));
                t6aVar.getNotificationCenter().k(3, new Object[0]);
                t6aVar.getNotificationCenter().k(44, Long.valueOf(j2), Boolean.FALSE, null);
                break;
            case 1:
                bm.f3(new l6a(t6aVar, j, b2));
                break;
            case 2:
                qx7 notificationsController = t6aVar.getNotificationsController();
                long j3 = this.c;
                notificationsController.L(null, j3, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                t6aVar.getNotificationsController().J(longSparseIntArray);
                break;
            default:
                t6aVar.getMessagesController().V(0, j, false);
                break;
        }
    }
}
