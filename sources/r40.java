// default package

import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class r40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ r40(Object obj, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        jgf jgfVar;
        byte b = this.a;
        long j = this.c;
        long j2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                d50 d50Var = (d50) obj;
                if (d50Var.G == 7) {
                    long j3 = ((j2 - j) * 48000) / 1000;
                    d50Var.p = j3;
                    d50Var.r = 0L;
                    d50Var.s = d50.t(j3);
                    d50Var.j();
                    break;
                }
                break;
            case 1:
                d50 d50Var2 = (d50) ((h40) obj).c;
                if (j2 == d50Var2.o) {
                    d50Var2.n = null;
                    d50Var2.p += j;
                    d50Var2.q = 0L;
                    d50Var2.i.removeCallbacks(d50Var2.D);
                    int i = d50Var2.G;
                    if (i != 10) {
                        if (i != 9) {
                            if (!d50Var2.v) {
                                if (i == 4) {
                                    d50Var2.p();
                                    break;
                                }
                            } else {
                                d50Var2.v = false;
                                d50Var2.j();
                                break;
                            }
                        } else {
                            d50Var2.c();
                            d50Var2.v();
                            break;
                        }
                    } else {
                        d50Var2.c();
                        d50Var2.v();
                        d50Var2.m("cancelled");
                        break;
                    }
                }
                break;
            case 2:
                ((b92) obj).r0(j2, j);
                break;
            case 3:
                ((on3) obj).i(j2, Math.max(120L, j - j2));
                break;
            case 4:
                rd7 rd7Var = (rd7) obj;
                xj6 xj6Var = rd7Var.O1;
                HashMap hashMap = rd7Var.Q1;
                if (j2 == 0) {
                    jd7 jd7Var = (jd7) xj6Var.f(j);
                    if (jd7Var != null) {
                        rd7Var.P(jd7Var);
                        rd7Var.N1.remove(jd7Var);
                        xj6Var.l(j);
                        break;
                    }
                } else {
                    String str = j + "_" + j2;
                    jd7 jd7Var2 = (jd7) hashMap.get(str);
                    if (jd7Var2 != null) {
                        rd7Var.P(jd7Var2);
                        rd7Var.P1.remove(jd7Var2);
                        hashMap.remove(str);
                        break;
                    }
                }
                break;
            default:
                j6g j6gVar = (j6g) obj;
                j6gVar.h = j2;
                j6gVar.n = j;
                za zaVar = j6gVar.a;
                if (zaVar != null && (jgfVar = zaVar.j3) != null && zaVar.K) {
                    jgfVar.O(true);
                    break;
                }
                break;
        }
    }
}
