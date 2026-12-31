// default package

import java.util.HashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class s40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ s40(Object obj, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kgf kgfVar;
        byte b = this.a;
        long j = this.c;
        long j2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                e50 e50Var = (e50) obj;
                if (e50Var.G == 7) {
                    long j3 = ((j2 - j) * 48000) / 1000;
                    e50Var.p = j3;
                    e50Var.r = 0L;
                    e50Var.s = e50.t(j3);
                    e50Var.j();
                    break;
                }
                break;
            case 1:
                e50 e50Var2 = (e50) ((i40) obj).c;
                if (j2 == e50Var2.o) {
                    e50Var2.n = null;
                    e50Var2.p += j;
                    e50Var2.q = 0L;
                    e50Var2.i.removeCallbacks(e50Var2.D);
                    int i = e50Var2.G;
                    if (i != 10) {
                        if (i != 9) {
                            if (!e50Var2.v) {
                                if (i == 4) {
                                    e50Var2.p();
                                    break;
                                }
                            } else {
                                e50Var2.v = false;
                                e50Var2.j();
                                break;
                            }
                        } else {
                            e50Var2.c();
                            e50Var2.v();
                            break;
                        }
                    } else {
                        e50Var2.c();
                        e50Var2.v();
                        e50Var2.m("cancelled");
                        break;
                    }
                }
                break;
            case 2:
                ((u92) obj).q0(j2, j);
                break;
            case 3:
                ((xo3) obj).j(j2, Math.max(120L, j - j2));
                break;
            case 4:
                gg7 gg7Var = (gg7) obj;
                bm6 bm6Var = gg7Var.O1;
                HashMap hashMap = gg7Var.Q1;
                if (j2 == 0) {
                    yf7 yf7Var = (yf7) bm6Var.f(j);
                    if (yf7Var != null) {
                        gg7Var.P(yf7Var);
                        gg7Var.N1.remove(yf7Var);
                        bm6Var.l(j);
                        break;
                    }
                } else {
                    String str = j + "_" + j2;
                    yf7 yf7Var2 = (yf7) hashMap.get(str);
                    if (yf7Var2 != null) {
                        gg7Var.P(yf7Var2);
                        gg7Var.P1.remove(yf7Var2);
                        hashMap.remove(str);
                        break;
                    }
                }
                break;
            default:
                n6g n6gVar = (n6g) obj;
                n6gVar.h = j2;
                n6gVar.n = j;
                za zaVar = n6gVar.a;
                if (zaVar != null && (kgfVar = zaVar.j3) != null && zaVar.K) {
                    kgfVar.O(true);
                    break;
                }
                break;
        }
    }
}
