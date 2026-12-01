// default package

import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k4a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h6a b;

    public /* synthetic */ k4a(h6a h6aVar, byte b) {
        this.a = b;
        this.b = h6aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h6a h6aVar = this.b;
        switch (b) {
            case 0:
                h6aVar.getClass();
                HashSet hashSet = sl5.a;
                wx2 wx2Var = iq5.z().p;
                if (((CountDownLatch) wx2Var.c) == null) {
                    wx2Var.c = new CountDownLatch(1);
                }
                sl5.b = true;
                sl5.e = false;
                sl5.g = false;
                gl.e3(new k4a(h6aVar, (byte) 2), 0L);
                break;
            case 1:
                ArrayList arrayList = h6aVar.C1;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ArrayList arrayList2 = h6aVar.D1;
                if (arrayList2 != null) {
                    arrayList2.clear();
                }
                ArrayList arrayList3 = h6aVar.F1;
                if (arrayList3 != null) {
                    arrayList3.clear();
                }
                h6aVar.r0.E(true);
                break;
            case 2:
                h6aVar.W1.start();
                break;
            case 3:
                h6aVar.B(true, true, true);
                break;
            default:
                nr7 e = nr7.e();
                k4a k4aVar = h6aVar.T1;
                e.e.remove(k4aVar);
                nr7.e().d(k4aVar);
                break;
        }
    }
}
