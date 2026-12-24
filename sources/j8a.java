// default package

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class j8a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q8a b;
    public final /* synthetic */ long c;

    public /* synthetic */ j8a(q8a q8aVar, long j, byte b) {
        this.a = b;
        this.b = q8aVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        long j = this.c;
        byte b3 = 1;
        q8a q8aVar = this.b;
        switch (b) {
            case 0:
                kp6 kp6Var = q8aVar.getMessagesController().T;
                long j2 = this.c;
                TLRPC.Dialog dialog = (TLRPC.Dialog) kp6Var.f(j2);
                if (dialog != null) {
                    dialog.unread_count = 0;
                    q8aVar.getMessagesController().U.l(dialog.id);
                }
                q8aVar.getMessagesStorage().a.b(new j8a(q8aVar, j2, b3));
                en7 messagesStorage = q8aVar.getMessagesStorage();
                messagesStorage.a.b(new gl7(messagesStorage, 1, j2, (byte) 0));
                q8aVar.getNotificationCenter().k(3, new Object[0]);
                q8aVar.getNotificationCenter().k(44, Long.valueOf(j2), Boolean.FALSE, null);
                break;
            case 1:
                bm.g3(new j8a(q8aVar, j, b2));
                break;
            case 2:
                vy7 notificationsController = q8aVar.getNotificationsController();
                long j3 = this.c;
                notificationsController.L(null, j3, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                q8aVar.getNotificationsController().J(longSparseIntArray);
                break;
            default:
                q8aVar.getMessagesController().V(0, j, false);
                break;
        }
    }
}
