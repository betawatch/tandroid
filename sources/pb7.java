// default package

import org.telegram.messenger.support.LongSparseIntArray;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class pb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gg7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int h;

    public /* synthetic */ pb7(gg7 gg7Var, long j, int i, boolean z, int i2, int i3, byte b) {
        this.a = b;
        this.b = gg7Var;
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
                pm.h3(new pb7(this.b, this.c, this.d, this.e, this.f, this.h, (byte) 1));
                break;
            default:
                gg7 gg7Var = this.b;
                vu7 notificationsController = gg7Var.getNotificationsController();
                long j = this.c;
                notificationsController.O(null, j, this.d, 0, this.e);
                qub qubVar = (qub) gg7Var.W.f(j);
                if (qubVar != null) {
                    int i2 = qubVar.unread_count;
                    int i3 = this.f;
                    if (i3 != 0) {
                        int i4 = qubVar.top_message;
                        int i5 = this.h;
                        if (i5 > i4) {
                            int max = Math.max(i2 - i3, 0);
                            qubVar.unread_count = max;
                            if (i5 != Integer.MAX_VALUE && max > (i = i5 - qubVar.top_message)) {
                                qubVar.unread_count = i;
                            }
                            z = qubVar.unread_mark;
                            if (z) {
                                qubVar.unread_mark = false;
                                gg7Var.getMessagesStorage().M1(qubVar.id, false);
                            }
                            if ((i2 == 0 || z) && qubVar.unread_count == 0) {
                                gg7Var.t2(j, 0L, null);
                                if (gg7Var.m0()) {
                                    gg7Var.m5(null);
                                    gg7Var.getNotificationCenter().k(3, new Object[0]);
                                }
                            }
                            gg7Var.getNotificationCenter().k(2, 256);
                        }
                    }
                    qubVar.unread_count = 0;
                    z = qubVar.unread_mark;
                    if (z) {
                    }
                    if (i2 == 0) {
                    }
                    gg7Var.t2(j, 0L, null);
                    if (gg7Var.m0()) {
                    }
                    gg7Var.getNotificationCenter().k(2, 256);
                }
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j, 0);
                gg7Var.getNotificationsController().M(longSparseIntArray);
                break;
        }
    }
}
