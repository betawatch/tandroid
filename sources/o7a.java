// default package

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class o7a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t7a b;
    public final /* synthetic */ long c;

    public /* synthetic */ o7a(t7a t7aVar, long j, byte b) {
        this.a = b;
        this.b = t7aVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        long j = this.c;
        byte b3 = 1;
        t7a t7aVar = this.b;
        switch (b) {
            case 0:
                sp6 sp6Var = t7aVar.getMessagesController().W;
                long j2 = this.c;
                g0c g0cVar = (g0c) sp6Var.f(j2);
                if (g0cVar != null) {
                    g0cVar.unread_count = 0;
                    t7aVar.getMessagesController().X.l(g0cVar.id);
                }
                t7aVar.getMessagesStorage().a.b(new o7a(t7aVar, j2, b3));
                cn7 messagesStorage = t7aVar.getMessagesStorage();
                messagesStorage.a.b(new cl7(messagesStorage, 1, j2, (byte) 0));
                t7aVar.getNotificationCenter().k(3, new Object[0]);
                t7aVar.getNotificationCenter().k(44, Long.valueOf(j2), Boolean.FALSE, null);
                break;
            case 1:
                nm.h3(new o7a(t7aVar, j, b2));
                break;
            case 2:
                dz7 notificationsController = t7aVar.getNotificationsController();
                long j3 = this.c;
                notificationsController.L(null, j3, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                t7aVar.getNotificationsController().J(longSparseIntArray);
                break;
            default:
                t7aVar.getMessagesController().V(0, j, false);
                break;
        }
    }
}
