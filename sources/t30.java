// default package

import java.util.HashMap;
import org.telegram.utils.recorder.audio.c;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class t30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ t30(Object obj, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kfc kfcVar;
        byte b = 1;
        switch (this.a) {
            case 0:
                e40 e40Var = (e40) this.d;
                long j = this.b;
                long j2 = this.c;
                if (e40Var.G == 7) {
                    long j3 = ((j - j2) * 48000) / 1000;
                    e40Var.p = j3;
                    e40Var.r = 0L;
                    e40Var.s = e40.r(j3);
                    e40Var.i();
                    break;
                }
                break;
            case 1:
                j30 j30Var = (j30) this.d;
                long j4 = this.b;
                long j5 = this.c;
                e40 e40Var2 = (e40) j30Var.c;
                if (j4 == e40Var2.o) {
                    e40Var2.n = null;
                    e40Var2.p += j5;
                    e40Var2.q = 0L;
                    e40Var2.i.removeCallbacks(e40Var2.D);
                    int i = e40Var2.G;
                    if (i != 10) {
                        if (i != 9) {
                            if (!e40Var2.v) {
                                if (i == 4) {
                                    c40 c40Var = e40Var2.z;
                                    if (c40Var != null) {
                                        long j6 = e40Var2.j();
                                        e40Var2.r = 0L;
                                        e40Var2.s = j6;
                                        e40Var2.j.execute(new c(e40Var2, c40Var, b));
                                        break;
                                    } else {
                                        e40Var2.g(new IllegalStateException("Output generation is missing"));
                                        break;
                                    }
                                }
                            } else {
                                e40Var2.v = false;
                                e40Var2.i();
                                break;
                            }
                        } else {
                            e40Var2.c();
                            e40Var2.t();
                            break;
                        }
                    } else {
                        e40Var2.c();
                        e40Var2.t();
                        e40Var2.l("cancelled");
                        break;
                    }
                }
                break;
            case 2:
                ((ua2) this.d).j0(this.b, this.c);
                break;
            case 3:
                cp3 cp3Var = (cp3) this.d;
                long j7 = this.b;
                cp3Var.l(j7, Math.max(120L, this.c - j7));
                break;
            case 4:
                yg7 yg7Var = (yg7) this.d;
                long j8 = this.b;
                long j9 = this.c;
                zl6 zl6Var = yg7Var.J1;
                HashMap hashMap = yg7Var.L1;
                if (j8 == 0) {
                    rg7 rg7Var = (rg7) zl6Var.f(j9);
                    if (rg7Var != null) {
                        yg7Var.P(rg7Var);
                        yg7Var.I1.remove(rg7Var);
                        zl6Var.l(j9);
                        break;
                    }
                } else {
                    String str = j9 + "_" + j8;
                    rg7 rg7Var2 = (rg7) hashMap.get(str);
                    if (rg7Var2 != null) {
                        yg7Var.P(rg7Var2);
                        yg7Var.K1.remove(rg7Var2);
                        hashMap.remove(str);
                        break;
                    }
                }
                break;
            default:
                z3d z3dVar = (z3d) this.d;
                long j10 = this.b;
                long j11 = this.c;
                z3dVar.h = j10;
                z3dVar.n = j11;
                wa waVar = z3dVar.a;
                if (waVar != null && (kfcVar = waVar.g3) != null && waVar.H) {
                    kfcVar.O(true);
                    break;
                }
                break;
        }
    }
}
