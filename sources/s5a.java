// default package

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class s5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y5a b;
    public final /* synthetic */ long c;

    public /* synthetic */ s5a(y5a y5aVar, long j, byte b) {
        this.a = b;
        this.b = y5aVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        long j = this.c;
        byte b3 = 1;
        y5a y5aVar = this.b;
        switch (b) {
            case 0:
                xo6 xo6Var = y5aVar.getMessagesController().W;
                long j2 = this.c;
                yxb yxbVar = (yxb) xo6Var.f(j2);
                if (yxbVar != null) {
                    yxbVar.unread_count = 0;
                    y5aVar.getMessagesController().X.l(yxbVar.id);
                }
                y5aVar.getMessagesStorage().a.b(new s5a(y5aVar, j2, b3));
                xl7 messagesStorage = y5aVar.getMessagesStorage();
                messagesStorage.a.b(new wj7(messagesStorage, 1, j2, (byte) 0));
                y5aVar.getNotificationCenter().k(3, new Object[0]);
                y5aVar.getNotificationCenter().k(44, Long.valueOf(j2), Boolean.FALSE, null);
                break;
            case 1:
                nm.h3(new s5a(y5aVar, j, b2));
                break;
            case 2:
                xx7 notificationsController = y5aVar.getNotificationsController();
                long j3 = this.c;
                notificationsController.L(null, j3, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                y5aVar.getNotificationsController().J(longSparseIntArray);
                break;
            default:
                y5aVar.getMessagesController().V(0, j, false);
                break;
        }
    }
}
