// default package

import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r8a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ paa b;

    public /* synthetic */ r8a(paa paaVar, byte b) {
        this.a = b;
        this.b = paaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        paa paaVar = this.b;
        switch (b) {
            case 0:
                paaVar.getClass();
                HashSet hashSet = dp5.a;
                jz2 jz2Var = ut5.z().p;
                if (((CountDownLatch) jz2Var.c) == null) {
                    jz2Var.c = new CountDownLatch(1);
                }
                dp5.b = true;
                dp5.e = false;
                dp5.g = false;
                bm.g3(new r8a(paaVar, (byte) 2), 0L);
                break;
            case 1:
                ArrayList arrayList = paaVar.C1;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ArrayList arrayList2 = paaVar.D1;
                if (arrayList2 != null) {
                    arrayList2.clear();
                }
                ArrayList arrayList3 = paaVar.F1;
                if (arrayList3 != null) {
                    arrayList3.clear();
                }
                paaVar.r0.E(true);
                break;
            case 2:
                paaVar.W1.start();
                break;
            case 3:
                paaVar.B(true, true, true);
                break;
            default:
                uv7 e = uv7.e();
                r8a r8aVar = paaVar.T1;
                e.e.remove(r8aVar);
                uv7.e().d(r8aVar);
                break;
        }
    }
}
