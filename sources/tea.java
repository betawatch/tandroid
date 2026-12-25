// default package

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class tea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bfa b;
    public final /* synthetic */ long c;

    public /* synthetic */ tea(bfa bfaVar, long j, byte b) {
        this.a = b;
        this.b = bfaVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        long j = this.c;
        byte b3 = 1;
        bfa bfaVar = this.b;
        switch (b) {
            case 0:
                jv6 jv6Var = bfaVar.getMessagesController().W;
                long j2 = this.c;
                TLRPC.Dialog dialog = (TLRPC.Dialog) jv6Var.f(j2);
                if (dialog != null) {
                    dialog.unread_count = 0;
                    bfaVar.getMessagesController().X.l(dialog.id);
                }
                bfaVar.getMessagesStorage().a.b(new tea(bfaVar, j2, b3));
                qs7 messagesStorage = bfaVar.getMessagesStorage();
                messagesStorage.a.b(new tq7(messagesStorage, 1, j2, (byte) 0));
                bfaVar.getNotificationCenter().k(3, new Object[0]);
                bfaVar.getNotificationCenter().k(44, Long.valueOf(j2), Boolean.FALSE, null);
                break;
            case 1:
                cn.g3(new tea(bfaVar, j, b2));
                break;
            case 2:
                t48 notificationsController = bfaVar.getNotificationsController();
                long j3 = this.c;
                notificationsController.L(null, j3, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                bfaVar.getNotificationsController().J(longSparseIntArray);
                break;
            default:
                bfaVar.getMessagesController().V(0, j, false);
                break;
        }
    }
}
