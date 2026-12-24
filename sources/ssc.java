// default package

import android.os.SystemClock;
import android.os.Trace;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ssc {
    public final a57 a;
    public final msc b;
    public final wz0 c = new wz0();
    public final ir d = new ir();
    public final ir e = new ir();
    public final qx4 f;
    public final nsc g;
    public final un4 h;
    public long i;
    public long j;
    public long k;
    public buc l;
    public long m;

    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Serializable, long[]] */
    public ssc(a57 a57Var, msc mscVar, nsc nscVar, un4 un4Var) {
        this.a = a57Var;
        this.b = mscVar;
        this.g = nscVar;
        this.h = un4Var;
        qx4 qx4Var = new qx4();
        qx4Var.a = 0;
        qx4Var.b = -1;
        qx4Var.c = 0;
        qx4Var.e = new long[16];
        qx4Var.d = 15;
        this.f = qx4Var;
        this.i = -9223372036854775807L;
        this.l = buc.d;
        this.j = -9223372036854775807L;
        this.k = -9223372036854775807L;
    }

    public final void a(long j, long j2) {
        final a57 a57Var = this.a;
        ig3 ig3Var = (ig3) a57Var.c;
        while (true) {
            qx4 qx4Var = this.f;
            int i = qx4Var.c;
            if (i == 0) {
                return;
            }
            if (i == 0) {
                ad5.n();
                return;
            }
            long j3 = ((long[]) qx4Var.e)[qx4Var.a];
            Long l = (Long) this.e.m(j3);
            msc mscVar = this.b;
            if (l != null && l.longValue() != this.m) {
                this.m = l.longValue();
                mscVar.e(2);
            }
            un4 un4Var = this.h;
            un4Var.b(1000 * j3);
            long j4 = this.m;
            long a = un4Var.a();
            long j5 = un4Var.h;
            msc mscVar2 = this.b;
            wz0 wz0Var = this.c;
            int a2 = mscVar2.a(j3, j, j2, j4, false, false, a, j5, wz0Var);
            if (a2 != 5 && a2 != 4) {
                this.g.a(j3, wz0Var.a);
            }
            final byte b = 0;
            if (a2 == 0 || a2 == 1) {
                this.j = j3;
                boolean z = a2 == 0;
                long i2 = qx4Var.i();
                buc bucVar = (buc) this.d.m(i2);
                if (bucVar != null && !bucVar.equals(buc.d) && !bucVar.equals(this.l)) {
                    this.l = bucVar;
                    hs4 hs4Var = new hs4();
                    hs4Var.z = bucVar.a;
                    hs4Var.A = bucVar.b;
                    hs4Var.s = yn7.n("video/raw");
                    a57Var.b = new is4(hs4Var);
                    ig3Var.j.execute(new qy2(a57Var, bucVar, (byte) 27));
                }
                long nanoTime = z ? System.nanoTime() : wz0Var.b;
                r14 = mscVar.e == 3 ? (byte) 0 : (byte) 1;
                mscVar.e = 3;
                mscVar.k.getClass();
                mscVar.g = spc.T(SystemClock.elapsedRealtime());
                if (r14 != 0 && ig3Var.f != null) {
                    ig3Var.j.execute(new Runnable() { // from class: hg3
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            a57 a57Var2 = a57Var;
                            switch (b2) {
                                case 0:
                                    ((ig3) a57Var2.c).i.onFirstFrameRendered();
                                    break;
                                default:
                                    ((ig3) a57Var2.c).i.r();
                                    break;
                            }
                        }
                    });
                }
                is4 is4Var = (is4) a57Var.b;
                ig3Var.k.b(i2, nanoTime, is4Var == null ? new is4(new hs4()) : is4Var, null);
                uu6 uu6Var = (uu6) ig3Var.d.remove();
                uu6Var.c.S0(uu6Var.a, uu6Var.b, nanoTime);
            } else if (a2 == 2 || a2 == 3) {
                this.j = j3;
                qx4Var.i();
                ig3Var.j.execute(new Runnable() { // from class: hg3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = r2;
                        a57 a57Var2 = a57Var;
                        switch (b2) {
                            case 0:
                                ((ig3) a57Var2.c).i.onFirstFrameRendered();
                                break;
                            default:
                                ((ig3) a57Var2.c).i.r();
                                break;
                        }
                    }
                });
                uu6 uu6Var2 = (uu6) ig3Var.d.remove();
                xu6 xu6Var = uu6Var2.c;
                gu6 gu6Var = uu6Var2.a;
                int i3 = uu6Var2.b;
                Trace.beginSection("dropVideoBuffer");
                gu6Var.g(i3);
                Trace.endSection();
                xu6Var.Y0(0, 1);
            } else {
                if (a2 != 4) {
                    if (a2 == 5) {
                        return;
                    }
                    cub.b(String.valueOf(a2));
                    return;
                }
                this.j = j3;
            }
        }
    }
}
