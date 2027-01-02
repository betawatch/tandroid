package androidx.media3.decoder.ffmpeg;

import android.media.AudioDeviceInfo;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class FfmpegAudioRenderer extends ni0 implements go6, x83 {
    public final xy6 N;
    public final u50 O;
    public final d93 P;
    public a93 Q;
    public wo4 R;
    public int S;
    public int T;
    public boolean U;
    public FfmpegAudioDecoder V;
    public d93 W;
    public SimpleDecoderOutputBuffer X;
    public zr3 Y;
    public zr3 Z;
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
    public q64 s0;
    public e60 t0;

    public FfmpegAudioRenderer(Handler handler, k50 k50Var, u50 u50Var) {
        super(1);
        this.N = new xy6(handler, k50Var);
        this.O = u50Var;
        this.P = new d93(0, 0);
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

    @Override // ni0
    public final void B(long j, long j2) {
        if (this.g0) {
            try {
                ((y93) this.O).t();
                this.p0 = this.o0;
                return;
            } catch (t50 e) {
                throw d(e, e.c, e.b, 5002);
            }
        }
        byte b = 0;
        if (this.R == null) {
            nf3 nf3Var = this.c;
            nf3Var.t();
            this.P.clear();
            int A = A(nf3Var, this.P, 2);
            if (A != -5) {
                if (A == -4) {
                    d7i.q(this.P.isEndOfStream());
                    this.f0 = true;
                    try {
                        this.g0 = true;
                        ((y93) this.O).t();
                        this.p0 = this.o0;
                        return;
                    } catch (t50 e2) {
                        throw d(e2, null, false, 5002);
                    }
                }
                return;
            }
            O(nf3Var);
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
            } catch (b93 e3) {
                dog.e("DecoderAudioRenderer", "Audio codec error", e3);
                xy6 xy6Var = this.N;
                Handler handler = (Handler) xy6Var.b;
                if (handler != null) {
                    handler.post(new f50(xy6Var, e3, b));
                }
                throw d(e3, this.R, false, 4003);
            } catch (p50 e4) {
                throw d(e4, e4.a, false, 5001);
            } catch (q50 e5) {
                throw d(e5, e5.b, e5.a, 5001);
            } catch (t50 e6) {
                throw d(e6, e6.c, e6.b, 5002);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
    
        if (((y93) r6).j(ojf.I(4, r2, r1)) != 0) goto L15;
     */
    @Override // ni0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int G(wo4 wo4Var) {
        int i;
        String str = wo4Var.t;
        int i2 = wo4Var.P;
        int i3 = wo4Var.N;
        if (!ch7.i(str)) {
            return s98.b(0, 0, 0, 0);
        }
        String str2 = wo4Var.t;
        str2.getClass();
        String str3 = FfmpegLibrary.a;
        if (ch7.i(str2)) {
            if (FfmpegLibrary.d(str2)) {
                wo4 I = ojf.I(2, i3, i2);
                u50 u50Var = this.O;
                i = 4;
                if (((y93) u50Var).j(I) == 0) {
                }
                if (wo4Var.X != 0) {
                    i = 2;
                }
            }
            i = 1;
        } else {
            i = 0;
        }
        return i <= 2 ? s98.b(i, 0, 0, 0) : i | jq7.x2;
    }

    @Override // ni0
    public final int H() {
        return 8;
    }

    public final y83 K(wo4 wo4Var) {
        Trace.beginSection("createFfmpegAudioDecoder");
        int i = wo4Var.u;
        int i2 = wo4Var.P;
        int i3 = wo4Var.N;
        if (i == -1) {
            i = 5760;
        }
        wo4 I = ojf.I(2, i3, i2);
        u50 u50Var = this.O;
        boolean z = true;
        if (((y93) u50Var).j(I) != 0) {
            z = ((y93) u50Var).j(ojf.I(4, i3, i2)) != 2 ? false : true ^ "audio/ac3".equals(wo4Var.t);
        }
        FfmpegAudioDecoder ffmpegAudioDecoder = new FfmpegAudioDecoder(i, wo4Var, z);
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
                ((y93) this.O).G = true;
            }
            if (simpleDecoderOutputBuffer.isFirstSample()) {
                long[] jArr = this.i0;
                ((y93) this.O).G = true;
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
                ((y93) this.O).t();
                this.p0 = this.o0;
                return false;
            } catch (t50 e) {
                throw d(e, e.c, e.b, 5002);
            }
        }
        this.p0 = -9223372036854775807L;
        if (this.c0) {
            FfmpegAudioDecoder ffmpegAudioDecoder = this.V;
            ffmpegAudioDecoder.getClass();
            vo4 vo4Var = new vo4();
            vo4Var.s = ch7.n("audio/raw");
            vo4Var.M = ffmpegAudioDecoder.x;
            vo4Var.O = ffmpegAudioDecoder.y;
            vo4Var.P = ffmpegAudioDecoder.t;
            vo4 a = new wo4(vo4Var).a();
            a.Q = this.S;
            a.R = this.T;
            wo4 wo4Var = this.R;
            a.l = wo4Var.m;
            a.a = wo4Var.a;
            a.b = wo4Var.b;
            a.c = xp5.q(wo4Var.c);
            wo4 wo4Var2 = this.R;
            a.d = wo4Var2.d;
            a.e = wo4Var2.e;
            a.f = wo4Var2.f;
            wo4 wo4Var3 = new wo4(a);
            u50 u50Var = this.O;
            f8a f8aVar = new f8a(wo4Var3);
            f8aVar.b = null;
            f8aVar.c = this.J;
            f8aVar.d = this.K;
            ((y93) u50Var).c(f8aVar.k());
            this.c0 = false;
        }
        u50 u50Var2 = this.O;
        SimpleDecoderOutputBuffer simpleDecoderOutputBuffer2 = this.X;
        if (!((y93) u50Var2).m(simpleDecoderOutputBuffer2.timeUs, 1, simpleDecoderOutputBuffer2.b)) {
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
            d93 d93Var = this.W;
            if (d93Var == null) {
                d93Var = (d93) ffmpegAudioDecoder.d();
                this.W = d93Var;
            }
            if (this.a0 == 1) {
                d93Var.setFlags(4);
                FfmpegAudioDecoder ffmpegAudioDecoder2 = this.V;
                d93 d93Var2 = this.W;
                ffmpegAudioDecoder2.getClass();
                ffmpegAudioDecoder2.e(d93Var2);
                this.W = null;
                this.a0 = (byte) 2;
                return false;
            }
            nf3 nf3Var = this.c;
            nf3Var.t();
            int A = A(nf3Var, this.W, 0);
            if (A == -5) {
                O(nf3Var);
                return true;
            }
            if (A == -4) {
                if (this.W.isEndOfStream()) {
                    this.f0 = true;
                    this.o0 = this.n0;
                    FfmpegAudioDecoder ffmpegAudioDecoder3 = this.V;
                    d93 d93Var3 = this.W;
                    ffmpegAudioDecoder3.getClass();
                    ffmpegAudioDecoder3.e(d93Var3);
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
                this.W.d();
                d93 d93Var4 = this.W;
                d93Var4.a = this.R;
                FfmpegAudioDecoder ffmpegAudioDecoder4 = this.V;
                ffmpegAudioDecoder4.getClass();
                ffmpegAudioDecoder4.e(d93Var4);
                this.b0 = true;
                this.Q.c++;
                this.W = null;
                return true;
            }
            if (A != -3) {
                fce.a();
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
        xy6 xy6Var = this.N;
        if (this.V == null) {
            zr3 zr3Var = this.Z;
            sr2.D(this.Y, zr3Var);
            this.Y = zr3Var;
            if (zr3Var != null && zr3Var.h() == null && this.Y.g() == null) {
                return;
            }
            byte b = 0;
            try {
                if (this.t0 == null) {
                    this.t0 = new e60(new Handler(Looper.myLooper()), (byte) 0);
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                Trace.beginSection("createAudioDecoder");
                y83 K = K(this.R);
                this.V = (FfmpegAudioDecoder) K;
                ((hka) K).a(this.x);
                this.V.p(this, this.t0);
                Trace.endSection();
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                String name = this.V.getName();
                long j = elapsedRealtime2 - elapsedRealtime;
                Handler handler = (Handler) xy6Var.b;
                if (handler != null) {
                    handler.post(new j50((Object) xy6Var, (Object) name, elapsedRealtime2, j, (byte) 0));
                }
                this.Q.a++;
            } catch (b93 e) {
                dog.e("DecoderAudioRenderer", "Audio codec error", e);
                Handler handler2 = (Handler) xy6Var.b;
                if (handler2 != null) {
                    handler2.post(new f50(xy6Var, e, b));
                }
                throw d(e, this.R, false, 4001);
            } catch (OutOfMemoryError e2) {
                throw d(e2, this.R, false, 4001);
            }
        }
    }

    public final void O(nf3 nf3Var) {
        wo4 wo4Var = (wo4) nf3Var.c;
        wo4Var.getClass();
        zr3 zr3Var = (zr3) nf3Var.b;
        sr2.D(this.Z, zr3Var);
        this.Z = zr3Var;
        wo4 wo4Var2 = this.R;
        this.R = wo4Var;
        this.S = wo4Var.R;
        this.T = wo4Var.S;
        FfmpegAudioDecoder ffmpegAudioDecoder = this.V;
        xy6 xy6Var = this.N;
        if (ffmpegAudioDecoder == null) {
            N();
            wo4 wo4Var3 = this.R;
            Handler handler = (Handler) xy6Var.b;
            if (handler != null) {
                handler.post(new ar6(xy6Var, wo4Var3, (Object) null, (byte) 13));
                return;
            }
            return;
        }
        h93 h93Var = zr3Var != this.Y ? new h93(ffmpegAudioDecoder.getName(), wo4Var2, wo4Var, 0, 128) : new h93(ffmpegAudioDecoder.getName(), wo4Var2, wo4Var, 0, 1);
        if (h93Var.d == 0) {
            if (this.b0) {
                this.a0 = (byte) 1;
            } else {
                P();
                N();
                this.c0 = true;
            }
        }
        wo4 wo4Var4 = this.R;
        Handler handler2 = (Handler) xy6Var.b;
        if (handler2 != null) {
            handler2.post(new ar6(xy6Var, wo4Var4, h93Var, (byte) 13));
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
            xy6 xy6Var = this.N;
            Handler handler = (Handler) xy6Var.b;
            if (handler != null) {
                handler.post(new d20(xy6Var, name, (byte) 3));
            }
            this.V = null;
        }
        sr2.D(this.Y, null);
        this.Y = null;
    }

    public final void Q(long j) {
        this.h0 = j;
        if (j != -9223372036854775807L) {
            ((y93) this.O).J = j;
        }
    }

    public final void R() {
        l();
        long h = ((y93) this.O).h();
        if (h != Long.MIN_VALUE) {
            if (!this.e0) {
                h = Math.max(this.d0, h);
            }
            this.d0 = h;
            this.e0 = false;
        }
    }

    @Override // x83
    public final void a() {
        q64 q64Var = this.s0;
        if (q64Var != null) {
            q64Var.a();
        }
    }

    @Override // x83
    public final void b() {
        q64 q64Var = this.s0;
        if (q64Var != null) {
            q64Var.a();
        }
    }

    @Override // ni0, bj8
    public final void c(int i, Object obj) {
        u50 u50Var = this.O;
        if (i == 2) {
            float floatValue = ((Float) obj).floatValue();
            y93 y93Var = (y93) u50Var;
            if (y93Var.K != floatValue) {
                y93Var.K = floatValue;
                if (y93Var.p()) {
                    y93Var.t.a.setVolume(y93Var.K);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            h10 h10Var = (h10) obj;
            y93 y93Var2 = (y93) u50Var;
            if (y93Var2.u.equals(h10Var)) {
                return;
            }
            y93Var2.u = h10Var;
            if (y93Var2.Y) {
                return;
            }
            y93Var2.v();
            return;
        }
        if (i == 6) {
            ((y93) u50Var).A((rc0) obj);
            return;
        }
        if (i == 19) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            y93 y93Var3 = (y93) u50Var;
            y93Var3.getClass();
            if (intValue == 0 || intValue == -1) {
                intValue = -1;
            }
            if (y93Var3.X != intValue) {
                y93Var3.X = intValue;
                y93Var3.v();
                return;
            }
            return;
        }
        if (i == 20) {
            obj.getClass();
            ((y93) u50Var).y((o20) obj);
            return;
        }
        switch (i) {
            case 9:
                y93 y93Var4 = (y93) u50Var;
                y93Var4.y = ((Boolean) obj).booleanValue();
                x93 x93Var = new x93(y93Var4.E() ? di8.d : y93Var4.x, -9223372036854775807L, -9223372036854775807L);
                if (!y93Var4.p()) {
                    y93Var4.w = x93Var;
                    break;
                } else {
                    y93Var4.v = x93Var;
                    break;
                }
            case 10:
                ((y93) u50Var).z(((Integer) obj).intValue());
                break;
            case 11:
                this.s0 = (q64) obj;
                break;
            case 12:
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                y93 y93Var5 = (y93) u50Var;
                y93Var5.W = audioDeviceInfo;
                h60 h60Var = y93Var5.t;
                if (h60Var != null) {
                    h60Var.a.setPreferredDevice(audioDeviceInfo);
                    break;
                }
                break;
        }
    }

    @Override // go6
    public final void e(di8 di8Var) {
        ((y93) this.O).C(di8Var);
    }

    @Override // go6
    public final di8 g() {
        return ((y93) this.O).x;
    }

    @Override // ni0
    public final long h(long j, long j2) {
        y93 y93Var = (y93) this.O;
        boolean z = y93Var.n() && this.p0 != -9223372036854775807L;
        if (this.m0) {
            long g = y93Var.g();
            if (this.l0 && z && g != -9223372036854775807L) {
                return Math.max(10000L, (long) ((Math.min(g, this.p0 - j) / (g() != null ? g().a : 1.0f)) / 2.0f));
            }
        } else if (z || this.g0) {
            return 1000000L;
        }
        return 10000L;
    }

    @Override // ni0
    public final boolean l() {
        if (!this.g0) {
            return false;
        }
        y93 y93Var = (y93) this.O;
        if (y93Var.p()) {
            return y93Var.O && !y93Var.n();
        }
        return true;
    }

    @Override // ni0
    public final boolean m() {
        if (((y93) this.O).n()) {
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

    @Override // ni0
    public final void o() {
        xy6 xy6Var = this.N;
        this.R = null;
        this.c0 = true;
        Q(-9223372036854775807L);
        this.k0 = false;
        this.l0 = false;
        this.p0 = -9223372036854775807L;
        try {
            sr2.D(this.Z, null);
            this.Z = null;
            P();
            ((y93) this.O).w();
        } finally {
            xy6Var.w(this.Q);
        }
    }

    @Override // ni0
    public final void p(boolean z, boolean z2) {
        a93 a93Var = new a93();
        this.Q = a93Var;
        xy6 xy6Var = this.N;
        Handler handler = (Handler) xy6Var.b;
        byte b = 1;
        if (handler != null) {
            handler.post(new g50(xy6Var, a93Var, b));
        }
        kb9 kb9Var = this.d;
        kb9Var.getClass();
        boolean z3 = kb9Var.b;
        u50 u50Var = this.O;
        if (z3) {
            y93 y93Var = (y93) u50Var;
            d7i.q(y93Var.S);
            if (!y93Var.Y) {
                y93Var.Y = true;
                y93Var.v();
            }
        } else {
            y93 y93Var2 = (y93) u50Var;
            if (y93Var2.Y) {
                y93Var2.Y = false;
                y93Var2.v();
            }
        }
        yi8 yi8Var = this.f;
        yi8Var.getClass();
        y93 y93Var3 = (y93) u50Var;
        y93Var3.m = yi8Var;
        peb pebVar = this.h;
        pebVar.getClass();
        ((j60) y93Var3.r).f = pebVar;
        y93Var3.n = new mm9(this, (byte) 29);
    }

    @Override // ni0
    public final void q(long j, boolean z, boolean z2) {
        ((y93) this.O).f();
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

    @Override // go6
    public final long r() {
        if (this.n == 2) {
            R();
        }
        return this.d0;
    }

    @Override // go6
    public final boolean t() {
        boolean z = this.k0;
        this.k0 = false;
        return z;
    }

    @Override // ni0
    public final void w() {
        ((y93) this.O).r();
        this.m0 = true;
    }

    @Override // ni0
    public final void x() {
        R();
        ((y93) this.O).q();
        this.m0 = false;
        this.l0 = false;
        this.q0 = -9223372036854775807L;
        this.r0 = false;
    }

    @Override // ni0
    public final void y(wo4[] wo4VarArr, long j, long j2, c17 c17Var) {
        this.U = false;
        if (this.h0 == -9223372036854775807L) {
            Q(j2);
            return;
        }
        int i = this.j0;
        long[] jArr = this.i0;
        if (i == jArr.length) {
            dog.g("DecoderAudioRenderer", "Too many stream changes, so dropping offset: " + jArr[this.j0 - 1]);
        } else {
            this.j0 = i + 1;
        }
        jArr[this.j0 - 1] = j2;
    }

    @Override // ni0
    public final go6 i() {
        return this;
    }
}
