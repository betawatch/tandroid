// default package

import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l8a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jaa b;

    public /* synthetic */ l8a(jaa jaaVar, byte b) {
        this.a = b;
        this.b = jaaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jaa jaaVar = this.b;
        switch (b) {
            case 0:
                jaaVar.getClass();
                HashSet hashSet = yo5.a;
                jz2 jz2Var = pt5.z().p;
                if (((CountDownLatch) jz2Var.c) == null) {
                    jz2Var.c = new CountDownLatch(1);
                }
                yo5.b = true;
                yo5.e = false;
                yo5.g = false;
                bm.g3(new l8a(jaaVar, (byte) 2), 0L);
                break;
            case 1:
                ArrayList arrayList = jaaVar.C1;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ArrayList arrayList2 = jaaVar.D1;
                if (arrayList2 != null) {
                    arrayList2.clear();
                }
                ArrayList arrayList3 = jaaVar.F1;
                if (arrayList3 != null) {
                    arrayList3.clear();
                }
                jaaVar.r0.E(true);
                break;
            case 2:
                jaaVar.W1.start();
                break;
            case 3:
                jaaVar.B(true, true, true);
                break;
            default:
                ov7 e = ov7.e();
                l8a l8aVar = jaaVar.T1;
                e.e.remove(l8aVar);
                ov7.e().d(l8aVar);
                break;
        }
    }
}
