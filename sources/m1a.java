// default package

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class m1a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t1a b;
    public final /* synthetic */ long c;

    public /* synthetic */ m1a(t1a t1aVar, long j, byte b) {
        this.a = b;
        this.b = t1aVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        long j = this.c;
        byte b3 = 1;
        t1a t1aVar = this.b;
        switch (b) {
            case 0:
                bm6 bm6Var = t1aVar.getMessagesController().W;
                long j2 = this.c;
                qub qubVar = (qub) bm6Var.f(j2);
                if (qubVar != null) {
                    qubVar.unread_count = 0;
                    t1aVar.getMessagesController().X.l(qubVar.id);
                }
                t1aVar.getMessagesStorage().a.b(new m1a(t1aVar, j2, b3));
                wi7 messagesStorage = t1aVar.getMessagesStorage();
                messagesStorage.a.b(new xg7(messagesStorage, 1, j2, (byte) 0));
                t1aVar.getNotificationCenter().k(3, new Object[0]);
                t1aVar.getNotificationCenter().k(44, Long.valueOf(j2), Boolean.FALSE, null);
                break;
            case 1:
                pm.h3(new m1a(t1aVar, j, b2));
                break;
            case 2:
                vu7 notificationsController = t1aVar.getNotificationsController();
                long j3 = this.c;
                notificationsController.O(null, j3, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                t1aVar.getNotificationsController().M(longSparseIntArray);
                break;
            default:
                t1aVar.getMessagesController().V(0, j, false);
                break;
        }
    }
}
