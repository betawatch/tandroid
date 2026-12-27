// default package

import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tga implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pia b;

    public /* synthetic */ tga(pia piaVar, byte b) {
        this.a = b;
        this.b = piaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pia piaVar = this.b;
        switch (b) {
            case 0:
                piaVar.getClass();
                HashSet hashSet = ru5.a;
                h13 h13Var = lz5.z().p;
                if (((CountDownLatch) h13Var.c) == null) {
                    h13Var.c = new CountDownLatch(1);
                }
                ru5.b = true;
                ru5.e = false;
                ru5.g = false;
                an.i3(new tga(piaVar, (byte) 2), 0L);
                break;
            case 1:
                ArrayList arrayList = piaVar.F1;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ArrayList arrayList2 = piaVar.G1;
                if (arrayList2 != null) {
                    arrayList2.clear();
                }
                ArrayList arrayList3 = piaVar.I1;
                if (arrayList3 != null) {
                    arrayList3.clear();
                }
                piaVar.u0.E(true);
                break;
            case 2:
                piaVar.Z1.start();
                break;
            case 3:
                piaVar.A(true, true, true);
                break;
            default:
                q28 e = q28.e();
                tga tgaVar = piaVar.W1;
                e.e.remove(tgaVar);
                q28.e().d(tgaVar);
                break;
        }
    }
}
