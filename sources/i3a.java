// default package

import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i3a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f5a b;

    public /* synthetic */ i3a(f5a f5aVar, byte b) {
        this.a = b;
        this.b = f5aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f5a f5aVar = this.b;
        switch (b) {
            case 0:
                f5aVar.getClass();
                HashSet hashSet = uk5.a;
                dx2 dx2Var = lp5.z().p;
                if (((CountDownLatch) dx2Var.c) == null) {
                    dx2Var.c = new CountDownLatch(1);
                }
                uk5.b = true;
                uk5.e = false;
                uk5.g = false;
                hl.e3(new i3a(f5aVar, (byte) 2), 0L);
                break;
            case 1:
                ArrayList arrayList = f5aVar.C1;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ArrayList arrayList2 = f5aVar.D1;
                if (arrayList2 != null) {
                    arrayList2.clear();
                }
                ArrayList arrayList3 = f5aVar.F1;
                if (arrayList3 != null) {
                    arrayList3.clear();
                }
                f5aVar.r0.E(true);
                break;
            case 2:
                f5aVar.W1.start();
                break;
            case 3:
                f5aVar.B(true, true, true);
                break;
            default:
                lq7 e = lq7.e();
                i3a i3aVar = f5aVar.T1;
                e.e.remove(i3aVar);
                lq7.e().d(i3aVar);
                break;
        }
    }
}
