// default package

import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g8a b;

    public /* synthetic */ j6a(g8a g8aVar, byte b) {
        this.a = b;
        this.b = g8aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g8a g8aVar = this.b;
        switch (b) {
            case 0:
                g8aVar.getClass();
                HashSet hashSet = um5.a;
                py2 py2Var = kr5.z().p;
                if (((CountDownLatch) py2Var.c) == null) {
                    py2Var.c = new CountDownLatch(1);
                }
                um5.b = true;
                um5.e = false;
                um5.g = false;
                pl.f3(new j6a(g8aVar, (byte) 2), 0L);
                break;
            case 1:
                ArrayList arrayList = g8aVar.C1;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ArrayList arrayList2 = g8aVar.D1;
                if (arrayList2 != null) {
                    arrayList2.clear();
                }
                ArrayList arrayList3 = g8aVar.F1;
                if (arrayList3 != null) {
                    arrayList3.clear();
                }
                g8aVar.r0.E(true);
                break;
            case 2:
                g8aVar.W1.start();
                break;
            case 3:
                g8aVar.B(true, true, true);
                break;
            default:
                rt7 e = rt7.e();
                j6a j6aVar = g8aVar.T1;
                e.e.remove(j6aVar);
                rt7.e().d(j6aVar);
                break;
        }
    }
}
