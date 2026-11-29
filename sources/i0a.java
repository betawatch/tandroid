// default package

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class i0a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p0a b;
    public final /* synthetic */ long c;

    public /* synthetic */ i0a(p0a p0aVar, long j, byte b) {
        this.a = b;
        this.b = p0aVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        long j = this.c;
        byte b3 = 1;
        p0a p0aVar = this.b;
        switch (b) {
            case 0:
                zj6 zj6Var = p0aVar.getMessagesController().R;
                long j2 = this.c;
                TLRPC.Dialog dialog = (TLRPC.Dialog) zj6Var.f(j2);
                if (dialog != null) {
                    dialog.unread_count = 0;
                    p0aVar.getMessagesController().S.l(dialog.id);
                }
                p0aVar.getMessagesStorage().a.c(new i0a(p0aVar, j2, b3));
                nh7 messagesStorage = p0aVar.getMessagesStorage();
                messagesStorage.a.c(new mf7(messagesStorage, 1, j2, (byte) 0));
                p0aVar.getNotificationCenter().k(3, new Object[0]);
                p0aVar.getNotificationCenter().k(42, Long.valueOf(j2), Boolean.FALSE, null);
                break;
            case 1:
                hm.c3(new i0a(p0aVar, j, b2));
                break;
            case 2:
                nr7 notificationsController = p0aVar.getNotificationsController();
                long j3 = this.c;
                notificationsController.L(null, j3, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                p0aVar.getNotificationsController().J(longSparseIntArray);
                break;
            default:
                p0aVar.getMessagesController().V(0, j, false);
                break;
        }
    }
}
