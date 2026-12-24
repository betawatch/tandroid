// default package

import java.util.HashMap;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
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
        jmc jmcVar;
        byte b = this.a;
        long j = this.c;
        long j2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                q40 q40Var = (q40) obj;
                if (q40Var.G == 7) {
                    long j3 = ((j2 - j) * 48000) / 1000;
                    q40Var.p = j3;
                    q40Var.r = 0L;
                    q40Var.s = q40.t(j3);
                    q40Var.j();
                    break;
                }
                break;
            case 1:
                q40 q40Var2 = (q40) ((t30) obj).c;
                if (j2 == q40Var2.o) {
                    q40Var2.n = null;
                    q40Var2.p += j;
                    q40Var2.q = 0L;
                    q40Var2.i.removeCallbacks(q40Var2.D);
                    int i = q40Var2.G;
                    if (i != 10) {
                        if (i != 9) {
                            if (!q40Var2.v) {
                                if (i == 4) {
                                    q40Var2.p();
                                    break;
                                }
                            } else {
                                q40Var2.v = false;
                                q40Var2.j();
                                break;
                            }
                        } else {
                            q40Var2.c();
                            q40Var2.v();
                            break;
                        }
                    } else {
                        q40Var2.c();
                        q40Var2.v();
                        q40Var2.m("cancelled");
                        break;
                    }
                }
                break;
            case 2:
                ((eb2) obj).j0(j2, j);
                break;
            case 3:
                ((cq3) obj).l(j2, Math.max(120L, j - j2));
                break;
            case 4:
                pk7 pk7Var = (pk7) obj;
                kp6 kp6Var = pk7Var.L1;
                HashMap hashMap = pk7Var.N1;
                if (j2 == 0) {
                    ik7 ik7Var = (ik7) kp6Var.f(j);
                    if (ik7Var != null) {
                        pk7Var.P(ik7Var);
                        pk7Var.K1.remove(ik7Var);
                        kp6Var.l(j);
                        break;
                    }
                } else {
                    String str = j + "_" + j2;
                    ik7 ik7Var2 = (ik7) hashMap.get(str);
                    if (ik7Var2 != null) {
                        pk7Var.P(ik7Var2);
                        pk7Var.M1.remove(ik7Var2);
                        hashMap.remove(str);
                        break;
                    }
                }
                break;
            default:
                ubd ubdVar = (ubd) obj;
                ubdVar.h = j2;
                ubdVar.n = j;
                za zaVar = ubdVar.a;
                if (zaVar != null && (jmcVar = zaVar.g3) != null && zaVar.H) {
                    jmcVar.O(true);
                    break;
                }
                break;
        }
    }
}
