// default package

import org.telegram.messenger.support.LongSparseIntArray;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class uf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mk7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int h;

    public /* synthetic */ uf7(mk7 mk7Var, long j, int i, boolean z, int i2, int i3, byte b) {
        this.a = b;
        this.b = mk7Var;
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
                nm.h3(new uf7(this.b, this.c, this.d, this.e, this.f, this.h, (byte) 1));
                break;
            default:
                mk7 mk7Var = this.b;
                dz7 notificationsController = mk7Var.getNotificationsController();
                long j = this.c;
                notificationsController.L(null, j, this.d, 0, this.e);
                g0c g0cVar = (g0c) mk7Var.W.f(j);
                if (g0cVar != null) {
                    int i2 = g0cVar.unread_count;
                    int i3 = this.f;
                    if (i3 != 0) {
                        int i4 = g0cVar.top_message;
                        int i5 = this.h;
                        if (i5 > i4) {
                            int max = Math.max(i2 - i3, 0);
                            g0cVar.unread_count = max;
                            if (i5 != Integer.MAX_VALUE && max > (i = i5 - g0cVar.top_message)) {
                                g0cVar.unread_count = i;
                            }
                            z = g0cVar.unread_mark;
                            if (z) {
                                g0cVar.unread_mark = false;
                                mk7Var.getMessagesStorage().M1(g0cVar.id, false);
                            }
                            if ((i2 == 0 || z) && g0cVar.unread_count == 0) {
                                mk7Var.t2(j, 0L, null);
                                if (mk7Var.m0()) {
                                    mk7Var.m5(null);
                                    mk7Var.getNotificationCenter().k(3, new Object[0]);
                                }
                            }
                            mk7Var.getNotificationCenter().k(2, 256);
                        }
                    }
                    g0cVar.unread_count = 0;
                    z = g0cVar.unread_mark;
                    if (z) {
                    }
                    if (i2 == 0) {
                    }
                    mk7Var.t2(j, 0L, null);
                    if (mk7Var.m0()) {
                    }
                    mk7Var.getNotificationCenter().k(2, 256);
                }
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j, 0);
                mk7Var.getNotificationsController().J(longSparseIntArray);
                break;
        }
    }
}
