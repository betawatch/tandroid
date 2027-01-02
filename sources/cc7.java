// default package

import android.graphics.Bitmap;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class cc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;

    public /* synthetic */ cc7(Object obj, boolean z, long j, long j2, byte b) {
        this.a = b;
        this.e = obj;
        this.b = z;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        nlb P0;
        long j;
        switch (this.a) {
            case 0:
                rd7 rd7Var = (rd7) this.e;
                boolean z = this.b;
                long j2 = this.c;
                long j3 = this.d;
                if (z && (P0 = rd7Var.P0(j2)) != null) {
                    P0.flags2 = h3h.b(P0.flags2, TLObject.FLAG_23, j3 != 0);
                    P0.guard_bot_id = j3;
                    rd7Var.getMessagesStorage().U1(P0, false);
                    jq7 notificationCenter = rd7Var.getNotificationCenter();
                    Boolean bool = Boolean.FALSE;
                    notificationCenter.k(33, P0, 0, bool, bool);
                }
                rd7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            default:
                bp9 bp9Var = (bp9) this.e;
                boolean z2 = this.b;
                long j4 = this.c;
                long j5 = this.d;
                if (bp9Var.l0 == 6) {
                    long j6 = 1000;
                    if (z2) {
                        long j7 = j4 + j5;
                        ArrayList arrayList = bp9Var.Q;
                        ArrayList arrayList2 = bp9Var.P;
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
                    bp9Var.N = j5;
                    bp9Var.W = 0L;
                    bp9Var.S = 0L;
                    bp9Var.T = j5;
                    bp9Var.F(2);
                    bp9Var.l.a0(bp9Var.c0, bp9Var.N * j6, bp9Var.u);
                    break;
                }
                break;
        }
    }
}
