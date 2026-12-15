// default package

import android.os.SystemClock;
import android.os.Trace;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class jpc {
    public final vj2 a;
    public final dpc b;
    public final a01 c = new a01();
    public final ir d = new ir();
    public final ir e = new ir();
    public final ix4 f;
    public final epc g;
    public final wn4 h;
    public long i;
    public long j;
    public long k;
    public qqc l;
    public long m;

    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Serializable, long[]] */
    public jpc(vj2 vj2Var, dpc dpcVar, epc epcVar, wn4 wn4Var) {
        this.a = vj2Var;
        this.b = dpcVar;
        this.g = epcVar;
        this.h = wn4Var;
        ix4 ix4Var = new ix4();
        ix4Var.a = 0;
        ix4Var.b = -1;
        ix4Var.c = 0;
        ix4Var.e = new long[16];
        ix4Var.d = 15;
        this.f = ix4Var;
        this.i = -9223372036854775807L;
        this.l = qqc.d;
        this.j = -9223372036854775807L;
        this.k = -9223372036854775807L;
    }

    public final void a(long j, long j2) {
        final vj2 vj2Var = this.a;
        lg3 lg3Var = (lg3) vj2Var.c;
        while (true) {
            ix4 ix4Var = this.f;
            int i = ix4Var.c;
            if (i == 0) {
                return;
            }
            if (i == 0) {
                g95.p();
                return;
            }
            long j3 = ((long[]) ix4Var.e)[ix4Var.a];
            Long l = (Long) this.e.m(j3);
            dpc dpcVar = this.b;
            if (l != null && l.longValue() != this.m) {
                this.m = l.longValue();
                dpcVar.e(2);
            }
            wn4 wn4Var = this.h;
            wn4Var.b(1000 * j3);
            long j4 = this.m;
            long a = wn4Var.a();
            long j5 = wn4Var.h;
            dpc dpcVar2 = this.b;
            a01 a01Var = this.c;
            int a2 = dpcVar2.a(j3, j, j2, j4, false, false, a, j5, a01Var);
            if (a2 != 5 && a2 != 4) {
                this.g.a(j3, a01Var.a);
            }
            final byte b = 0;
            if (a2 == 0 || a2 == 1) {
                this.j = j3;
                boolean z = a2 == 0;
                long i2 = ix4Var.i();
                qqc qqcVar = (qqc) this.d.m(i2);
                if (qqcVar != null && !qqcVar.equals(qqc.d) && !qqcVar.equals(this.l)) {
                    this.l = qqcVar;
                    gs4 gs4Var = new gs4();
                    gs4Var.z = qqcVar.a;
                    gs4Var.A = qqcVar.b;
                    gs4Var.s = tm7.n("video/raw");
                    vj2Var.b = new hs4(gs4Var);
                    lg3Var.j.execute(new ty2(vj2Var, qqcVar, (byte) 27));
                }
                long nanoTime = z ? System.nanoTime() : a01Var.b;
                r14 = dpcVar.e == 3 ? (byte) 0 : (byte) 1;
                dpcVar.e = 3;
                dpcVar.k.getClass();
                dpcVar.g = nmc.T(SystemClock.elapsedRealtime());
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
                hs4 hs4Var = (hs4) vj2Var.b;
                lg3Var.k.b(i2, nanoTime, hs4Var == null ? new hs4(new gs4()) : hs4Var, null);
                qt6 qt6Var = (qt6) lg3Var.d.remove();
                qt6Var.c.S0(qt6Var.a, qt6Var.b, nanoTime);
            } else if (a2 == 2 || a2 == 3) {
                this.j = j3;
                ix4Var.i();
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
                qt6 qt6Var2 = (qt6) lg3Var.d.remove();
                tt6 tt6Var = qt6Var2.c;
                bt6 bt6Var = qt6Var2.a;
                int i3 = qt6Var2.b;
                Trace.beginSection("dropVideoBuffer");
                bt6Var.k(i3);
                Trace.endSection();
                tt6Var.Y0(0, 1);
            } else {
                if (a2 != 4) {
                    if (a2 == 5) {
                        return;
                    }
                    prb.b(String.valueOf(a2));
                    return;
                }
                this.j = j3;
            }
        }
    }
}
