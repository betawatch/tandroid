// default package

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class tfa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bga b;
    public final /* synthetic */ long c;

    public /* synthetic */ tfa(bga bgaVar, long j, byte b) {
        this.a = b;
        this.b = bgaVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        long j = this.c;
        byte b3 = 1;
        bga bgaVar = this.b;
        switch (b) {
            case 0:
                mv6 mv6Var = bgaVar.getMessagesController().W;
                long j2 = this.c;
                TLRPC.Dialog dialog = (TLRPC.Dialog) mv6Var.f(j2);
                if (dialog != null) {
                    dialog.unread_count = 0;
                    bgaVar.getMessagesController().X.l(dialog.id);
                }
                bgaVar.getMessagesStorage().a.b(new tfa(bgaVar, j2, b3));
                et7 messagesStorage = bgaVar.getMessagesStorage();
                messagesStorage.a.b(new hr7(messagesStorage, 1, j2, (byte) 0));
                bgaVar.getNotificationCenter().k(3, new Object[0]);
                bgaVar.getNotificationCenter().k(44, Long.valueOf(j2), Boolean.FALSE, null);
                break;
            case 1:
                cn.g3(new tfa(bgaVar, j, b2));
                break;
            case 2:
                h58 notificationsController = bgaVar.getNotificationsController();
                long j3 = this.c;
                notificationsController.L(null, j3, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                bgaVar.getNotificationsController().J(longSparseIntArray);
                break;
            default:
                bgaVar.getMessagesController().V(0, j, false);
                break;
        }
    }
}
