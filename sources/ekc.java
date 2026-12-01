// default package

import android.os.SystemClock;
import android.os.Trace;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ekc {
    public final ni2 a;
    public final yjc b;
    public final dz0 c = new dz0();
    public final hq d = new hq();
    public final hq e = new hq();
    public final jv4 f;
    public final zjc g;
    public final yl4 h;
    public long i;
    public long j;
    public long k;
    public klc l;
    public long m;

    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Serializable, long[]] */
    public ekc(ni2 ni2Var, yjc yjcVar, zjc zjcVar, yl4 yl4Var) {
        this.a = ni2Var;
        this.b = yjcVar;
        this.g = zjcVar;
        this.h = yl4Var;
        jv4 jv4Var = new jv4();
        jv4Var.a = 0;
        jv4Var.b = -1;
        jv4Var.c = 0;
        jv4Var.e = new long[16];
        jv4Var.d = 15;
        this.f = jv4Var;
        this.i = -9223372036854775807L;
        this.l = klc.d;
        this.j = -9223372036854775807L;
        this.k = -9223372036854775807L;
    }

    public final void a(long j, long j2) {
        final ni2 ni2Var = this.a;
        we3 we3Var = (we3) ni2Var.c;
        while (true) {
            jv4 jv4Var = this.f;
            int i = jv4Var.c;
            if (i == 0) {
                return;
            }
            if (i == 0) {
                b95.m();
                return;
            }
            long j3 = ((long[]) jv4Var.e)[jv4Var.a];
            Long l = (Long) this.e.m(j3);
            yjc yjcVar = this.b;
            if (l != null && l.longValue() != this.m) {
                this.m = l.longValue();
                yjcVar.e(2);
            }
            yl4 yl4Var = this.h;
            yl4Var.b(1000 * j3);
            long j4 = this.m;
            long a = yl4Var.a();
            long j5 = yl4Var.h;
            yjc yjcVar2 = this.b;
            dz0 dz0Var = this.c;
            int a2 = yjcVar2.a(j3, j, j2, j4, false, false, a, j5, dz0Var);
            if (a2 != 5 && a2 != 4) {
                this.g.a(j3, dz0Var.a);
            }
            final byte b = 0;
            if (a2 == 0 || a2 == 1) {
                this.j = j3;
                boolean z = a2 == 0;
                long i2 = jv4Var.i();
                klc klcVar = (klc) this.d.m(i2);
                if (klcVar != null && !klcVar.equals(klc.d) && !klcVar.equals(this.l)) {
                    this.l = klcVar;
                    jq4 jq4Var = new jq4();
                    jq4Var.z = klcVar.a;
                    jq4Var.A = klcVar.b;
                    jq4Var.s = pj7.n("video/raw");
                    ni2Var.b = new kq4(jq4Var);
                    we3Var.j.execute(new fw2(ni2Var, klcVar, (byte) 28));
                }
                long nanoTime = z ? System.nanoTime() : dz0Var.b;
                r14 = yjcVar.e == 3 ? (byte) 0 : (byte) 1;
                yjcVar.e = 3;
                yjcVar.k.getClass();
                yjcVar.g = jhc.T(SystemClock.elapsedRealtime());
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
                kq4 kq4Var = (kq4) ni2Var.b;
                we3Var.k.b(i2, nanoTime, kq4Var == null ? new kq4(new jq4()) : kq4Var, null);
                eq6 eq6Var = (eq6) we3Var.d.remove();
                eq6Var.c.S0(eq6Var.a, eq6Var.b, nanoTime);
            } else if (a2 == 2 || a2 == 3) {
                this.j = j3;
                jv4Var.i();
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
                eq6 eq6Var2 = (eq6) we3Var.d.remove();
                hq6 hq6Var = eq6Var2.c;
                pp6 pp6Var = eq6Var2.a;
                int i3 = eq6Var2.b;
                Trace.beginSection("dropVideoBuffer");
                pp6Var.c(i3);
                Trace.endSection();
                hq6Var.Y0(0, 1);
            } else {
                if (a2 != 4) {
                    if (a2 == 5) {
                        return;
                    }
                    qmb.g(String.valueOf(a2));
                    return;
                }
                this.j = j3;
            }
        }
    }
}
