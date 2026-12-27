// default package

import java.util.HashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class m50 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ m50(Object obj, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kce kceVar;
        byte b = this.a;
        long j = this.c;
        long j2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                y50 y50Var = (y50) obj;
                if (y50Var.G == 7) {
                    long j3 = ((j2 - j) * 48000) / 1000;
                    y50Var.p = j3;
                    y50Var.r = 0L;
                    y50Var.s = y50.t(j3);
                    y50Var.j();
                    break;
                }
                break;
            case 1:
                y50 y50Var2 = (y50) ((c50) obj).c;
                if (j2 == y50Var2.o) {
                    y50Var2.n = null;
                    y50Var2.p += j;
                    y50Var2.q = 0L;
                    y50Var2.i.removeCallbacks(y50Var2.D);
                    int i = y50Var2.G;
                    if (i != 10) {
                        if (i != 9) {
                            if (!y50Var2.v) {
                                if (i == 4) {
                                    y50Var2.p();
                                    break;
                                }
                            } else {
                                y50Var2.v = false;
                                y50Var2.j();
                                break;
                            }
                        } else {
                            y50Var2.c();
                            y50Var2.v();
                            break;
                        }
                    } else {
                        y50Var2.c();
                        y50Var2.v();
                        y50Var2.m("cancelled");
                        break;
                    }
                }
                break;
            case 2:
                ((bd2) obj).r0(j2, j);
                break;
            case 3:
                ((mt3) obj).k(j2, Math.max(120L, j - j2));
                break;
            case 4:
                wp7 wp7Var = (wp7) obj;
                dv6 dv6Var = wp7Var.O1;
                HashMap hashMap = wp7Var.Q1;
                if (j2 == 0) {
                    pp7 pp7Var = (pp7) dv6Var.f(j);
                    if (pp7Var != null) {
                        wp7Var.P(pp7Var);
                        wp7Var.N1.remove(pp7Var);
                        dv6Var.l(j);
                        break;
                    }
                } else {
                    String str = j + "_" + j2;
                    pp7 pp7Var2 = (pp7) hashMap.get(str);
                    if (pp7Var2 != null) {
                        wp7Var.P(pp7Var2);
                        wp7Var.P1.remove(pp7Var2);
                        hashMap.remove(str);
                        break;
                    }
                }
                break;
            default:
                a3f a3fVar = (a3f) obj;
                a3fVar.h = j2;
                a3fVar.n = j;
                za zaVar = a3fVar.a;
                if (zaVar != null && (kceVar = zaVar.j3) != null && zaVar.K) {
                    kceVar.O(true);
                    break;
                }
                break;
        }
    }
}
