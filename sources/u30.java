// default package

import java.util.HashMap;
import org.telegram.utils.recorder.audio.c;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class u30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ u30(Object obj, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        lfc lfcVar;
        byte b = 1;
        switch (this.a) {
            case 0:
                f40 f40Var = (f40) this.d;
                long j = this.b;
                long j2 = this.c;
                if (f40Var.G == 7) {
                    long j3 = ((j - j2) * 48000) / 1000;
                    f40Var.p = j3;
                    f40Var.r = 0L;
                    f40Var.s = f40.r(j3);
                    f40Var.i();
                    break;
                }
                break;
            case 1:
                k30 k30Var = (k30) this.d;
                long j4 = this.b;
                long j5 = this.c;
                f40 f40Var2 = (f40) k30Var.c;
                if (j4 == f40Var2.o) {
                    f40Var2.n = null;
                    f40Var2.p += j5;
                    f40Var2.q = 0L;
                    f40Var2.i.removeCallbacks(f40Var2.D);
                    int i = f40Var2.G;
                    if (i != 10) {
                        if (i != 9) {
                            if (!f40Var2.v) {
                                if (i == 4) {
                                    d40 d40Var = f40Var2.z;
                                    if (d40Var != null) {
                                        long j6 = f40Var2.j();
                                        f40Var2.r = 0L;
                                        f40Var2.s = j6;
                                        f40Var2.j.execute(new c(f40Var2, d40Var, b));
                                        break;
                                    } else {
                                        f40Var2.g(new IllegalStateException("Output generation is missing"));
                                        break;
                                    }
                                }
                            } else {
                                f40Var2.v = false;
                                f40Var2.i();
                                break;
                            }
                        } else {
                            f40Var2.c();
                            f40Var2.t();
                            break;
                        }
                    } else {
                        f40Var2.c();
                        f40Var2.t();
                        f40Var2.l("cancelled");
                        break;
                    }
                }
                break;
            case 2:
                ((va2) this.d).j0(this.b, this.c);
                break;
            case 3:
                dp3 dp3Var = (dp3) this.d;
                long j7 = this.b;
                dp3Var.l(j7, Math.max(120L, this.c - j7));
                break;
            case 4:
                ah7 ah7Var = (ah7) this.d;
                long j8 = this.b;
                long j9 = this.c;
                bm6 bm6Var = ah7Var.L1;
                HashMap hashMap = ah7Var.N1;
                if (j8 == 0) {
                    tg7 tg7Var = (tg7) bm6Var.f(j9);
                    if (tg7Var != null) {
                        ah7Var.P(tg7Var);
                        ah7Var.K1.remove(tg7Var);
                        bm6Var.l(j9);
                        break;
                    }
                } else {
                    String str = j9 + "_" + j8;
                    tg7 tg7Var2 = (tg7) hashMap.get(str);
                    if (tg7Var2 != null) {
                        ah7Var.P(tg7Var2);
                        ah7Var.M1.remove(tg7Var2);
                        hashMap.remove(str);
                        break;
                    }
                }
                break;
            default:
                a4d a4dVar = (a4d) this.d;
                long j10 = this.b;
                long j11 = this.c;
                a4dVar.h = j10;
                a4dVar.n = j11;
                wa waVar = a4dVar.a;
                if (waVar != null && (lfcVar = waVar.g3) != null && waVar.H) {
                    lfcVar.O(true);
                    break;
                }
                break;
        }
    }
}
