// default package

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class h4a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p4a b;
    public final /* synthetic */ long c;

    public /* synthetic */ h4a(p4a p4aVar, long j, byte b) {
        this.a = b;
        this.b = p4aVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        long j = this.c;
        byte b3 = 1;
        p4a p4aVar = this.b;
        switch (b) {
            case 0:
                lm6 lm6Var = p4aVar.getMessagesController().T;
                long j2 = this.c;
                TLRPC.Dialog dialog = (TLRPC.Dialog) lm6Var.f(j2);
                if (dialog != null) {
                    dialog.unread_count = 0;
                    p4aVar.getMessagesController().U.l(dialog.id);
                }
                p4aVar.getMessagesStorage().a.b(new h4a(p4aVar, j2, b3));
                ak7 messagesStorage = p4aVar.getMessagesStorage();
                messagesStorage.a.b(new bi7(messagesStorage, 1, j2, (byte) 0));
                p4aVar.getNotificationCenter().k(3, new Object[0]);
                p4aVar.getNotificationCenter().k(44, Long.valueOf(j2), Boolean.FALSE, null);
                break;
            case 1:
                pl.e3(new h4a(p4aVar, j, b2));
                break;
            case 2:
                qv7 notificationsController = p4aVar.getNotificationsController();
                long j3 = this.c;
                notificationsController.L(null, j3, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                p4aVar.getNotificationsController().J(longSparseIntArray);
                break;
            default:
                p4aVar.getMessagesController().V(0, j, false);
                break;
        }
    }
}
