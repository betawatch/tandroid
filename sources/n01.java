// default package

import java.util.ArrayList;
import java.util.TreeMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class n01 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e11 b;

    public /* synthetic */ n01(e11 e11Var, byte b) {
        this.a = b;
        this.b = e11Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        e11 e11Var = this.b;
        switch (b) {
            case 0:
                e11Var.m = null;
                if (e11Var.c == 1) {
                    e11Var.y();
                    break;
                }
                break;
            case 1:
                e11Var.O = null;
                e11Var.u();
                break;
            case 2:
                e11Var.O = null;
                e11Var.u();
                break;
            case 3:
                e11Var.O = null;
                e11Var.u();
                break;
            case 4:
                e11 e11Var2 = this.b;
                r64[] r64VarArr = e11Var2.z;
                e11Var2.n = null;
                byte b2 = e11Var2.c;
                if (b2 != 4) {
                    TreeMap treeMap = e11Var2.d;
                    if (b2 == 2 && e11Var2.t) {
                        r64 r64Var = r64VarArr[e11Var2.y ? 1 : 0];
                        if (e11Var2.o(r64Var)) {
                            long h = e11Var2.a.h();
                            if (e11Var2.F) {
                                ArrayList arrayList = new ArrayList(treeMap.values());
                                int size = arrayList.size();
                                int i2 = 0;
                                while (i2 < size) {
                                    Object obj = arrayList.get(i2);
                                    i2++;
                                    u01 u01Var = (u01) obj;
                                    ArrayList arrayList2 = new ArrayList();
                                    for (c11 c11Var : u01Var.k.values()) {
                                        b11 l = e11Var2.l(c11Var.a);
                                        if (c11Var.d != null && l != null && c11Var.c > 0) {
                                            arrayList2.add(c11Var);
                                        }
                                    }
                                    int size2 = arrayList2.size();
                                    int i3 = i;
                                    while (i3 < size2) {
                                        int i4 = i3 + 1;
                                        c11 c11Var2 = (c11) arrayList2.get(i3);
                                        b11 l2 = e11Var2.l(c11Var2.a);
                                        r64 r64Var2 = r64VarArr[e11Var2.y ? 1 : 0];
                                        long j = c11Var2.g;
                                        int i5 = size2;
                                        int i6 = c11Var2.c;
                                        l2.getClass();
                                        int a = e11Var2.a(r64Var2, h, j, i6, 0, u01Var.a);
                                        if (a >= 0) {
                                            e11Var2.g(c11Var2);
                                            c11Var2.c = a;
                                            e11Var2.r(u01Var, c11Var2);
                                        }
                                        i3 = i4;
                                        size2 = i5;
                                        i = 0;
                                    }
                                }
                            } else {
                                ArrayList arrayList3 = new ArrayList();
                                for (u01 u01Var2 : treeMap.values()) {
                                    if (u01Var2.c != null && u01Var2.b > 1) {
                                        arrayList3.add(u01Var2);
                                    }
                                }
                                int size3 = arrayList3.size();
                                while (i < size3) {
                                    Object obj2 = arrayList3.get(i);
                                    i++;
                                    u01 u01Var3 = (u01) obj2;
                                    int a2 = e11Var2.a(r64Var, h, u01Var3.f, u01Var3.b, 1, u01Var3.a);
                                    if (a2 >= 0) {
                                        u01Var3.c.cancel();
                                        u01Var3.c = null;
                                        e11Var2.v--;
                                        u01Var3.b = a2;
                                        e11Var2.p(u01Var3);
                                    }
                                }
                            }
                        }
                    }
                    e11Var2.B();
                    break;
                }
                break;
            case 5:
                e11Var.l = null;
                e11Var.w();
                break;
            case 6:
                if (e11Var.c == 0) {
                    e11Var.a.d("start");
                    e11Var.y();
                    break;
                }
                break;
            default:
                t01 t01Var = e11Var.a;
                if (e11Var.c == 3) {
                    long h2 = t01Var.h() - e11Var.o;
                    t01Var.d("rejoined after " + h2 + " ms");
                    if (h2 > 30000) {
                        e11Var.e(false);
                        e11.d(e11Var.l);
                        e11Var.l = null;
                        e11Var.y();
                        break;
                    } else {
                        e11Var.c = (byte) 2;
                        e11Var.e = e11Var.b();
                        e11Var.w();
                        break;
                    }
                }
                break;
        }
    }
}
