package androidx.media3.decoder.ffmpeg;

import android.media.AudioDeviceInfo;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class FfmpegAudioRenderer extends ui0 implements ju6, rb3 {
    public final c57 N;
    public final a60 O;
    public final xb3 P;
    public ub3 Q;
    public et4 R;
    public int S;
    public int T;
    public boolean U;
    public FfmpegAudioDecoder V;
    public xb3 W;
    public SimpleDecoderOutputBuffer X;
    public zu3 Y;
    public zu3 Z;
    public byte a0;
    public boolean b0;
    public boolean c0;
    public long d0;
    public boolean e0;
    public boolean f0;
    public boolean g0;
    public long h0;
    public final long[] i0;
    public int j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public long n0;
    public long o0;
    public long p0;
    public long q0;
    public boolean r0;
    public ja4 s0;
    public k60 t0;

    public FfmpegAudioRenderer(Handler handler, q50 q50Var, a60 a60Var) {
        super(1);
        this.N = new c57(handler, q50Var);
        this.O = a60Var;
        this.P = new xb3(0, 0);
        this.a0 = (byte) 0;
        this.c0 = true;
        Q(-9223372036854775807L);
        this.i0 = new long[10];
        this.n0 = -9223372036854775807L;
        this.o0 = -9223372036854775807L;
        this.p0 = -9223372036854775807L;
        this.q0 = -9223372036854775807L;
        this.r0 = false;
    }

    @Override // ui0
    public final void B(long j, long j2) {
        if (this.g0) {
            try {
                ((sc3) this.O).t();
                this.p0 = this.o0;
                return;
            } catch (z50 e) {
                throw e(e, e.c, e.b, 5002);
            }
        }
        byte b = 0;
        if (this.R == null) {
            ey3 ey3Var = this.c;
            ey3Var.b();
            this.P.clear();
            int A = A(ey3Var, this.P, 2);
            if (A != -5) {
                if (A == -4) {
                    wyh.q(this.P.isEndOfStream());
                    this.f0 = true;
                    try {
                        this.g0 = true;
                        ((sc3) this.O).t();
                        this.p0 = this.o0;
                        return;
                    } catch (z50 e2) {
                        throw e(e2, null, false, 5002);
                    }
                }
                return;
            }
            O(ey3Var);
        }
        N();
        if (this.V != null) {
            try {
                Trace.beginSection("drainAndFeed");
                while (L()) {
                }
                while (M()) {
                }
                Trace.endSection();
                synchronized (this.Q) {
                }
            } catch (v50 e3) {
                throw e(e3, e3.a, false, 5001);
            } catch (vb3 e4) {
                tgg.e("DecoderAudioRenderer", "Audio codec error", e4);
                c57 c57Var = this.N;
                Handler handler = (Handler) c57Var.b;
                if (handler != null) {
                    handler.post(new l50(c57Var, e4, b));
                }
                throw e(e4, this.R, false, 4003);
            } catch (w50 e5) {
                throw e(e5, e5.b, e5.a, 5001);
            } catch (z50 e6) {
                throw e(e6, e6.c, e6.b, 5002);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
    
        if (((sc3) r6).j(lbf.I(4, r2, r1)) != 0) goto L15;
     */
    @Override // ui0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int G(et4 et4Var) {
        int i;
        String str = et4Var.t;
        int i2 = et4Var.P;
        int i3 = et4Var.N;
        if (!xn7.i(str)) {
            return y69.b(0, 0, 0, 0);
        }
        String str2 = et4Var.t;
        str2.getClass();
        String str3 = FfmpegLibrary.a;
        if (xn7.i(str2)) {
            if (FfmpegLibrary.d(str2)) {
                et4 I = lbf.I(2, i3, i2);
                a60 a60Var = this.O;
                i = 4;
                if (((sc3) a60Var).j(I) == 0) {
                }
                if (et4Var.X != 0) {
                    i = 2;
                }
            }
            i = 1;
        } else {
            i = 0;
        }
        return i <= 2 ? y69.b(i, 0, 0, 0) : i | ex7.x2;
    }

    @Override // ui0
    public final int H() {
        return 8;
    }

    public final sb3 K(et4 et4Var) {
        Trace.beginSection("createFfmpegAudioDecoder");
        int i = et4Var.u;
        int i2 = et4Var.P;
        int i3 = et4Var.N;
        if (i == -1) {
            i = 5760;
        }
        et4 I = lbf.I(2, i3, i2);
        a60 a60Var = this.O;
        boolean z = true;
        if (((sc3) a60Var).j(I) != 0) {
            z = ((sc3) a60Var).j(lbf.I(4, i3, i2)) != 2 ? false : true ^ "audio/ac3".equals(et4Var.t);
        }
        FfmpegAudioDecoder ffmpegAudioDecoder = new FfmpegAudioDecoder(i, et4Var, z);
        Trace.endSection();
        return ffmpegAudioDecoder;
    }

    public final boolean L() {
        if (this.X == null) {
            SimpleDecoderOutputBuffer simpleDecoderOutputBuffer = (SimpleDecoderOutputBuffer) this.V.c();
            this.X = simpleDecoderOutputBuffer;
            if (simpleDecoderOutputBuffer == null) {
                return false;
            }
            int i = simpleDecoderOutputBuffer.skippedOutputBufferCount;
            if (i > 0) {
                this.Q.f += i;
                ((sc3) this.O).G = true;
            }
            if (simpleDecoderOutputBuffer.isFirstSample()) {
                long[] jArr = this.i0;
                ((sc3) this.O).G = true;
                if (this.j0 != 0) {
                    Q(jArr[0]);
                    int i2 = this.j0 - 1;
                    this.j0 = i2;
                    System.arraycopy(jArr, 1, jArr, 0, i2);
                }
            }
        }
        if (this.X.isEndOfStream()) {
            if (this.a0 == 2) {
                P();
                N();
                this.c0 = true;
                return false;
            }
            this.X.release();
            this.X = null;
            try {
                this.g0 = true;
                ((sc3) this.O).t();
                this.p0 = this.o0;
                return false;
            } catch (z50 e) {
                throw e(e, e.c, e.b, 5002);
            }
        }
        this.p0 = -9223372036854775807L;
        if (this.c0) {
            FfmpegAudioDecoder ffmpegAudioDecoder = this.V;
            ffmpegAudioDecoder.getClass();
            dt4 dt4Var = new dt4();
            dt4Var.s = xn7.n("audio/raw");
            dt4Var.M = ffmpegAudioDecoder.x;
            dt4Var.O = ffmpegAudioDecoder.y;
            dt4Var.P = ffmpegAudioDecoder.t;
            dt4 a = new et4(dt4Var).a();
            a.Q = this.S;
            a.R = this.T;
            et4 et4Var = this.R;
            a.l = et4Var.m;
            a.a = et4Var.a;
            a.b = et4Var.b;
            a.c = fv5.q(et4Var.c);
            et4 et4Var2 = this.R;
            a.d = et4Var2.d;
            a.e = et4Var2.e;
            a.f = et4Var2.f;
            et4 et4Var3 = new et4(a);
            a60 a60Var = this.O;
            zia ziaVar = new zia(et4Var3);
            ziaVar.c = null;
            ziaVar.d = this.J;
            ziaVar.e = this.K;
            ((sc3) a60Var).c(ziaVar.g());
            this.c0 = false;
        }
        a60 a60Var2 = this.O;
        SimpleDecoderOutputBuffer simpleDecoderOutputBuffer2 = this.X;
        if (!((sc3) a60Var2).m(simpleDecoderOutputBuffer2.timeUs, 1, simpleDecoderOutputBuffer2.b)) {
            this.p0 = this.X.timeUs;
            return false;
        }
        this.Q.e++;
        this.X.release();
        this.X = null;
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if (r2 != null) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean M() {
        FfmpegAudioDecoder ffmpegAudioDecoder = this.V;
        if (ffmpegAudioDecoder != null && this.a0 != 2 && !this.f0) {
            xb3 xb3Var = this.W;
            if (xb3Var == null) {
                xb3Var = (xb3) ffmpegAudioDecoder.d();
                this.W = xb3Var;
            }
            if (this.a0 == 1) {
                xb3Var.setFlags(4);
                FfmpegAudioDecoder ffmpegAudioDecoder2 = this.V;
                xb3 xb3Var2 = this.W;
                ffmpegAudioDecoder2.getClass();
                ffmpegAudioDecoder2.e(xb3Var2);
                this.W = null;
                this.a0 = (byte) 2;
                return false;
            }
            ey3 ey3Var = this.c;
            ey3Var.b();
            int A = A(ey3Var, this.W, 0);
            if (A == -5) {
                O(ey3Var);
                return true;
            }
            if (A == -4) {
                if (this.W.isEndOfStream()) {
                    this.f0 = true;
                    this.o0 = this.n0;
                    FfmpegAudioDecoder ffmpegAudioDecoder3 = this.V;
                    xb3 xb3Var3 = this.W;
                    ffmpegAudioDecoder3.getClass();
                    ffmpegAudioDecoder3.e(xb3Var3);
                    this.W = null;
                    return false;
                }
                if (!this.U) {
                    this.U = true;
                    this.W.addFlag(TLObject.FLAG_27);
                }
                this.n0 = this.W.e;
                if (k() || this.W.isLastSample()) {
                    this.o0 = this.n0;
                }
                this.W.c();
                xb3 xb3Var4 = this.W;
                xb3Var4.a = this.R;
                FfmpegAudioDecoder ffmpegAudioDecoder4 = this.V;
                ffmpegAudioDecoder4.getClass();
                ffmpegAudioDecoder4.e(xb3Var4);
                this.b0 = true;
                this.Q.c++;
                this.W = null;
                return true;
            }
            if (A != -3) {
                rfe.a();
                return false;
            }
            if (k()) {
                this.o0 = this.n0;
                return false;
            }
        }
        return false;
    }

    public final void N() {
        c57 c57Var = this.N;
        if (this.V == null) {
            zu3 zu3Var = this.Z;
            eu2.D(this.Y, zu3Var);
            this.Y = zu3Var;
            if (zu3Var != null && zu3Var.h() == null && this.Y.g() == null) {
                return;
            }
            byte b = 0;
            try {
                if (this.t0 == null) {
                    this.t0 = new k60(new Handler(Looper.myLooper()), (byte) 0);
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                Trace.beginSection("createAudioDecoder");
                sb3 K = K(this.R);
                this.V = (FfmpegAudioDecoder) K;
                ((vva) K).a(this.x);
                this.V.p(this, this.t0);
                Trace.endSection();
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                String name = this.V.getName();
                long j = elapsedRealtime2 - elapsedRealtime;
                Handler handler = (Handler) c57Var.b;
                if (handler != null) {
                    handler.post(new p50((Object) c57Var, (Object) name, elapsedRealtime2, j, (byte) 0));
                }
                this.Q.a++;
            } catch (OutOfMemoryError e) {
                throw e(e, this.R, false, 4001);
            } catch (vb3 e2) {
                tgg.e("DecoderAudioRenderer", "Audio codec error", e2);
                Handler handler2 = (Handler) c57Var.b;
                if (handler2 != null) {
                    handler2.post(new l50(c57Var, e2, b));
                }
                throw e(e2, this.R, false, 4001);
            }
        }
    }

    public final void O(ey3 ey3Var) {
        et4 et4Var = (et4) ey3Var.c;
        et4Var.getClass();
        zu3 zu3Var = (zu3) ey3Var.b;
        eu2.D(this.Z, zu3Var);
        this.Z = zu3Var;
        et4 et4Var2 = this.R;
        this.R = et4Var;
        this.S = et4Var.R;
        this.T = et4Var.S;
        FfmpegAudioDecoder ffmpegAudioDecoder = this.V;
        c57 c57Var = this.N;
        if (ffmpegAudioDecoder == null) {
            N();
            et4 et4Var3 = this.R;
            Handler handler = (Handler) c57Var.b;
            if (handler != null) {
                handler.post(new qz6(c57Var, et4Var3, (Object) null, (byte) 13));
                return;
            }
            return;
        }
        bc3 bc3Var = zu3Var != this.Y ? new bc3(ffmpegAudioDecoder.getName(), et4Var2, et4Var, 0, 128) : new bc3(ffmpegAudioDecoder.getName(), et4Var2, et4Var, 0, 1);
        if (bc3Var.d == 0) {
            if (this.b0) {
                this.a0 = (byte) 1;
            } else {
                P();
                N();
                this.c0 = true;
            }
        }
        et4 et4Var4 = this.R;
        Handler handler2 = (Handler) c57Var.b;
        if (handler2 != null) {
            handler2.post(new qz6(c57Var, et4Var4, bc3Var, (byte) 13));
        }
    }

    public final void P() {
        this.W = null;
        this.X = null;
        this.a0 = (byte) 0;
        this.b0 = false;
        this.n0 = -9223372036854775807L;
        this.o0 = -9223372036854775807L;
        FfmpegAudioDecoder ffmpegAudioDecoder = this.V;
        if (ffmpegAudioDecoder != null) {
            this.Q.b++;
            ffmpegAudioDecoder.release();
            String name = this.V.getName();
            c57 c57Var = this.N;
            Handler handler = (Handler) c57Var.b;
            if (handler != null) {
                handler.post(new j20(c57Var, name, (byte) 3));
            }
            this.V = null;
        }
        eu2.D(this.Y, null);
        this.Y = null;
    }

    public final void Q(long j) {
        this.h0 = j;
        if (j != -9223372036854775807L) {
            ((sc3) this.O).J = j;
        }
    }

    public final void R() {
        l();
        long h = ((sc3) this.O).h();
        if (h != Long.MIN_VALUE) {
            if (!this.e0) {
                h = Math.max(this.d0, h);
            }
            this.d0 = h;
            this.e0 = false;
        }
    }

    @Override // rb3
    public final void a() {
        ja4 ja4Var = this.s0;
        if (ja4Var != null) {
            ja4Var.a();
        }
    }

    @Override // rb3
    public final void b() {
        ja4 ja4Var = this.s0;
        if (ja4Var != null) {
            ja4Var.a();
        }
    }

    @Override // ju6
    public final void c(rp8 rp8Var) {
        ((sc3) this.O).C(rp8Var);
    }

    @Override // ui0, pq8
    public final void d(int i, Object obj) {
        a60 a60Var = this.O;
        if (i == 2) {
            float floatValue = ((Float) obj).floatValue();
            sc3 sc3Var = (sc3) a60Var;
            if (sc3Var.K != floatValue) {
                sc3Var.K = floatValue;
                if (sc3Var.p()) {
                    sc3Var.t.a.setVolume(sc3Var.K);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            n10 n10Var = (n10) obj;
            sc3 sc3Var2 = (sc3) a60Var;
            if (sc3Var2.u.equals(n10Var)) {
                return;
            }
            sc3Var2.u = n10Var;
            if (sc3Var2.Y) {
                return;
            }
            sc3Var2.v();
            return;
        }
        if (i == 6) {
            ((sc3) a60Var).A((xc0) obj);
            return;
        }
        if (i == 19) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            sc3 sc3Var3 = (sc3) a60Var;
            sc3Var3.getClass();
            if (intValue == 0 || intValue == -1) {
                intValue = -1;
            }
            if (sc3Var3.X != intValue) {
                sc3Var3.X = intValue;
                sc3Var3.v();
                return;
            }
            return;
        }
        if (i == 20) {
            obj.getClass();
            ((sc3) a60Var).y((u20) obj);
            return;
        }
        switch (i) {
            case 9:
                sc3 sc3Var4 = (sc3) a60Var;
                sc3Var4.y = ((Boolean) obj).booleanValue();
                rc3 rc3Var = new rc3(sc3Var4.E() ? rp8.d : sc3Var4.x, -9223372036854775807L, -9223372036854775807L);
                if (!sc3Var4.p()) {
                    sc3Var4.w = rc3Var;
                    break;
                } else {
                    sc3Var4.v = rc3Var;
                    break;
                }
            case 10:
                ((sc3) a60Var).z(((Integer) obj).intValue());
                break;
            case 11:
                this.s0 = (ja4) obj;
                break;
            case 12:
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                sc3 sc3Var5 = (sc3) a60Var;
                sc3Var5.W = audioDeviceInfo;
                n60 n60Var = sc3Var5.t;
                if (n60Var != null) {
                    n60Var.a.setPreferredDevice(audioDeviceInfo);
                    break;
                }
                break;
        }
    }

    @Override // ui0
    public final long g(long j, long j2) {
        sc3 sc3Var = (sc3) this.O;
        boolean z = sc3Var.n() && this.p0 != -9223372036854775807L;
        if (this.m0) {
            long g = sc3Var.g();
            if (this.l0 && z && g != -9223372036854775807L) {
                return Math.max(10000L, (long) ((Math.min(g, this.p0 - j) / (j() != null ? j().a : 1.0f)) / 2.0f));
            }
        } else if (z || this.g0) {
            return 1000000L;
        }
        return 10000L;
    }

    @Override // ju6
    public final rp8 j() {
        return ((sc3) this.O).x;
    }

    @Override // ui0
    public final boolean l() {
        if (!this.g0) {
            return false;
        }
        sc3 sc3Var = (sc3) this.O;
        if (sc3Var.p()) {
            return sc3Var.O && !sc3Var.n();
        }
        return true;
    }

    @Override // ui0
    public final boolean m() {
        if (((sc3) this.O).n()) {
            this.q0 = -9223372036854775807L;
            this.r0 = true;
            return true;
        }
        if (!this.r0 || !this.m0 || !n() || k()) {
            return false;
        }
        this.h.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.q0;
        if (j != -9223372036854775807L) {
            return elapsedRealtime - j < 100;
        }
        this.q0 = elapsedRealtime;
        return true;
    }

    @Override // ju6
    public final long o() {
        if (this.n == 2) {
            R();
        }
        return this.d0;
    }

    @Override // ui0
    public final void p() {
        c57 c57Var = this.N;
        this.R = null;
        this.c0 = true;
        Q(-9223372036854775807L);
        this.k0 = false;
        this.l0 = false;
        this.p0 = -9223372036854775807L;
        try {
            eu2.D(this.Z, null);
            this.Z = null;
            P();
            ((sc3) this.O).w();
        } finally {
            c57Var.u(this.Q);
        }
    }

    @Override // ui0
    public final void q(boolean z, boolean z2) {
        ub3 ub3Var = new ub3();
        this.Q = ub3Var;
        c57 c57Var = this.N;
        Handler handler = (Handler) c57Var.b;
        byte b = 1;
        if (handler != null) {
            handler.post(new m50(c57Var, ub3Var, b));
        }
        nk9 nk9Var = this.d;
        nk9Var.getClass();
        boolean z3 = nk9Var.b;
        a60 a60Var = this.O;
        if (z3) {
            sc3 sc3Var = (sc3) a60Var;
            wyh.q(sc3Var.S);
            if (!sc3Var.Y) {
                sc3Var.Y = true;
                sc3Var.v();
            }
        } else {
            sc3 sc3Var2 = (sc3) a60Var;
            if (sc3Var2.Y) {
                sc3Var2.Y = false;
                sc3Var2.v();
            }
        }
        mq8 mq8Var = this.f;
        mq8Var.getClass();
        sc3 sc3Var3 = (sc3) a60Var;
        sc3Var3.m = mq8Var;
        irb irbVar = this.h;
        irbVar.getClass();
        ((p60) sc3Var3.r).f = irbVar;
        sc3Var3.n = new sw9(this, (byte) 28);
    }

    @Override // ui0
    public final void r(long j, boolean z, boolean z2) {
        ((sc3) this.O).f();
        this.d0 = j;
        this.p0 = -9223372036854775807L;
        this.q0 = -9223372036854775807L;
        this.r0 = false;
        this.k0 = false;
        this.l0 = false;
        this.e0 = true;
        this.f0 = false;
        this.g0 = false;
        if (this.V != null) {
            if (this.a0 != 0) {
                P();
                N();
                return;
            }
            this.W = null;
            SimpleDecoderOutputBuffer simpleDecoderOutputBuffer = this.X;
            if (simpleDecoderOutputBuffer != null) {
                simpleDecoderOutputBuffer.release();
                this.X = null;
            }
            FfmpegAudioDecoder ffmpegAudioDecoder = this.V;
            ffmpegAudioDecoder.getClass();
            ffmpegAudioDecoder.flush();
            ffmpegAudioDecoder.a(this.x);
            this.b0 = false;
        }
    }

    @Override // ju6
    public final boolean s() {
        boolean z = this.k0;
        this.k0 = false;
        return z;
    }

    @Override // ui0
    public final void w() {
        ((sc3) this.O).r();
        this.m0 = true;
    }

    @Override // ui0
    public final void x() {
        R();
        ((sc3) this.O).q();
        this.m0 = false;
        this.l0 = false;
        this.q0 = -9223372036854775807L;
        this.r0 = false;
    }

    @Override // ui0
    public final void y(et4[] et4VarArr, long j, long j2, h77 h77Var) {
        this.U = false;
        if (this.h0 == -9223372036854775807L) {
            Q(j2);
            return;
        }
        int i = this.j0;
        long[] jArr = this.i0;
        if (i == jArr.length) {
            tgg.g("DecoderAudioRenderer", "Too many stream changes, so dropping offset: " + jArr[this.j0 - 1]);
        } else {
            this.j0 = i + 1;
        }
        jArr[this.j0 - 1] = j2;
    }

    @Override // ui0
    public final ju6 h() {
        return this;
    }
}
