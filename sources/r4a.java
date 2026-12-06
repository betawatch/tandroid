// default package

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class r4a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z4a b;
    public final /* synthetic */ long c;

    public /* synthetic */ r4a(z4a z4aVar, long j, byte b) {
        this.a = b;
        this.b = z4aVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        long j = this.c;
        byte b3 = 1;
        z4a z4aVar = this.b;
        switch (b) {
            case 0:
                qm6 qm6Var = z4aVar.getMessagesController().T;
                long j2 = this.c;
                TLRPC.Dialog dialog = (TLRPC.Dialog) qm6Var.f(j2);
                if (dialog != null) {
                    dialog.unread_count = 0;
                    z4aVar.getMessagesController().U.l(dialog.id);
                }
                z4aVar.getMessagesStorage().a.b(new r4a(z4aVar, j2, b3));
                gk7 messagesStorage = z4aVar.getMessagesStorage();
                messagesStorage.a.b(new hi7(messagesStorage, 1, j2, (byte) 0));
                z4aVar.getNotificationCenter().k(3, new Object[0]);
                z4aVar.getNotificationCenter().k(44, Long.valueOf(j2), Boolean.FALSE, null);
                break;
            case 1:
                ul.e3(new r4a(z4aVar, j, b2));
                break;
            case 2:
                xv7 notificationsController = z4aVar.getNotificationsController();
                long j3 = this.c;
                notificationsController.L(null, j3, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                z4aVar.getNotificationsController().J(longSparseIntArray);
                break;
            default:
                z4aVar.getMessagesController().V(0, j, false);
                break;
        }
    }
}
