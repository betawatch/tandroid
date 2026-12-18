// default package

import java.util.ArrayList;
import java.util.TreeMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class f11 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w11 b;

    public /* synthetic */ f11(w11 w11Var, byte b) {
        this.a = b;
        this.b = w11Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        w11 w11Var = this.b;
        switch (b) {
            case 0:
                w11Var.m = null;
                if (w11Var.c == 1) {
                    w11Var.y();
                    break;
                }
                break;
            case 1:
                w11Var.O = null;
                w11Var.u();
                break;
            case 2:
                w11Var.O = null;
                w11Var.u();
                break;
            case 3:
                w11Var.O = null;
                w11Var.u();
                break;
            case 4:
                w11 w11Var2 = this.b;
                hb4[] hb4VarArr = w11Var2.z;
                w11Var2.n = null;
                byte b2 = w11Var2.c;
                if (b2 != 4) {
                    TreeMap treeMap = w11Var2.d;
                    if (b2 == 2 && w11Var2.t) {
                        hb4 hb4Var = hb4VarArr[w11Var2.y ? 1 : 0];
                        if (w11Var2.o(hb4Var)) {
                            long h = w11Var2.a.h();
                            if (w11Var2.F) {
                                ArrayList arrayList = new ArrayList(treeMap.values());
                                int size = arrayList.size();
                                int i2 = 0;
                                while (i2 < size) {
                                    Object obj = arrayList.get(i2);
                                    i2++;
                                    m11 m11Var = (m11) obj;
                                    ArrayList arrayList2 = new ArrayList();
                                    for (u11 u11Var : m11Var.k.values()) {
                                        t11 l = w11Var2.l(u11Var.a);
                                        if (u11Var.d != null && l != null && u11Var.c > 0) {
                                            arrayList2.add(u11Var);
                                        }
                                    }
                                    int size2 = arrayList2.size();
                                    int i3 = i;
                                    while (i3 < size2) {
                                        int i4 = i3 + 1;
                                        u11 u11Var2 = (u11) arrayList2.get(i3);
                                        t11 l2 = w11Var2.l(u11Var2.a);
                                        hb4 hb4Var2 = hb4VarArr[w11Var2.y ? 1 : 0];
                                        long j = u11Var2.g;
                                        int i5 = size2;
                                        int i6 = u11Var2.c;
                                        l2.getClass();
                                        int a = w11Var2.a(hb4Var2, h, j, i6, 0, m11Var.a);
                                        if (a >= 0) {
                                            w11Var2.g(u11Var2);
                                            u11Var2.c = a;
                                            w11Var2.r(m11Var, u11Var2);
                                        }
                                        i3 = i4;
                                        size2 = i5;
                                        i = 0;
                                    }
                                }
                            } else {
                                ArrayList arrayList3 = new ArrayList();
                                for (m11 m11Var2 : treeMap.values()) {
                                    if (m11Var2.c != null && m11Var2.b > 1) {
                                        arrayList3.add(m11Var2);
                                    }
                                }
                                int size3 = arrayList3.size();
                                while (i < size3) {
                                    Object obj2 = arrayList3.get(i);
                                    i++;
                                    m11 m11Var3 = (m11) obj2;
                                    int a2 = w11Var2.a(hb4Var, h, m11Var3.f, m11Var3.b, 1, m11Var3.a);
                                    if (a2 >= 0) {
                                        m11Var3.c.cancel();
                                        m11Var3.c = null;
                                        w11Var2.v--;
                                        m11Var3.b = a2;
                                        w11Var2.p(m11Var3);
                                    }
                                }
                            }
                        }
                    }
                    w11Var2.B();
                    break;
                }
                break;
            case 5:
                w11Var.l = null;
                w11Var.w();
                break;
            case 6:
                if (w11Var.c == 0) {
                    w11Var.a.a("start");
                    w11Var.y();
                    break;
                }
                break;
            default:
                l11 l11Var = w11Var.a;
                if (w11Var.c == 3) {
                    long h2 = l11Var.h() - w11Var.o;
                    l11Var.a("rejoined after " + h2 + " ms");
                    if (h2 > 30000) {
                        w11Var.e(false);
                        w11.d(w11Var.l);
                        w11Var.l = null;
                        w11Var.y();
                        break;
                    } else {
                        w11Var.c = (byte) 2;
                        w11Var.e = w11Var.b();
                        w11Var.w();
                        break;
                    }
                }
                break;
        }
    }
}
