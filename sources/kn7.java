// default package

import android.graphics.Bitmap;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kn7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;

    public /* synthetic */ kn7(Object obj, boolean z, long j, long j2, byte b) {
        this.a = b;
        this.e = obj;
        this.b = z;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.ChatFull N0;
        long j;
        switch (this.a) {
            case 0:
                ep7 ep7Var = (ep7) this.e;
                boolean z = this.b;
                long j2 = this.c;
                long j3 = this.d;
                if (z && (N0 = ep7Var.N0(j2)) != null) {
                    N0.flags2 = dfe.b(N0.flags2, TLObject.FLAG_23, j3 != 0);
                    N0.guard_bot_id = j3;
                    ep7Var.getMessagesStorage().S1(N0, false);
                    v18 notificationCenter = ep7Var.getNotificationCenter();
                    Boolean bool = Boolean.FALSE;
                    notificationCenter.k(33, N0, 0, bool, bool);
                }
                ep7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            default:
                r5a r5aVar = (r5a) this.e;
                boolean z2 = this.b;
                long j4 = this.c;
                long j5 = this.d;
                if (r5aVar.k0 == 6) {
                    long j6 = 1000;
                    if (z2) {
                        long j7 = j4 + j5;
                        ArrayList arrayList = r5aVar.Q;
                        ArrayList arrayList2 = r5aVar.P;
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
                    r5aVar.N = j5;
                    r5aVar.W = 0L;
                    r5aVar.S = 0L;
                    r5aVar.T = j5;
                    r5aVar.D(2);
                    r5aVar.l.Y(r5aVar.c0, r5aVar.N * j6, r5aVar.u);
                    break;
                }
                break;
        }
    }
}
