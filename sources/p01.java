// default package

import java.util.ArrayList;
import java.util.TreeMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class p01 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g11 b;

    public /* synthetic */ p01(g11 g11Var, byte b) {
        this.a = b;
        this.b = g11Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        g11 g11Var = this.b;
        switch (b) {
            case 0:
                g11Var.m = null;
                if (g11Var.c == 1) {
                    g11Var.y();
                    break;
                }
                break;
            case 1:
                g11Var.O = null;
                g11Var.u();
                break;
            case 2:
                g11Var.O = null;
                g11Var.u();
                break;
            case 3:
                g11Var.O = null;
                g11Var.u();
                break;
            case 4:
                g11 g11Var2 = this.b;
                t74[] t74VarArr = g11Var2.z;
                g11Var2.n = null;
                byte b2 = g11Var2.c;
                if (b2 != 4) {
                    TreeMap treeMap = g11Var2.d;
                    if (b2 == 2 && g11Var2.t) {
                        t74 t74Var = t74VarArr[g11Var2.y ? 1 : 0];
                        if (g11Var2.o(t74Var)) {
                            long h = g11Var2.a.h();
                            if (g11Var2.F) {
                                ArrayList arrayList = new ArrayList(treeMap.values());
                                int size = arrayList.size();
                                int i2 = 0;
                                while (i2 < size) {
                                    Object obj = arrayList.get(i2);
                                    i2++;
                                    w01 w01Var = (w01) obj;
                                    ArrayList arrayList2 = new ArrayList();
                                    for (e11 e11Var : w01Var.k.values()) {
                                        d11 l = g11Var2.l(e11Var.a);
                                        if (e11Var.d != null && l != null && e11Var.c > 0) {
                                            arrayList2.add(e11Var);
                                        }
                                    }
                                    int size2 = arrayList2.size();
                                    int i3 = i;
                                    while (i3 < size2) {
                                        int i4 = i3 + 1;
                                        e11 e11Var2 = (e11) arrayList2.get(i3);
                                        d11 l2 = g11Var2.l(e11Var2.a);
                                        t74 t74Var2 = t74VarArr[g11Var2.y ? 1 : 0];
                                        long j = e11Var2.g;
                                        int i5 = size2;
                                        int i6 = e11Var2.c;
                                        l2.getClass();
                                        int a = g11Var2.a(t74Var2, h, j, i6, 0, w01Var.a);
                                        if (a >= 0) {
                                            g11Var2.g(e11Var2);
                                            e11Var2.c = a;
                                            g11Var2.r(w01Var, e11Var2);
                                        }
                                        i3 = i4;
                                        size2 = i5;
                                        i = 0;
                                    }
                                }
                            } else {
                                ArrayList arrayList3 = new ArrayList();
                                for (w01 w01Var2 : treeMap.values()) {
                                    if (w01Var2.c != null && w01Var2.b > 1) {
                                        arrayList3.add(w01Var2);
                                    }
                                }
                                int size3 = arrayList3.size();
                                while (i < size3) {
                                    Object obj2 = arrayList3.get(i);
                                    i++;
                                    w01 w01Var3 = (w01) obj2;
                                    int a2 = g11Var2.a(t74Var, h, w01Var3.f, w01Var3.b, 1, w01Var3.a);
                                    if (a2 >= 0) {
                                        w01Var3.c.cancel();
                                        w01Var3.c = null;
                                        g11Var2.v--;
                                        w01Var3.b = a2;
                                        g11Var2.p(w01Var3);
                                    }
                                }
                            }
                        }
                    }
                    g11Var2.B();
                    break;
                }
                break;
            case 5:
                g11Var.l = null;
                g11Var.w();
                break;
            case 6:
                if (g11Var.c == 0) {
                    g11Var.a.a("start");
                    g11Var.y();
                    break;
                }
                break;
            default:
                v01 v01Var = g11Var.a;
                if (g11Var.c == 3) {
                    long h2 = v01Var.h() - g11Var.o;
                    v01Var.a("rejoined after " + h2 + " ms");
                    if (h2 > 30000) {
                        g11Var.e(false);
                        g11.d(g11Var.l);
                        g11Var.l = null;
                        g11Var.y();
                        break;
                    } else {
                        g11Var.c = (byte) 2;
                        g11Var.e = g11Var.b();
                        g11Var.w();
                        break;
                    }
                }
                break;
        }
    }
}
