// default package

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class j2a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q2a b;
    public final /* synthetic */ long c;

    public /* synthetic */ j2a(q2a q2aVar, long j, byte b) {
        this.a = b;
        this.b = q2aVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        long j = this.c;
        byte b3 = 1;
        q2a q2aVar = this.b;
        switch (b) {
            case 0:
                gl6 gl6Var = q2aVar.getMessagesController().R;
                long j2 = this.c;
                TLRPC.Dialog dialog = (TLRPC.Dialog) gl6Var.f(j2);
                if (dialog != null) {
                    dialog.unread_count = 0;
                    q2aVar.getMessagesController().S.l(dialog.id);
                }
                q2aVar.getMessagesStorage().a.c(new j2a(q2aVar, j2, b3));
                vi7 messagesStorage = q2aVar.getMessagesStorage();
                messagesStorage.a.c(new tg7(messagesStorage, 1, j2, (byte) 0));
                q2aVar.getNotificationCenter().k(3, new Object[0]);
                q2aVar.getNotificationCenter().k(42, Long.valueOf(j2), Boolean.FALSE, null);
                break;
            case 1:
                gl.d3(new j2a(q2aVar, j, b2));
                break;
            case 2:
                ot7 notificationsController = q2aVar.getNotificationsController();
                long j3 = this.c;
                notificationsController.L(null, j3, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                q2aVar.getNotificationsController().J(longSparseIntArray);
                break;
            default:
                q2aVar.getMessagesController().V(0, j, false);
                break;
        }
    }
}
