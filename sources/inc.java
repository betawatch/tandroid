// default package

import android.os.SystemClock;
import android.os.Trace;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class inc {
    public final jj2 a;
    public final cnc b;
    public final a01 c = new a01();
    public final hr d = new hr();
    public final hr e = new hr();
    public final tw4 f;
    public final dnc g;
    public final gn4 h;
    public long i;
    public long j;
    public long k;
    public poc l;
    public long m;

    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Serializable, long[]] */
    public inc(jj2 jj2Var, cnc cncVar, dnc dncVar, gn4 gn4Var) {
        this.a = jj2Var;
        this.b = cncVar;
        this.g = dncVar;
        this.h = gn4Var;
        tw4 tw4Var = new tw4();
        tw4Var.a = 0;
        tw4Var.b = -1;
        tw4Var.c = 0;
        tw4Var.e = new long[16];
        tw4Var.d = 15;
        this.f = tw4Var;
        this.i = -9223372036854775807L;
        this.l = poc.d;
        this.j = -9223372036854775807L;
        this.k = -9223372036854775807L;
    }

    public final void a(long j, long j2) {
        final jj2 jj2Var = this.a;
        yf3 yf3Var = (yf3) jj2Var.c;
        while (true) {
            tw4 tw4Var = this.f;
            int i = tw4Var.c;
            if (i == 0) {
                return;
            }
            if (i == 0) {
                pb5.n();
                return;
            }
            long j3 = ((long[]) tw4Var.e)[tw4Var.a];
            Long l = (Long) this.e.m(j3);
            cnc cncVar = this.b;
            if (l != null && l.longValue() != this.m) {
                this.m = l.longValue();
                cncVar.e(2);
            }
            gn4 gn4Var = this.h;
            gn4Var.b(1000 * j3);
            long j4 = this.m;
            long a = gn4Var.a();
            long j5 = gn4Var.h;
            cnc cncVar2 = this.b;
            a01 a01Var = this.c;
            int a2 = cncVar2.a(j3, j, j2, j4, false, false, a, j5, a01Var);
            if (a2 != 5 && a2 != 4) {
                this.g.a(j3, a01Var.a);
            }
            final byte b = 0;
            if (a2 == 0 || a2 == 1) {
                this.j = j3;
                boolean z = a2 == 0;
                long i2 = tw4Var.i();
                poc pocVar = (poc) this.d.m(i2);
                if (pocVar != null && !pocVar.equals(poc.d) && !pocVar.equals(this.l)) {
                    this.l = pocVar;
                    rr4 rr4Var = new rr4();
                    rr4Var.z = pocVar.a;
                    rr4Var.A = pocVar.b;
                    rr4Var.s = tl7.n("video/raw");
                    jj2Var.b = new sr4(rr4Var);
                    yf3Var.j.execute(new gx2(jj2Var, pocVar, (byte) 29));
                }
                long nanoTime = z ? System.nanoTime() : a01Var.b;
                r14 = cncVar.e == 3 ? (byte) 0 : (byte) 1;
                cncVar.e = 3;
                cncVar.k.getClass();
                cncVar.g = nkc.T(SystemClock.elapsedRealtime());
                if (r14 != 0 && yf3Var.f != null) {
                    yf3Var.j.execute(new Runnable() { // from class: xf3
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            jj2 jj2Var2 = jj2Var;
                            switch (b2) {
                                case 0:
                                    ((yf3) jj2Var2.c).i.onFirstFrameRendered();
                                    break;
                                default:
                                    ((yf3) jj2Var2.c).i.z();
                                    break;
                            }
                        }
                    });
                }
                sr4 sr4Var = (sr4) jj2Var.b;
                yf3Var.k.b(i2, nanoTime, sr4Var == null ? new sr4(new rr4()) : sr4Var, null);
                ts6 ts6Var = (ts6) yf3Var.d.remove();
                ts6Var.c.S0(ts6Var.a, ts6Var.b, nanoTime);
            } else if (a2 == 2 || a2 == 3) {
                this.j = j3;
                tw4Var.i();
                yf3Var.j.execute(new Runnable() { // from class: xf3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = r2;
                        jj2 jj2Var2 = jj2Var;
                        switch (b2) {
                            case 0:
                                ((yf3) jj2Var2.c).i.onFirstFrameRendered();
                                break;
                            default:
                                ((yf3) jj2Var2.c).i.z();
                                break;
                        }
                    }
                });
                ts6 ts6Var2 = (ts6) yf3Var.d.remove();
                ws6 ws6Var = ts6Var2.c;
                es6 es6Var = ts6Var2.a;
                int i3 = ts6Var2.b;
                Trace.beginSection("dropVideoBuffer");
                es6Var.d(i3);
                Trace.endSection();
                ws6Var.Y0(0, 1);
            } else {
                if (a2 != 4) {
                    if (a2 == 5) {
                        return;
                    }
                    xpb.d(String.valueOf(a2));
                    return;
                }
                this.j = j3;
            }
        }
    }
}
