// default package

import android.graphics.Bitmap;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class qe7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;

    public /* synthetic */ qe7(Object obj, boolean z, long j, long j2, byte b) {
        this.a = b;
        this.e = obj;
        this.b = z;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        lqb P0;
        long j;
        switch (this.a) {
            case 0:
                gg7 gg7Var = (gg7) this.e;
                boolean z = this.b;
                long j2 = this.c;
                long j3 = this.d;
                if (z && (P0 = gg7Var.P0(j2)) != null) {
                    P0.flags2 = o3h.b(P0.flags2, TLObject.FLAG_23, j3 != 0);
                    P0.guard_bot_id = j3;
                    gg7Var.getMessagesStorage().U1(P0, false);
                    ws7 notificationCenter = gg7Var.getNotificationCenter();
                    Boolean bool = Boolean.FALSE;
                    notificationCenter.k(33, P0, 0, bool, bool);
                }
                gg7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            default:
                kt9 kt9Var = (kt9) this.e;
                boolean z2 = this.b;
                long j4 = this.c;
                long j5 = this.d;
                if (kt9Var.l0 == 6) {
                    long j6 = 1000;
                    if (z2) {
                        long j7 = j4 + j5;
                        ArrayList arrayList = kt9Var.Q;
                        ArrayList arrayList2 = kt9Var.P;
                        int size = arrayList2.size() - 1;
                        while (size >= 0) {
                            long longValue = ((Long) arrayList.get(size)).longValue();
                            long j8 = j4 * j6;
                            if (longValue < j8 || longValue > j7 * j6) {
                                j = j6;
                                ((Bitmap) arrayList2.remove(size)).recycle();
                                arrayList.remove(size);
                            } else {
                                j = j6;
                                arrayList.set(size, Long.valueOf(Math.max(0L, longValue - j8)));
                            }
                            size--;
                            j6 = j;
                        }
                    }
                    kt9Var.N = j5;
                    kt9Var.W = 0L;
                    kt9Var.S = 0L;
                    kt9Var.T = j5;
                    kt9Var.F(2);
                    kt9Var.l.a0(kt9Var.c0, kt9Var.N * j6, kt9Var.u);
                    break;
                }
                break;
        }
    }
}
