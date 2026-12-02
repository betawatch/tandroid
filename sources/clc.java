// default package

import android.os.SystemClock;
import android.os.Trace;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class clc {
    public final aj2 a;
    public final wkc b;
    public final pz0 c = new pz0();
    public final uq d = new uq();
    public final uq e = new uq();
    public final cw4 f;
    public final xkc g;
    public final sm4 h;
    public long i;
    public long j;
    public long k;
    public imc l;
    public long m;

    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Serializable, long[]] */
    public clc(aj2 aj2Var, wkc wkcVar, xkc xkcVar, sm4 sm4Var) {
        this.a = aj2Var;
        this.b = wkcVar;
        this.g = xkcVar;
        this.h = sm4Var;
        cw4 cw4Var = new cw4();
        cw4Var.a = 0;
        cw4Var.b = -1;
        cw4Var.c = 0;
        cw4Var.e = new long[16];
        cw4Var.d = 15;
        this.f = cw4Var;
        this.i = -9223372036854775807L;
        this.l = imc.d;
        this.j = -9223372036854775807L;
        this.k = -9223372036854775807L;
    }

    public final void a(long j, long j2) {
        final aj2 aj2Var = this.a;
        pf3 pf3Var = (pf3) aj2Var.c;
        while (true) {
            cw4 cw4Var = this.f;
            int i = cw4Var.c;
            if (i == 0) {
                return;
            }
            if (i == 0) {
                v95.m();
                return;
            }
            long j3 = ((long[]) cw4Var.e)[cw4Var.a];
            Long l = (Long) this.e.m(j3);
            wkc wkcVar = this.b;
            if (l != null && l.longValue() != this.m) {
                this.m = l.longValue();
                wkcVar.e(2);
            }
            sm4 sm4Var = this.h;
            sm4Var.b(1000 * j3);
            long j4 = this.m;
            long a = sm4Var.a();
            long j5 = sm4Var.h;
            wkc wkcVar2 = this.b;
            pz0 pz0Var = this.c;
            int a2 = wkcVar2.a(j3, j, j2, j4, false, false, a, j5, pz0Var);
            if (a2 != 5 && a2 != 4) {
                this.g.a(j3, pz0Var.a);
            }
            final byte b = 0;
            if (a2 == 0 || a2 == 1) {
                this.j = j3;
                boolean z = a2 == 0;
                long i2 = cw4Var.i();
                imc imcVar = (imc) this.d.m(i2);
                if (imcVar != null && !imcVar.equals(imc.d) && !imcVar.equals(this.l)) {
                    this.l = imcVar;
                    cr4 cr4Var = new cr4();
                    cr4Var.z = imcVar.a;
                    cr4Var.A = imcVar.b;
                    cr4Var.s = jk7.n("video/raw");
                    aj2Var.b = new dr4(cr4Var);
                    pf3Var.j.execute(new yw2(aj2Var, imcVar, (byte) 28));
                }
                long nanoTime = z ? System.nanoTime() : pz0Var.b;
                r14 = wkcVar.e == 3 ? (byte) 0 : (byte) 1;
                wkcVar.e = 3;
                wkcVar.k.getClass();
                wkcVar.g = hic.T(SystemClock.elapsedRealtime());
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
                dr4 dr4Var = (dr4) aj2Var.b;
                pf3Var.k.b(i2, nanoTime, dr4Var == null ? new dr4(new cr4()) : dr4Var, null);
                xq6 xq6Var = (xq6) pf3Var.d.remove();
                xq6Var.c.S0(xq6Var.a, xq6Var.b, nanoTime);
            } else if (a2 == 2 || a2 == 3) {
                this.j = j3;
                cw4Var.i();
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
                xq6 xq6Var2 = (xq6) pf3Var.d.remove();
                ar6 ar6Var = xq6Var2.c;
                iq6 iq6Var = xq6Var2.a;
                int i3 = xq6Var2.b;
                Trace.beginSection("dropVideoBuffer");
                iq6Var.c(i3);
                Trace.endSection();
                ar6Var.Y0(0, 1);
            } else {
                if (a2 != 4) {
                    if (a2 == 5) {
                        return;
                    }
                    knb.g(String.valueOf(a2));
                    return;
                }
                this.j = j3;
            }
        }
    }
}
