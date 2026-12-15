// default package

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class n6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v6a b;
    public final /* synthetic */ long c;

    public /* synthetic */ n6a(v6a v6aVar, long j, byte b) {
        this.a = b;
        this.b = v6aVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        long j = this.c;
        byte b3 = 1;
        v6a v6aVar = this.b;
        switch (b) {
            case 0:
                wo6 wo6Var = v6aVar.getMessagesController().T;
                long j2 = this.c;
                TLRPC.Dialog dialog = (TLRPC.Dialog) wo6Var.f(j2);
                if (dialog != null) {
                    dialog.unread_count = 0;
                    v6aVar.getMessagesController().U.l(dialog.id);
                }
                v6aVar.getMessagesStorage().a.b(new n6a(v6aVar, j2, b3));
                cm7 messagesStorage = v6aVar.getMessagesStorage();
                messagesStorage.a.b(new fk7(messagesStorage, 1, j2, (byte) 0));
                v6aVar.getNotificationCenter().k(3, new Object[0]);
                v6aVar.getNotificationCenter().k(44, Long.valueOf(j2), Boolean.FALSE, null);
                break;
            case 1:
                bm.f3(new n6a(v6aVar, j, b2));
                break;
            case 2:
                sx7 notificationsController = v6aVar.getNotificationsController();
                long j3 = this.c;
                notificationsController.L(null, j3, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                v6aVar.getNotificationsController().J(longSparseIntArray);
                break;
            default:
                v6aVar.getMessagesController().V(0, j, false);
                break;
        }
    }
}
