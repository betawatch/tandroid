// default package

import java.util.HashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
        suc sucVar;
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
                ((jd2) obj).q0(j2, j);
                break;
            case 3:
                ((ut3) obj).j(j2, Math.max(120L, j - j2));
                break;
            case 4:
                pq7 pq7Var = (pq7) obj;
                mv6 mv6Var = pq7Var.O1;
                HashMap hashMap = pq7Var.Q1;
                if (j2 == 0) {
                    iq7 iq7Var = (iq7) mv6Var.f(j);
                    if (iq7Var != null) {
                        pq7Var.P(iq7Var);
                        pq7Var.N1.remove(iq7Var);
                        mv6Var.l(j);
                        break;
                    }
                } else {
                    String str = j + "_" + j2;
                    iq7 iq7Var2 = (iq7) hashMap.get(str);
                    if (iq7Var2 != null) {
                        pq7Var.P(iq7Var2);
                        pq7Var.P1.remove(iq7Var2);
                        hashMap.remove(str);
                        break;
                    }
                }
                break;
            default:
                jld jldVar = (jld) obj;
                jldVar.h = j2;
                jldVar.n = j;
                za zaVar = jldVar.a;
                if (zaVar != null && (sucVar = zaVar.j3) != null && zaVar.K) {
                    sucVar.O(true);
                    break;
                }
                break;
        }
    }
}
