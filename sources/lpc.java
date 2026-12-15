// default package

import android.os.SystemClock;
import android.os.Trace;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class lpc {
    public final vj2 a;
    public final fpc b;
    public final a01 c = new a01();
    public final ir d = new ir();
    public final ir e = new ir();
    public final jx4 f;
    public final gpc g;
    public final xn4 h;
    public long i;
    public long j;
    public long k;
    public sqc l;
    public long m;

    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Serializable, long[]] */
    public lpc(vj2 vj2Var, fpc fpcVar, gpc gpcVar, xn4 xn4Var) {
        this.a = vj2Var;
        this.b = fpcVar;
        this.g = gpcVar;
        this.h = xn4Var;
        jx4 jx4Var = new jx4();
        jx4Var.a = 0;
        jx4Var.b = -1;
        jx4Var.c = 0;
        jx4Var.e = new long[16];
        jx4Var.d = 15;
        this.f = jx4Var;
        this.i = -9223372036854775807L;
        this.l = sqc.d;
        this.j = -9223372036854775807L;
        this.k = -9223372036854775807L;
    }

    public final void a(long j, long j2) {
        final vj2 vj2Var = this.a;
        lg3 lg3Var = (lg3) vj2Var.c;
        while (true) {
            jx4 jx4Var = this.f;
            int i = jx4Var.c;
            if (i == 0) {
                return;
            }
            if (i == 0) {
                h95.p();
                return;
            }
            long j3 = ((long[]) jx4Var.e)[jx4Var.a];
            Long l = (Long) this.e.m(j3);
            fpc fpcVar = this.b;
            if (l != null && l.longValue() != this.m) {
                this.m = l.longValue();
                fpcVar.e(2);
            }
            xn4 xn4Var = this.h;
            xn4Var.b(1000 * j3);
            long j4 = this.m;
            long a = xn4Var.a();
            long j5 = xn4Var.h;
            fpc fpcVar2 = this.b;
            a01 a01Var = this.c;
            int a2 = fpcVar2.a(j3, j, j2, j4, false, false, a, j5, a01Var);
            if (a2 != 5 && a2 != 4) {
                this.g.a(j3, a01Var.a);
            }
            final byte b = 0;
            if (a2 == 0 || a2 == 1) {
                this.j = j3;
                boolean z = a2 == 0;
                long i2 = jx4Var.i();
                sqc sqcVar = (sqc) this.d.m(i2);
                if (sqcVar != null && !sqcVar.equals(sqc.d) && !sqcVar.equals(this.l)) {
                    this.l = sqcVar;
                    hs4 hs4Var = new hs4();
                    hs4Var.z = sqcVar.a;
                    hs4Var.A = sqcVar.b;
                    hs4Var.s = um7.n("video/raw");
                    vj2Var.b = new is4(hs4Var);
                    lg3Var.j.execute(new ty2(vj2Var, sqcVar, (byte) 27));
                }
                long nanoTime = z ? System.nanoTime() : a01Var.b;
                r14 = fpcVar.e == 3 ? (byte) 0 : (byte) 1;
                fpcVar.e = 3;
                fpcVar.k.getClass();
                fpcVar.g = pmc.T(SystemClock.elapsedRealtime());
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
                rt6 rt6Var = (rt6) lg3Var.d.remove();
                rt6Var.c.S0(rt6Var.a, rt6Var.b, nanoTime);
            } else if (a2 == 2 || a2 == 3) {
                this.j = j3;
                jx4Var.i();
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
                rt6 rt6Var2 = (rt6) lg3Var.d.remove();
                ut6 ut6Var = rt6Var2.c;
                ct6 ct6Var = rt6Var2.a;
                int i3 = rt6Var2.b;
                Trace.beginSection("dropVideoBuffer");
                ct6Var.k(i3);
                Trace.endSection();
                ut6Var.Y0(0, 1);
            } else {
                if (a2 != 4) {
                    if (a2 == 5) {
                        return;
                    }
                    trb.b(String.valueOf(a2));
                    return;
                }
                this.j = j3;
            }
        }
    }
}
