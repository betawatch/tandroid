// default package

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class k6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s6a b;
    public final /* synthetic */ long c;

    public /* synthetic */ k6a(s6a s6aVar, long j, byte b) {
        this.a = b;
        this.b = s6aVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        long j = this.c;
        byte b3 = 1;
        s6a s6aVar = this.b;
        switch (b) {
            case 0:
                to6 to6Var = s6aVar.getMessagesController().T;
                long j2 = this.c;
                TLRPC.Dialog dialog = (TLRPC.Dialog) to6Var.f(j2);
                if (dialog != null) {
                    dialog.unread_count = 0;
                    s6aVar.getMessagesController().U.l(dialog.id);
                }
                s6aVar.getMessagesStorage().a.b(new k6a(s6aVar, j2, b3));
                zl7 messagesStorage = s6aVar.getMessagesStorage();
                messagesStorage.a.b(new ck7(messagesStorage, 1, j2, (byte) 0));
                s6aVar.getNotificationCenter().k(3, new Object[0]);
                s6aVar.getNotificationCenter().k(44, Long.valueOf(j2), Boolean.FALSE, null);
                break;
            case 1:
                bm.f3(new k6a(s6aVar, j, b2));
                break;
            case 2:
                px7 notificationsController = s6aVar.getNotificationsController();
                long j3 = this.c;
                notificationsController.L(null, j3, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                s6aVar.getNotificationsController().J(longSparseIntArray);
                break;
            default:
                s6aVar.getMessagesController().V(0, j, false);
                break;
        }
    }
}
