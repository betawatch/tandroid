// default package

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class mea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uea b;
    public final /* synthetic */ long c;

    public /* synthetic */ mea(uea ueaVar, long j, byte b) {
        this.a = b;
        this.b = ueaVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        long j = this.c;
        byte b3 = 1;
        uea ueaVar = this.b;
        switch (b) {
            case 0:
                dv6 dv6Var = ueaVar.getMessagesController().W;
                long j2 = this.c;
                TLRPC.Dialog dialog = (TLRPC.Dialog) dv6Var.f(j2);
                if (dialog != null) {
                    dialog.unread_count = 0;
                    ueaVar.getMessagesController().X.l(dialog.id);
                }
                ueaVar.getMessagesStorage().a.b(new mea(ueaVar, j2, b3));
                ms7 messagesStorage = ueaVar.getMessagesStorage();
                messagesStorage.a.b(new nq7(messagesStorage, 1, j2, (byte) 0));
                ueaVar.getNotificationCenter().k(3, new Object[0]);
                ueaVar.getNotificationCenter().k(44, Long.valueOf(j2), Boolean.FALSE, null);
                break;
            case 1:
                an.h3(new mea(ueaVar, j, b2));
                break;
            case 2:
                o48 notificationsController = ueaVar.getNotificationsController();
                long j3 = this.c;
                notificationsController.L(null, j3, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                ueaVar.getNotificationsController().J(longSparseIntArray);
                break;
            default:
                ueaVar.getMessagesController().V(0, j, false);
                break;
        }
    }
}
