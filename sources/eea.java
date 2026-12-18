// default package

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class eea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lea b;
    public final /* synthetic */ long c;

    public /* synthetic */ eea(lea leaVar, long j, byte b) {
        this.a = b;
        this.b = leaVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        long j = this.c;
        byte b3 = 1;
        lea leaVar = this.b;
        switch (b) {
            case 0:
                cu6 cu6Var = leaVar.getMessagesController().W;
                long j2 = this.c;
                TLRPC.Dialog dialog = (TLRPC.Dialog) cu6Var.f(j2);
                if (dialog != null) {
                    dialog.unread_count = 0;
                    leaVar.getMessagesController().X.l(dialog.id);
                }
                leaVar.getMessagesStorage().a.b(new eea(leaVar, j2, b3));
                sr7 messagesStorage = leaVar.getMessagesStorage();
                messagesStorage.a.b(new vp7(messagesStorage, 1, j2, (byte) 0));
                leaVar.getNotificationCenter().k(3, new Object[0]);
                leaVar.getNotificationCenter().k(44, Long.valueOf(j2), Boolean.FALSE, null);
                break;
            case 1:
                cm.f3(new eea(leaVar, j, b2));
                break;
            case 2:
                t38 notificationsController = leaVar.getNotificationsController();
                long j3 = this.c;
                notificationsController.L(null, j3, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                leaVar.getNotificationsController().J(longSparseIntArray);
                break;
            default:
                leaVar.getMessagesController().V(0, j, false);
                break;
        }
    }
}
