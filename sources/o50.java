// default package

import java.util.HashMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class o50 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ o50(Object obj, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        jtc jtcVar;
        byte b = this.a;
        long j = this.c;
        long j2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                a60 a60Var = (a60) obj;
                if (a60Var.G == 7) {
                    long j3 = ((j2 - j) * 48000) / 1000;
                    a60Var.p = j3;
                    a60Var.r = 0L;
                    a60Var.s = a60.t(j3);
                    a60Var.j();
                    break;
                }
                break;
            case 1:
                a60 a60Var2 = (a60) ((e50) obj).c;
                if (j2 == a60Var2.o) {
                    a60Var2.n = null;
                    a60Var2.p += j;
                    a60Var2.q = 0L;
                    a60Var2.i.removeCallbacks(a60Var2.D);
                    int i = a60Var2.G;
                    if (i != 10) {
                        if (i != 9) {
                            if (!a60Var2.v) {
                                if (i == 4) {
                                    a60Var2.p();
                                    break;
                                }
                            } else {
                                a60Var2.v = false;
                                a60Var2.j();
                                break;
                            }
                        } else {
                            a60Var2.c();
                            a60Var2.v();
                            break;
                        }
                    } else {
                        a60Var2.c();
                        a60Var2.v();
                        a60Var2.m("cancelled");
                        break;
                    }
                }
                break;
            case 2:
                ((id2) obj).q0(j2, j);
                break;
            case 3:
                ((st3) obj).j(j2, Math.max(120L, j - j2));
                break;
            case 4:
                cq7 cq7Var = (cq7) obj;
                jv6 jv6Var = cq7Var.O1;
                HashMap hashMap = cq7Var.Q1;
                if (j2 == 0) {
                    vp7 vp7Var = (vp7) jv6Var.f(j);
                    if (vp7Var != null) {
                        cq7Var.P(vp7Var);
                        cq7Var.N1.remove(vp7Var);
                        jv6Var.l(j);
                        break;
                    }
                } else {
                    String str = j + "_" + j2;
                    vp7 vp7Var2 = (vp7) hashMap.get(str);
                    if (vp7Var2 != null) {
                        cq7Var.P(vp7Var2);
                        cq7Var.P1.remove(vp7Var2);
                        hashMap.remove(str);
                        break;
                    }
                }
                break;
            default:
                akd akdVar = (akd) obj;
                akdVar.h = j2;
                akdVar.n = j;
                za zaVar = akdVar.a;
                if (zaVar != null && (jtcVar = zaVar.j3) != null && zaVar.K) {
                    jtcVar.O(true);
                    break;
                }
                break;
        }
    }
}
