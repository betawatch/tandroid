// default package

import org.telegram.messenger.support.LongSparseIntArray;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class b97 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rd7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int h;

    public /* synthetic */ b97(rd7 rd7Var, long j, int i, boolean z, int i2, int i3, byte b) {
        this.a = b;
        this.b = rd7Var;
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
                pm.h3(new b97(this.b, this.c, this.d, this.e, this.f, this.h, (byte) 1));
                break;
            default:
                rd7 rd7Var = this.b;
                is7 notificationsController = rd7Var.getNotificationsController();
                long j = this.c;
                notificationsController.Q(null, j, this.d, 0, this.e);
                krb krbVar = (krb) rd7Var.W.f(j);
                if (krbVar != null) {
                    int i2 = krbVar.unread_count;
                    int i3 = this.f;
                    if (i3 != 0) {
                        int i4 = krbVar.top_message;
                        int i5 = this.h;
                        if (i5 > i4) {
                            int max = Math.max(i2 - i3, 0);
                            krbVar.unread_count = max;
                            if (i5 != Integer.MAX_VALUE && max > (i = i5 - krbVar.top_message)) {
                                krbVar.unread_count = i;
                            }
                            z = krbVar.unread_mark;
                            if (z) {
                                krbVar.unread_mark = false;
                                rd7Var.getMessagesStorage().M1(krbVar.id, false);
                            }
                            if ((i2 == 0 || z) && krbVar.unread_count == 0) {
                                rd7Var.t2(j, 0L, null);
                                if (rd7Var.m0()) {
                                    rd7Var.m5(null);
                                    rd7Var.getNotificationCenter().k(3, new Object[0]);
                                }
                            }
                            rd7Var.getNotificationCenter().k(2, 256);
                        }
                    }
                    krbVar.unread_count = 0;
                    z = krbVar.unread_mark;
                    if (z) {
                    }
                    if (i2 == 0) {
                    }
                    rd7Var.t2(j, 0L, null);
                    if (rd7Var.m0()) {
                    }
                    rd7Var.getNotificationCenter().k(2, 256);
                }
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j, 0);
                rd7Var.getNotificationsController().O(longSparseIntArray);
                break;
        }
    }
}
