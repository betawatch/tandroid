// default package

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class a3a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h3a b;
    public final /* synthetic */ long c;

    public /* synthetic */ a3a(h3a h3aVar, long j, byte b) {
        this.a = b;
        this.b = h3aVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        long j = this.c;
        byte b3 = 1;
        h3a h3aVar = this.b;
        switch (b) {
            case 0:
                am6 am6Var = h3aVar.getMessagesController().R;
                long j2 = this.c;
                TLRPC.Dialog dialog = (TLRPC.Dialog) am6Var.f(j2);
                if (dialog != null) {
                    dialog.unread_count = 0;
                    h3aVar.getMessagesController().S.l(dialog.id);
                }
                h3aVar.getMessagesStorage().a.c(new a3a(h3aVar, j2, b3));
                pj7 messagesStorage = h3aVar.getMessagesStorage();
                messagesStorage.a.c(new mh7(messagesStorage, 1, j2, (byte) 0));
                h3aVar.getNotificationCenter().k(3, new Object[0]);
                h3aVar.getNotificationCenter().k(42, Long.valueOf(j2), Boolean.FALSE, null);
                break;
            case 1:
                ol.d3(new a3a(h3aVar, j, b2));
                break;
            case 2:
                fu7 notificationsController = h3aVar.getNotificationsController();
                long j3 = this.c;
                notificationsController.L(null, j3, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                h3aVar.getNotificationsController().J(longSparseIntArray);
                break;
            default:
                h3aVar.getMessagesController().V(0, j, false);
                break;
        }
    }
}
