// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class anf {
    public final e17 a;
    public final umf b;
    public final vmf g;
    public final fm4 h;
    public long m;
    public final wz0 c = new wz0();
    public final wr d = new wr();
    public final wr e = new wr();
    public final xv4 f = new xv4(16);
    public long i = -9223372036854775807L;
    public dpf l = dpf.d;
    public long j = -9223372036854775807L;
    public long k = -9223372036854775807L;

    public anf(e17 e17Var, umf umfVar, vmf vmfVar, fm4 fm4Var) {
        this.a = e17Var;
        this.b = umfVar;
        this.g = vmfVar;
        this.h = fm4Var;
    }

    public final void a(long j, long j2) {
        final e17 e17Var = this.a;
        kf3 kf3Var = (kf3) e17Var.c;
        while (true) {
            xv4 xv4Var = this.f;
            if (xv4Var.c == 0) {
                return;
            }
            long f = xv4Var.f();
            Long l = (Long) this.e.n(f);
            umf umfVar = this.b;
            if (l != null && l.longValue() != this.m) {
                this.m = l.longValue();
                umfVar.e(2);
            }
            fm4 fm4Var = this.h;
            fm4Var.b(1000 * f);
            long j3 = this.m;
            long a = fm4Var.a();
            long j4 = fm4Var.h;
            umf umfVar2 = this.b;
            wz0 wz0Var = this.c;
            int a2 = umfVar2.a(f, j, j2, j3, false, false, a, j4, wz0Var);
            if (a2 != 5 && a2 != 4) {
                this.g.a(f, wz0Var.a);
            }
            if (a2 == 0 || a2 == 1) {
                this.j = f;
                final byte b = 0;
                boolean z = a2 == 0;
                long k = xv4Var.k();
                dpf dpfVar = (dpf) this.d.n(k);
                if (dpfVar != null && !dpfVar.equals(dpf.d) && !dpfVar.equals(this.l)) {
                    this.l = dpfVar;
                    pq4 pq4Var = new pq4();
                    pq4Var.z = dpfVar.a;
                    pq4Var.A = dpfVar.b;
                    pq4Var.s = rj7.n("video/raw");
                    e17Var.b = new qq4(pq4Var);
                    kf3Var.j.execute(new jf3(e17Var, dpfVar, (byte) 0));
                }
                long nanoTime = z ? System.nanoTime() : wz0Var.b;
                r12 = umfVar.e == 3 ? (byte) 0 : (byte) 1;
                umfVar.e = 3;
                umfVar.k.getClass();
                umfVar.g = pjf.X(SystemClock.elapsedRealtime());
                if (r12 != 0 && kf3Var.f != null) {
                    kf3Var.j.execute(new Runnable() { // from class: if3
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            e17 e17Var2 = e17Var;
                            switch (b2) {
                                case 0:
                                    ((kf3) e17Var2.c).i.onFirstFrameRendered();
                                    break;
                                default:
                                    ((kf3) e17Var2.c).i.O0();
                                    break;
                            }
                        }
                    });
                }
                qq4 qq4Var = (qq4) e17Var.b;
                kf3Var.k.a(k, nanoTime, qq4Var == null ? new qq4(new pq4()) : qq4Var, null);
                ((apf) kf3Var.d.remove()).a(nanoTime);
            } else if (a2 == 2 || a2 == 3) {
                this.j = f;
                xv4Var.k();
                kf3Var.j.execute(new Runnable() { // from class: if3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = r2;
                        e17 e17Var2 = e17Var;
                        switch (b2) {
                            case 0:
                                ((kf3) e17Var2.c).i.onFirstFrameRendered();
                                break;
                            default:
                                ((kf3) e17Var2.c).i.O0();
                                break;
                        }
                    }
                });
                ((apf) kf3Var.d.remove()).b();
            } else {
                if (a2 != 4) {
                    if (a2 == 5) {
                        return;
                    }
                    une.b(String.valueOf(a2));
                    return;
                }
                this.j = f;
            }
        }
    }
}
