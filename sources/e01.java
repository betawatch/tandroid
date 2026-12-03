// default package

import java.util.ArrayList;
import java.util.TreeMap;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class e01 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v01 b;

    public /* synthetic */ e01(v01 v01Var, byte b) {
        this.a = b;
        this.b = v01Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        v01 v01Var = this.b;
        switch (b) {
            case 0:
                v01Var.m = null;
                if (v01Var.c == 1) {
                    v01Var.y();
                    break;
                }
                break;
            case 1:
                v01Var.O = null;
                v01Var.u();
                break;
            case 2:
                v01Var.O = null;
                v01Var.u();
                break;
            case 3:
                v01Var.O = null;
                v01Var.u();
                break;
            case 4:
                v01 v01Var2 = this.b;
                m74[] m74VarArr = v01Var2.z;
                v01Var2.n = null;
                byte b2 = v01Var2.c;
                if (b2 != 4) {
                    TreeMap treeMap = v01Var2.d;
                    if (b2 == 2 && v01Var2.t) {
                        m74 m74Var = m74VarArr[v01Var2.y ? 1 : 0];
                        if (v01Var2.o(m74Var)) {
                            long h = v01Var2.a.h();
                            if (v01Var2.F) {
                                ArrayList arrayList = new ArrayList(treeMap.values());
                                int size = arrayList.size();
                                int i2 = 0;
                                while (i2 < size) {
                                    Object obj = arrayList.get(i2);
                                    i2++;
                                    l01 l01Var = (l01) obj;
                                    ArrayList arrayList2 = new ArrayList();
                                    for (t01 t01Var : l01Var.k.values()) {
                                        s01 l = v01Var2.l(t01Var.a);
                                        if (t01Var.d != null && l != null && t01Var.c > 0) {
                                            arrayList2.add(t01Var);
                                        }
                                    }
                                    int size2 = arrayList2.size();
                                    int i3 = i;
                                    while (i3 < size2) {
                                        int i4 = i3 + 1;
                                        t01 t01Var2 = (t01) arrayList2.get(i3);
                                        s01 l2 = v01Var2.l(t01Var2.a);
                                        m74 m74Var2 = m74VarArr[v01Var2.y ? 1 : 0];
                                        long j = t01Var2.g;
                                        int i5 = size2;
                                        int i6 = t01Var2.c;
                                        l2.getClass();
                                        int a = v01Var2.a(m74Var2, h, j, i6, 0, l01Var.a);
                                        if (a >= 0) {
                                            v01Var2.g(t01Var2);
                                            t01Var2.c = a;
                                            v01Var2.r(l01Var, t01Var2);
                                        }
                                        i3 = i4;
                                        size2 = i5;
                                        i = 0;
                                    }
                                }
                            } else {
                                ArrayList arrayList3 = new ArrayList();
                                for (l01 l01Var2 : treeMap.values()) {
                                    if (l01Var2.c != null && l01Var2.b > 1) {
                                        arrayList3.add(l01Var2);
                                    }
                                }
                                int size3 = arrayList3.size();
                                while (i < size3) {
                                    Object obj2 = arrayList3.get(i);
                                    i++;
                                    l01 l01Var3 = (l01) obj2;
                                    int a2 = v01Var2.a(m74Var, h, l01Var3.f, l01Var3.b, 1, l01Var3.a);
                                    if (a2 >= 0) {
                                        l01Var3.c.cancel();
                                        l01Var3.c = null;
                                        v01Var2.v--;
                                        l01Var3.b = a2;
                                        v01Var2.p(l01Var3);
                                    }
                                }
                            }
                        }
                    }
                    v01Var2.B();
                    break;
                }
                break;
            case 5:
                v01Var.l = null;
                v01Var.w();
                break;
            case 6:
                if (v01Var.c == 0) {
                    v01Var.a.c("start");
                    v01Var.y();
                    break;
                }
                break;
            default:
                k01 k01Var = v01Var.a;
                if (v01Var.c == 3) {
                    long h2 = k01Var.h() - v01Var.o;
                    k01Var.c("rejoined after " + h2 + " ms");
                    if (h2 > 30000) {
                        v01Var.e(false);
                        v01.d(v01Var.l);
                        v01Var.l = null;
                        v01Var.y();
                        break;
                    } else {
                        v01Var.c = (byte) 2;
                        v01Var.e = v01Var.b();
                        v01Var.w();
                        break;
                    }
                }
                break;
        }
    }
}
