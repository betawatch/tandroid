// default package

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class ir6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ ut6 b;
    public final /* synthetic */ gg7 c;
    public final /* synthetic */ a9c d;

    public /* synthetic */ ir6(ut6 ut6Var, gg7 gg7Var, a9c a9cVar) {
        this.b = ut6Var;
        this.c = gg7Var;
        this.d = a9cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a9c a9cVar = this.d;
        gg7 gg7Var = this.c;
        ut6 ut6Var = this.b;
        switch (b) {
            case 0:
                ut6Var.getNotificationCenter().k(72, a9cVar, gg7Var);
                break;
            default:
                xj6 xj6Var = ut6Var.E1;
                HashMap hashMap = ut6Var.D1;
                a9c a9cVar2 = (a9c) hashMap.get(gg7Var);
                hashMap.put(gg7Var, a9cVar);
                xj6 xj6Var2 = ut6Var.C1;
                ArrayList arrayList = (ArrayList) xj6Var2.f(gg7Var.a);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(a9cVar);
                xj6Var2.k(gg7Var.a, arrayList);
                if (n57.w0(a9cVar) == 0) {
                    if (a9cVar2 != null) {
                        xj6Var.e(a9cVar2.id);
                    }
                    xj6Var.k(a9cVar.id, gg7Var);
                }
                ut6Var.getNotificationCenter().k(72, a9cVar, gg7Var);
                break;
        }
    }

    public /* synthetic */ ir6(ut6 ut6Var, a9c a9cVar, gg7 gg7Var) {
        this.b = ut6Var;
        this.d = a9cVar;
        this.c = gg7Var;
    }
}
