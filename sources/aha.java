// default package

import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class aha implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xia b;

    public /* synthetic */ aha(xia xiaVar, byte b) {
        this.a = b;
        this.b = xiaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xia xiaVar = this.b;
        switch (b) {
            case 0:
                xiaVar.getClass();
                HashSet hashSet = yu5.a;
                o13 o13Var = sz5.z().p;
                if (((CountDownLatch) o13Var.c) == null) {
                    o13Var.c = new CountDownLatch(1);
                }
                yu5.b = true;
                yu5.e = false;
                yu5.g = false;
                cn.h3(new aha(xiaVar, (byte) 2), 0L);
                break;
            case 1:
                ArrayList arrayList = xiaVar.F1;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ArrayList arrayList2 = xiaVar.G1;
                if (arrayList2 != null) {
                    arrayList2.clear();
                }
                ArrayList arrayList3 = xiaVar.I1;
                if (arrayList3 != null) {
                    arrayList3.clear();
                }
                xiaVar.u0.E(true);
                break;
            case 2:
                xiaVar.Z1.start();
                break;
            case 3:
                xiaVar.A(true, true, true);
                break;
            default:
                v28 e = v28.e();
                aha ahaVar = xiaVar.W1;
                e.e.remove(ahaVar);
                v28.e().d(ahaVar);
                break;
        }
    }
}
