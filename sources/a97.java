// default package

import org.telegram.messenger.support.LongSparseIntArray;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class a97 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rd7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ boolean f;

    public /* synthetic */ a97(rd7 rd7Var, long j, int i, int i2, boolean z, byte b) {
        this.a = b;
        this.b = rd7Var;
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
                pm.h3(new a97(this.b, this.c, this.d, this.e, this.f, (byte) 1));
                break;
            default:
                rd7 rd7Var = this.b;
                xj6 xj6Var = rd7Var.W;
                long j2 = this.c;
                krb krbVar = (krb) xj6Var.f(j2);
                int i2 = this.e;
                if (krbVar != null) {
                    int i3 = krbVar.unread_count;
                    int i4 = this.d;
                    if (i4 == 0 || i2 >= krbVar.top_message) {
                        krbVar.unread_count = 0;
                    } else {
                        int max = Math.max(i3 - i4, 0);
                        krbVar.unread_count = max;
                        if (i2 != Integer.MIN_VALUE && max > (i = krbVar.top_message - i2)) {
                            krbVar.unread_count = i;
                        }
                    }
                    boolean z = krbVar.unread_mark;
                    if (z) {
                        krbVar.unread_mark = false;
                        rd7Var.getMessagesStorage().M1(krbVar.id, false);
                    }
                    if ((i3 != 0 || z) && krbVar.unread_count == 0) {
                        j = j2;
                        rd7Var.t2(j, 0L, null);
                        if (rd7Var.m0()) {
                            rd7Var.m5(null);
                            rd7Var.getNotificationCenter().k(3, new Object[0]);
                        }
                    } else {
                        j = j2;
                    }
                    rd7Var.getNotificationCenter().k(2, 256);
                } else {
                    j = j2;
                }
                long j3 = j;
                if (!this.f) {
                    rd7Var.getNotificationsController().Q(null, j3, 0, i2, false);
                    LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                    longSparseIntArray.put(j3, 0);
                    rd7Var.getNotificationsController().O(longSparseIntArray);
                    break;
                } else {
                    rd7Var.getNotificationsController().Q(null, j3, 0, i2, true);
                    LongSparseIntArray longSparseIntArray2 = new LongSparseIntArray(1);
                    longSparseIntArray2.put(j3, -1);
                    rd7Var.getNotificationsController().O(longSparseIntArray2);
                    break;
                }
                break;
        }
    }
}
