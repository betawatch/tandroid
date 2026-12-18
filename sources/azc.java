// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class azc {
    public final yk2 a;
    public final uyc b;
    public final vyc g;
    public final pr4 h;
    public long m;
    public final o01 c = new o01();
    public final jr d = new jr();
    public final jr e = new jr();
    public final o15 f = new o15(16);
    public long i = -9223372036854775807L;
    public b1d l = b1d.d;
    public long j = -9223372036854775807L;
    public long k = -9223372036854775807L;

    public azc(yk2 yk2Var, uyc uycVar, vyc vycVar, pr4 pr4Var) {
        this.a = yk2Var;
        this.b = uycVar;
        this.g = vycVar;
        this.h = pr4Var;
    }

    public final void a(long j, long j2) {
        final yk2 yk2Var = this.a;
        zi3 zi3Var = (zi3) yk2Var.c;
        while (true) {
            o15 o15Var = this.f;
            if (o15Var.c == 0) {
                return;
            }
            long f = o15Var.f();
            Long l = (Long) this.e.n(f);
            uyc uycVar = this.b;
            if (l != null && l.longValue() != this.m) {
                this.m = l.longValue();
                uycVar.e(2);
            }
            pr4 pr4Var = this.h;
            pr4Var.b(1000 * f);
            long j3 = this.m;
            long a = pr4Var.a();
            long j4 = pr4Var.h;
            uyc uycVar2 = this.b;
            o01 o01Var = this.c;
            int a2 = uycVar2.a(f, j, j2, j3, false, false, a, j4, o01Var);
            if (a2 != 5 && a2 != 4) {
                this.g.a(f, o01Var.a);
            }
            if (a2 == 0 || a2 == 1) {
                this.j = f;
                final byte b = 0;
                boolean z = a2 == 0;
                long k = o15Var.k();
                b1d b1dVar = (b1d) this.d.n(k);
                if (b1dVar != null && !b1dVar.equals(b1d.d) && !b1dVar.equals(this.l)) {
                    this.l = b1dVar;
                    dw4 dw4Var = new dw4();
                    dw4Var.z = b1dVar.a;
                    dw4Var.A = b1dVar.b;
                    dw4Var.s = ns7.n("video/raw");
                    yk2Var.b = new ew4(dw4Var);
                    zi3Var.j.execute(new xy2(yk2Var, b1dVar, (byte) 29));
                }
                long nanoTime = z ? System.nanoTime() : o01Var.b;
                r12 = uycVar.e == 3 ? (byte) 0 : (byte) 1;
                uycVar.e = 3;
                uycVar.k.getClass();
                uycVar.g = ovc.X(SystemClock.elapsedRealtime());
                if (r12 != 0 && zi3Var.f != null) {
                    zi3Var.j.execute(new Runnable() { // from class: yi3
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            yk2 yk2Var2 = yk2Var;
                            switch (b2) {
                                case 0:
                                    ((zi3) yk2Var2.c).i.onFirstFrameRendered();
                                    break;
                                default:
                                    ((zi3) yk2Var2.c).i.c0();
                                    break;
                            }
                        }
                    });
                }
                ew4 ew4Var = (ew4) yk2Var.b;
                zi3Var.k.a(k, nanoTime, ew4Var == null ? new ew4(new dw4()) : ew4Var, null);
                ((y0d) zi3Var.d.remove()).a(nanoTime);
            } else if (a2 == 2 || a2 == 3) {
                this.j = f;
                o15Var.k();
                zi3Var.j.execute(new Runnable() { // from class: yi3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = r2;
                        yk2 yk2Var2 = yk2Var;
                        switch (b2) {
                            case 0:
                                ((zi3) yk2Var2.c).i.onFirstFrameRendered();
                                break;
                            default:
                                ((zi3) yk2Var2.c).i.c0();
                                break;
                        }
                    }
                });
                ((y0d) zi3Var.d.remove()).b();
            } else {
                if (a2 != 4) {
                    if (a2 == 5) {
                        return;
                    }
                    wzb.b(String.valueOf(a2));
                    return;
                }
                this.j = f;
            }
        }
    }
}
