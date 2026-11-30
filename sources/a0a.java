// default package

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class a0a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h0a b;
    public final /* synthetic */ long c;

    public /* synthetic */ a0a(h0a h0aVar, long j, byte b) {
        this.a = b;
        this.b = h0aVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        long j = this.c;
        byte b3 = 1;
        h0a h0aVar = this.b;
        switch (b) {
            case 0:
                ej6 ej6Var = h0aVar.getMessagesController().R;
                long j2 = this.c;
                TLRPC.Dialog dialog = (TLRPC.Dialog) ej6Var.f(j2);
                if (dialog != null) {
                    dialog.unread_count = 0;
                    h0aVar.getMessagesController().S.l(dialog.id);
                }
                h0aVar.getMessagesStorage().a.c(new a0a(h0aVar, j2, b3));
                rg7 messagesStorage = h0aVar.getMessagesStorage();
                messagesStorage.a.c(new qe7(messagesStorage, 1, j2, (byte) 0));
                h0aVar.getNotificationCenter().k(3, new Object[0]);
                h0aVar.getNotificationCenter().k(42, Long.valueOf(j2), Boolean.FALSE, null);
                break;
            case 1:
                gl.d3(new a0a(h0aVar, j, b2));
                break;
            case 2:
                dr7 notificationsController = h0aVar.getNotificationsController();
                long j3 = this.c;
                notificationsController.L(null, j3, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                h0aVar.getNotificationsController().J(longSparseIntArray);
                break;
            default:
                h0aVar.getMessagesController().V(0, j, false);
                break;
        }
    }
}
