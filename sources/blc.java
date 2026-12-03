// default package

import android.os.SystemClock;
import android.os.Trace;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class blc {
    public final aj2 a;
    public final vkc b;
    public final pz0 c = new pz0();
    public final uq d = new uq();
    public final uq e = new uq();
    public final bw4 f;
    public final wkc g;
    public final rm4 h;
    public long i;
    public long j;
    public long k;
    public hmc l;
    public long m;

    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Serializable, long[]] */
    public blc(aj2 aj2Var, vkc vkcVar, wkc wkcVar, rm4 rm4Var) {
        this.a = aj2Var;
        this.b = vkcVar;
        this.g = wkcVar;
        this.h = rm4Var;
        bw4 bw4Var = new bw4();
        bw4Var.a = 0;
        bw4Var.b = -1;
        bw4Var.c = 0;
        bw4Var.e = new long[16];
        bw4Var.d = 15;
        this.f = bw4Var;
        this.i = -9223372036854775807L;
        this.l = hmc.d;
        this.j = -9223372036854775807L;
        this.k = -9223372036854775807L;
    }

    public final void a(long j, long j2) {
        final aj2 aj2Var = this.a;
        pf3 pf3Var = (pf3) aj2Var.c;
        while (true) {
            bw4 bw4Var = this.f;
            int i = bw4Var.c;
            if (i == 0) {
                return;
            }
            if (i == 0) {
                u95.m();
                return;
            }
            long j3 = ((long[]) bw4Var.e)[bw4Var.a];
            Long l = (Long) this.e.m(j3);
            vkc vkcVar = this.b;
            if (l != null && l.longValue() != this.m) {
                this.m = l.longValue();
                vkcVar.e(2);
            }
            rm4 rm4Var = this.h;
            rm4Var.b(1000 * j3);
            long j4 = this.m;
            long a = rm4Var.a();
            long j5 = rm4Var.h;
            vkc vkcVar2 = this.b;
            pz0 pz0Var = this.c;
            int a2 = vkcVar2.a(j3, j, j2, j4, false, false, a, j5, pz0Var);
            if (a2 != 5 && a2 != 4) {
                this.g.a(j3, pz0Var.a);
            }
            final byte b = 0;
            if (a2 == 0 || a2 == 1) {
                this.j = j3;
                boolean z = a2 == 0;
                long i2 = bw4Var.i();
                hmc hmcVar = (hmc) this.d.m(i2);
                if (hmcVar != null && !hmcVar.equals(hmc.d) && !hmcVar.equals(this.l)) {
                    this.l = hmcVar;
                    br4 br4Var = new br4();
                    br4Var.z = hmcVar.a;
                    br4Var.A = hmcVar.b;
                    br4Var.s = ik7.n("video/raw");
                    aj2Var.b = new cr4(br4Var);
                    pf3Var.j.execute(new yw2(aj2Var, hmcVar, (byte) 28));
                }
                long nanoTime = z ? System.nanoTime() : pz0Var.b;
                r14 = vkcVar.e == 3 ? (byte) 0 : (byte) 1;
                vkcVar.e = 3;
                vkcVar.k.getClass();
                vkcVar.g = gic.T(SystemClock.elapsedRealtime());
                if (r14 != 0 && pf3Var.f != null) {
                    pf3Var.j.execute(new Runnable() { // from class: of3
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            aj2 aj2Var2 = aj2Var;
                            switch (b2) {
                                case 0:
                                    ((pf3) aj2Var2.c).i.onFirstFrameRendered();
                                    break;
                                default:
                                    ((pf3) aj2Var2.c).i.p();
                                    break;
                            }
                        }
                    });
                }
                cr4 cr4Var = (cr4) aj2Var.b;
                pf3Var.k.b(i2, nanoTime, cr4Var == null ? new cr4(new br4()) : cr4Var, null);
                wq6 wq6Var = (wq6) pf3Var.d.remove();
                wq6Var.c.S0(wq6Var.a, wq6Var.b, nanoTime);
            } else if (a2 == 2 || a2 == 3) {
                this.j = j3;
                bw4Var.i();
                pf3Var.j.execute(new Runnable() { // from class: of3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = r2;
                        aj2 aj2Var2 = aj2Var;
                        switch (b2) {
                            case 0:
                                ((pf3) aj2Var2.c).i.onFirstFrameRendered();
                                break;
                            default:
                                ((pf3) aj2Var2.c).i.p();
                                break;
                        }
                    }
                });
                wq6 wq6Var2 = (wq6) pf3Var.d.remove();
                zq6 zq6Var = wq6Var2.c;
                hq6 hq6Var = wq6Var2.a;
                int i3 = wq6Var2.b;
                Trace.beginSection("dropVideoBuffer");
                hq6Var.c(i3);
                Trace.endSection();
                zq6Var.Y0(0, 1);
            } else {
                if (a2 != 4) {
                    if (a2 == 5) {
                        return;
                    }
                    jnb.g(String.valueOf(a2));
                    return;
                }
                this.j = j3;
            }
        }
    }
}
