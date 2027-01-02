// default package

import java.util.ArrayList;
import java.util.TreeMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class i01 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z01 b;

    public /* synthetic */ i01(z01 z01Var, byte b) {
        this.a = b;
        this.b = z01Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        z01 z01Var = this.b;
        switch (b) {
            case 0:
                z01Var.m = null;
                if (z01Var.c == 1) {
                    z01Var.y();
                    break;
                }
                break;
            case 1:
                z01Var.O = null;
                z01Var.u();
                break;
            case 2:
                z01Var.O = null;
                z01Var.u();
                break;
            case 3:
                z01Var.O = null;
                z01Var.u();
                break;
            case 4:
                z01 z01Var2 = this.b;
                z44[] z44VarArr = z01Var2.z;
                z01Var2.n = null;
                byte b2 = z01Var2.c;
                if (b2 != 4) {
                    TreeMap treeMap = z01Var2.d;
                    if (b2 == 2 && z01Var2.t) {
                        z44 z44Var = z44VarArr[z01Var2.y ? 1 : 0];
                        if (z01Var2.o(z44Var)) {
                            long h = z01Var2.a.h();
                            if (z01Var2.F) {
                                ArrayList arrayList = new ArrayList(treeMap.values());
                                int size = arrayList.size();
                                int i2 = 0;
                                while (i2 < size) {
                                    Object obj = arrayList.get(i2);
                                    i2++;
                                    p01 p01Var = (p01) obj;
                                    ArrayList arrayList2 = new ArrayList();
                                    for (x01 x01Var : p01Var.k.values()) {
                                        w01 l = z01Var2.l(x01Var.a);
                                        if (x01Var.d != null && l != null && x01Var.c > 0) {
                                            arrayList2.add(x01Var);
                                        }
                                    }
                                    int size2 = arrayList2.size();
                                    int i3 = i;
                                    while (i3 < size2) {
                                        int i4 = i3 + 1;
                                        x01 x01Var2 = (x01) arrayList2.get(i3);
                                        w01 l2 = z01Var2.l(x01Var2.a);
                                        z44 z44Var2 = z44VarArr[z01Var2.y ? 1 : 0];
                                        long j = x01Var2.g;
                                        int i5 = size2;
                                        int i6 = x01Var2.c;
                                        l2.getClass();
                                        int a = z01Var2.a(z44Var2, h, j, i6, 0, p01Var.a);
                                        if (a >= 0) {
                                            z01Var2.g(x01Var2);
                                            x01Var2.c = a;
                                            z01Var2.r(p01Var, x01Var2);
                                        }
                                        i3 = i4;
                                        size2 = i5;
                                        i = 0;
                                    }
                                }
                            } else {
                                ArrayList arrayList3 = new ArrayList();
                                for (p01 p01Var2 : treeMap.values()) {
                                    if (p01Var2.c != null && p01Var2.b > 1) {
                                        arrayList3.add(p01Var2);
                                    }
                                }
                                int size3 = arrayList3.size();
                                while (i < size3) {
                                    Object obj2 = arrayList3.get(i);
                                    i++;
                                    p01 p01Var3 = (p01) obj2;
                                    int a2 = z01Var2.a(z44Var, h, p01Var3.f, p01Var3.b, 1, p01Var3.a);
                                    if (a2 >= 0) {
                                        p01Var3.c.cancel();
                                        p01Var3.c = null;
                                        z01Var2.v--;
                                        p01Var3.b = a2;
                                        z01Var2.p(p01Var3);
                                    }
                                }
                            }
                        }
                    }
                    z01Var2.B();
                    break;
                }
                break;
            case 5:
                z01Var.l = null;
                z01Var.w();
                break;
            case 6:
                if (z01Var.c == 0) {
                    z01Var.a.d("start");
                    z01Var.y();
                    break;
                }
                break;
            default:
                o01 o01Var = z01Var.a;
                if (z01Var.c == 3) {
                    long h2 = o01Var.h() - z01Var.o;
                    o01Var.d("rejoined after " + h2 + " ms");
                    if (h2 > 30000) {
                        z01Var.e(false);
                        z01.d(z01Var.l);
                        z01Var.l = null;
                        z01Var.y();
                        break;
                    } else {
                        z01Var.c = (byte) 2;
                        z01Var.e = z01Var.b();
                        z01Var.w();
                        break;
                    }
                }
                break;
        }
    }
}
