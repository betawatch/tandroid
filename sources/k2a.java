// default package

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class k2a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r2a b;
    public final /* synthetic */ long c;

    public /* synthetic */ k2a(r2a r2aVar, long j, byte b) {
        this.a = b;
        this.b = r2aVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        long j = this.c;
        byte b3 = 1;
        r2a r2aVar = this.b;
        switch (b) {
            case 0:
                fl6 fl6Var = r2aVar.getMessagesController().R;
                long j2 = this.c;
                TLRPC.Dialog dialog = (TLRPC.Dialog) fl6Var.f(j2);
                if (dialog != null) {
                    dialog.unread_count = 0;
                    r2aVar.getMessagesController().S.l(dialog.id);
                }
                r2aVar.getMessagesStorage().a.c(new k2a(r2aVar, j2, b3));
                vi7 messagesStorage = r2aVar.getMessagesStorage();
                messagesStorage.a.c(new sg7(messagesStorage, 1, j2, (byte) 0));
                r2aVar.getNotificationCenter().k(3, new Object[0]);
                r2aVar.getNotificationCenter().k(42, Long.valueOf(j2), Boolean.FALSE, null);
                break;
            case 1:
                gl.d3(new k2a(r2aVar, j, b2));
                break;
            case 2:
                pt7 notificationsController = r2aVar.getNotificationsController();
                long j3 = this.c;
                notificationsController.L(null, j3, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                r2aVar.getNotificationsController().J(longSparseIntArray);
                break;
            default:
                r2aVar.getMessagesController().V(0, j, false);
                break;
        }
    }
}
