// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class qke {
    public final sa7 a;
    public final kke b;
    public final lke g;
    public final ns4 h;
    public long m;
    public final i11 c = new i11();
    public final hs d = new hs();
    public final hs e = new hs();
    public final m25 f = new m25(16);
    public long i = -9223372036854775807L;
    public rme l = rme.d;
    public long j = -9223372036854775807L;
    public long k = -9223372036854775807L;

    public qke(sa7 sa7Var, kke kkeVar, lke lkeVar, ns4 ns4Var) {
        this.a = sa7Var;
        this.b = kkeVar;
        this.g = lkeVar;
        this.h = ns4Var;
    }

    public final void a(long j, long j2) {
        final sa7 sa7Var = this.a;
        vj3 vj3Var = (vj3) sa7Var.c;
        while (true) {
            m25 m25Var = this.f;
            if (m25Var.c == 0) {
                return;
            }
            long f = m25Var.f();
            Long l = (Long) this.e.n(f);
            kke kkeVar = this.b;
            if (l != null && l.longValue() != this.m) {
                this.m = l.longValue();
                kkeVar.e(2);
            }
            ns4 ns4Var = this.h;
            ns4Var.b(1000 * f);
            long j3 = this.m;
            long a = ns4Var.a();
            long j4 = ns4Var.h;
            kke kkeVar2 = this.b;
            i11 i11Var = this.c;
            int a2 = kkeVar2.a(f, j, j2, j3, false, false, a, j4, i11Var);
            if (a2 != 5 && a2 != 4) {
                this.g.a(f, i11Var.a);
            }
            if (a2 == 0 || a2 == 1) {
                this.j = f;
                final byte b = 0;
                boolean z = a2 == 0;
                long k = m25Var.k();
                rme rmeVar = (rme) this.d.n(k);
                if (rmeVar != null && !rmeVar.equals(rme.d) && !rmeVar.equals(this.l)) {
                    this.l = rmeVar;
                    bx4 bx4Var = new bx4();
                    bx4Var.z = rmeVar.a;
                    bx4Var.A = rmeVar.b;
                    bx4Var.s = vt7.n("video/raw");
                    sa7Var.b = new cx4(bx4Var);
                    vj3Var.j.execute(new uj3(sa7Var, rmeVar, (byte) 0));
                }
                long nanoTime = z ? System.nanoTime() : i11Var.b;
                r12 = kkeVar.e == 3 ? (byte) 0 : (byte) 1;
                kkeVar.e = 3;
                kkeVar.k.getClass();
                kkeVar.g = ghe.X(SystemClock.elapsedRealtime());
                if (r12 != 0 && vj3Var.f != null) {
                    vj3Var.j.execute(new Runnable() { // from class: tj3
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            sa7 sa7Var2 = sa7Var;
                            switch (b2) {
                                case 0:
                                    ((vj3) sa7Var2.c).i.onFirstFrameRendered();
                                    break;
                                default:
                                    ((vj3) sa7Var2.c).i.l0();
                                    break;
                            }
                        }
                    });
                }
                cx4 cx4Var = (cx4) sa7Var.b;
                vj3Var.k.a(k, nanoTime, cx4Var == null ? new cx4(new bx4()) : cx4Var, null);
                ((ome) vj3Var.d.remove()).a(nanoTime);
            } else if (a2 == 2 || a2 == 3) {
                this.j = f;
                m25Var.k();
                vj3Var.j.execute(new Runnable() { // from class: tj3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = r2;
                        sa7 sa7Var2 = sa7Var;
                        switch (b2) {
                            case 0:
                                ((vj3) sa7Var2.c).i.onFirstFrameRendered();
                                break;
                            default:
                                ((vj3) sa7Var2.c).i.l0();
                                break;
                        }
                    }
                });
                ((ome) vj3Var.d.remove()).b();
            } else {
                if (a2 != 4) {
                    if (a2 == 5) {
                        return;
                    }
                    dld.b(String.valueOf(a2));
                    return;
                }
                this.j = f;
            }
        }
    }
}
