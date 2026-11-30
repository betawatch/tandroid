package androidx.media3.decoder.ffmpeg;

import android.media.AudioDeviceInfo;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class FfmpegAudioRenderer extends vg0 implements oo6, y93 {
    public final uh2 K;
    public final x30 L;
    public final ea3 M;
    public ba3 N;
    public np4 O;
    public int P;
    public int Q;
    public boolean R;
    public FfmpegAudioDecoder S;
    public ea3 T;
    public SimpleDecoderOutputBuffer U;
    public wr3 V;
    public wr3 W;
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
    public h74 p0;
    public h40 q0;

    public FfmpegAudioRenderer(Handler handler, o30 o30Var, x30 x30Var) {
        super(1);
        this.K = new uh2(handler, o30Var);
        this.L = x30Var;
        this.M = new ea3(0, 0);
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
                ((va3) this.L).t();
                this.m0 = this.l0;
                return;
            } catch (w30 e) {
                throw e(e, e.c, e.b, 5002);
            }
        }
        byte b = 0;
        if (this.O == null) {
            ao4 ao4Var = this.c;
            ao4Var.s();
            this.M.clear();
            int A = A(ao4Var, this.M, 2);
            if (A != -5) {
                if (A == -4) {
                    u0f.p(this.M.isEndOfStream());
                    this.c0 = true;
                    try {
                        this.d0 = true;
                        ((va3) this.L).t();
                        this.m0 = this.l0;
                        return;
                    } catch (w30 e2) {
                        throw e(e2, null, false, 5002);
                    }
                }
                return;
            }
            O(ao4Var);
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
            } catch (ca3 e3) {
                xjd.d("DecoderAudioRenderer", "Audio codec error", e3);
                uh2 uh2Var = this.K;
                Handler handler = (Handler) uh2Var.b;
                if (handler != null) {
                    handler.post(new j30(uh2Var, e3, b));
                }
                throw e(e3, this.O, false, 4003);
            } catch (s30 e4) {
                throw e(e4, e4.a, false, 5001);
            } catch (t30 e5) {
                throw e(e5, e5.b, e5.a, 5001);
            } catch (w30 e6) {
                throw e(e6, e6.c, e6.b, 5002);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
    
        if (((va3) r6).j(egc.G(4, r2, r1)) != 0) goto L15;
     */
    @Override // vg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int G(np4 np4Var) {
        int i;
        String str = np4Var.t;
        int i2 = np4Var.P;
        int i3 = np4Var.N;
        if (!oi7.i(str)) {
            return uv6.a(0, 0, 0, 0);
        }
        String str2 = np4Var.t;
        str2.getClass();
        String str3 = FfmpegLibrary.a;
        if (oi7.i(str2)) {
            if (FfmpegLibrary.d(str2)) {
                np4 G = egc.G(2, i3, i2);
                x30 x30Var = this.L;
                i = 4;
                if (((va3) x30Var).j(G) == 0) {
                }
                if (np4Var.X != 0) {
                    i = 2;
                }
            }
            i = 1;
        } else {
            i = 0;
        }
        return i <= 2 ? uv6.a(i, 0, 0, 0) : i | lq7.x2;
    }

    @Override // vg0
    public final int H() {
        return 8;
    }

    public final z93 K(np4 np4Var) {
        Trace.beginSection("createFfmpegAudioDecoder");
        int i = np4Var.u;
        int i2 = np4Var.P;
        int i3 = np4Var.N;
        if (i == -1) {
            i = 5760;
        }
        np4 G = egc.G(2, i3, i2);
        x30 x30Var = this.L;
        boolean z = true;
        if (((va3) x30Var).j(G) != 0) {
            z = ((va3) x30Var).j(egc.G(4, i3, i2)) != 2 ? false : true ^ "audio/ac3".equals(np4Var.t);
        }
        FfmpegAudioDecoder ffmpegAudioDecoder = new FfmpegAudioDecoder(i, np4Var, z);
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
                ((va3) this.L).G = true;
            }
            if (simpleDecoderOutputBuffer.isFirstSample()) {
                long[] jArr = this.f0;
                ((va3) this.L).G = true;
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
                ((va3) this.L).t();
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
            mp4 mp4Var = new mp4();
            mp4Var.s = oi7.n("audio/raw");
            mp4Var.M = ffmpegAudioDecoder.x;
            mp4Var.O = ffmpegAudioDecoder.y;
            mp4Var.P = ffmpegAudioDecoder.t;
            mp4 a = new np4(mp4Var).a();
            a.Q = this.P;
            a.R = this.Q;
            np4 np4Var = this.O;
            a.l = np4Var.m;
            a.a = np4Var.a;
            a.b = np4Var.b;
            a.c = sq5.q(np4Var.c);
            np4 np4Var2 = this.O;
            a.d = np4Var2.d;
            a.e = np4Var2.e;
            a.f = np4Var2.f;
            np4 np4Var3 = new np4(a);
            x30 x30Var = this.L;
            nca ncaVar = new nca(np4Var3);
            ncaVar.b = null;
            ncaVar.c = this.G;
            ncaVar.d = this.H;
            ((va3) x30Var).c(ncaVar.k());
            this.Z = false;
        }
        x30 x30Var2 = this.L;
        SimpleDecoderOutputBuffer simpleDecoderOutputBuffer2 = this.U;
        if (!((va3) x30Var2).m(simpleDecoderOutputBuffer2.timeUs, 1, simpleDecoderOutputBuffer2.b)) {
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
            ea3 ea3Var = this.T;
            if (ea3Var == null) {
                ea3Var = (ea3) ffmpegAudioDecoder.d();
                this.T = ea3Var;
            }
            if (this.X == 1) {
                ea3Var.setFlags(4);
                FfmpegAudioDecoder ffmpegAudioDecoder2 = this.S;
                ea3 ea3Var2 = this.T;
                ffmpegAudioDecoder2.getClass();
                ffmpegAudioDecoder2.e(ea3Var2);
                this.T = null;
                this.X = (byte) 2;
                return false;
            }
            ao4 ao4Var = this.c;
            ao4Var.s();
            int A = A(ao4Var, this.T, 0);
            if (A == -5) {
                O(ao4Var);
                return true;
            }
            if (A == -4) {
                if (this.T.isEndOfStream()) {
                    this.c0 = true;
                    this.l0 = this.k0;
                    FfmpegAudioDecoder ffmpegAudioDecoder3 = this.S;
                    ea3 ea3Var3 = this.T;
                    ffmpegAudioDecoder3.getClass();
                    ffmpegAudioDecoder3.e(ea3Var3);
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
                ea3 ea3Var4 = this.T;
                ea3Var4.a = this.O;
                FfmpegAudioDecoder ffmpegAudioDecoder4 = this.S;
                ffmpegAudioDecoder4.getClass();
                ffmpegAudioDecoder4.e(ea3Var4);
                this.Y = true;
                this.N.c++;
                this.T = null;
                return true;
            }
            if (A != -3) {
                llb.c();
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
        uh2 uh2Var = this.K;
        if (this.S == null) {
            wr3 wr3Var = this.W;
            ls2.C(this.V, wr3Var);
            this.V = wr3Var;
            if (wr3Var != null && wr3Var.h() == null && this.V.g() == null) {
                return;
            }
            byte b = 0;
            try {
                if (this.q0 == null) {
                    this.q0 = new h40(new Handler(Looper.myLooper()), (byte) 0);
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                Trace.beginSection("createAudioDecoder");
                z93 K = K(this.O);
                this.S = (FfmpegAudioDecoder) K;
                ((rpa) K).a(this.x);
                this.S.p(this, this.q0);
                Trace.endSection();
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                String name = this.S.getName();
                long j = elapsedRealtime2 - elapsedRealtime;
                Handler handler = (Handler) uh2Var.b;
                if (handler != null) {
                    handler.post(new n30((Object) uh2Var, (Object) name, elapsedRealtime2, j, (byte) 0));
                }
                this.N.a++;
            } catch (ca3 e) {
                xjd.d("DecoderAudioRenderer", "Audio codec error", e);
                Handler handler2 = (Handler) uh2Var.b;
                if (handler2 != null) {
                    handler2.post(new j30(uh2Var, e, b));
                }
                throw e(e, this.O, false, 4001);
            } catch (OutOfMemoryError e2) {
                throw e(e2, this.O, false, 4001);
            }
        }
    }

    public final void O(ao4 ao4Var) {
        np4 np4Var = (np4) ao4Var.c;
        np4Var.getClass();
        wr3 wr3Var = (wr3) ao4Var.b;
        ls2.C(this.W, wr3Var);
        this.W = wr3Var;
        np4 np4Var2 = this.O;
        this.O = np4Var;
        this.P = np4Var.R;
        this.Q = np4Var.S;
        FfmpegAudioDecoder ffmpegAudioDecoder = this.S;
        byte b = 13;
        uh2 uh2Var = this.K;
        if (ffmpegAudioDecoder == null) {
            N();
            np4 np4Var3 = this.O;
            Handler handler = (Handler) uh2Var.b;
            if (handler != null) {
                handler.post(new ju6(uh2Var, np4Var3, (Object) null, b));
                return;
            }
            return;
        }
        ia3 ia3Var = wr3Var != this.V ? new ia3(ffmpegAudioDecoder.getName(), np4Var2, np4Var, 0, 128) : new ia3(ffmpegAudioDecoder.getName(), np4Var2, np4Var, 0, 1);
        if (ia3Var.d == 0) {
            if (this.Y) {
                this.X = (byte) 1;
            } else {
                P();
                N();
                this.Z = true;
            }
        }
        np4 np4Var4 = this.O;
        Handler handler2 = (Handler) uh2Var.b;
        if (handler2 != null) {
            handler2.post(new ju6(uh2Var, np4Var4, ia3Var, b));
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
            uh2 uh2Var = this.K;
            Handler handler = (Handler) uh2Var.b;
            if (handler != null) {
                handler.post(new z20(uh2Var, name, b));
            }
            this.S = null;
        }
        ls2.C(this.V, null);
        this.V = null;
    }

    public final void Q(long j) {
        this.e0 = j;
        if (j != -9223372036854775807L) {
            ((va3) this.L).J = j;
        }
    }

    public final void R() {
        n();
        long h = ((va3) this.L).h();
        if (h != Long.MIN_VALUE) {
            if (!this.b0) {
                h = Math.max(this.a0, h);
            }
            this.a0 = h;
            this.b0 = false;
        }
    }

    @Override // y93
    public final void a() {
        h74 h74Var = this.p0;
        if (h74Var != null) {
            h74Var.a();
        }
    }

    @Override // y93
    public final void b() {
        h74 h74Var = this.p0;
        if (h74Var != null) {
            h74Var.a();
        }
    }

    @Override // oo6
    public final void c(yi8 yi8Var) {
        ((va3) this.L).C(yi8Var);
    }

    @Override // vg0, vj8
    public final void d(int i, Object obj) {
        x30 x30Var = this.L;
        if (i == 2) {
            float floatValue = ((Float) obj).floatValue();
            va3 va3Var = (va3) x30Var;
            if (va3Var.K != floatValue) {
                va3Var.K = floatValue;
                if (va3Var.p()) {
                    va3Var.t.a.setVolume(va3Var.K);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            nz nzVar = (nz) obj;
            va3 va3Var2 = (va3) x30Var;
            if (va3Var2.u.equals(nzVar)) {
                return;
            }
            va3Var2.u = nzVar;
            if (va3Var2.Y) {
                return;
            }
            va3Var2.v();
            return;
        }
        if (i == 6) {
            ((va3) x30Var).A((va0) obj);
            return;
        }
        if (i == 19) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            va3 va3Var3 = (va3) x30Var;
            va3Var3.getClass();
            if (intValue == 0 || intValue == -1) {
                intValue = -1;
            }
            if (va3Var3.X != intValue) {
                va3Var3.X = intValue;
                va3Var3.v();
                return;
            }
            return;
        }
        if (i == 20) {
            obj.getClass();
            ((va3) x30Var).y((s00) obj);
            return;
        }
        switch (i) {
            case 9:
                va3 va3Var4 = (va3) x30Var;
                va3Var4.y = ((Boolean) obj).booleanValue();
                ua3 ua3Var = new ua3(va3Var4.E() ? yi8.d : va3Var4.x, -9223372036854775807L, -9223372036854775807L);
                if (!va3Var4.p()) {
                    va3Var4.w = ua3Var;
                    break;
                } else {
                    va3Var4.v = ua3Var;
                    break;
                }
            case 10:
                ((va3) x30Var).z(((Integer) obj).intValue());
                break;
            case 11:
                this.p0 = (h74) obj;
                break;
            case 12:
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                va3 va3Var5 = (va3) x30Var;
                va3Var5.W = audioDeviceInfo;
                k40 k40Var = va3Var5.t;
                if (k40Var != null) {
                    k40Var.a.setPreferredDevice(audioDeviceInfo);
                    break;
                }
                break;
        }
    }

    @Override // oo6
    public final yi8 f() {
        return ((va3) this.L).x;
    }

    @Override // oo6
    public final long g() {
        if (this.n == 2) {
            R();
        }
        return this.a0;
    }

    @Override // oo6
    public final boolean h() {
        boolean z = this.h0;
        this.h0 = false;
        return z;
    }

    @Override // vg0
    public final long j(long j, long j2) {
        va3 va3Var = (va3) this.L;
        boolean z = va3Var.n() && this.m0 != -9223372036854775807L;
        if (this.j0) {
            long g = va3Var.g();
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
        va3 va3Var = (va3) this.L;
        if (va3Var.p()) {
            return va3Var.O && !va3Var.n();
        }
        return true;
    }

    @Override // vg0
    public final boolean o() {
        if (((va3) this.L).n()) {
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
        uh2 uh2Var = this.K;
        this.O = null;
        this.Z = true;
        Q(-9223372036854775807L);
        this.h0 = false;
        this.i0 = false;
        this.m0 = -9223372036854775807L;
        try {
            ls2.C(this.W, null);
            this.W = null;
            P();
            ((va3) this.L).w();
        } finally {
            uh2Var.y(this.N);
        }
    }

    @Override // vg0
    public final void r(boolean z, boolean z2) {
        ba3 ba3Var = new ba3();
        this.N = ba3Var;
        uh2 uh2Var = this.K;
        Handler handler = (Handler) uh2Var.b;
        byte b = 1;
        if (handler != null) {
            handler.post(new k30(uh2Var, ba3Var, b));
        }
        fe9 fe9Var = this.d;
        fe9Var.getClass();
        boolean z3 = fe9Var.b;
        x30 x30Var = this.L;
        if (z3) {
            va3 va3Var = (va3) x30Var;
            u0f.p(va3Var.S);
            if (!va3Var.Y) {
                va3Var.Y = true;
                va3Var.v();
            }
        } else {
            va3 va3Var2 = (va3) x30Var;
            if (va3Var2.Y) {
                va3Var2.Y = false;
                va3Var2.v();
            }
        }
        sj8 sj8Var = this.f;
        sj8Var.getClass();
        va3 va3Var3 = (va3) x30Var;
        va3Var3.m = sj8Var;
        skb skbVar = this.h;
        skbVar.getClass();
        ((m40) va3Var3.r).f = skbVar;
        va3Var3.n = new rq9(this, (byte) 25);
    }

    @Override // vg0
    public final void s(long j, boolean z, boolean z2) {
        ((va3) this.L).f();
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
        ((va3) this.L).r();
        this.j0 = true;
    }

    @Override // vg0
    public final void x() {
        R();
        ((va3) this.L).q();
        this.j0 = false;
        this.i0 = false;
        this.n0 = -9223372036854775807L;
        this.o0 = false;
    }

    @Override // vg0
    public final void y(np4[] np4VarArr, long j, long j2, a27 a27Var) {
        this.R = false;
        if (this.e0 == -9223372036854775807L) {
            Q(j2);
            return;
        }
        int i = this.g0;
        long[] jArr = this.f0;
        if (i == jArr.length) {
            xjd.f("DecoderAudioRenderer", "Too many stream changes, so dropping offset: " + jArr[this.g0 - 1]);
        } else {
            this.g0 = i + 1;
        }
        jArr[this.g0 - 1] = j2;
    }

    @Override // vg0
    public final oo6 k() {
        return this;
    }
}
