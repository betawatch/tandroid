// default package

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class qt6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ cw6 b;
    public final /* synthetic */ vi7 c;
    public final /* synthetic */ fac d;

    public /* synthetic */ qt6(cw6 cw6Var, vi7 vi7Var, fac facVar) {
        this.b = cw6Var;
        this.c = vi7Var;
        this.d = facVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fac facVar = this.d;
        vi7 vi7Var = this.c;
        cw6 cw6Var = this.b;
        switch (b) {
            case 0:
                cw6Var.getNotificationCenter().k(72, facVar, vi7Var);
                break;
            default:
                bm6 bm6Var = cw6Var.E1;
                HashMap hashMap = cw6Var.D1;
                fac facVar2 = (fac) hashMap.get(vi7Var);
                hashMap.put(vi7Var, facVar);
                bm6 bm6Var2 = cw6Var.C1;
                ArrayList arrayList = (ArrayList) bm6Var2.f(vi7Var.a);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(facVar);
                bm6Var2.k(vi7Var.a, arrayList);
                if (z77.w0(facVar) == 0) {
                    if (facVar2 != null) {
                        bm6Var.e(facVar2.id);
                    }
                    bm6Var.k(facVar.id, vi7Var);
                }
                cw6Var.getNotificationCenter().k(72, facVar, vi7Var);
                break;
        }
    }

    public /* synthetic */ qt6(cw6 cw6Var, fac facVar, vi7 vi7Var) {
        this.b = cw6Var;
        this.d = facVar;
        this.c = vi7Var;
    }
}
