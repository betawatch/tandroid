// default package

import android.os.SystemClock;
import android.os.Trace;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class npc {
    public final vj2 a;
    public final hpc b;
    public final a01 c = new a01();
    public final ir d = new ir();
    public final ir e = new ir();
    public final lx4 f;
    public final ipc g;
    public final xn4 h;
    public long i;
    public long j;
    public long k;
    public uqc l;
    public long m;

    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Serializable, long[]] */
    public npc(vj2 vj2Var, hpc hpcVar, ipc ipcVar, xn4 xn4Var) {
        this.a = vj2Var;
        this.b = hpcVar;
        this.g = ipcVar;
        this.h = xn4Var;
        lx4 lx4Var = new lx4();
        lx4Var.a = 0;
        lx4Var.b = -1;
        lx4Var.c = 0;
        lx4Var.e = new long[16];
        lx4Var.d = 15;
        this.f = lx4Var;
        this.i = -9223372036854775807L;
        this.l = uqc.d;
        this.j = -9223372036854775807L;
        this.k = -9223372036854775807L;
    }

    public final void a(long j, long j2) {
        final vj2 vj2Var = this.a;
        lg3 lg3Var = (lg3) vj2Var.c;
        while (true) {
            lx4 lx4Var = this.f;
            int i = lx4Var.c;
            if (i == 0) {
                return;
            }
            if (i == 0) {
                j95.p();
                return;
            }
            long j3 = ((long[]) lx4Var.e)[lx4Var.a];
            Long l = (Long) this.e.m(j3);
            hpc hpcVar = this.b;
            if (l != null && l.longValue() != this.m) {
                this.m = l.longValue();
                hpcVar.e(2);
            }
            xn4 xn4Var = this.h;
            xn4Var.b(1000 * j3);
            long j4 = this.m;
            long a = xn4Var.a();
            long j5 = xn4Var.h;
            hpc hpcVar2 = this.b;
            a01 a01Var = this.c;
            int a2 = hpcVar2.a(j3, j, j2, j4, false, false, a, j5, a01Var);
            if (a2 != 5 && a2 != 4) {
                this.g.a(j3, a01Var.a);
            }
            final byte b = 0;
            if (a2 == 0 || a2 == 1) {
                this.j = j3;
                boolean z = a2 == 0;
                long i2 = lx4Var.i();
                uqc uqcVar = (uqc) this.d.m(i2);
                if (uqcVar != null && !uqcVar.equals(uqc.d) && !uqcVar.equals(this.l)) {
                    this.l = uqcVar;
                    hs4 hs4Var = new hs4();
                    hs4Var.z = uqcVar.a;
                    hs4Var.A = uqcVar.b;
                    hs4Var.s = wm7.n("video/raw");
                    vj2Var.b = new is4(hs4Var);
                    lg3Var.j.execute(new ty2(vj2Var, uqcVar, (byte) 27));
                }
                long nanoTime = z ? System.nanoTime() : a01Var.b;
                r14 = hpcVar.e == 3 ? (byte) 0 : (byte) 1;
                hpcVar.e = 3;
                hpcVar.k.getClass();
                hpcVar.g = smc.T(SystemClock.elapsedRealtime());
                if (r14 != 0 && lg3Var.f != null) {
                    lg3Var.j.execute(new Runnable() { // from class: kg3
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            vj2 vj2Var2 = vj2Var;
                            switch (b2) {
                                case 0:
                                    ((lg3) vj2Var2.c).i.onFirstFrameRendered();
                                    break;
                                default:
                                    ((lg3) vj2Var2.c).i.q();
                                    break;
                            }
                        }
                    });
                }
                is4 is4Var = (is4) vj2Var.b;
                lg3Var.k.b(i2, nanoTime, is4Var == null ? new is4(new hs4()) : is4Var, null);
                tt6 tt6Var = (tt6) lg3Var.d.remove();
                tt6Var.c.S0(tt6Var.a, tt6Var.b, nanoTime);
            } else if (a2 == 2 || a2 == 3) {
                this.j = j3;
                lx4Var.i();
                lg3Var.j.execute(new Runnable() { // from class: kg3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = r2;
                        vj2 vj2Var2 = vj2Var;
                        switch (b2) {
                            case 0:
                                ((lg3) vj2Var2.c).i.onFirstFrameRendered();
                                break;
                            default:
                                ((lg3) vj2Var2.c).i.q();
                                break;
                        }
                    }
                });
                tt6 tt6Var2 = (tt6) lg3Var.d.remove();
                wt6 wt6Var = tt6Var2.c;
                et6 et6Var = tt6Var2.a;
                int i3 = tt6Var2.b;
                Trace.beginSection("dropVideoBuffer");
                et6Var.k(i3);
                Trace.endSection();
                wt6Var.Y0(0, 1);
            } else {
                if (a2 != 4) {
                    if (a2 == 5) {
                        return;
                    }
                    vrb.b(String.valueOf(a2));
                    return;
                }
                this.j = j3;
            }
        }
    }
}
