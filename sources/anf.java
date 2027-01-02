// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class anf {
    public final yg2 a;
    public final umf b;
    public final vmf g;
    public final mk4 h;
    public long m;
    public final rz0 c = new rz0();
    public final wr d = new wr();
    public final wr e = new wr();
    public final du4 f = new du4(16);
    public long i = -9223372036854775807L;
    public bpf l = bpf.d;
    public long j = -9223372036854775807L;
    public long k = -9223372036854775807L;

    public anf(yg2 yg2Var, umf umfVar, vmf vmfVar, mk4 mk4Var) {
        this.a = yg2Var;
        this.b = umfVar;
        this.g = vmfVar;
        this.h = mk4Var;
    }

    public final void a(long j, long j2) {
        final yg2 yg2Var = this.a;
        ge3 ge3Var = (ge3) yg2Var.c;
        while (true) {
            du4 du4Var = this.f;
            if (du4Var.c == 0) {
                return;
            }
            long f = du4Var.f();
            Long l = (Long) this.e.o(f);
            umf umfVar = this.b;
            if (l != null && l.longValue() != this.m) {
                this.m = l.longValue();
                umfVar.e(2);
            }
            mk4 mk4Var = this.h;
            mk4Var.b(1000 * f);
            long j3 = this.m;
            long a = mk4Var.a();
            long j4 = mk4Var.h;
            umf umfVar2 = this.b;
            rz0 rz0Var = this.c;
            int a2 = umfVar2.a(f, j, j2, j3, false, false, a, j4, rz0Var);
            if (a2 != 5 && a2 != 4) {
                this.g.a(f, rz0Var.a);
            }
            if (a2 == 0 || a2 == 1) {
                this.j = f;
                final byte b = 0;
                boolean z = a2 == 0;
                long k = du4Var.k();
                bpf bpfVar = (bpf) this.d.o(k);
                if (bpfVar != null && !bpfVar.equals(bpf.d) && !bpfVar.equals(this.l)) {
                    this.l = bpfVar;
                    vo4 vo4Var = new vo4();
                    vo4Var.z = bpfVar.a;
                    vo4Var.A = bpfVar.b;
                    vo4Var.s = ch7.n("video/raw");
                    yg2Var.b = new wo4(vo4Var);
                    ge3Var.j.execute(new fe3(yg2Var, bpfVar, (byte) 0));
                }
                long nanoTime = z ? System.nanoTime() : rz0Var.b;
                r12 = umfVar.e == 3 ? (byte) 0 : (byte) 1;
                umfVar.e = 3;
                umfVar.k.getClass();
                umfVar.g = ojf.X(SystemClock.elapsedRealtime());
                if (r12 != 0 && ge3Var.f != null) {
                    ge3Var.j.execute(new Runnable() { // from class: ee3
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            yg2 yg2Var2 = yg2Var;
                            switch (b2) {
                                case 0:
                                    ((ge3) yg2Var2.c).i.onFirstFrameRendered();
                                    break;
                                default:
                                    ((ge3) yg2Var2.c).i.I();
                                    break;
                            }
                        }
                    });
                }
                wo4 wo4Var = (wo4) yg2Var.b;
                ge3Var.k.b(k, nanoTime, wo4Var == null ? new wo4(new vo4()) : wo4Var, null);
                ((yof) ge3Var.d.remove()).a(nanoTime);
            } else if (a2 == 2 || a2 == 3) {
                this.j = f;
                du4Var.k();
                ge3Var.j.execute(new Runnable() { // from class: ee3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = r2;
                        yg2 yg2Var2 = yg2Var;
                        switch (b2) {
                            case 0:
                                ((ge3) yg2Var2.c).i.onFirstFrameRendered();
                                break;
                            default:
                                ((ge3) yg2Var2.c).i.I();
                                break;
                        }
                    }
                });
                ((yof) ge3Var.d.remove()).b();
            } else {
                if (a2 != 4) {
                    if (a2 == 5) {
                        return;
                    }
                    fce.b(String.valueOf(a2));
                    return;
                }
                this.j = f;
            }
        }
    }
}
