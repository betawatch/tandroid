package androidx.media3.decoder.ffmpeg;

import android.media.AudioDeviceInfo;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class FfmpegAudioRenderer extends vg0 implements mn6, v93 {
    public final th2 K;
    public final x30 L;
    public final ba3 M;
    public y93 N;
    public ip4 O;
    public int P;
    public int Q;
    public boolean R;
    public FfmpegAudioDecoder S;
    public ba3 T;
    public SimpleDecoderOutputBuffer U;
    public tr3 V;
    public tr3 W;
    public byte X;
    public boolean Y;
    public boolean Z;
    public long a0;
    public boolean b0;
    public boolean c0;
    public boolean d0;
    public long e0;
    public final long[] f0;
    public int g0;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public long k0;
    public long l0;
    public long m0;
    public long n0;
    public boolean o0;
    public f74 p0;
    public h40 q0;

    public FfmpegAudioRenderer(Handler handler, o30 o30Var, x30 x30Var) {
        super(1);
        this.K = new th2(handler, o30Var);
        this.L = x30Var;
        this.M = new ba3(0, 0);
        this.X = (byte) 0;
        this.Z = true;
        Q(-9223372036854775807L);
        this.f0 = new long[10];
        this.k0 = -9223372036854775807L;
        this.l0 = -9223372036854775807L;
        this.m0 = -9223372036854775807L;
        this.n0 = -9223372036854775807L;
        this.o0 = false;
    }

    @Override // vg0
    public final void B(long j, long j2) {
        if (this.d0) {
            try {
                ((sa3) this.L).t();
                this.m0 = this.l0;
                return;
            } catch (w30 e) {
                throw e(e, e.c, e.b, 5002);
            }
        }
        byte b = 0;
        if (this.O == null) {
            vn4 vn4Var = this.c;
            vn4Var.t();
            this.M.clear();
            int A = A(vn4Var, this.M, 2);
            if (A != -5) {
                if (A == -4) {
                    yye.p(this.M.isEndOfStream());
                    this.c0 = true;
                    try {
                        this.d0 = true;
                        ((sa3) this.L).t();
                        this.m0 = this.l0;
                        return;
                    } catch (w30 e2) {
                        throw e(e2, null, false, 5002);
                    }
                }
                return;
            }
            O(vn4Var);
        }
        N();
        if (this.S != null) {
            try {
                Trace.beginSection("drainAndFeed");
                while (L()) {
                }
                while (M()) {
                }
                Trace.endSection();
                synchronized (this.N) {
                }
            } catch (s30 e3) {
                throw e(e3, e3.a, false, 5001);
            } catch (t30 e4) {
                throw e(e4, e4.b, e4.a, 5001);
            } catch (w30 e5) {
                throw e(e5, e5.c, e5.b, 5002);
            } catch (z93 e6) {
                bid.d("DecoderAudioRenderer", "Audio codec error", e6);
                th2 th2Var = this.K;
                Handler handler = (Handler) th2Var.b;
                if (handler != null) {
                    handler.post(new j30(th2Var, e6, b));
                }
                throw e(e6, this.O, false, 4003);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
    
        if (((sa3) r6).j(xec.G(4, r2, r1)) != 0) goto L15;
     */
    @Override // vg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int G(ip4 ip4Var) {
        int i;
        String str = ip4Var.t;
        int i2 = ip4Var.P;
        int i3 = ip4Var.N;
        if (!lh7.i(str)) {
            return uv6.a(0, 0, 0, 0);
        }
        String str2 = ip4Var.t;
        str2.getClass();
        String str3 = FfmpegLibrary.a;
        if (lh7.i(str2)) {
            if (FfmpegLibrary.d(str2)) {
                ip4 G = xec.G(2, i3, i2);
                x30 x30Var = this.L;
                i = 4;
                if (((sa3) x30Var).j(G) == 0) {
                }
                if (ip4Var.X != 0) {
                    i = 2;
                }
            }
            i = 1;
        } else {
            i = 0;
        }
        return i <= 2 ? uv6.a(i, 0, 0, 0) : i | ep7.x2;
    }

    @Override // vg0
    public final int H() {
        return 8;
    }

    public final w93 K(ip4 ip4Var) {
        Trace.beginSection("createFfmpegAudioDecoder");
        int i = ip4Var.u;
        int i2 = ip4Var.P;
        int i3 = ip4Var.N;
        if (i == -1) {
            i = 5760;
        }
        ip4 G = xec.G(2, i3, i2);
        x30 x30Var = this.L;
        boolean z = true;
        if (((sa3) x30Var).j(G) != 0) {
            z = ((sa3) x30Var).j(xec.G(4, i3, i2)) != 2 ? false : true ^ "audio/ac3".equals(ip4Var.t);
        }
        FfmpegAudioDecoder ffmpegAudioDecoder = new FfmpegAudioDecoder(i, ip4Var, z);
        Trace.endSection();
        return ffmpegAudioDecoder;
    }

    public final boolean L() {
        if (this.U == null) {
            SimpleDecoderOutputBuffer simpleDecoderOutputBuffer = (SimpleDecoderOutputBuffer) this.S.c();
            this.U = simpleDecoderOutputBuffer;
            if (simpleDecoderOutputBuffer == null) {
                return false;
            }
            int i = simpleDecoderOutputBuffer.skippedOutputBufferCount;
            if (i > 0) {
                this.N.f += i;
                ((sa3) this.L).G = true;
            }
            if (simpleDecoderOutputBuffer.isFirstSample()) {
                long[] jArr = this.f0;
                ((sa3) this.L).G = true;
                if (this.g0 != 0) {
                    Q(jArr[0]);
                    int i2 = this.g0 - 1;
                    this.g0 = i2;
                    System.arraycopy(jArr, 1, jArr, 0, i2);
                }
            }
        }
        if (this.U.isEndOfStream()) {
            if (this.X == 2) {
                P();
                N();
                this.Z = true;
                return false;
            }
            this.U.release();
            this.U = null;
            try {
                this.d0 = true;
                ((sa3) this.L).t();
                this.m0 = this.l0;
                return false;
            } catch (w30 e) {
                throw e(e, e.c, e.b, 5002);
            }
        }
        this.m0 = -9223372036854775807L;
        if (this.Z) {
            FfmpegAudioDecoder ffmpegAudioDecoder = this.S;
            ffmpegAudioDecoder.getClass();
            hp4 hp4Var = new hp4();
            hp4Var.s = lh7.n("audio/raw");
            hp4Var.M = ffmpegAudioDecoder.x;
            hp4Var.O = ffmpegAudioDecoder.y;
            hp4Var.P = ffmpegAudioDecoder.t;
            hp4 a = new ip4(hp4Var).a();
            a.Q = this.P;
            a.R = this.Q;
            ip4 ip4Var = this.O;
            a.l = ip4Var.m;
            a.a = ip4Var.a;
            a.b = ip4Var.b;
            a.c = op5.q(ip4Var.c);
            ip4 ip4Var2 = this.O;
            a.d = ip4Var2.d;
            a.e = ip4Var2.e;
            a.f = ip4Var2.f;
            ip4 ip4Var3 = new ip4(a);
            x30 x30Var = this.L;
            hba hbaVar = new hba(ip4Var3);
            hbaVar.b = null;
            hbaVar.c = this.G;
            hbaVar.d = this.H;
            ((sa3) x30Var).c(hbaVar.h());
            this.Z = false;
        }
        x30 x30Var2 = this.L;
        SimpleDecoderOutputBuffer simpleDecoderOutputBuffer2 = this.U;
        if (!((sa3) x30Var2).m(simpleDecoderOutputBuffer2.timeUs, 1, simpleDecoderOutputBuffer2.b)) {
            this.m0 = this.U.timeUs;
            return false;
        }
        this.N.e++;
        this.U.release();
        this.U = null;
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if (r2 != null) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean M() {
        FfmpegAudioDecoder ffmpegAudioDecoder = this.S;
        if (ffmpegAudioDecoder != null && this.X != 2 && !this.c0) {
            ba3 ba3Var = this.T;
            if (ba3Var == null) {
                ba3Var = (ba3) ffmpegAudioDecoder.d();
                this.T = ba3Var;
            }
            if (this.X == 1) {
                ba3Var.setFlags(4);
                FfmpegAudioDecoder ffmpegAudioDecoder2 = this.S;
                ba3 ba3Var2 = this.T;
                ffmpegAudioDecoder2.getClass();
                ffmpegAudioDecoder2.e(ba3Var2);
                this.T = null;
                this.X = (byte) 2;
                return false;
            }
            vn4 vn4Var = this.c;
            vn4Var.t();
            int A = A(vn4Var, this.T, 0);
            if (A == -5) {
                O(vn4Var);
                return true;
            }
            if (A == -4) {
                if (this.T.isEndOfStream()) {
                    this.c0 = true;
                    this.l0 = this.k0;
                    FfmpegAudioDecoder ffmpegAudioDecoder3 = this.S;
                    ba3 ba3Var3 = this.T;
                    ffmpegAudioDecoder3.getClass();
                    ffmpegAudioDecoder3.e(ba3Var3);
                    this.T = null;
                    return false;
                }
                if (!this.R) {
                    this.R = true;
                    this.T.addFlag(TLObject.FLAG_27);
                }
                this.k0 = this.T.e;
                if (m() || this.T.isLastSample()) {
                    this.l0 = this.k0;
                }
                this.T.d();
                ba3 ba3Var4 = this.T;
                ba3Var4.a = this.O;
                FfmpegAudioDecoder ffmpegAudioDecoder4 = this.S;
                ffmpegAudioDecoder4.getClass();
                ffmpegAudioDecoder4.e(ba3Var4);
                this.Y = true;
                this.N.c++;
                this.T = null;
                return true;
            }
            if (A != -3) {
                wtb.g();
                return false;
            }
            if (m()) {
                this.l0 = this.k0;
                return false;
            }
        }
        return false;
    }

    public final void N() {
        th2 th2Var = this.K;
        if (this.S == null) {
            tr3 tr3Var = this.W;
            ks2.C(this.V, tr3Var);
            this.V = tr3Var;
            if (tr3Var != null && tr3Var.h() == null && this.V.g() == null) {
                return;
            }
            byte b = 0;
            try {
                if (this.q0 == null) {
                    this.q0 = new h40(new Handler(Looper.myLooper()), (byte) 0);
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                Trace.beginSection("createAudioDecoder");
                w93 K = K(this.O);
                this.S = (FfmpegAudioDecoder) K;
                ((koa) K).a(this.x);
                this.S.p(this, this.q0);
                Trace.endSection();
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                String name = this.S.getName();
                long j = elapsedRealtime2 - elapsedRealtime;
                Handler handler = (Handler) th2Var.b;
                if (handler != null) {
                    handler.post(new n30((Object) th2Var, (Object) name, elapsedRealtime2, j, (byte) 0));
                }
                this.N.a++;
            } catch (OutOfMemoryError e) {
                throw e(e, this.O, false, 4001);
            } catch (z93 e2) {
                bid.d("DecoderAudioRenderer", "Audio codec error", e2);
                Handler handler2 = (Handler) th2Var.b;
                if (handler2 != null) {
                    handler2.post(new j30(th2Var, e2, b));
                }
                throw e(e2, this.O, false, 4001);
            }
        }
    }

    public final void O(vn4 vn4Var) {
        ip4 ip4Var = (ip4) vn4Var.c;
        ip4Var.getClass();
        tr3 tr3Var = (tr3) vn4Var.b;
        ks2.C(this.W, tr3Var);
        this.W = tr3Var;
        ip4 ip4Var2 = this.O;
        this.O = ip4Var;
        this.P = ip4Var.R;
        this.Q = ip4Var.S;
        FfmpegAudioDecoder ffmpegAudioDecoder = this.S;
        th2 th2Var = this.K;
        if (ffmpegAudioDecoder == null) {
            N();
            ip4 ip4Var3 = this.O;
            Handler handler = (Handler) th2Var.b;
            if (handler != null) {
                handler.post(new ht6(th2Var, ip4Var3, (Object) null, (byte) 13));
                return;
            }
            return;
        }
        fa3 fa3Var = tr3Var != this.V ? new fa3(ffmpegAudioDecoder.getName(), ip4Var2, ip4Var, 0, 128) : new fa3(ffmpegAudioDecoder.getName(), ip4Var2, ip4Var, 0, 1);
        if (fa3Var.d == 0) {
            if (this.Y) {
                this.X = (byte) 1;
            } else {
                P();
                N();
                this.Z = true;
            }
        }
        ip4 ip4Var4 = this.O;
        Handler handler2 = (Handler) th2Var.b;
        if (handler2 != null) {
            handler2.post(new ht6(th2Var, ip4Var4, fa3Var, (byte) 13));
        }
    }

    public final void P() {
        this.T = null;
        this.U = null;
        this.X = (byte) 0;
        this.Y = false;
        this.k0 = -9223372036854775807L;
        this.l0 = -9223372036854775807L;
        FfmpegAudioDecoder ffmpegAudioDecoder = this.S;
        if (ffmpegAudioDecoder != null) {
            byte b = 1;
            this.N.b++;
            ffmpegAudioDecoder.release();
            String name = this.S.getName();
            th2 th2Var = this.K;
            Handler handler = (Handler) th2Var.b;
            if (handler != null) {
                handler.post(new z20(th2Var, name, b));
            }
            this.S = null;
        }
        ks2.C(this.V, null);
        this.V = null;
    }

    public final void Q(long j) {
        this.e0 = j;
        if (j != -9223372036854775807L) {
            ((sa3) this.L).J = j;
        }
    }

    public final void R() {
        n();
        long h = ((sa3) this.L).h();
        if (h != Long.MIN_VALUE) {
            if (!this.b0) {
                h = Math.max(this.a0, h);
            }
            this.a0 = h;
            this.b0 = false;
        }
    }

    @Override // v93
    public final void a() {
        f74 f74Var = this.p0;
        if (f74Var != null) {
            f74Var.a();
        }
    }

    @Override // v93
    public final void b() {
        f74 f74Var = this.p0;
        if (f74Var != null) {
            f74Var.a();
        }
    }

    @Override // mn6
    public final void c(qh8 qh8Var) {
        ((sa3) this.L).C(qh8Var);
    }

    @Override // vg0, ni8
    public final void d(int i, Object obj) {
        x30 x30Var = this.L;
        if (i == 2) {
            float floatValue = ((Float) obj).floatValue();
            sa3 sa3Var = (sa3) x30Var;
            if (sa3Var.K != floatValue) {
                sa3Var.K = floatValue;
                if (sa3Var.p()) {
                    sa3Var.t.a.setVolume(sa3Var.K);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            nz nzVar = (nz) obj;
            sa3 sa3Var2 = (sa3) x30Var;
            if (sa3Var2.u.equals(nzVar)) {
                return;
            }
            sa3Var2.u = nzVar;
            if (sa3Var2.Y) {
                return;
            }
            sa3Var2.v();
            return;
        }
        if (i == 6) {
            ((sa3) x30Var).A((va0) obj);
            return;
        }
        if (i == 19) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            sa3 sa3Var3 = (sa3) x30Var;
            sa3Var3.getClass();
            if (intValue == 0 || intValue == -1) {
                intValue = -1;
            }
            if (sa3Var3.X != intValue) {
                sa3Var3.X = intValue;
                sa3Var3.v();
                return;
            }
            return;
        }
        if (i == 20) {
            obj.getClass();
            ((sa3) x30Var).y((s00) obj);
            return;
        }
        switch (i) {
            case 9:
                sa3 sa3Var4 = (sa3) x30Var;
                sa3Var4.y = ((Boolean) obj).booleanValue();
                ra3 ra3Var = new ra3(sa3Var4.E() ? qh8.d : sa3Var4.x, -9223372036854775807L, -9223372036854775807L);
                if (!sa3Var4.p()) {
                    sa3Var4.w = ra3Var;
                    break;
                } else {
                    sa3Var4.v = ra3Var;
                    break;
                }
            case 10:
                ((sa3) x30Var).z(((Integer) obj).intValue());
                break;
            case 11:
                this.p0 = (f74) obj;
                break;
            case 12:
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                sa3 sa3Var5 = (sa3) x30Var;
                sa3Var5.W = audioDeviceInfo;
                k40 k40Var = sa3Var5.t;
                if (k40Var != null) {
                    k40Var.a.setPreferredDevice(audioDeviceInfo);
                    break;
                }
                break;
        }
    }

    @Override // mn6
    public final qh8 f() {
        return ((sa3) this.L).x;
    }

    @Override // mn6
    public final long g() {
        if (this.n == 2) {
            R();
        }
        return this.a0;
    }

    @Override // mn6
    public final boolean h() {
        boolean z = this.h0;
        this.h0 = false;
        return z;
    }

    @Override // vg0
    public final long j(long j, long j2) {
        sa3 sa3Var = (sa3) this.L;
        boolean z = sa3Var.n() && this.m0 != -9223372036854775807L;
        if (this.j0) {
            long g = sa3Var.g();
            if (this.i0 && z && g != -9223372036854775807L) {
                return Math.max(10000L, (long) ((Math.min(g, this.m0 - j) / (f() != null ? f().a : 1.0f)) / 2.0f));
            }
        } else if (z || this.d0) {
            return 1000000L;
        }
        return 10000L;
    }

    @Override // vg0
    public final String l() {
        return "FfmpegAudioRenderer";
    }

    @Override // vg0
    public final boolean n() {
        if (!this.d0) {
            return false;
        }
        sa3 sa3Var = (sa3) this.L;
        if (sa3Var.p()) {
            return sa3Var.O && !sa3Var.n();
        }
        return true;
    }

    @Override // vg0
    public final boolean o() {
        if (((sa3) this.L).n()) {
            this.n0 = -9223372036854775807L;
            this.o0 = true;
            return true;
        }
        if (!this.o0 || !this.j0 || !p() || m()) {
            return false;
        }
        this.h.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.n0;
        if (j != -9223372036854775807L) {
            return elapsedRealtime - j < 100;
        }
        this.n0 = elapsedRealtime;
        return true;
    }

    @Override // vg0
    public final void q() {
        th2 th2Var = this.K;
        this.O = null;
        this.Z = true;
        Q(-9223372036854775807L);
        this.h0 = false;
        this.i0 = false;
        this.m0 = -9223372036854775807L;
        try {
            ks2.C(this.W, null);
            this.W = null;
            P();
            ((sa3) this.L).w();
        } finally {
            th2Var.l(this.N);
        }
    }

    @Override // vg0
    public final void r(boolean z, boolean z2) {
        y93 y93Var = new y93();
        this.N = y93Var;
        th2 th2Var = this.K;
        Handler handler = (Handler) th2Var.b;
        byte b = 1;
        if (handler != null) {
            handler.post(new k30(th2Var, y93Var, b));
        }
        yc9 yc9Var = this.d;
        yc9Var.getClass();
        boolean z3 = yc9Var.b;
        x30 x30Var = this.L;
        if (z3) {
            sa3 sa3Var = (sa3) x30Var;
            yye.p(sa3Var.S);
            if (!sa3Var.Y) {
                sa3Var.Y = true;
                sa3Var.v();
            }
        } else {
            sa3 sa3Var2 = (sa3) x30Var;
            if (sa3Var2.Y) {
                sa3Var2.Y = false;
                sa3Var2.v();
            }
        }
        ki8 ki8Var = this.f;
        ki8Var.getClass();
        sa3 sa3Var3 = (sa3) x30Var;
        sa3Var3.m = ki8Var;
        ljb ljbVar = this.h;
        ljbVar.getClass();
        ((m40) sa3Var3.r).f = ljbVar;
        sa3Var3.n = new kp9((Object) this, (byte) 25);
    }

    @Override // vg0
    public final void s(long j, boolean z, boolean z2) {
        ((sa3) this.L).f();
        this.a0 = j;
        this.m0 = -9223372036854775807L;
        this.n0 = -9223372036854775807L;
        this.o0 = false;
        this.h0 = false;
        this.i0 = false;
        this.b0 = true;
        this.c0 = false;
        this.d0 = false;
        if (this.S != null) {
            if (this.X != 0) {
                P();
                N();
                return;
            }
            this.T = null;
            SimpleDecoderOutputBuffer simpleDecoderOutputBuffer = this.U;
            if (simpleDecoderOutputBuffer != null) {
                simpleDecoderOutputBuffer.release();
                this.U = null;
            }
            FfmpegAudioDecoder ffmpegAudioDecoder = this.S;
            ffmpegAudioDecoder.getClass();
            ffmpegAudioDecoder.flush();
            ffmpegAudioDecoder.a(this.x);
            this.Y = false;
        }
    }

    @Override // vg0
    public final void w() {
        ((sa3) this.L).r();
        this.j0 = true;
    }

    @Override // vg0
    public final void x() {
        R();
        ((sa3) this.L).q();
        this.j0 = false;
        this.i0 = false;
        this.n0 = -9223372036854775807L;
        this.o0 = false;
    }

    @Override // vg0
    public final void y(ip4[] ip4VarArr, long j, long j2, z07 z07Var) {
        this.R = false;
        if (this.e0 == -9223372036854775807L) {
            Q(j2);
            return;
        }
        int i = this.g0;
        long[] jArr = this.f0;
        if (i == jArr.length) {
            bid.f("DecoderAudioRenderer", "Too many stream changes, so dropping offset: " + jArr[this.g0 - 1]);
        } else {
            this.g0 = i + 1;
        }
        jArr[this.g0 - 1] = j2;
    }

    @Override // vg0
    public final mn6 k() {
        return this;
    }
}
