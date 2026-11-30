// default package

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class h1a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o1a b;
    public final /* synthetic */ long c;

    public /* synthetic */ h1a(o1a o1aVar, long j, byte b) {
        this.a = b;
        this.b = o1aVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        long j = this.c;
        byte b3 = 1;
        o1a o1aVar = this.b;
        switch (b) {
            case 0:
                ik6 ik6Var = o1aVar.getMessagesController().R;
                long j2 = this.c;
                TLRPC.Dialog dialog = (TLRPC.Dialog) ik6Var.f(j2);
                if (dialog != null) {
                    dialog.unread_count = 0;
                    o1aVar.getMessagesController().S.l(dialog.id);
                }
                o1aVar.getMessagesStorage().a.c(new h1a(o1aVar, j2, b3));
                uh7 messagesStorage = o1aVar.getMessagesStorage();
                messagesStorage.a.c(new sf7(messagesStorage, 1, j2, (byte) 0));
                o1aVar.getNotificationCenter().k(3, new Object[0]);
                o1aVar.getNotificationCenter().k(42, Long.valueOf(j2), Boolean.FALSE, null);
                break;
            case 1:
                hl.d3(new h1a(o1aVar, j, b2));
                break;
            case 2:
                ls7 notificationsController = o1aVar.getNotificationsController();
                long j3 = this.c;
                notificationsController.L(null, j3, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                o1aVar.getNotificationsController().J(longSparseIntArray);
                break;
            default:
                o1aVar.getMessagesController().V(0, j, false);
                break;
        }
    }
}
