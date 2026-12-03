package androidx.media3.decoder.ffmpeg;

import android.media.AudioDeviceInfo;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class FfmpegAudioRenderer extends th0 implements hq6, mb3 {
    public final bj2 K;
    public final v40 L;
    public final sb3 M;
    public pb3 N;
    public er4 O;
    public int P;
    public int Q;
    public boolean R;
    public FfmpegAudioDecoder S;
    public sb3 T;
    public SimpleDecoderOutputBuffer U;
    public lt3 V;
    public lt3 W;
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
    public y84 p0;
    public f50 q0;

    public FfmpegAudioRenderer(Handler handler, m40 m40Var, v40 v40Var) {
        super(1);
        this.K = new bj2(handler, m40Var);
        this.L = v40Var;
        this.M = new sb3(0, 0);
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

    @Override // th0
    public final void B(long j, long j2) {
        if (this.d0) {
            try {
                ((jc3) this.L).t();
                this.m0 = this.l0;
                return;
            } catch (u40 e) {
                throw e(e, e.c, e.b, 5002);
            }
        }
        byte b = 0;
        if (this.O == null) {
            em4 em4Var = this.c;
            em4Var.i();
            this.M.clear();
            int A = A(em4Var, this.M, 2);
            if (A != -5) {
                if (A == -4) {
                    v2f.p(this.M.isEndOfStream());
                    this.c0 = true;
                    try {
                        this.d0 = true;
                        ((jc3) this.L).t();
                        this.m0 = this.l0;
                        return;
                    } catch (u40 e2) {
                        throw e(e2, null, false, 5002);
                    }
                }
                return;
            }
            O(em4Var);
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
            } catch (q40 e3) {
                throw e(e3, e3.a, false, 5001);
            } catch (qb3 e4) {
                amd.d("DecoderAudioRenderer", "Audio codec error", e4);
                bj2 bj2Var = this.K;
                Handler handler = (Handler) bj2Var.b;
                if (handler != null) {
                    handler.post(new h40(bj2Var, e4, b));
                }
                throw e(e4, this.O, false, 4003);
            } catch (r40 e5) {
                throw e(e5, e5.b, e5.a, 5001);
            } catch (u40 e6) {
                throw e(e6, e6.c, e6.b, 5002);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
    
        if (((jc3) r6).j(hic.G(4, r2, r1)) != 0) goto L15;
     */
    @Override // th0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int G(er4 er4Var) {
        int i;
        String str = er4Var.t;
        int i2 = er4Var.P;
        int i3 = er4Var.N;
        if (!jk7.i(str)) {
            return x07.a(0, 0, 0, 0);
        }
        String str2 = er4Var.t;
        str2.getClass();
        String str3 = FfmpegLibrary.a;
        if (jk7.i(str2)) {
            if (FfmpegLibrary.d(str2)) {
                er4 G = hic.G(2, i3, i2);
                v40 v40Var = this.L;
                i = 4;
                if (((jc3) v40Var).j(G) == 0) {
                }
                if (er4Var.X != 0) {
                    i = 2;
                }
            }
            i = 1;
        } else {
            i = 0;
        }
        return i <= 2 ? x07.a(i, 0, 0, 0) : i | es7.x2;
    }

    @Override // th0
    public final int H() {
        return 8;
    }

    public final nb3 K(er4 er4Var) {
        Trace.beginSection("createFfmpegAudioDecoder");
        int i = er4Var.u;
        int i2 = er4Var.P;
        int i3 = er4Var.N;
        if (i == -1) {
            i = 5760;
        }
        er4 G = hic.G(2, i3, i2);
        v40 v40Var = this.L;
        boolean z = true;
        if (((jc3) v40Var).j(G) != 0) {
            z = ((jc3) v40Var).j(hic.G(4, i3, i2)) != 2 ? false : true ^ "audio/ac3".equals(er4Var.t);
        }
        FfmpegAudioDecoder ffmpegAudioDecoder = new FfmpegAudioDecoder(i, er4Var, z);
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
                ((jc3) this.L).G = true;
            }
            if (simpleDecoderOutputBuffer.isFirstSample()) {
                long[] jArr = this.f0;
                ((jc3) this.L).G = true;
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
                ((jc3) this.L).t();
                this.m0 = this.l0;
                return false;
            } catch (u40 e) {
                throw e(e, e.c, e.b, 5002);
            }
        }
        this.m0 = -9223372036854775807L;
        if (this.Z) {
            FfmpegAudioDecoder ffmpegAudioDecoder = this.S;
            ffmpegAudioDecoder.getClass();
            dr4 dr4Var = new dr4();
            dr4Var.s = jk7.n("audio/raw");
            dr4Var.M = ffmpegAudioDecoder.x;
            dr4Var.O = ffmpegAudioDecoder.y;
            dr4Var.P = ffmpegAudioDecoder.t;
            dr4 a = new er4(dr4Var).a();
            a.Q = this.P;
            a.R = this.Q;
            er4 er4Var = this.O;
            a.l = er4Var.m;
            a.a = er4Var.a;
            a.b = er4Var.b;
            a.c = ks5.q(er4Var.c);
            er4 er4Var2 = this.O;
            a.d = er4Var2.d;
            a.e = er4Var2.e;
            a.f = er4Var2.f;
            er4 er4Var3 = new er4(a);
            v40 v40Var = this.L;
            hea heaVar = new hea(er4Var3);
            heaVar.b = null;
            heaVar.c = this.G;
            heaVar.d = this.H;
            ((jc3) v40Var).c(heaVar.h());
            this.Z = false;
        }
        v40 v40Var2 = this.L;
        SimpleDecoderOutputBuffer simpleDecoderOutputBuffer2 = this.U;
        if (!((jc3) v40Var2).m(simpleDecoderOutputBuffer2.timeUs, 1, simpleDecoderOutputBuffer2.b)) {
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
            sb3 sb3Var = this.T;
            if (sb3Var == null) {
                sb3Var = (sb3) ffmpegAudioDecoder.d();
                this.T = sb3Var;
            }
            if (this.X == 1) {
                sb3Var.setFlags(4);
                FfmpegAudioDecoder ffmpegAudioDecoder2 = this.S;
                sb3 sb3Var2 = this.T;
                ffmpegAudioDecoder2.getClass();
                ffmpegAudioDecoder2.e(sb3Var2);
                this.T = null;
                this.X = (byte) 2;
                return false;
            }
            em4 em4Var = this.c;
            em4Var.i();
            int A = A(em4Var, this.T, 0);
            if (A == -5) {
                O(em4Var);
                return true;
            }
            if (A == -4) {
                if (this.T.isEndOfStream()) {
                    this.c0 = true;
                    this.l0 = this.k0;
                    FfmpegAudioDecoder ffmpegAudioDecoder3 = this.S;
                    sb3 sb3Var3 = this.T;
                    ffmpegAudioDecoder3.getClass();
                    ffmpegAudioDecoder3.e(sb3Var3);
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
                this.T.e();
                sb3 sb3Var4 = this.T;
                sb3Var4.a = this.O;
                FfmpegAudioDecoder ffmpegAudioDecoder4 = this.S;
                ffmpegAudioDecoder4.getClass();
                ffmpegAudioDecoder4.e(sb3Var4);
                this.Y = true;
                this.N.c++;
                this.T = null;
                return true;
            }
            if (A != -3) {
                knb.c();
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
        bj2 bj2Var = this.K;
        if (this.S == null) {
            lt3 lt3Var = this.W;
            zt2.C(this.V, lt3Var);
            this.V = lt3Var;
            if (lt3Var != null && lt3Var.h() == null && this.V.g() == null) {
                return;
            }
            byte b = 0;
            try {
                if (this.q0 == null) {
                    this.q0 = new f50(new Handler(Looper.myLooper()), (byte) 0);
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                Trace.beginSection("createAudioDecoder");
                nb3 K = K(this.O);
                this.S = (FfmpegAudioDecoder) K;
                ((ora) K).a(this.x);
                this.S.p(this, this.q0);
                Trace.endSection();
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                String name = this.S.getName();
                long j = elapsedRealtime2 - elapsedRealtime;
                Handler handler = (Handler) bj2Var.b;
                if (handler != null) {
                    handler.post(new l40((Object) bj2Var, (Object) name, elapsedRealtime2, j, (byte) 0));
                }
                this.N.a++;
            } catch (OutOfMemoryError e) {
                throw e(e, this.O, false, 4001);
            } catch (qb3 e2) {
                amd.d("DecoderAudioRenderer", "Audio codec error", e2);
                Handler handler2 = (Handler) bj2Var.b;
                if (handler2 != null) {
                    handler2.post(new h40(bj2Var, e2, b));
                }
                throw e(e2, this.O, false, 4001);
            }
        }
    }

    public final void O(em4 em4Var) {
        er4 er4Var = (er4) em4Var.c;
        er4Var.getClass();
        lt3 lt3Var = (lt3) em4Var.b;
        zt2.C(this.W, lt3Var);
        this.W = lt3Var;
        er4 er4Var2 = this.O;
        this.O = er4Var;
        this.P = er4Var.R;
        this.Q = er4Var.S;
        FfmpegAudioDecoder ffmpegAudioDecoder = this.S;
        byte b = 13;
        bj2 bj2Var = this.K;
        if (ffmpegAudioDecoder == null) {
            N();
            er4 er4Var3 = this.O;
            Handler handler = (Handler) bj2Var.b;
            if (handler != null) {
                handler.post(new bw6(bj2Var, er4Var3, (Object) null, b));
                return;
            }
            return;
        }
        wb3 wb3Var = lt3Var != this.V ? new wb3(ffmpegAudioDecoder.getName(), er4Var2, er4Var, 0, 128) : new wb3(ffmpegAudioDecoder.getName(), er4Var2, er4Var, 0, 1);
        if (wb3Var.d == 0) {
            if (this.Y) {
                this.X = (byte) 1;
            } else {
                P();
                N();
                this.Z = true;
            }
        }
        er4 er4Var4 = this.O;
        Handler handler2 = (Handler) bj2Var.b;
        if (handler2 != null) {
            handler2.post(new bw6(bj2Var, er4Var4, wb3Var, b));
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
            bj2 bj2Var = this.K;
            Handler handler = (Handler) bj2Var.b;
            if (handler != null) {
                handler.post(new x30(bj2Var, name, b));
            }
            this.S = null;
        }
        zt2.C(this.V, null);
        this.V = null;
    }

    public final void Q(long j) {
        this.e0 = j;
        if (j != -9223372036854775807L) {
            ((jc3) this.L).J = j;
        }
    }

    public final void R() {
        n();
        long h = ((jc3) this.L).h();
        if (h != Long.MIN_VALUE) {
            if (!this.b0) {
                h = Math.max(this.a0, h);
            }
            this.a0 = h;
            this.b0 = false;
        }
    }

    @Override // mb3
    public final void a() {
        y84 y84Var = this.p0;
        if (y84Var != null) {
            y84Var.a();
        }
    }

    @Override // mb3
    public final void b() {
        y84 y84Var = this.p0;
        if (y84Var != null) {
            y84Var.a();
        }
    }

    @Override // hq6
    public final void c(uk8 uk8Var) {
        ((jc3) this.L).C(uk8Var);
    }

    @Override // th0, rl8
    public final void d(int i, Object obj) {
        v40 v40Var = this.L;
        if (i == 2) {
            float floatValue = ((Float) obj).floatValue();
            jc3 jc3Var = (jc3) v40Var;
            if (jc3Var.K != floatValue) {
                jc3Var.K = floatValue;
                if (jc3Var.p()) {
                    jc3Var.t.a.setVolume(jc3Var.K);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            o00 o00Var = (o00) obj;
            jc3 jc3Var2 = (jc3) v40Var;
            if (jc3Var2.u.equals(o00Var)) {
                return;
            }
            jc3Var2.u = o00Var;
            if (jc3Var2.Y) {
                return;
            }
            jc3Var2.v();
            return;
        }
        if (i == 6) {
            ((jc3) v40Var).A((tb0) obj);
            return;
        }
        if (i == 19) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            jc3 jc3Var3 = (jc3) v40Var;
            jc3Var3.getClass();
            if (intValue == 0 || intValue == -1) {
                intValue = -1;
            }
            if (jc3Var3.X != intValue) {
                jc3Var3.X = intValue;
                jc3Var3.v();
                return;
            }
            return;
        }
        if (i == 20) {
            obj.getClass();
            ((jc3) v40Var).y((r10) obj);
            return;
        }
        switch (i) {
            case 9:
                jc3 jc3Var4 = (jc3) v40Var;
                jc3Var4.y = ((Boolean) obj).booleanValue();
                ic3 ic3Var = new ic3(jc3Var4.E() ? uk8.d : jc3Var4.x, -9223372036854775807L, -9223372036854775807L);
                if (!jc3Var4.p()) {
                    jc3Var4.w = ic3Var;
                    break;
                } else {
                    jc3Var4.v = ic3Var;
                    break;
                }
            case 10:
                ((jc3) v40Var).z(((Integer) obj).intValue());
                break;
            case 11:
                this.p0 = (y84) obj;
                break;
            case 12:
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                jc3 jc3Var5 = (jc3) v40Var;
                jc3Var5.W = audioDeviceInfo;
                i50 i50Var = jc3Var5.t;
                if (i50Var != null) {
                    i50Var.a.setPreferredDevice(audioDeviceInfo);
                    break;
                }
                break;
        }
    }

    @Override // th0
    public final long g(long j, long j2) {
        jc3 jc3Var = (jc3) this.L;
        boolean z = jc3Var.n() && this.m0 != -9223372036854775807L;
        if (this.j0) {
            long g = jc3Var.g();
            if (this.i0 && z && g != -9223372036854775807L) {
                return Math.max(10000L, (long) ((Math.min(g, this.m0 - j) / (i() != null ? i().a : 1.0f)) / 2.0f));
            }
        } else if (z || this.d0) {
            return 1000000L;
        }
        return 10000L;
    }

    @Override // hq6
    public final uk8 i() {
        return ((jc3) this.L).x;
    }

    @Override // hq6
    public final long j() {
        if (this.n == 2) {
            R();
        }
        return this.a0;
    }

    @Override // hq6
    public final boolean k() {
        boolean z = this.h0;
        this.h0 = false;
        return z;
    }

    @Override // th0
    public final String l() {
        return "FfmpegAudioRenderer";
    }

    @Override // th0
    public final boolean n() {
        if (!this.d0) {
            return false;
        }
        jc3 jc3Var = (jc3) this.L;
        if (jc3Var.p()) {
            return jc3Var.O && !jc3Var.n();
        }
        return true;
    }

    @Override // th0
    public final boolean o() {
        if (((jc3) this.L).n()) {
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

    @Override // th0
    public final void q() {
        bj2 bj2Var = this.K;
        this.O = null;
        this.Z = true;
        Q(-9223372036854775807L);
        this.h0 = false;
        this.i0 = false;
        this.m0 = -9223372036854775807L;
        try {
            zt2.C(this.W, null);
            this.W = null;
            P();
            ((jc3) this.L).w();
        } finally {
            bj2Var.t(this.N);
        }
    }

    @Override // th0
    public final void r(boolean z, boolean z2) {
        pb3 pb3Var = new pb3();
        this.N = pb3Var;
        bj2 bj2Var = this.K;
        Handler handler = (Handler) bj2Var.b;
        byte b = 1;
        if (handler != null) {
            handler.post(new i40(bj2Var, pb3Var, b));
        }
        ag9 ag9Var = this.d;
        ag9Var.getClass();
        boolean z3 = ag9Var.b;
        v40 v40Var = this.L;
        if (z3) {
            jc3 jc3Var = (jc3) v40Var;
            v2f.p(jc3Var.S);
            if (!jc3Var.Y) {
                jc3Var.Y = true;
                jc3Var.v();
            }
        } else {
            jc3 jc3Var2 = (jc3) v40Var;
            if (jc3Var2.Y) {
                jc3Var2.Y = false;
                jc3Var2.v();
            }
        }
        ol8 ol8Var = this.f;
        ol8Var.getClass();
        jc3 jc3Var3 = (jc3) v40Var;
        jc3Var3.m = ol8Var;
        rmb rmbVar = this.h;
        rmbVar.getClass();
        ((k50) jc3Var3.r).f = rmbVar;
        jc3Var3.n = new if9(this, (byte) 24);
    }

    @Override // th0
    public final void s(long j, boolean z, boolean z2) {
        ((jc3) this.L).f();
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

    @Override // th0
    public final void w() {
        ((jc3) this.L).r();
        this.j0 = true;
    }

    @Override // th0
    public final void x() {
        R();
        ((jc3) this.L).q();
        this.j0 = false;
        this.i0 = false;
        this.n0 = -9223372036854775807L;
        this.o0 = false;
    }

    @Override // th0
    public final void y(er4[] er4VarArr, long j, long j2, t37 t37Var) {
        this.R = false;
        if (this.e0 == -9223372036854775807L) {
            Q(j2);
            return;
        }
        int i = this.g0;
        long[] jArr = this.f0;
        if (i == jArr.length) {
            amd.f("DecoderAudioRenderer", "Too many stream changes, so dropping offset: " + jArr[this.g0 - 1]);
        } else {
            this.g0 = i + 1;
        }
        jArr[this.g0 - 1] = j2;
    }

    @Override // th0
    public final hq6 h() {
        return this;
    }
}
