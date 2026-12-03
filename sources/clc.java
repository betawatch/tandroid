// default package

import android.os.SystemClock;
import android.os.Trace;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class clc {
    public final bj2 a;
    public final wkc b;
    public final qz0 c = new qz0();
    public final vq d = new vq();
    public final vq e = new vq();
    public final dw4 f;
    public final xkc g;
    public final sm4 h;
    public long i;
    public long j;
    public long k;
    public imc l;
    public long m;

    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Serializable, long[]] */
    public clc(bj2 bj2Var, wkc wkcVar, xkc xkcVar, sm4 sm4Var) {
        this.a = bj2Var;
        this.b = wkcVar;
        this.g = xkcVar;
        this.h = sm4Var;
        dw4 dw4Var = new dw4();
        dw4Var.a = 0;
        dw4Var.b = -1;
        dw4Var.c = 0;
        dw4Var.e = new long[16];
        dw4Var.d = 15;
        this.f = dw4Var;
        this.i = -9223372036854775807L;
        this.l = imc.d;
        this.j = -9223372036854775807L;
        this.k = -9223372036854775807L;
    }

    public final void a(long j, long j2) {
        final bj2 bj2Var = this.a;
        qf3 qf3Var = (qf3) bj2Var.c;
        while (true) {
            dw4 dw4Var = this.f;
            int i = dw4Var.c;
            if (i == 0) {
                return;
            }
            if (i == 0) {
                w95.o();
                return;
            }
            long j3 = ((long[]) dw4Var.e)[dw4Var.a];
            Long l = (Long) this.e.m(j3);
            wkc wkcVar = this.b;
            if (l != null && l.longValue() != this.m) {
                this.m = l.longValue();
                wkcVar.e(2);
            }
            sm4 sm4Var = this.h;
            sm4Var.b(1000 * j3);
            long j4 = this.m;
            long a = sm4Var.a();
            long j5 = sm4Var.h;
            wkc wkcVar2 = this.b;
            qz0 qz0Var = this.c;
            int a2 = wkcVar2.a(j3, j, j2, j4, false, false, a, j5, qz0Var);
            if (a2 != 5 && a2 != 4) {
                this.g.a(j3, qz0Var.a);
            }
            final byte b = 0;
            if (a2 == 0 || a2 == 1) {
                this.j = j3;
                boolean z = a2 == 0;
                long i2 = dw4Var.i();
                imc imcVar = (imc) this.d.m(i2);
                if (imcVar != null && !imcVar.equals(imc.d) && !imcVar.equals(this.l)) {
                    this.l = imcVar;
                    dr4 dr4Var = new dr4();
                    dr4Var.z = imcVar.a;
                    dr4Var.A = imcVar.b;
                    dr4Var.s = jk7.n("video/raw");
                    bj2Var.b = new er4(dr4Var);
                    qf3Var.j.execute(new zw2(bj2Var, imcVar, (byte) 28));
                }
                long nanoTime = z ? System.nanoTime() : qz0Var.b;
                r14 = wkcVar.e == 3 ? (byte) 0 : (byte) 1;
                wkcVar.e = 3;
                wkcVar.k.getClass();
                wkcVar.g = hic.T(SystemClock.elapsedRealtime());
                if (r14 != 0 && qf3Var.f != null) {
                    qf3Var.j.execute(new Runnable() { // from class: pf3
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            bj2 bj2Var2 = bj2Var;
                            switch (b2) {
                                case 0:
                                    ((qf3) bj2Var2.c).i.onFirstFrameRendered();
                                    break;
                                default:
                                    ((qf3) bj2Var2.c).i.p();
                                    break;
                            }
                        }
                    });
                }
                er4 er4Var = (er4) bj2Var.b;
                qf3Var.k.b(i2, nanoTime, er4Var == null ? new er4(new dr4()) : er4Var, null);
                yq6 yq6Var = (yq6) qf3Var.d.remove();
                yq6Var.c.S0(yq6Var.a, yq6Var.b, nanoTime);
            } else if (a2 == 2 || a2 == 3) {
                this.j = j3;
                dw4Var.i();
                qf3Var.j.execute(new Runnable() { // from class: pf3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = r2;
                        bj2 bj2Var2 = bj2Var;
                        switch (b2) {
                            case 0:
                                ((qf3) bj2Var2.c).i.onFirstFrameRendered();
                                break;
                            default:
                                ((qf3) bj2Var2.c).i.p();
                                break;
                        }
                    }
                });
                yq6 yq6Var2 = (yq6) qf3Var.d.remove();
                br6 br6Var = yq6Var2.c;
                jq6 jq6Var = yq6Var2.a;
                int i3 = yq6Var2.b;
                Trace.beginSection("dropVideoBuffer");
                jq6Var.c(i3);
                Trace.endSection();
                br6Var.Y0(0, 1);
            } else {
                if (a2 != 4) {
                    if (a2 == 5) {
                        return;
                    }
                    knb.g(String.valueOf(a2));
                    return;
                }
                this.j = j3;
            }
        }
    }
}
