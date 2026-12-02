// default package

import android.os.SystemClock;
import android.os.Trace;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class hkc {
    public final ni2 a;
    public final bkc b;
    public final dz0 c = new dz0();
    public final hq d = new hq();
    public final hq e = new hq();
    public final iv4 f;
    public final ckc g;
    public final xl4 h;
    public long i;
    public long j;
    public long k;
    public nlc l;
    public long m;

    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Serializable, long[]] */
    public hkc(ni2 ni2Var, bkc bkcVar, ckc ckcVar, xl4 xl4Var) {
        this.a = ni2Var;
        this.b = bkcVar;
        this.g = ckcVar;
        this.h = xl4Var;
        iv4 iv4Var = new iv4();
        iv4Var.a = 0;
        iv4Var.b = -1;
        iv4Var.c = 0;
        iv4Var.e = new long[16];
        iv4Var.d = 15;
        this.f = iv4Var;
        this.i = -9223372036854775807L;
        this.l = nlc.d;
        this.j = -9223372036854775807L;
        this.k = -9223372036854775807L;
    }

    public final void a(long j, long j2) {
        final ni2 ni2Var = this.a;
        we3 we3Var = (we3) ni2Var.c;
        while (true) {
            iv4 iv4Var = this.f;
            int i = iv4Var.c;
            if (i == 0) {
                return;
            }
            if (i == 0) {
                a95.m();
                return;
            }
            long j3 = ((long[]) iv4Var.e)[iv4Var.a];
            Long l = (Long) this.e.m(j3);
            bkc bkcVar = this.b;
            if (l != null && l.longValue() != this.m) {
                this.m = l.longValue();
                bkcVar.e(2);
            }
            xl4 xl4Var = this.h;
            xl4Var.b(1000 * j3);
            long j4 = this.m;
            long a = xl4Var.a();
            long j5 = xl4Var.h;
            bkc bkcVar2 = this.b;
            dz0 dz0Var = this.c;
            int a2 = bkcVar2.a(j3, j, j2, j4, false, false, a, j5, dz0Var);
            if (a2 != 5 && a2 != 4) {
                this.g.a(j3, dz0Var.a);
            }
            final byte b = 0;
            if (a2 == 0 || a2 == 1) {
                this.j = j3;
                boolean z = a2 == 0;
                long i2 = iv4Var.i();
                nlc nlcVar = (nlc) this.d.m(i2);
                if (nlcVar != null && !nlcVar.equals(nlc.d) && !nlcVar.equals(this.l)) {
                    this.l = nlcVar;
                    iq4 iq4Var = new iq4();
                    iq4Var.z = nlcVar.a;
                    iq4Var.A = nlcVar.b;
                    iq4Var.s = pj7.n("video/raw");
                    ni2Var.b = new jq4(iq4Var);
                    we3Var.j.execute(new fw2(ni2Var, nlcVar, (byte) 28));
                }
                long nanoTime = z ? System.nanoTime() : dz0Var.b;
                r14 = bkcVar.e == 3 ? (byte) 0 : (byte) 1;
                bkcVar.e = 3;
                bkcVar.k.getClass();
                bkcVar.g = mhc.T(SystemClock.elapsedRealtime());
                if (r14 != 0 && we3Var.f != null) {
                    we3Var.j.execute(new Runnable() { // from class: ve3
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            ni2 ni2Var2 = ni2Var;
                            switch (b2) {
                                case 0:
                                    ((we3) ni2Var2.c).i.onFirstFrameRendered();
                                    break;
                                default:
                                    ((we3) ni2Var2.c).i.q();
                                    break;
                            }
                        }
                    });
                }
                jq4 jq4Var = (jq4) ni2Var.b;
                we3Var.k.b(i2, nanoTime, jq4Var == null ? new jq4(new iq4()) : jq4Var, null);
                dq6 dq6Var = (dq6) we3Var.d.remove();
                dq6Var.c.S0(dq6Var.a, dq6Var.b, nanoTime);
            } else if (a2 == 2 || a2 == 3) {
                this.j = j3;
                iv4Var.i();
                we3Var.j.execute(new Runnable() { // from class: ve3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = r2;
                        ni2 ni2Var2 = ni2Var;
                        switch (b2) {
                            case 0:
                                ((we3) ni2Var2.c).i.onFirstFrameRendered();
                                break;
                            default:
                                ((we3) ni2Var2.c).i.q();
                                break;
                        }
                    }
                });
                dq6 dq6Var2 = (dq6) we3Var.d.remove();
                gq6 gq6Var = dq6Var2.c;
                op6 op6Var = dq6Var2.a;
                int i3 = dq6Var2.b;
                Trace.beginSection("dropVideoBuffer");
                op6Var.c(i3);
                Trace.endSection();
                gq6Var.Y0(0, 1);
            } else {
                if (a2 != 4) {
                    if (a2 == 5) {
                        return;
                    }
                    rmb.g(String.valueOf(a2));
                    return;
                }
                this.j = j3;
            }
        }
    }
}
