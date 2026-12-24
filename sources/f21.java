// default package

import java.util.ArrayList;
import java.util.TreeMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class f21 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w21 b;

    public /* synthetic */ f21(w21 w21Var, byte b) {
        this.a = b;
        this.b = w21Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        w21 w21Var = this.b;
        switch (b) {
            case 0:
                w21Var.m = null;
                if (w21Var.c == 1) {
                    w21Var.y();
                    break;
                }
                break;
            case 1:
                w21Var.O = null;
                w21Var.u();
                break;
            case 2:
                w21Var.O = null;
                w21Var.u();
                break;
            case 3:
                w21Var.O = null;
                w21Var.u();
                break;
            case 4:
                w21 w21Var2 = this.b;
                nc4[] nc4VarArr = w21Var2.z;
                w21Var2.n = null;
                byte b2 = w21Var2.c;
                if (b2 != 4) {
                    TreeMap treeMap = w21Var2.d;
                    if (b2 == 2 && w21Var2.t) {
                        nc4 nc4Var = nc4VarArr[w21Var2.y ? 1 : 0];
                        if (w21Var2.o(nc4Var)) {
                            long h = w21Var2.a.h();
                            if (w21Var2.F) {
                                ArrayList arrayList = new ArrayList(treeMap.values());
                                int size = arrayList.size();
                                int i2 = 0;
                                while (i2 < size) {
                                    Object obj = arrayList.get(i2);
                                    i2++;
                                    m21 m21Var = (m21) obj;
                                    ArrayList arrayList2 = new ArrayList();
                                    for (u21 u21Var : m21Var.k.values()) {
                                        t21 l = w21Var2.l(u21Var.a);
                                        if (u21Var.d != null && l != null && u21Var.c > 0) {
                                            arrayList2.add(u21Var);
                                        }
                                    }
                                    int size2 = arrayList2.size();
                                    int i3 = i;
                                    while (i3 < size2) {
                                        int i4 = i3 + 1;
                                        u21 u21Var2 = (u21) arrayList2.get(i3);
                                        t21 l2 = w21Var2.l(u21Var2.a);
                                        nc4 nc4Var2 = nc4VarArr[w21Var2.y ? 1 : 0];
                                        long j = u21Var2.g;
                                        int i5 = size2;
                                        int i6 = u21Var2.c;
                                        l2.getClass();
                                        int a = w21Var2.a(nc4Var2, h, j, i6, 0, m21Var.a);
                                        if (a >= 0) {
                                            w21Var2.g(u21Var2);
                                            u21Var2.c = a;
                                            w21Var2.r(m21Var, u21Var2);
                                        }
                                        i3 = i4;
                                        size2 = i5;
                                        i = 0;
                                    }
                                }
                            } else {
                                ArrayList arrayList3 = new ArrayList();
                                for (m21 m21Var2 : treeMap.values()) {
                                    if (m21Var2.c != null && m21Var2.b > 1) {
                                        arrayList3.add(m21Var2);
                                    }
                                }
                                int size3 = arrayList3.size();
                                while (i < size3) {
                                    Object obj2 = arrayList3.get(i);
                                    i++;
                                    m21 m21Var3 = (m21) obj2;
                                    int a2 = w21Var2.a(nc4Var, h, m21Var3.f, m21Var3.b, 1, m21Var3.a);
                                    if (a2 >= 0) {
                                        m21Var3.c.cancel();
                                        m21Var3.c = null;
                                        w21Var2.v--;
                                        m21Var3.b = a2;
                                        w21Var2.p(m21Var3);
                                    }
                                }
                            }
                        }
                    }
                    w21Var2.B();
                    break;
                }
                break;
            case 5:
                w21Var.l = null;
                w21Var.w();
                break;
            case 6:
                if (w21Var.c == 0) {
                    w21Var.a.a("start");
                    w21Var.y();
                    break;
                }
                break;
            default:
                l21 l21Var = w21Var.a;
                if (w21Var.c == 3) {
                    long h2 = l21Var.h() - w21Var.o;
                    l21Var.a("rejoined after " + h2 + " ms");
                    if (h2 > 30000) {
                        w21Var.e(false);
                        w21.d(w21Var.l);
                        w21Var.l = null;
                        w21Var.y();
                        break;
                    } else {
                        w21Var.c = (byte) 2;
                        w21Var.e = w21Var.b();
                        w21Var.w();
                        break;
                    }
                }
                break;
        }
    }
}
