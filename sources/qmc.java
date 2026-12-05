// default package

import android.os.SystemClock;
import android.os.Trace;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class qmc {
    public final aj2 a;
    public final kmc b;
    public final qz0 c = new qz0();
    public final vq d = new vq();
    public final vq e = new vq();
    public final lw4 f;
    public final lmc g;
    public final bn4 h;
    public long i;
    public long j;
    public long k;
    public ync l;
    public long m;

    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Serializable, long[]] */
    public qmc(aj2 aj2Var, kmc kmcVar, lmc lmcVar, bn4 bn4Var) {
        this.a = aj2Var;
        this.b = kmcVar;
        this.g = lmcVar;
        this.h = bn4Var;
        lw4 lw4Var = new lw4();
        lw4Var.a = 0;
        lw4Var.b = -1;
        lw4Var.c = 0;
        lw4Var.e = new long[16];
        lw4Var.d = 15;
        this.f = lw4Var;
        this.i = -9223372036854775807L;
        this.l = ync.d;
        this.j = -9223372036854775807L;
        this.k = -9223372036854775807L;
    }

    public final void a(long j, long j2) {
        final aj2 aj2Var = this.a;
        pf3 pf3Var = (pf3) aj2Var.c;
        while (true) {
            lw4 lw4Var = this.f;
            int i = lw4Var.c;
            if (i == 0) {
                return;
            }
            if (i == 0) {
                ea5.o();
                return;
            }
            long j3 = ((long[]) lw4Var.e)[lw4Var.a];
            Long l = (Long) this.e.m(j3);
            kmc kmcVar = this.b;
            if (l != null && l.longValue() != this.m) {
                this.m = l.longValue();
                kmcVar.e(2);
            }
            bn4 bn4Var = this.h;
            bn4Var.b(1000 * j3);
            long j4 = this.m;
            long a = bn4Var.a();
            long j5 = bn4Var.h;
            kmc kmcVar2 = this.b;
            qz0 qz0Var = this.c;
            int a2 = kmcVar2.a(j3, j, j2, j4, false, false, a, j5, qz0Var);
            if (a2 != 5 && a2 != 4) {
                this.g.a(j3, qz0Var.a);
            }
            final byte b = 0;
            if (a2 == 0 || a2 == 1) {
                this.j = j3;
                boolean z = a2 == 0;
                long i2 = lw4Var.i();
                ync yncVar = (ync) this.d.m(i2);
                if (yncVar != null && !yncVar.equals(ync.d) && !yncVar.equals(this.l)) {
                    this.l = yncVar;
                    lr4 lr4Var = new lr4();
                    lr4Var.z = yncVar.a;
                    lr4Var.A = yncVar.b;
                    lr4Var.s = uk7.n("video/raw");
                    aj2Var.b = new mr4(lr4Var);
                    pf3Var.j.execute(new yw2(aj2Var, yncVar, (byte) 28));
                }
                long nanoTime = z ? System.nanoTime() : qz0Var.b;
                r14 = kmcVar.e == 3 ? (byte) 0 : (byte) 1;
                kmcVar.e = 3;
                kmcVar.k.getClass();
                kmcVar.g = wjc.T(SystemClock.elapsedRealtime());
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
                                    ((pf3) aj2Var2.c).i.B();
                                    break;
                            }
                        }
                    });
                }
                mr4 mr4Var = (mr4) aj2Var.b;
                pf3Var.k.b(i2, nanoTime, mr4Var == null ? new mr4(new lr4()) : mr4Var, null);
                jr6 jr6Var = (jr6) pf3Var.d.remove();
                jr6Var.c.S0(jr6Var.a, jr6Var.b, nanoTime);
            } else if (a2 == 2 || a2 == 3) {
                this.j = j3;
                lw4Var.i();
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
                                ((pf3) aj2Var2.c).i.B();
                                break;
                        }
                    }
                });
                jr6 jr6Var2 = (jr6) pf3Var.d.remove();
                mr6 mr6Var = jr6Var2.c;
                uq6 uq6Var = jr6Var2.a;
                int i3 = jr6Var2.b;
                Trace.beginSection("dropVideoBuffer");
                uq6Var.c(i3);
                Trace.endSection();
                mr6Var.Y0(0, 1);
            } else {
                if (a2 != 4) {
                    if (a2 == 5) {
                        return;
                    }
                    xob.c(String.valueOf(a2));
                    return;
                }
                this.j = j3;
            }
        }
    }
}
