// default package

import android.os.SystemClock;
import android.os.Trace;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class tnc {
    public final jj2 a;
    public final nnc b;
    public final a01 c = new a01();
    public final hr d = new hr();
    public final hr e = new hr();
    public final vw4 f;
    public final onc g;
    public final hn4 h;
    public long i;
    public long j;
    public long k;
    public zoc l;
    public long m;

    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Serializable, long[]] */
    public tnc(jj2 jj2Var, nnc nncVar, onc oncVar, hn4 hn4Var) {
        this.a = jj2Var;
        this.b = nncVar;
        this.g = oncVar;
        this.h = hn4Var;
        vw4 vw4Var = new vw4();
        vw4Var.a = 0;
        vw4Var.b = -1;
        vw4Var.c = 0;
        vw4Var.e = new long[16];
        vw4Var.d = 15;
        this.f = vw4Var;
        this.i = -9223372036854775807L;
        this.l = zoc.d;
        this.j = -9223372036854775807L;
        this.k = -9223372036854775807L;
    }

    public final void a(long j, long j2) {
        final jj2 jj2Var = this.a;
        zf3 zf3Var = (zf3) jj2Var.c;
        while (true) {
            vw4 vw4Var = this.f;
            int i = vw4Var.c;
            if (i == 0) {
                return;
            }
            if (i == 0) {
                pb5.o();
                return;
            }
            long j3 = ((long[]) vw4Var.e)[vw4Var.a];
            Long l = (Long) this.e.m(j3);
            nnc nncVar = this.b;
            if (l != null && l.longValue() != this.m) {
                this.m = l.longValue();
                nncVar.e(2);
            }
            hn4 hn4Var = this.h;
            hn4Var.b(1000 * j3);
            long j4 = this.m;
            long a = hn4Var.a();
            long j5 = hn4Var.h;
            nnc nncVar2 = this.b;
            a01 a01Var = this.c;
            int a2 = nncVar2.a(j3, j, j2, j4, false, false, a, j5, a01Var);
            if (a2 != 5 && a2 != 4) {
                this.g.a(j3, a01Var.a);
            }
            final byte b = 0;
            if (a2 == 0 || a2 == 1) {
                this.j = j3;
                boolean z = a2 == 0;
                long i2 = vw4Var.i();
                zoc zocVar = (zoc) this.d.m(i2);
                if (zocVar != null && !zocVar.equals(zoc.d) && !zocVar.equals(this.l)) {
                    this.l = zocVar;
                    tr4 tr4Var = new tr4();
                    tr4Var.z = zocVar.a;
                    tr4Var.A = zocVar.b;
                    tr4Var.s = gm7.n("video/raw");
                    jj2Var.b = new ur4(tr4Var);
                    zf3Var.j.execute(new ix2(jj2Var, zocVar, (byte) 29));
                }
                long nanoTime = z ? System.nanoTime() : a01Var.b;
                r14 = nncVar.e == 3 ? (byte) 0 : (byte) 1;
                nncVar.e = 3;
                nncVar.k.getClass();
                nncVar.g = wkc.T(SystemClock.elapsedRealtime());
                if (r14 != 0 && zf3Var.f != null) {
                    zf3Var.j.execute(new Runnable() { // from class: yf3
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            jj2 jj2Var2 = jj2Var;
                            switch (b2) {
                                case 0:
                                    ((zf3) jj2Var2.c).i.onFirstFrameRendered();
                                    break;
                                default:
                                    ((zf3) jj2Var2.c).i.D();
                                    break;
                            }
                        }
                    });
                }
                ur4 ur4Var = (ur4) jj2Var.b;
                zf3Var.k.b(i2, nanoTime, ur4Var == null ? new ur4(new tr4()) : ur4Var, null);
                us6 us6Var = (us6) zf3Var.d.remove();
                us6Var.c.S0(us6Var.a, us6Var.b, nanoTime);
            } else if (a2 == 2 || a2 == 3) {
                this.j = j3;
                vw4Var.i();
                zf3Var.j.execute(new Runnable() { // from class: yf3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = r2;
                        jj2 jj2Var2 = jj2Var;
                        switch (b2) {
                            case 0:
                                ((zf3) jj2Var2.c).i.onFirstFrameRendered();
                                break;
                            default:
                                ((zf3) jj2Var2.c).i.D();
                                break;
                        }
                    }
                });
                us6 us6Var2 = (us6) zf3Var.d.remove();
                xs6 xs6Var = us6Var2.c;
                fs6 fs6Var = us6Var2.a;
                int i3 = us6Var2.b;
                Trace.beginSection("dropVideoBuffer");
                fs6Var.d(i3);
                Trace.endSection();
                xs6Var.Y0(0, 1);
            } else {
                if (a2 != 4) {
                    if (a2 == 5) {
                        return;
                    }
                    bqb.d(String.valueOf(a2));
                    return;
                }
                this.j = j3;
            }
        }
    }
}
