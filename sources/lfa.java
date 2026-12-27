// default package

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class lfa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tfa b;
    public final /* synthetic */ long c;

    public /* synthetic */ lfa(tfa tfaVar, long j, byte b) {
        this.a = b;
        this.b = tfaVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        long j = this.c;
        byte b3 = 1;
        tfa tfaVar = this.b;
        switch (b) {
            case 0:
                fv6 fv6Var = tfaVar.getMessagesController().W;
                long j2 = this.c;
                TLRPC.Dialog dialog = (TLRPC.Dialog) fv6Var.f(j2);
                if (dialog != null) {
                    dialog.unread_count = 0;
                    tfaVar.getMessagesController().X.l(dialog.id);
                }
                tfaVar.getMessagesStorage().a.b(new lfa(tfaVar, j2, b3));
                at7 messagesStorage = tfaVar.getMessagesStorage();
                messagesStorage.a.b(new cr7(messagesStorage, 1, j2, (byte) 0));
                tfaVar.getNotificationCenter().k(3, new Object[0]);
                tfaVar.getNotificationCenter().k(44, Long.valueOf(j2), Boolean.FALSE, null);
                break;
            case 1:
                an.h3(new lfa(tfaVar, j, b2));
                break;
            case 2:
                c58 notificationsController = tfaVar.getNotificationsController();
                long j3 = this.c;
                notificationsController.L(null, j3, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                tfaVar.getNotificationsController().J(longSparseIntArray);
                break;
            default:
                tfaVar.getMessagesController().V(0, j, false);
                break;
        }
    }
}
