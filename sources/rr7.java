// default package

import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class rr7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xr7 b;
    public final /* synthetic */ fac c;

    public /* synthetic */ rr7(xr7 xr7Var, fac facVar, byte b) {
        this.a = b;
        this.b = xr7Var;
        this.c = facVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fac facVar = this.c;
        xr7 xr7Var = this.b;
        switch (b) {
            case 0:
                if (!xr7Var.e(facVar, xr7.l(xr7Var.a))) {
                    xr7Var.b(facVar, new rr7(xr7Var, facVar, (byte) 2));
                    break;
                } else {
                    xr7Var.b.a(facVar);
                    break;
                }
            case 1:
                xr7Var.getClass();
                xr7Var.b(facVar, new rr7(xr7Var, facVar, (byte) 3));
                break;
            case 2:
                xr7Var.b.a(facVar);
                break;
            default:
                ArrayList arrayList = xr7Var.i;
                HashSet hashSet = xr7Var.e;
                sp7 sp7Var = xr7Var.b;
                String l = xr7.l(xr7Var.a);
                if (!xr7Var.e(facVar, l)) {
                    String a = xr7.a(facVar, l);
                    if (xr7Var.m((String) xr7Var.c.get(xr7.g(facVar)), l) && !xr7Var.f.contains(a) && !hashSet.contains(a)) {
                        hashSet.add(a);
                        arrayList.add(facVar);
                        sp7Var.a(facVar);
                        xr7Var.k = facVar.message.length() + xr7Var.k;
                        if (arrayList.size() < 20 && xr7Var.k < 32000) {
                            if (xr7Var.j == null) {
                                sr7 sr7Var = new sr7(xr7Var, (byte) 0);
                                xr7Var.j = sr7Var;
                                pm.i3(sr7Var, 80L);
                                break;
                            }
                        } else {
                            sr7 sr7Var2 = xr7Var.j;
                            if (sr7Var2 != null) {
                                pm.r(sr7Var2);
                            }
                            xr7Var.c();
                            break;
                        }
                    }
                } else {
                    sp7Var.a(facVar);
                    break;
                }
                break;
        }
    }
}
