// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class bbf {
    public final fj2 a;
    public final vaf b;
    public final waf g;
    public final ro4 h;
    public long m;
    public final h01 c = new h01();
    public final ur d = new ur();
    public final ur e = new ur();
    public final my4 f = new my4(16);
    public long i = -9223372036854775807L;
    public edf l = edf.d;
    public long j = -9223372036854775807L;
    public long k = -9223372036854775807L;

    public bbf(fj2 fj2Var, vaf vafVar, waf wafVar, ro4 ro4Var) {
        this.a = fj2Var;
        this.b = vafVar;
        this.g = wafVar;
        this.h = ro4Var;
    }

    public final void a(long j, long j2) {
        final fj2 fj2Var = this.a;
        ah3 ah3Var = (ah3) fj2Var.c;
        while (true) {
            my4 my4Var = this.f;
            if (my4Var.c == 0) {
                return;
            }
            long f = my4Var.f();
            Long l = (Long) this.e.n(f);
            vaf vafVar = this.b;
            if (l != null && l.longValue() != this.m) {
                this.m = l.longValue();
                vafVar.e(2);
            }
            ro4 ro4Var = this.h;
            ro4Var.b(1000 * f);
            long j3 = this.m;
            long a = ro4Var.a();
            long j4 = ro4Var.h;
            vaf vafVar2 = this.b;
            h01 h01Var = this.c;
            int a2 = vafVar2.a(f, j, j2, j3, false, false, a, j4, h01Var);
            if (a2 != 5 && a2 != 4) {
                this.g.a(f, h01Var.a);
            }
            if (a2 == 0 || a2 == 1) {
                this.j = f;
                final byte b = 0;
                boolean z = a2 == 0;
                long k = my4Var.k();
                edf edfVar = (edf) this.d.n(k);
                if (edfVar != null && !edfVar.equals(edf.d) && !edfVar.equals(this.l)) {
                    this.l = edfVar;
                    ct4 ct4Var = new ct4();
                    ct4Var.z = edfVar.a;
                    ct4Var.A = edfVar.b;
                    ct4Var.s = sm7.n("video/raw");
                    fj2Var.b = new dt4(ct4Var);
                    ah3Var.j.execute(new zg3(fj2Var, edfVar, (byte) 0));
                }
                long nanoTime = z ? System.nanoTime() : h01Var.b;
                r12 = vafVar.e == 3 ? (byte) 0 : (byte) 1;
                vafVar.e = 3;
                vafVar.k.getClass();
                vafVar.g = t7f.X(SystemClock.elapsedRealtime());
                if (r12 != 0 && ah3Var.f != null) {
                    ah3Var.j.execute(new Runnable() { // from class: yg3
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            fj2 fj2Var2 = fj2Var;
                            switch (b2) {
                                case 0:
                                    ((ah3) fj2Var2.c).i.onFirstFrameRendered();
                                    break;
                                default:
                                    ((ah3) fj2Var2.c).i.p0();
                                    break;
                            }
                        }
                    });
                }
                dt4 dt4Var = (dt4) fj2Var.b;
                ah3Var.k.a(k, nanoTime, dt4Var == null ? new dt4(new ct4()) : dt4Var, null);
                ((bdf) ah3Var.d.remove()).a(nanoTime);
            } else if (a2 == 2 || a2 == 3) {
                this.j = f;
                my4Var.k();
                ah3Var.j.execute(new Runnable() { // from class: yg3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = r2;
                        fj2 fj2Var2 = fj2Var;
                        switch (b2) {
                            case 0:
                                ((ah3) fj2Var2.c).i.onFirstFrameRendered();
                                break;
                            default:
                                ((ah3) fj2Var2.c).i.p0();
                                break;
                        }
                    }
                });
                ((bdf) ah3Var.d.remove()).b();
            } else {
                if (a2 != 4) {
                    if (a2 == 5) {
                        return;
                    }
                    vce.b(String.valueOf(a2));
                    return;
                }
                this.j = f;
            }
        }
    }
}
