// default package

import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class b5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y6a b;

    public /* synthetic */ b5a(y6a y6aVar, byte b) {
        this.a = b;
        this.b = y6aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y6a y6aVar = this.b;
        switch (b) {
            case 0:
                y6aVar.getClass();
                HashSet hashSet = mm5.a;
                py2 py2Var = cr5.z().p;
                if (((CountDownLatch) py2Var.c) == null) {
                    py2Var.c = new CountDownLatch(1);
                }
                mm5.b = true;
                mm5.e = false;
                mm5.g = false;
                ol.e3(new b5a(y6aVar, (byte) 2), 0L);
                break;
            case 1:
                ArrayList arrayList = y6aVar.C1;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ArrayList arrayList2 = y6aVar.D1;
                if (arrayList2 != null) {
                    arrayList2.clear();
                }
                ArrayList arrayList3 = y6aVar.F1;
                if (arrayList3 != null) {
                    arrayList3.clear();
                }
                y6aVar.r0.E(true);
                break;
            case 2:
                y6aVar.W1.start();
                break;
            case 3:
                y6aVar.B(true, true, true);
                break;
            default:
                es7 e = es7.e();
                b5a b5aVar = y6aVar.T1;
                e.e.remove(b5aVar);
                es7.e().d(b5aVar);
                break;
        }
    }
}
