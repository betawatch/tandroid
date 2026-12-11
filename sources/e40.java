// default package

import java.util.HashMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class e40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ e40(Object obj, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        rhc rhcVar;
        byte b = this.a;
        long j = this.c;
        long j2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                p40 p40Var = (p40) obj;
                if (p40Var.G == 7) {
                    long j3 = ((j2 - j) * 48000) / 1000;
                    p40Var.p = j3;
                    p40Var.r = 0L;
                    p40Var.s = p40.t(j3);
                    p40Var.j();
                    break;
                }
                break;
            case 1:
                p40 p40Var2 = (p40) ((t30) obj).c;
                if (j2 == p40Var2.o) {
                    p40Var2.n = null;
                    p40Var2.p += j;
                    p40Var2.q = 0L;
                    p40Var2.i.removeCallbacks(p40Var2.D);
                    int i = p40Var2.G;
                    if (i != 10) {
                        if (i != 9) {
                            if (!p40Var2.v) {
                                if (i == 4) {
                                    p40Var2.p();
                                    break;
                                }
                            } else {
                                p40Var2.v = false;
                                p40Var2.j();
                                break;
                            }
                        } else {
                            p40Var2.c();
                            p40Var2.v();
                            break;
                        }
                    } else {
                        p40Var2.c();
                        p40Var2.v();
                        p40Var2.m("cancelled");
                        break;
                    }
                }
                break;
            case 2:
                ((cb2) obj).k0(j2, j);
                break;
            case 3:
                ((kp3) obj).l(j2, Math.max(120L, j - j2));
                break;
            case 4:
                li7 li7Var = (li7) obj;
                vn6 vn6Var = li7Var.L1;
                HashMap hashMap = li7Var.N1;
                if (j2 == 0) {
                    di7 di7Var = (di7) vn6Var.f(j);
                    if (di7Var != null) {
                        li7Var.P(di7Var);
                        li7Var.K1.remove(di7Var);
                        vn6Var.l(j);
                        break;
                    }
                } else {
                    String str = j + "_" + j2;
                    di7 di7Var2 = (di7) hashMap.get(str);
                    if (di7Var2 != null) {
                        li7Var.P(di7Var2);
                        li7Var.M1.remove(di7Var2);
                        hashMap.remove(str);
                        break;
                    }
                }
                break;
            default:
                f6d f6dVar = (f6d) obj;
                f6dVar.h = j2;
                f6dVar.n = j;
                ya yaVar = f6dVar.a;
                if (yaVar != null && (rhcVar = yaVar.h3) != null && yaVar.H) {
                    rhcVar.O(true);
                    break;
                }
                break;
        }
    }
}
