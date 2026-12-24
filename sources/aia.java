// default package

import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aia implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xja b;

    public /* synthetic */ aia(xja xjaVar, byte b) {
        this.a = b;
        this.b = xjaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xja xjaVar = this.b;
        switch (b) {
            case 0:
                xjaVar.getClass();
                HashSet hashSet = cv5.a;
                q13 q13Var = wz5.z().p;
                if (((CountDownLatch) q13Var.c) == null) {
                    q13Var.c = new CountDownLatch(1);
                }
                cv5.b = true;
                cv5.e = false;
                cv5.g = false;
                cn.h3(new aia(xjaVar, (byte) 2), 0L);
                break;
            case 1:
                ArrayList arrayList = xjaVar.F1;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ArrayList arrayList2 = xjaVar.G1;
                if (arrayList2 != null) {
                    arrayList2.clear();
                }
                ArrayList arrayList3 = xjaVar.I1;
                if (arrayList3 != null) {
                    arrayList3.clear();
                }
                xjaVar.u0.E(true);
                break;
            case 2:
                xjaVar.Z1.start();
                break;
            case 3:
                xjaVar.A(true, true, true);
                break;
            default:
                j38 e = j38.e();
                aia aiaVar = xjaVar.W1;
                e.e.remove(aiaVar);
                j38.e().d(aiaVar);
                break;
        }
    }
}
