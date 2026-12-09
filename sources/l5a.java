// default package

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class l5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t5a b;
    public final /* synthetic */ long c;

    public /* synthetic */ l5a(t5a t5aVar, long j, byte b) {
        this.a = b;
        this.b = t5aVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        long j = this.c;
        byte b3 = 1;
        t5a t5aVar = this.b;
        switch (b) {
            case 0:
                wn6 wn6Var = t5aVar.getMessagesController().T;
                long j2 = this.c;
                TLRPC.Dialog dialog = (TLRPC.Dialog) wn6Var.f(j2);
                if (dialog != null) {
                    dialog.unread_count = 0;
                    t5aVar.getMessagesController().U.l(dialog.id);
                }
                t5aVar.getMessagesStorage().a.b(new l5a(t5aVar, j2, b3));
                ml7 messagesStorage = t5aVar.getMessagesStorage();
                messagesStorage.a.b(new nj7(messagesStorage, 1, j2, (byte) 0));
                t5aVar.getNotificationCenter().k(3, new Object[0]);
                t5aVar.getNotificationCenter().k(44, Long.valueOf(j2), Boolean.FALSE, null);
                break;
            case 1:
                bm.f3(new l5a(t5aVar, j, b2));
                break;
            case 2:
                cx7 notificationsController = t5aVar.getNotificationsController();
                long j3 = this.c;
                notificationsController.L(null, j3, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                t5aVar.getNotificationsController().J(longSparseIntArray);
                break;
            default:
                t5aVar.getMessagesController().V(0, j, false);
                break;
        }
    }
}
