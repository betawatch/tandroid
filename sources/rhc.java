// default package

import android.os.SystemClock;
import android.os.Trace;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class rhc {
    public final uy6 a;
    public final lhc b;
    public final sy0 c = new sy0();
    public final iq d = new iq();
    public final iq e = new iq();
    public final aj6 f;
    public final mhc g;
    public final vk4 h;
    public long i;
    public long j;
    public long k;
    public xic l;
    public long m;

    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Serializable, long[]] */
    public rhc(uy6 uy6Var, lhc lhcVar, mhc mhcVar, vk4 vk4Var) {
        this.a = uy6Var;
        this.b = lhcVar;
        this.g = mhcVar;
        this.h = vk4Var;
        aj6 aj6Var = new aj6();
        aj6Var.a = 0;
        aj6Var.b = -1;
        aj6Var.c = 0;
        aj6Var.e = new long[16];
        aj6Var.d = 15;
        this.f = aj6Var;
        this.i = -9223372036854775807L;
        this.l = xic.d;
        this.j = -9223372036854775807L;
        this.k = -9223372036854775807L;
    }

    public final void a(long j, long j2) {
        final uy6 uy6Var = this.a;
        yd3 yd3Var = (yd3) uy6Var.c;
        while (true) {
            aj6 aj6Var = this.f;
            int i = aj6Var.c;
            if (i == 0) {
                return;
            }
            if (i == 0) {
                kr5.n();
                return;
            }
            long j3 = ((long[]) aj6Var.e)[aj6Var.a];
            Long l = (Long) this.e.j(j3);
            lhc lhcVar = this.b;
            if (l != null && l.longValue() != this.m) {
                this.m = l.longValue();
                lhcVar.e(2);
            }
            vk4 vk4Var = this.h;
            vk4Var.b(1000 * j3);
            long j4 = this.m;
            long a = vk4Var.a();
            long j5 = vk4Var.h;
            lhc lhcVar2 = this.b;
            sy0 sy0Var = this.c;
            int a2 = lhcVar2.a(j3, j, j2, j4, false, false, a, j5, sy0Var);
            if (a2 != 5 && a2 != 4) {
                this.g.a(j3, sy0Var.a);
            }
            final byte b = 0;
            if (a2 == 0 || a2 == 1) {
                this.j = j3;
                boolean z = a2 == 0;
                long h = aj6Var.h();
                xic xicVar = (xic) this.d.j(h);
                if (xicVar != null && !xicVar.equals(xic.d) && !xicVar.equals(this.l)) {
                    this.l = xicVar;
                    hp4 hp4Var = new hp4();
                    hp4Var.z = xicVar.a;
                    hp4Var.A = xicVar.b;
                    hp4Var.s = lh7.n("video/raw");
                    uy6Var.b = new ip4(hp4Var);
                    yd3Var.j.execute(new kv2(uy6Var, xicVar, (byte) 29));
                }
                long nanoTime = z ? System.nanoTime() : sy0Var.b;
                r14 = lhcVar.e == 3 ? (byte) 0 : (byte) 1;
                lhcVar.e = 3;
                lhcVar.k.getClass();
                lhcVar.g = xec.T(SystemClock.elapsedRealtime());
                if (r14 != 0 && yd3Var.f != null) {
                    yd3Var.j.execute(new Runnable() { // from class: xd3
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            uy6 uy6Var2 = uy6Var;
                            switch (b2) {
                                case 0:
                                    ((yd3) uy6Var2.c).i.onFirstFrameRendered();
                                    break;
                                default:
                                    ((yd3) uy6Var2.c).i.p();
                                    break;
                            }
                        }
                    });
                }
                ip4 ip4Var = (ip4) uy6Var.b;
                yd3Var.k.b(h, nanoTime, ip4Var == null ? new ip4(new hp4()) : ip4Var, null);
                do6 do6Var = (do6) yd3Var.d.remove();
                do6Var.c.S0(do6Var.a, do6Var.b, nanoTime);
            } else if (a2 == 2 || a2 == 3) {
                this.j = j3;
                aj6Var.h();
                yd3Var.j.execute(new Runnable() { // from class: xd3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = r2;
                        uy6 uy6Var2 = uy6Var;
                        switch (b2) {
                            case 0:
                                ((yd3) uy6Var2.c).i.onFirstFrameRendered();
                                break;
                            default:
                                ((yd3) uy6Var2.c).i.p();
                                break;
                        }
                    }
                });
                do6 do6Var2 = (do6) yd3Var.d.remove();
                go6 go6Var = do6Var2.c;
                on6 on6Var = do6Var2.a;
                int i2 = do6Var2.b;
                Trace.beginSection("dropVideoBuffer");
                on6Var.c(i2);
                Trace.endSection();
                go6Var.Y0(0, 1);
            } else {
                if (a2 != 4) {
                    if (a2 == 5) {
                        return;
                    }
                    wtb.i(String.valueOf(a2));
                    return;
                }
                this.j = j3;
            }
        }
    }
}
