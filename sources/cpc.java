// default package

import android.os.SystemClock;
import android.os.Trace;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class cpc {
    public final vj2 a;
    public final woc b;
    public final a01 c = new a01();
    public final ir d = new ir();
    public final ir e = new ir();
    public final gx4 f;
    public final xoc g;
    public final un4 h;
    public long i;
    public long j;
    public long k;
    public iqc l;
    public long m;

    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Serializable, long[]] */
    public cpc(vj2 vj2Var, woc wocVar, xoc xocVar, un4 un4Var) {
        this.a = vj2Var;
        this.b = wocVar;
        this.g = xocVar;
        this.h = un4Var;
        gx4 gx4Var = new gx4();
        gx4Var.a = 0;
        gx4Var.b = -1;
        gx4Var.c = 0;
        gx4Var.e = new long[16];
        gx4Var.d = 15;
        this.f = gx4Var;
        this.i = -9223372036854775807L;
        this.l = iqc.d;
        this.j = -9223372036854775807L;
        this.k = -9223372036854775807L;
    }

    public final void a(long j, long j2) {
        final vj2 vj2Var = this.a;
        lg3 lg3Var = (lg3) vj2Var.c;
        while (true) {
            gx4 gx4Var = this.f;
            int i = gx4Var.c;
            if (i == 0) {
                return;
            }
            if (i == 0) {
                e95.p();
                return;
            }
            long j3 = ((long[]) gx4Var.e)[gx4Var.a];
            Long l = (Long) this.e.m(j3);
            woc wocVar = this.b;
            if (l != null && l.longValue() != this.m) {
                this.m = l.longValue();
                wocVar.e(2);
            }
            un4 un4Var = this.h;
            un4Var.b(1000 * j3);
            long j4 = this.m;
            long a = un4Var.a();
            long j5 = un4Var.h;
            woc wocVar2 = this.b;
            a01 a01Var = this.c;
            int a2 = wocVar2.a(j3, j, j2, j4, false, false, a, j5, a01Var);
            if (a2 != 5 && a2 != 4) {
                this.g.a(j3, a01Var.a);
            }
            final byte b = 0;
            if (a2 == 0 || a2 == 1) {
                this.j = j3;
                boolean z = a2 == 0;
                long i2 = gx4Var.i();
                iqc iqcVar = (iqc) this.d.m(i2);
                if (iqcVar != null && !iqcVar.equals(iqc.d) && !iqcVar.equals(this.l)) {
                    this.l = iqcVar;
                    es4 es4Var = new es4();
                    es4Var.z = iqcVar.a;
                    es4Var.A = iqcVar.b;
                    es4Var.s = qm7.n("video/raw");
                    vj2Var.b = new fs4(es4Var);
                    lg3Var.j.execute(new ty2(vj2Var, iqcVar, (byte) 27));
                }
                long nanoTime = z ? System.nanoTime() : a01Var.b;
                r14 = wocVar.e == 3 ? (byte) 0 : (byte) 1;
                wocVar.e = 3;
                wocVar.k.getClass();
                wocVar.g = gmc.T(SystemClock.elapsedRealtime());
                if (r14 != 0 && lg3Var.f != null) {
                    lg3Var.j.execute(new Runnable() { // from class: kg3
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            vj2 vj2Var2 = vj2Var;
                            switch (b2) {
                                case 0:
                                    ((lg3) vj2Var2.c).i.onFirstFrameRendered();
                                    break;
                                default:
                                    ((lg3) vj2Var2.c).i.q();
                                    break;
                            }
                        }
                    });
                }
                fs4 fs4Var = (fs4) vj2Var.b;
                lg3Var.k.b(i2, nanoTime, fs4Var == null ? new fs4(new es4()) : fs4Var, null);
                ot6 ot6Var = (ot6) lg3Var.d.remove();
                ot6Var.c.S0(ot6Var.a, ot6Var.b, nanoTime);
            } else if (a2 == 2 || a2 == 3) {
                this.j = j3;
                gx4Var.i();
                lg3Var.j.execute(new Runnable() { // from class: kg3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = r2;
                        vj2 vj2Var2 = vj2Var;
                        switch (b2) {
                            case 0:
                                ((lg3) vj2Var2.c).i.onFirstFrameRendered();
                                break;
                            default:
                                ((lg3) vj2Var2.c).i.q();
                                break;
                        }
                    }
                });
                ot6 ot6Var2 = (ot6) lg3Var.d.remove();
                rt6 rt6Var = ot6Var2.c;
                zs6 zs6Var = ot6Var2.a;
                int i3 = ot6Var2.b;
                Trace.beginSection("dropVideoBuffer");
                zs6Var.k(i3);
                Trace.endSection();
                rt6Var.Y0(0, 1);
            } else {
                if (a2 != 4) {
                    if (a2 == 5) {
                        return;
                    }
                    irb.b(String.valueOf(a2));
                    return;
                }
                this.j = j3;
            }
        }
    }
}
