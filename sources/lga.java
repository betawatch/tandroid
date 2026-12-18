// default package

import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lga implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iia b;

    public /* synthetic */ lga(iia iiaVar, byte b) {
        this.a = b;
        this.b = iiaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iia iiaVar = this.b;
        switch (b) {
            case 0:
                iiaVar.getClass();
                HashSet hashSet = vt5.a;
                o03 o03Var = py5.z().p;
                if (((CountDownLatch) o03Var.c) == null) {
                    o03Var.c = new CountDownLatch(1);
                }
                vt5.b = true;
                vt5.e = false;
                vt5.g = false;
                cm.g3(new lga(iiaVar, (byte) 2), 0L);
                break;
            case 1:
                ArrayList arrayList = iiaVar.F1;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ArrayList arrayList2 = iiaVar.G1;
                if (arrayList2 != null) {
                    arrayList2.clear();
                }
                ArrayList arrayList3 = iiaVar.I1;
                if (arrayList3 != null) {
                    arrayList3.clear();
                }
                iiaVar.u0.E(true);
                break;
            case 2:
                iiaVar.Z1.start();
                break;
            case 3:
                iiaVar.A(true, true, true);
                break;
            default:
                v18 e = v18.e();
                lga lgaVar = iiaVar.W1;
                e.e.remove(lgaVar);
                v18.e().d(lgaVar);
                break;
        }
    }
}
