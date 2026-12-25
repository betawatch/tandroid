// default package

import java.util.ArrayList;
import java.util.TreeMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class d21 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u21 b;

    public /* synthetic */ d21(u21 u21Var, byte b) {
        this.a = b;
        this.b = u21Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        u21 u21Var = this.b;
        switch (b) {
            case 0:
                u21Var.m = null;
                if (u21Var.c == 1) {
                    u21Var.y();
                    break;
                }
                break;
            case 1:
                u21Var.O = null;
                u21Var.u();
                break;
            case 2:
                u21Var.O = null;
                u21Var.u();
                break;
            case 3:
                u21Var.O = null;
                u21Var.u();
                break;
            case 4:
                u21 u21Var2 = this.b;
                lc4[] lc4VarArr = u21Var2.z;
                u21Var2.n = null;
                byte b2 = u21Var2.c;
                if (b2 != 4) {
                    TreeMap treeMap = u21Var2.d;
                    if (b2 == 2 && u21Var2.t) {
                        lc4 lc4Var = lc4VarArr[u21Var2.y ? 1 : 0];
                        if (u21Var2.o(lc4Var)) {
                            long h = u21Var2.a.h();
                            if (u21Var2.F) {
                                ArrayList arrayList = new ArrayList(treeMap.values());
                                int size = arrayList.size();
                                int i2 = 0;
                                while (i2 < size) {
                                    Object obj = arrayList.get(i2);
                                    i2++;
                                    k21 k21Var = (k21) obj;
                                    ArrayList arrayList2 = new ArrayList();
                                    for (s21 s21Var : k21Var.k.values()) {
                                        r21 l = u21Var2.l(s21Var.a);
                                        if (s21Var.d != null && l != null && s21Var.c > 0) {
                                            arrayList2.add(s21Var);
                                        }
                                    }
                                    int size2 = arrayList2.size();
                                    int i3 = i;
                                    while (i3 < size2) {
                                        int i4 = i3 + 1;
                                        s21 s21Var2 = (s21) arrayList2.get(i3);
                                        r21 l2 = u21Var2.l(s21Var2.a);
                                        lc4 lc4Var2 = lc4VarArr[u21Var2.y ? 1 : 0];
                                        long j = s21Var2.g;
                                        int i5 = size2;
                                        int i6 = s21Var2.c;
                                        l2.getClass();
                                        int a = u21Var2.a(lc4Var2, h, j, i6, 0, k21Var.a);
                                        if (a >= 0) {
                                            u21Var2.g(s21Var2);
                                            s21Var2.c = a;
                                            u21Var2.r(k21Var, s21Var2);
                                        }
                                        i3 = i4;
                                        size2 = i5;
                                        i = 0;
                                    }
                                }
                            } else {
                                ArrayList arrayList3 = new ArrayList();
                                for (k21 k21Var2 : treeMap.values()) {
                                    if (k21Var2.c != null && k21Var2.b > 1) {
                                        arrayList3.add(k21Var2);
                                    }
                                }
                                int size3 = arrayList3.size();
                                while (i < size3) {
                                    Object obj2 = arrayList3.get(i);
                                    i++;
                                    k21 k21Var3 = (k21) obj2;
                                    int a2 = u21Var2.a(lc4Var, h, k21Var3.f, k21Var3.b, 1, k21Var3.a);
                                    if (a2 >= 0) {
                                        k21Var3.c.cancel();
                                        k21Var3.c = null;
                                        u21Var2.v--;
                                        k21Var3.b = a2;
                                        u21Var2.p(k21Var3);
                                    }
                                }
                            }
                        }
                    }
                    u21Var2.B();
                    break;
                }
                break;
            case 5:
                u21Var.l = null;
                u21Var.w();
                break;
            case 6:
                if (u21Var.c == 0) {
                    u21Var.a.a("start");
                    u21Var.y();
                    break;
                }
                break;
            default:
                j21 j21Var = u21Var.a;
                if (u21Var.c == 3) {
                    long h2 = j21Var.h() - u21Var.o;
                    j21Var.a("rejoined after " + h2 + " ms");
                    if (h2 > 30000) {
                        u21Var.e(false);
                        u21.d(u21Var.l);
                        u21Var.l = null;
                        u21Var.y();
                        break;
                    } else {
                        u21Var.c = (byte) 2;
                        u21Var.e = u21Var.b();
                        u21Var.w();
                        break;
                    }
                }
                break;
        }
    }
}
