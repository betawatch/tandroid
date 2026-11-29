// default package

import android.os.SystemClock;
import android.os.Trace;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class cic {
    public final si2 a;
    public final whc b;
    public final rz0 c = new rz0();
    public final ir d = new ir();
    public final ir e = new ir();
    public final mu4 f;
    public final xhc g;
    public final dl4 h;
    public long i;
    public long j;
    public long k;
    public ijc l;
    public long m;

    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Serializable, long[]] */
    public cic(si2 si2Var, whc whcVar, xhc xhcVar, dl4 dl4Var) {
        this.a = si2Var;
        this.b = whcVar;
        this.g = xhcVar;
        this.h = dl4Var;
        mu4 mu4Var = new mu4();
        mu4Var.a = 0;
        mu4Var.b = -1;
        mu4Var.c = 0;
        mu4Var.e = new long[16];
        mu4Var.d = 15;
        this.f = mu4Var;
        this.i = -9223372036854775807L;
        this.l = ijc.d;
        this.j = -9223372036854775807L;
        this.k = -9223372036854775807L;
    }

    public final void a(long j, long j2) {
        final si2 si2Var = this.a;
        ze3 ze3Var = (ze3) si2Var.c;
        while (true) {
            mu4 mu4Var = this.f;
            int i = mu4Var.c;
            if (i == 0) {
                return;
            }
            if (i == 0) {
                no5.n();
                return;
            }
            long j3 = ((long[]) mu4Var.e)[mu4Var.a];
            Long l = (Long) this.e.j(j3);
            whc whcVar = this.b;
            if (l != null && l.longValue() != this.m) {
                this.m = l.longValue();
                whcVar.e(2);
            }
            dl4 dl4Var = this.h;
            dl4Var.b(1000 * j3);
            long j4 = this.m;
            long a = dl4Var.a();
            long j5 = dl4Var.h;
            whc whcVar2 = this.b;
            rz0 rz0Var = this.c;
            int a2 = whcVar2.a(j3, j, j2, j4, false, false, a, j5, rz0Var);
            if (a2 != 5 && a2 != 4) {
                this.g.a(j3, rz0Var.a);
            }
            final byte b = 0;
            if (a2 == 0 || a2 == 1) {
                this.j = j3;
                boolean z = a2 == 0;
                long i2 = mu4Var.i();
                ijc ijcVar = (ijc) this.d.j(i2);
                if (ijcVar != null && !ijcVar.equals(ijc.d) && !ijcVar.equals(this.l)) {
                    this.l = ijcVar;
                    mp4 mp4Var = new mp4();
                    mp4Var.z = ijcVar.a;
                    mp4Var.A = ijcVar.b;
                    mp4Var.s = hi7.n("video/raw");
                    si2Var.b = new np4(mp4Var);
                    ze3Var.j.execute(new ye3(si2Var, ijcVar, b));
                }
                long nanoTime = z ? System.nanoTime() : rz0Var.b;
                r14 = whcVar.e == 3 ? (byte) 0 : (byte) 1;
                whcVar.e = 3;
                whcVar.k.getClass();
                whcVar.g = ifc.T(SystemClock.elapsedRealtime());
                if (r14 != 0 && ze3Var.f != null) {
                    ze3Var.j.execute(new Runnable() { // from class: xe3
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            si2 si2Var2 = si2Var;
                            switch (b2) {
                                case 0:
                                    ((ze3) si2Var2.c).i.onFirstFrameRendered();
                                    break;
                                default:
                                    ((ze3) si2Var2.c).i.q();
                                    break;
                            }
                        }
                    });
                }
                np4 np4Var = (np4) si2Var.b;
                ze3Var.k.b(i2, nanoTime, np4Var == null ? new np4(new mp4()) : np4Var, null);
                xo6 xo6Var = (xo6) ze3Var.d.remove();
                xo6Var.c.S0(xo6Var.a, xo6Var.b, nanoTime);
            } else if (a2 == 2 || a2 == 3) {
                this.j = j3;
                mu4Var.i();
                ze3Var.j.execute(new Runnable() { // from class: xe3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = r2;
                        si2 si2Var2 = si2Var;
                        switch (b2) {
                            case 0:
                                ((ze3) si2Var2.c).i.onFirstFrameRendered();
                                break;
                            default:
                                ((ze3) si2Var2.c).i.q();
                                break;
                        }
                    }
                });
                xo6 xo6Var2 = (xo6) ze3Var.d.remove();
                ap6 ap6Var = xo6Var2.c;
                ho6 ho6Var = xo6Var2.a;
                int i3 = xo6Var2.b;
                Trace.beginSection("dropVideoBuffer");
                ho6Var.c(i3);
                Trace.endSection();
                ap6Var.Y0(0, 1);
            } else {
                if (a2 != 4) {
                    if (a2 == 5) {
                        return;
                    }
                    okb.g(String.valueOf(a2));
                    return;
                }
                this.j = j3;
            }
        }
    }
}
