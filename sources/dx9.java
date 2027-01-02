// default package

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class dx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jx9 b;
    public final /* synthetic */ long c;

    public /* synthetic */ dx9(jx9 jx9Var, long j, byte b) {
        this.a = b;
        this.b = jx9Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        long j = this.c;
        byte b3 = 1;
        jx9 jx9Var = this.b;
        switch (b) {
            case 0:
                xj6 xj6Var = jx9Var.getMessagesController().W;
                long j2 = this.c;
                krb krbVar = (krb) xj6Var.f(j2);
                if (krbVar != null) {
                    krbVar.unread_count = 0;
                    jx9Var.getMessagesController().X.l(krbVar.id);
                }
                jx9Var.getMessagesStorage().a.b(new dx9(jx9Var, j2, b3));
                hg7 messagesStorage = jx9Var.getMessagesStorage();
                messagesStorage.a.b(new ie7(messagesStorage, 1, j2, (byte) 0));
                jx9Var.getNotificationCenter().k(3, new Object[0]);
                jx9Var.getNotificationCenter().k(44, Long.valueOf(j2), Boolean.FALSE, null);
                break;
            case 1:
                pm.h3(new dx9(jx9Var, j, b2));
                break;
            case 2:
                is7 notificationsController = jx9Var.getNotificationsController();
                long j3 = this.c;
                notificationsController.Q(null, j3, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                jx9Var.getNotificationsController().O(longSparseIntArray);
                break;
            default:
                jx9Var.getMessagesController().V(0, j, false);
                break;
        }
    }
}
