// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class bje {
    public final ea7 a;
    public final vie b;
    public final wie g;
    public final ms4 h;
    public long m;
    public final i11 c = new i11();
    public final hs d = new hs();
    public final hs e = new hs();
    public final l25 f = new l25(16);
    public long i = -9223372036854775807L;
    public cle l = cle.d;
    public long j = -9223372036854775807L;
    public long k = -9223372036854775807L;

    public bje(ea7 ea7Var, vie vieVar, wie wieVar, ms4 ms4Var) {
        this.a = ea7Var;
        this.b = vieVar;
        this.g = wieVar;
        this.h = ms4Var;
    }

    public final void a(long j, long j2) {
        final ea7 ea7Var = this.a;
        uj3 uj3Var = (uj3) ea7Var.c;
        while (true) {
            l25 l25Var = this.f;
            if (l25Var.c == 0) {
                return;
            }
            long f = l25Var.f();
            Long l = (Long) this.e.n(f);
            vie vieVar = this.b;
            if (l != null && l.longValue() != this.m) {
                this.m = l.longValue();
                vieVar.e(2);
            }
            ms4 ms4Var = this.h;
            ms4Var.b(1000 * f);
            long j3 = this.m;
            long a = ms4Var.a();
            long j4 = ms4Var.h;
            vie vieVar2 = this.b;
            i11 i11Var = this.c;
            int a2 = vieVar2.a(f, j, j2, j3, false, false, a, j4, i11Var);
            if (a2 != 5 && a2 != 4) {
                this.g.a(f, i11Var.a);
            }
            if (a2 == 0 || a2 == 1) {
                this.j = f;
                final byte b = 0;
                boolean z = a2 == 0;
                long k = l25Var.k();
                cle cleVar = (cle) this.d.n(k);
                if (cleVar != null && !cleVar.equals(cle.d) && !cleVar.equals(this.l)) {
                    this.l = cleVar;
                    ax4 ax4Var = new ax4();
                    ax4Var.z = cleVar.a;
                    ax4Var.A = cleVar.b;
                    ax4Var.s = ht7.n("video/raw");
                    ea7Var.b = new bx4(ax4Var);
                    uj3Var.j.execute(new tj3(ea7Var, cleVar, (byte) 0));
                }
                long nanoTime = z ? System.nanoTime() : i11Var.b;
                r12 = vieVar.e == 3 ? (byte) 0 : (byte) 1;
                vieVar.e = 3;
                vieVar.k.getClass();
                vieVar.g = ufe.X(SystemClock.elapsedRealtime());
                if (r12 != 0 && uj3Var.f != null) {
                    uj3Var.j.execute(new Runnable() { // from class: sj3
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            ea7 ea7Var2 = ea7Var;
                            switch (b2) {
                                case 0:
                                    ((uj3) ea7Var2.c).i.onFirstFrameRendered();
                                    break;
                                default:
                                    ((uj3) ea7Var2.c).i.m0();
                                    break;
                            }
                        }
                    });
                }
                bx4 bx4Var = (bx4) ea7Var.b;
                uj3Var.k.a(k, nanoTime, bx4Var == null ? new bx4(new ax4()) : bx4Var, null);
                ((zke) uj3Var.d.remove()).a(nanoTime);
            } else if (a2 == 2 || a2 == 3) {
                this.j = f;
                l25Var.k();
                uj3Var.j.execute(new Runnable() { // from class: sj3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = r2;
                        ea7 ea7Var2 = ea7Var;
                        switch (b2) {
                            case 0:
                                ((uj3) ea7Var2.c).i.onFirstFrameRendered();
                                break;
                            default:
                                ((uj3) ea7Var2.c).i.m0();
                                break;
                        }
                    }
                });
                ((zke) uj3Var.d.remove()).b();
            } else {
                if (a2 != 4) {
                    if (a2 == 5) {
                        return;
                    }
                    ujd.b(String.valueOf(a2));
                    return;
                }
                this.j = f;
            }
        }
    }
}
