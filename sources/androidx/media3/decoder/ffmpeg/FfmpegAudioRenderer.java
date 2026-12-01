package androidx.media3.decoder.ffmpeg;

import android.media.AudioDeviceInfo;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class FfmpegAudioRenderer extends fh0 implements mp6, sa3 {
    public final ni2 K;
    public final h40 L;
    public final ya3 M;
    public va3 N;
    public jq4 O;
    public int P;
    public int Q;
    public boolean R;
    public FfmpegAudioDecoder S;
    public ya3 T;
    public SimpleDecoderOutputBuffer U;
    public qs3 V;
    public qs3 W;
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
    public c84 p0;
    public r40 q0;

    public FfmpegAudioRenderer(Handler handler, y30 y30Var, h40 h40Var) {
        super(1);
        this.K = new ni2(handler, y30Var);
        this.L = h40Var;
        this.M = new ya3(0, 0);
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

    @Override // fh0
    public final void B(long j, long j2) {
        if (this.d0) {
            try {
                ((pb3) this.L).t();
                this.m0 = this.l0;
                return;
            } catch (g40 e) {
                throw e(e, e.c, e.b, 5002);
            }
        }
        byte b = 0;
        if (this.O == null) {
            jl4 jl4Var = this.c;
            jl4Var.g();
            this.M.clear();
            int A = A(jl4Var, this.M, 2);
            if (A != -5) {
                if (A == -4) {
                    y1f.p(this.M.isEndOfStream());
                    this.c0 = true;
                    try {
                        this.d0 = true;
                        ((pb3) this.L).t();
                        this.m0 = this.l0;
                        return;
                    } catch (g40 e2) {
                        throw e(e2, null, false, 5002);
                    }
                }
                return;
            }
            O(jl4Var);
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
            } catch (c40 e3) {
                throw e(e3, e3.a, false, 5001);
            } catch (d40 e4) {
                throw e(e4, e4.b, e4.a, 5001);
            } catch (g40 e5) {
                throw e(e5, e5.c, e5.b, 5002);
            } catch (wa3 e6) {
                bld.d("DecoderAudioRenderer", "Audio codec error", e6);
                ni2 ni2Var = this.K;
                Handler handler = (Handler) ni2Var.b;
                if (handler != null) {
                    handler.post(new t30(ni2Var, e6, b));
                }
                throw e(e6, this.O, false, 4003);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
    
        if (((pb3) r6).j(mhc.G(4, r2, r1)) != 0) goto L15;
     */
    @Override // fh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int G(jq4 jq4Var) {
        int i;
        String str = jq4Var.t;
        int i2 = jq4Var.P;
        int i3 = jq4Var.N;
        if (!pj7.i(str)) {
            return rw6.a(0, 0, 0, 0);
        }
        String str2 = jq4Var.t;
        str2.getClass();
        String str3 = FfmpegLibrary.a;
        if (pj7.i(str2)) {
            if (FfmpegLibrary.d(str2)) {
                jq4 G = mhc.G(2, i3, i2);
                h40 h40Var = this.L;
                i = 4;
                if (((pb3) h40Var).j(G) == 0) {
                }
                if (jq4Var.X != 0) {
                    i = 2;
                }
            }
            i = 1;
        } else {
            i = 0;
        }
        return i <= 2 ? rw6.a(i, 0, 0, 0) : i | or7.x2;
    }

    @Override // fh0
    public final int H() {
        return 8;
    }

    public final ta3 K(jq4 jq4Var) {
        Trace.beginSection("createFfmpegAudioDecoder");
        int i = jq4Var.u;
        int i2 = jq4Var.P;
        int i3 = jq4Var.N;
        if (i == -1) {
            i = 5760;
        }
        jq4 G = mhc.G(2, i3, i2);
        h40 h40Var = this.L;
        boolean z = true;
        if (((pb3) h40Var).j(G) != 0) {
            z = ((pb3) h40Var).j(mhc.G(4, i3, i2)) != 2 ? false : true ^ "audio/ac3".equals(jq4Var.t);
        }
        FfmpegAudioDecoder ffmpegAudioDecoder = new FfmpegAudioDecoder(i, jq4Var, z);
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
                ((pb3) this.L).G = true;
            }
            if (simpleDecoderOutputBuffer.isFirstSample()) {
                long[] jArr = this.f0;
                ((pb3) this.L).G = true;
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
                ((pb3) this.L).t();
                this.m0 = this.l0;
                return false;
            } catch (g40 e) {
                throw e(e, e.c, e.b, 5002);
            }
        }
        this.m0 = -9223372036854775807L;
        if (this.Z) {
            FfmpegAudioDecoder ffmpegAudioDecoder = this.S;
            ffmpegAudioDecoder.getClass();
            iq4 iq4Var = new iq4();
            iq4Var.s = pj7.n("audio/raw");
            iq4Var.M = ffmpegAudioDecoder.x;
            iq4Var.O = ffmpegAudioDecoder.y;
            iq4Var.P = ffmpegAudioDecoder.t;
            iq4 a = new jq4(iq4Var).a();
            a.Q = this.P;
            a.R = this.Q;
            jq4 jq4Var = this.O;
            a.l = jq4Var.m;
            a.a = jq4Var.a;
            a.b = jq4Var.b;
            a.c = or5.q(jq4Var.c);
            jq4 jq4Var2 = this.O;
            a.d = jq4Var2.d;
            a.e = jq4Var2.e;
            a.f = jq4Var2.f;
            jq4 jq4Var3 = new jq4(a);
            h40 h40Var = this.L;
            sda sdaVar = new sda(jq4Var3);
            sdaVar.b = null;
            sdaVar.c = this.G;
            sdaVar.d = this.H;
            ((pb3) h40Var).c(sdaVar.h());
            this.Z = false;
        }
        h40 h40Var2 = this.L;
        SimpleDecoderOutputBuffer simpleDecoderOutputBuffer2 = this.U;
        if (!((pb3) h40Var2).m(simpleDecoderOutputBuffer2.timeUs, 1, simpleDecoderOutputBuffer2.b)) {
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
            ya3 ya3Var = this.T;
            if (ya3Var == null) {
                ya3Var = (ya3) ffmpegAudioDecoder.d();
                this.T = ya3Var;
            }
            if (this.X == 1) {
                ya3Var.setFlags(4);
                FfmpegAudioDecoder ffmpegAudioDecoder2 = this.S;
                ya3 ya3Var2 = this.T;
                ffmpegAudioDecoder2.getClass();
                ffmpegAudioDecoder2.e(ya3Var2);
                this.T = null;
                this.X = (byte) 2;
                return false;
            }
            jl4 jl4Var = this.c;
            jl4Var.g();
            int A = A(jl4Var, this.T, 0);
            if (A == -5) {
                O(jl4Var);
                return true;
            }
            if (A == -4) {
                if (this.T.isEndOfStream()) {
                    this.c0 = true;
                    this.l0 = this.k0;
                    FfmpegAudioDecoder ffmpegAudioDecoder3 = this.S;
                    ya3 ya3Var3 = this.T;
                    ffmpegAudioDecoder3.getClass();
                    ffmpegAudioDecoder3.e(ya3Var3);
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
                this.T.c();
                ya3 ya3Var4 = this.T;
                ya3Var4.a = this.O;
                FfmpegAudioDecoder ffmpegAudioDecoder4 = this.S;
                ffmpegAudioDecoder4.getClass();
                ffmpegAudioDecoder4.e(ya3Var4);
                this.Y = true;
                this.N.c++;
                this.T = null;
                return true;
            }
            if (A != -3) {
                rmb.c();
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
        ni2 ni2Var = this.K;
        if (this.S == null) {
            qs3 qs3Var = this.W;
            et2.C(this.V, qs3Var);
            this.V = qs3Var;
            if (qs3Var != null && qs3Var.h() == null && this.V.g() == null) {
                return;
            }
            byte b = 0;
            try {
                if (this.q0 == null) {
                    this.q0 = new r40(new Handler(Looper.myLooper()), (byte) 0);
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                Trace.beginSection("createAudioDecoder");
                ta3 K = K(this.O);
                this.S = (FfmpegAudioDecoder) K;
                ((yqa) K).a(this.x);
                this.S.p(this, this.q0);
                Trace.endSection();
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                String name = this.S.getName();
                long j = elapsedRealtime2 - elapsedRealtime;
                Handler handler = (Handler) ni2Var.b;
                if (handler != null) {
                    handler.post(new x30((Object) ni2Var, (Object) name, elapsedRealtime2, j, (byte) 0));
                }
                this.N.a++;
            } catch (OutOfMemoryError e) {
                throw e(e, this.O, false, 4001);
            } catch (wa3 e2) {
                bld.d("DecoderAudioRenderer", "Audio codec error", e2);
                Handler handler2 = (Handler) ni2Var.b;
                if (handler2 != null) {
                    handler2.post(new t30(ni2Var, e2, b));
                }
                throw e(e2, this.O, false, 4001);
            }
        }
    }

    public final void O(jl4 jl4Var) {
        jq4 jq4Var = (jq4) jl4Var.c;
        jq4Var.getClass();
        qs3 qs3Var = (qs3) jl4Var.b;
        et2.C(this.W, qs3Var);
        this.W = qs3Var;
        jq4 jq4Var2 = this.O;
        this.O = jq4Var;
        this.P = jq4Var.R;
        this.Q = jq4Var.S;
        FfmpegAudioDecoder ffmpegAudioDecoder = this.S;
        byte b = 13;
        ni2 ni2Var = this.K;
        if (ffmpegAudioDecoder == null) {
            N();
            jq4 jq4Var3 = this.O;
            Handler handler = (Handler) ni2Var.b;
            if (handler != null) {
                handler.post(new gv6(ni2Var, jq4Var3, (Object) null, b));
                return;
            }
            return;
        }
        cb3 cb3Var = qs3Var != this.V ? new cb3(ffmpegAudioDecoder.getName(), jq4Var2, jq4Var, 0, 128) : new cb3(ffmpegAudioDecoder.getName(), jq4Var2, jq4Var, 0, 1);
        if (cb3Var.d == 0) {
            if (this.Y) {
                this.X = (byte) 1;
            } else {
                P();
                N();
                this.Z = true;
            }
        }
        jq4 jq4Var4 = this.O;
        Handler handler2 = (Handler) ni2Var.b;
        if (handler2 != null) {
            handler2.post(new gv6(ni2Var, jq4Var4, cb3Var, b));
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
            ni2 ni2Var = this.K;
            Handler handler = (Handler) ni2Var.b;
            if (handler != null) {
                handler.post(new j30(ni2Var, name, b));
            }
            this.S = null;
        }
        et2.C(this.V, null);
        this.V = null;
    }

    public final void Q(long j) {
        this.e0 = j;
        if (j != -9223372036854775807L) {
            ((pb3) this.L).J = j;
        }
    }

    public final void R() {
        n();
        long h = ((pb3) this.L).h();
        if (h != Long.MIN_VALUE) {
            if (!this.b0) {
                h = Math.max(this.a0, h);
            }
            this.a0 = h;
            this.b0 = false;
        }
    }

    @Override // sa3
    public final void a() {
        c84 c84Var = this.p0;
        if (c84Var != null) {
            c84Var.a();
        }
    }

    @Override // sa3
    public final void b() {
        c84 c84Var = this.p0;
        if (c84Var != null) {
            c84Var.a();
        }
    }

    @Override // mp6
    public final void c(ek8 ek8Var) {
        ((pb3) this.L).C(ek8Var);
    }

    @Override // fh0, bl8
    public final void d(int i, Object obj) {
        h40 h40Var = this.L;
        if (i == 2) {
            float floatValue = ((Float) obj).floatValue();
            pb3 pb3Var = (pb3) h40Var;
            if (pb3Var.K != floatValue) {
                pb3Var.K = floatValue;
                if (pb3Var.p()) {
                    pb3Var.t.a.setVolume(pb3Var.K);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            a00 a00Var = (a00) obj;
            pb3 pb3Var2 = (pb3) h40Var;
            if (pb3Var2.u.equals(a00Var)) {
                return;
            }
            pb3Var2.u = a00Var;
            if (pb3Var2.Y) {
                return;
            }
            pb3Var2.v();
            return;
        }
        if (i == 6) {
            ((pb3) h40Var).A((fb0) obj);
            return;
        }
        if (i == 19) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            pb3 pb3Var3 = (pb3) h40Var;
            pb3Var3.getClass();
            if (intValue == 0 || intValue == -1) {
                intValue = -1;
            }
            if (pb3Var3.X != intValue) {
                pb3Var3.X = intValue;
                pb3Var3.v();
                return;
            }
            return;
        }
        if (i == 20) {
            obj.getClass();
            ((pb3) h40Var).y((d10) obj);
            return;
        }
        switch (i) {
            case 9:
                pb3 pb3Var4 = (pb3) h40Var;
                pb3Var4.y = ((Boolean) obj).booleanValue();
                ob3 ob3Var = new ob3(pb3Var4.E() ? ek8.d : pb3Var4.x, -9223372036854775807L, -9223372036854775807L);
                if (!pb3Var4.p()) {
                    pb3Var4.w = ob3Var;
                    break;
                } else {
                    pb3Var4.v = ob3Var;
                    break;
                }
            case 10:
                ((pb3) h40Var).z(((Integer) obj).intValue());
                break;
            case 11:
                this.p0 = (c84) obj;
                break;
            case 12:
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                pb3 pb3Var5 = (pb3) h40Var;
                pb3Var5.W = audioDeviceInfo;
                u40 u40Var = pb3Var5.t;
                if (u40Var != null) {
                    u40Var.a.setPreferredDevice(audioDeviceInfo);
                    break;
                }
                break;
        }
    }

    @Override // fh0
    public final long g(long j, long j2) {
        pb3 pb3Var = (pb3) this.L;
        boolean z = pb3Var.n() && this.m0 != -9223372036854775807L;
        if (this.j0) {
            long g = pb3Var.g();
            if (this.i0 && z && g != -9223372036854775807L) {
                return Math.max(10000L, (long) ((Math.min(g, this.m0 - j) / (i() != null ? i().a : 1.0f)) / 2.0f));
            }
        } else if (z || this.d0) {
            return 1000000L;
        }
        return 10000L;
    }

    @Override // mp6
    public final ek8 i() {
        return ((pb3) this.L).x;
    }

    @Override // mp6
    public final long j() {
        if (this.n == 2) {
            R();
        }
        return this.a0;
    }

    @Override // mp6
    public final boolean k() {
        boolean z = this.h0;
        this.h0 = false;
        return z;
    }

    @Override // fh0
    public final String l() {
        return "FfmpegAudioRenderer";
    }

    @Override // fh0
    public final boolean n() {
        if (!this.d0) {
            return false;
        }
        pb3 pb3Var = (pb3) this.L;
        if (pb3Var.p()) {
            return pb3Var.O && !pb3Var.n();
        }
        return true;
    }

    @Override // fh0
    public final boolean o() {
        if (((pb3) this.L).n()) {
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

    @Override // fh0
    public final void q() {
        ni2 ni2Var = this.K;
        this.O = null;
        this.Z = true;
        Q(-9223372036854775807L);
        this.h0 = false;
        this.i0 = false;
        this.m0 = -9223372036854775807L;
        try {
            et2.C(this.W, null);
            this.W = null;
            P();
            ((pb3) this.L).w();
        } finally {
            ni2Var.k(this.N);
        }
    }

    @Override // fh0
    public final void r(boolean z, boolean z2) {
        va3 va3Var = new va3();
        this.N = va3Var;
        ni2 ni2Var = this.K;
        Handler handler = (Handler) ni2Var.b;
        byte b = 1;
        if (handler != null) {
            handler.post(new u30(ni2Var, va3Var, b));
        }
        kf9 kf9Var = this.d;
        kf9Var.getClass();
        boolean z3 = kf9Var.b;
        h40 h40Var = this.L;
        if (z3) {
            pb3 pb3Var = (pb3) h40Var;
            y1f.p(pb3Var.S);
            if (!pb3Var.Y) {
                pb3Var.Y = true;
                pb3Var.v();
            }
        } else {
            pb3 pb3Var2 = (pb3) h40Var;
            if (pb3Var2.Y) {
                pb3Var2.Y = false;
                pb3Var2.v();
            }
        }
        yk8 yk8Var = this.f;
        yk8Var.getClass();
        pb3 pb3Var3 = (pb3) h40Var;
        pb3Var3.m = yk8Var;
        ylb ylbVar = this.h;
        ylbVar.getClass();
        ((w40) pb3Var3.r).f = ylbVar;
        pb3Var3.n = new xl6(this, (byte) 24);
    }

    @Override // fh0
    public final void s(long j, boolean z, boolean z2) {
        ((pb3) this.L).f();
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

    @Override // fh0
    public final void w() {
        ((pb3) this.L).r();
        this.j0 = true;
    }

    @Override // fh0
    public final void x() {
        R();
        ((pb3) this.L).q();
        this.j0 = false;
        this.i0 = false;
        this.n0 = -9223372036854775807L;
        this.o0 = false;
    }

    @Override // fh0
    public final void y(jq4[] jq4VarArr, long j, long j2, y27 y27Var) {
        this.R = false;
        if (this.e0 == -9223372036854775807L) {
            Q(j2);
            return;
        }
        int i = this.g0;
        long[] jArr = this.f0;
        if (i == jArr.length) {
            bld.f("DecoderAudioRenderer", "Too many stream changes, so dropping offset: " + jArr[this.g0 - 1]);
        } else {
            this.g0 = i + 1;
        }
        jArr[this.g0 - 1] = j2;
    }

    @Override // fh0
    public final mp6 h() {
        return this;
    }
}
