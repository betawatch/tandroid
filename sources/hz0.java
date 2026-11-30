// default package

import java.util.ArrayList;
import java.util.TreeMap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class hz0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yz0 b;

    public /* synthetic */ hz0(yz0 yz0Var, byte b) {
        this.a = b;
        this.b = yz0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        yz0 yz0Var = this.b;
        switch (b) {
            case 0:
                yz0Var.m = null;
                if (yz0Var.c == 1) {
                    yz0Var.y();
                    break;
                }
                break;
            case 1:
                yz0Var.O = null;
                yz0Var.u();
                break;
            case 2:
                yz0Var.O = null;
                yz0Var.u();
                break;
            case 3:
                yz0Var.O = null;
                yz0Var.u();
                break;
            case 4:
                yz0 yz0Var2 = this.b;
                w54[] w54VarArr = yz0Var2.z;
                yz0Var2.n = null;
                byte b2 = yz0Var2.c;
                if (b2 != 4) {
                    TreeMap treeMap = yz0Var2.d;
                    if (b2 == 2 && yz0Var2.t) {
                        w54 w54Var = w54VarArr[yz0Var2.y ? 1 : 0];
                        if (yz0Var2.o(w54Var)) {
                            long h = yz0Var2.a.h();
                            if (yz0Var2.F) {
                                ArrayList arrayList = new ArrayList(treeMap.values());
                                int size = arrayList.size();
                                int i2 = 0;
                                while (i2 < size) {
                                    Object obj = arrayList.get(i2);
                                    i2++;
                                    oz0 oz0Var = (oz0) obj;
                                    ArrayList arrayList2 = new ArrayList();
                                    for (wz0 wz0Var : oz0Var.k.values()) {
                                        vz0 l = yz0Var2.l(wz0Var.a);
                                        if (wz0Var.d != null && l != null && wz0Var.c > 0) {
                                            arrayList2.add(wz0Var);
                                        }
                                    }
                                    int size2 = arrayList2.size();
                                    int i3 = i;
                                    while (i3 < size2) {
                                        int i4 = i3 + 1;
                                        wz0 wz0Var2 = (wz0) arrayList2.get(i3);
                                        vz0 l2 = yz0Var2.l(wz0Var2.a);
                                        w54 w54Var2 = w54VarArr[yz0Var2.y ? 1 : 0];
                                        long j = wz0Var2.g;
                                        int i5 = size2;
                                        int i6 = wz0Var2.c;
                                        l2.getClass();
                                        int a = yz0Var2.a(w54Var2, h, j, i6, 0, oz0Var.a);
                                        if (a >= 0) {
                                            yz0Var2.g(wz0Var2);
                                            wz0Var2.c = a;
                                            yz0Var2.r(oz0Var, wz0Var2);
                                        }
                                        i3 = i4;
                                        size2 = i5;
                                        i = 0;
                                    }
                                }
                            } else {
                                ArrayList arrayList3 = new ArrayList();
                                for (oz0 oz0Var2 : treeMap.values()) {
                                    if (oz0Var2.c != null && oz0Var2.b > 1) {
                                        arrayList3.add(oz0Var2);
                                    }
                                }
                                int size3 = arrayList3.size();
                                while (i < size3) {
                                    Object obj2 = arrayList3.get(i);
                                    i++;
                                    oz0 oz0Var3 = (oz0) obj2;
                                    int a2 = yz0Var2.a(w54Var, h, oz0Var3.f, oz0Var3.b, 1, oz0Var3.a);
                                    if (a2 >= 0) {
                                        oz0Var3.c.cancel();
                                        oz0Var3.c = null;
                                        yz0Var2.v--;
                                        oz0Var3.b = a2;
                                        yz0Var2.p(oz0Var3);
                                    }
                                }
                            }
                        }
                    }
                    yz0Var2.B();
                    break;
                }
                break;
            case 5:
                yz0Var.l = null;
                yz0Var.w();
                break;
            case 6:
                if (yz0Var.c == 0) {
                    yz0Var.a.c("start");
                    yz0Var.y();
                    break;
                }
                break;
            default:
                nz0 nz0Var = yz0Var.a;
                if (yz0Var.c == 3) {
                    long h2 = nz0Var.h() - yz0Var.o;
                    nz0Var.c("rejoined after " + h2 + " ms");
                    if (h2 > 30000) {
                        yz0Var.e(false);
                        yz0.d(yz0Var.l);
                        yz0Var.l = null;
                        yz0Var.y();
                        break;
                    } else {
                        yz0Var.c = (byte) 2;
                        yz0Var.e = yz0Var.b();
                        yz0Var.w();
                        break;
                    }
                }
                break;
        }
    }
}
