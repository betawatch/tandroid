// default package

import org.telegram.messenger.support.LongSparseIntArray;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class ne7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gj7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int h;

    public /* synthetic */ ne7(gj7 gj7Var, long j, int i, boolean z, int i2, int i3, byte b) {
        this.a = b;
        this.b = gj7Var;
        this.c = j;
        this.d = i;
        this.e = z;
        this.f = i2;
        this.h = i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0068  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        int i;
        switch (this.a) {
            case 0:
                nm.h3(new ne7(this.b, this.c, this.d, this.e, this.f, this.h, (byte) 1));
                break;
            default:
                gj7 gj7Var = this.b;
                xx7 notificationsController = gj7Var.getNotificationsController();
                long j = this.c;
                notificationsController.L(null, j, this.d, 0, this.e);
                yxb yxbVar = (yxb) gj7Var.W.f(j);
                if (yxbVar != null) {
                    int i2 = yxbVar.unread_count;
                    int i3 = this.f;
                    if (i3 != 0) {
                        int i4 = yxbVar.top_message;
                        int i5 = this.h;
                        if (i5 > i4) {
                            int max = Math.max(i2 - i3, 0);
                            yxbVar.unread_count = max;
                            if (i5 != Integer.MAX_VALUE && max > (i = i5 - yxbVar.top_message)) {
                                yxbVar.unread_count = i;
                            }
                            z = yxbVar.unread_mark;
                            if (z) {
                                yxbVar.unread_mark = false;
                                gj7Var.getMessagesStorage().L1(yxbVar.id, false);
                            }
                            if ((i2 == 0 || z) && yxbVar.unread_count == 0) {
                                gj7Var.t2(j, 0L, null);
                                if (gj7Var.m0()) {
                                    gj7Var.o5(null);
                                    gj7Var.getNotificationCenter().k(3, new Object[0]);
                                }
                            }
                            gj7Var.getNotificationCenter().k(2, 256);
                        }
                    }
                    yxbVar.unread_count = 0;
                    z = yxbVar.unread_mark;
                    if (z) {
                    }
                    if (i2 == 0) {
                    }
                    gj7Var.t2(j, 0L, null);
                    if (gj7Var.m0()) {
                    }
                    gj7Var.getNotificationCenter().k(2, 256);
                }
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j, 0);
                gj7Var.getNotificationsController().J(longSparseIntArray);
                break;
        }
    }
}
