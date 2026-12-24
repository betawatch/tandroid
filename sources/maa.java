// default package

import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class maa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jca b;

    public /* synthetic */ maa(jca jcaVar, byte b) {
        this.a = b;
        this.b = jcaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jca jcaVar = this.b;
        switch (b) {
            case 0:
                jcaVar.getClass();
                HashSet hashSet = op5.a;
                gz2 gz2Var = fu5.z().p;
                if (((CountDownLatch) gz2Var.c) == null) {
                    gz2Var.c = new CountDownLatch(1);
                }
                op5.b = true;
                op5.e = false;
                op5.g = false;
                bm.h3(new maa(jcaVar, (byte) 2), 0L);
                break;
            case 1:
                ArrayList arrayList = jcaVar.C1;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ArrayList arrayList2 = jcaVar.D1;
                if (arrayList2 != null) {
                    arrayList2.clear();
                }
                ArrayList arrayList3 = jcaVar.F1;
                if (arrayList3 != null) {
                    arrayList3.clear();
                }
                jcaVar.r0.E(true);
                break;
            case 2:
                jcaVar.W1.start();
                break;
            case 3:
                jcaVar.A(true, true, true);
                break;
            default:
                xw7 e = xw7.e();
                maa maaVar = jcaVar.T1;
                e.e.remove(maaVar);
                xw7.e().d(maaVar);
                break;
        }
    }
}
