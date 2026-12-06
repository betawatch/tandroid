// default package

import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class t6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r8a b;

    public /* synthetic */ t6a(r8a r8aVar, byte b) {
        this.a = b;
        this.b = r8aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        r8a r8aVar = this.b;
        switch (b) {
            case 0:
                r8aVar.getClass();
                HashSet hashSet = an5.a;
                uy2 uy2Var = rr5.z().p;
                if (((CountDownLatch) uy2Var.c) == null) {
                    uy2Var.c = new CountDownLatch(1);
                }
                an5.b = true;
                an5.e = false;
                an5.g = false;
                ul.f3(new t6a(r8aVar, (byte) 2), 0L);
                break;
            case 1:
                ArrayList arrayList = r8aVar.C1;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ArrayList arrayList2 = r8aVar.D1;
                if (arrayList2 != null) {
                    arrayList2.clear();
                }
                ArrayList arrayList3 = r8aVar.F1;
                if (arrayList3 != null) {
                    arrayList3.clear();
                }
                r8aVar.r0.E(true);
                break;
            case 2:
                r8aVar.W1.start();
                break;
            case 3:
                r8aVar.B(true, true, true);
                break;
            default:
                yt7 e = yt7.e();
                t6a t6aVar = r8aVar.T1;
                e.e.remove(t6aVar);
                yt7.e().d(t6aVar);
                break;
        }
    }
}
