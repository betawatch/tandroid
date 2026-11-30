// default package

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ra7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ef7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int h;

    public /* synthetic */ ra7(ef7 ef7Var, long j, int i, boolean z, int i2, int i3, byte b) {
        this.a = b;
        this.b = ef7Var;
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
                hl.d3(new ra7(this.b, this.c, this.d, this.e, this.f, this.h, (byte) 1));
                break;
            default:
                ef7 ef7Var = this.b;
                ls7 notificationsController = ef7Var.getNotificationsController();
                long j = this.c;
                notificationsController.L(null, j, this.d, 0, this.e);
                TLRPC.Dialog dialog = (TLRPC.Dialog) ef7Var.R.f(j);
                if (dialog != null) {
                    int i2 = dialog.unread_count;
                    int i3 = this.f;
                    if (i3 != 0) {
                        int i4 = dialog.top_message;
                        int i5 = this.h;
                        if (i5 > i4) {
                            int max = Math.max(i2 - i3, 0);
                            dialog.unread_count = max;
                            if (i5 != Integer.MAX_VALUE && max > (i = i5 - dialog.top_message)) {
                                dialog.unread_count = i;
                            }
                            z = dialog.unread_mark;
                            if (z) {
                                dialog.unread_mark = false;
                                ef7Var.getMessagesStorage().H1(dialog.id, false);
                            }
                            if ((i2 == 0 || z) && dialog.unread_count == 0) {
                                ef7Var.p2(j, 0L, null);
                                if (ef7Var.l0()) {
                                    ef7Var.h5(null);
                                    ef7Var.getNotificationCenter().k(3, new Object[0]);
                                }
                            }
                            ef7Var.getNotificationCenter().k(2, 256);
                        }
                    }
                    dialog.unread_count = 0;
                    z = dialog.unread_mark;
                    if (z) {
                    }
                    if (i2 == 0) {
                    }
                    ef7Var.p2(j, 0L, null);
                    if (ef7Var.l0()) {
                    }
                    ef7Var.getNotificationCenter().k(2, 256);
                }
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j, 0);
                ef7Var.getNotificationsController().J(longSparseIntArray);
                break;
        }
    }
}
