// default package

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class tc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kh7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ boolean f;

    public /* synthetic */ tc7(kh7 kh7Var, long j, int i, int i2, boolean z, byte b) {
        this.a = b;
        this.b = kh7Var;
        this.c = j;
        this.d = i;
        this.e = i2;
        this.f = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        int i;
        switch (this.a) {
            case 0:
                pl.e3(new tc7(this.b, this.c, this.d, this.e, this.f, (byte) 1));
                break;
            default:
                kh7 kh7Var = this.b;
                lm6 lm6Var = kh7Var.T;
                long j2 = this.c;
                TLRPC.Dialog dialog = (TLRPC.Dialog) lm6Var.f(j2);
                int i2 = this.e;
                if (dialog != null) {
                    int i3 = dialog.unread_count;
                    int i4 = this.d;
                    if (i4 == 0 || i2 >= dialog.top_message) {
                        dialog.unread_count = 0;
                    } else {
                        int max = Math.max(i3 - i4, 0);
                        dialog.unread_count = max;
                        if (i2 != Integer.MIN_VALUE && max > (i = dialog.top_message - i2)) {
                            dialog.unread_count = i;
                        }
                    }
                    boolean z = dialog.unread_mark;
                    if (z) {
                        dialog.unread_mark = false;
                        kh7Var.getMessagesStorage().I1(dialog.id, false);
                    }
                    if ((i3 != 0 || z) && dialog.unread_count == 0) {
                        j = j2;
                        kh7Var.p2(j, 0L, null);
                        if (kh7Var.l0()) {
                            kh7Var.i5(null);
                            kh7Var.getNotificationCenter().k(3, new Object[0]);
                        }
                    } else {
                        j = j2;
                    }
                    kh7Var.getNotificationCenter().k(2, 256);
                } else {
                    j = j2;
                }
                long j3 = j;
                if (!this.f) {
                    kh7Var.getNotificationsController().L(null, j3, 0, i2, false);
                    LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                    longSparseIntArray.put(j3, 0);
                    kh7Var.getNotificationsController().J(longSparseIntArray);
                    break;
                } else {
                    kh7Var.getNotificationsController().L(null, j3, 0, i2, true);
                    LongSparseIntArray longSparseIntArray2 = new LongSparseIntArray(1);
                    longSparseIntArray2.put(j3, -1);
                    kh7Var.getNotificationsController().J(longSparseIntArray2);
                    break;
                }
                break;
        }
    }
}
