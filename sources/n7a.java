// default package

import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n7a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m9a b;

    public /* synthetic */ n7a(m9a m9aVar, byte b) {
        this.a = b;
        this.b = m9aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m9a m9aVar = this.b;
        switch (b) {
            case 0:
                m9aVar.getClass();
                HashSet hashSet = eo5.a;
                zy2 zy2Var = vs5.z().p;
                if (((CountDownLatch) zy2Var.c) == null) {
                    zy2Var.c = new CountDownLatch(1);
                }
                eo5.b = true;
                eo5.e = false;
                eo5.g = false;
                bm.g3(new n7a(m9aVar, (byte) 2), 0L);
                break;
            case 1:
                ArrayList arrayList = m9aVar.C1;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ArrayList arrayList2 = m9aVar.D1;
                if (arrayList2 != null) {
                    arrayList2.clear();
                }
                ArrayList arrayList3 = m9aVar.F1;
                if (arrayList3 != null) {
                    arrayList3.clear();
                }
                m9aVar.r0.E(true);
                break;
            case 2:
                m9aVar.W1.start();
                break;
            case 3:
                m9aVar.B(true, true, true);
                break;
            default:
                dv7 e = dv7.e();
                n7a n7aVar = m9aVar.T1;
                e.e.remove(n7aVar);
                dv7.e().d(n7aVar);
                break;
        }
    }
}
