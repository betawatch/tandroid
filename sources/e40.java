// default package

import java.util.HashMap;
import org.telegram.utils.recorder.audio.c;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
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
        bic bicVar;
        byte b = 1;
        switch (this.a) {
            case 0:
                p40 p40Var = (p40) this.d;
                long j = this.b;
                long j2 = this.c;
                if (p40Var.G == 7) {
                    long j3 = ((j - j2) * 48000) / 1000;
                    p40Var.p = j3;
                    p40Var.r = 0L;
                    p40Var.s = p40.r(j3);
                    p40Var.i();
                    break;
                }
                break;
            case 1:
                u30 u30Var = (u30) this.d;
                long j4 = this.b;
                long j5 = this.c;
                p40 p40Var2 = (p40) u30Var.c;
                if (j4 == p40Var2.o) {
                    p40Var2.n = null;
                    p40Var2.p += j5;
                    p40Var2.q = 0L;
                    p40Var2.i.removeCallbacks(p40Var2.D);
                    int i = p40Var2.G;
                    if (i != 10) {
                        if (i != 9) {
                            if (!p40Var2.v) {
                                if (i == 4) {
                                    n40 n40Var = p40Var2.z;
                                    if (n40Var != null) {
                                        long j6 = p40Var2.j();
                                        p40Var2.r = 0L;
                                        p40Var2.s = j6;
                                        p40Var2.j.execute(new c(p40Var2, n40Var, b));
                                        break;
                                    } else {
                                        p40Var2.g(new IllegalStateException("Output generation is missing"));
                                        break;
                                    }
                                }
                            } else {
                                p40Var2.v = false;
                                p40Var2.i();
                                break;
                            }
                        } else {
                            p40Var2.c();
                            p40Var2.t();
                            break;
                        }
                    } else {
                        p40Var2.c();
                        p40Var2.t();
                        p40Var2.l("cancelled");
                        break;
                    }
                }
                break;
            case 2:
                ((eb2) this.d).j0(this.b, this.c);
                break;
            case 3:
                lp3 lp3Var = (lp3) this.d;
                long j7 = this.b;
                lp3Var.l(j7, Math.max(120L, this.c - j7));
                break;
            case 4:
                xi7 xi7Var = (xi7) this.d;
                long j8 = this.b;
                long j9 = this.c;
                wn6 wn6Var = xi7Var.L1;
                HashMap hashMap = xi7Var.N1;
                if (j8 == 0) {
                    qi7 qi7Var = (qi7) wn6Var.f(j9);
                    if (qi7Var != null) {
                        xi7Var.P(qi7Var);
                        xi7Var.K1.remove(qi7Var);
                        wn6Var.l(j9);
                        break;
                    }
                } else {
                    String str = j9 + "_" + j8;
                    qi7 qi7Var2 = (qi7) hashMap.get(str);
                    if (qi7Var2 != null) {
                        xi7Var.P(qi7Var2);
                        xi7Var.M1.remove(qi7Var2);
                        hashMap.remove(str);
                        break;
                    }
                }
                break;
            default:
                p6d p6dVar = (p6d) this.d;
                long j10 = this.b;
                long j11 = this.c;
                p6dVar.h = j10;
                p6dVar.n = j11;
                za zaVar = p6dVar.a;
                if (zaVar != null && (bicVar = zaVar.h3) != null && zaVar.H) {
                    bicVar.O(true);
                    break;
                }
                break;
        }
    }
}
