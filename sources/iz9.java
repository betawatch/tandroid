// default package

import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class iz9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d1a b;

    public /* synthetic */ iz9(d1a d1aVar, byte b) {
        this.a = b;
        this.b = d1aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d1a d1aVar = this.b;
        switch (b) {
            case 0:
                d1aVar.getClass();
                HashSet hashSet = ek5.a;
                bw2 bw2Var = uo5.z().p;
                if (((CountDownLatch) bw2Var.c) == null) {
                    bw2Var.c = new CountDownLatch(1);
                }
                ek5.b = true;
                ek5.e = false;
                ek5.g = false;
                pm.i3(new iz9(d1aVar, (byte) 2), 0L);
                break;
            case 1:
                ArrayList arrayList = d1aVar.F1;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ArrayList arrayList2 = d1aVar.G1;
                if (arrayList2 != null) {
                    arrayList2.clear();
                }
                ArrayList arrayList3 = d1aVar.I1;
                if (arrayList3 != null) {
                    arrayList3.clear();
                }
                d1aVar.u0.E(true);
                break;
            case 2:
                d1aVar.Z1.start();
                break;
            case 3:
                d1aVar.A(true, true, true);
                break;
            default:
                jq7 e = jq7.e();
                iz9 iz9Var = d1aVar.W1;
                e.e.remove(iz9Var);
                jq7.e().d(iz9Var);
                break;
        }
    }
}
