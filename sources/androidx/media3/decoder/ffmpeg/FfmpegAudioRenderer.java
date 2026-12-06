package androidx.media3.decoder.ffmpeg;

import android.media.AudioDeviceInfo;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class FfmpegAudioRenderer extends yh0 implements yq6, qb3 {
    public final fj2 K;
    public final a50 L;
    public final wb3 M;
    public tb3 N;
    public or4 O;
    public int P;
    public int Q;
    public boolean R;
    public FfmpegAudioDecoder S;
    public wb3 T;
    public SimpleDecoderOutputBuffer U;
    public qt3 V;
    public qt3 W;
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
    public b94 p0;
    public k50 q0;

    public FfmpegAudioRenderer(Handler handler, r40 r40Var, a50 a50Var) {
        super(1);
        this.K = new fj2(handler, r40Var);
        this.L = a50Var;
        this.M = new wb3(0, 0);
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

    @Override // yh0
    public final void B(long j, long j2) {
        if (this.d0) {
            try {
                ((nc3) this.L).t();
                this.m0 = this.l0;
                return;
            } catch (z40 e) {
                throw e(e, e.c, e.b, 5002);
            }
        }
        byte b = 0;
        if (this.O == null) {
            xp4 xp4Var = this.c;
            xp4Var.b();
            this.M.clear();
            int A = A(xp4Var, this.M, 2);
            if (A != -5) {
                if (A == -4) {
                    u4f.p(this.M.isEndOfStream());
                    this.c0 = true;
                    try {
                        this.d0 = true;
                        ((nc3) this.L).t();
                        this.m0 = this.l0;
                        return;
                    } catch (z40 e2) {
                        throw e(e2, null, false, 5002);
                    }
                }
                return;
            }
            O(xp4Var);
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
            } catch (ub3 e3) {
                vnd.d("DecoderAudioRenderer", "Audio codec error", e3);
                fj2 fj2Var = this.K;
                Handler handler = (Handler) fj2Var.b;
                if (handler != null) {
                    handler.post(new m40(fj2Var, e3, b));
                }
                throw e(e3, this.O, false, 4003);
            } catch (v40 e4) {
                throw e(e4, e4.a, false, 5001);
            } catch (w40 e5) {
                throw e(e5, e5.b, e5.a, 5001);
            } catch (z40 e6) {
                throw e(e6, e6.c, e6.b, 5002);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
    
        if (((nc3) r6).j(dkc.G(4, r2, r1)) != 0) goto L15;
     */
    @Override // yh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int G(or4 or4Var) {
        int i;
        String str = or4Var.t;
        int i2 = or4Var.P;
        int i3 = or4Var.N;
        if (!al7.i(str)) {
            return ez6.a(0, 0, 0, 0);
        }
        String str2 = or4Var.t;
        str2.getClass();
        String str3 = FfmpegLibrary.a;
        if (al7.i(str2)) {
            if (FfmpegLibrary.d(str2)) {
                or4 G = dkc.G(2, i3, i2);
                a50 a50Var = this.L;
                i = 4;
                if (((nc3) a50Var).j(G) == 0) {
                }
                if (or4Var.X != 0) {
                    i = 2;
                }
            }
            i = 1;
        } else {
            i = 0;
        }
        return i <= 2 ? ez6.a(i, 0, 0, 0) : i | yt7.x2;
    }

    @Override // yh0
    public final int H() {
        return 8;
    }

    public final rb3 K(or4 or4Var) {
        Trace.beginSection("createFfmpegAudioDecoder");
        int i = or4Var.u;
        int i2 = or4Var.P;
        int i3 = or4Var.N;
        if (i == -1) {
            i = 5760;
        }
        or4 G = dkc.G(2, i3, i2);
        a50 a50Var = this.L;
        boolean z = true;
        if (((nc3) a50Var).j(G) != 0) {
            z = ((nc3) a50Var).j(dkc.G(4, i3, i2)) != 2 ? false : true ^ "audio/ac3".equals(or4Var.t);
        }
        FfmpegAudioDecoder ffmpegAudioDecoder = new FfmpegAudioDecoder(i, or4Var, z);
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
                ((nc3) this.L).G = true;
            }
            if (simpleDecoderOutputBuffer.isFirstSample()) {
                long[] jArr = this.f0;
                ((nc3) this.L).G = true;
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
                ((nc3) this.L).t();
                this.m0 = this.l0;
                return false;
            } catch (z40 e) {
                throw e(e, e.c, e.b, 5002);
            }
        }
        this.m0 = -9223372036854775807L;
        if (this.Z) {
            FfmpegAudioDecoder ffmpegAudioDecoder = this.S;
            ffmpegAudioDecoder.getClass();
            nr4 nr4Var = new nr4();
            nr4Var.s = al7.n("audio/raw");
            nr4Var.M = ffmpegAudioDecoder.x;
            nr4Var.O = ffmpegAudioDecoder.y;
            nr4Var.P = ffmpegAudioDecoder.t;
            nr4 a = new or4(nr4Var).a();
            a.Q = this.P;
            a.R = this.Q;
            or4 or4Var = this.O;
            a.l = or4Var.m;
            a.a = or4Var.a;
            a.b = or4Var.b;
            a.c = ys5.q(or4Var.c);
            or4 or4Var2 = this.O;
            a.d = or4Var2.d;
            a.e = or4Var2.e;
            a.f = or4Var2.f;
            or4 or4Var3 = new or4(a);
            a50 a50Var = this.L;
            zfa zfaVar = new zfa(or4Var3);
            zfaVar.b = null;
            zfaVar.c = this.G;
            zfaVar.d = this.H;
            ((nc3) a50Var).c(zfaVar.h());
            this.Z = false;
        }
        a50 a50Var2 = this.L;
        SimpleDecoderOutputBuffer simpleDecoderOutputBuffer2 = this.U;
        if (!((nc3) a50Var2).m(simpleDecoderOutputBuffer2.timeUs, 1, simpleDecoderOutputBuffer2.b)) {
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
            wb3 wb3Var = this.T;
            if (wb3Var == null) {
                wb3Var = (wb3) ffmpegAudioDecoder.d();
                this.T = wb3Var;
            }
            if (this.X == 1) {
                wb3Var.setFlags(4);
                FfmpegAudioDecoder ffmpegAudioDecoder2 = this.S;
                wb3 wb3Var2 = this.T;
                ffmpegAudioDecoder2.getClass();
                ffmpegAudioDecoder2.e(wb3Var2);
                this.T = null;
                this.X = (byte) 2;
                return false;
            }
            xp4 xp4Var = this.c;
            xp4Var.b();
            int A = A(xp4Var, this.T, 0);
            if (A == -5) {
                O(xp4Var);
                return true;
            }
            if (A == -4) {
                if (this.T.isEndOfStream()) {
                    this.c0 = true;
                    this.l0 = this.k0;
                    FfmpegAudioDecoder ffmpegAudioDecoder3 = this.S;
                    wb3 wb3Var3 = this.T;
                    ffmpegAudioDecoder3.getClass();
                    ffmpegAudioDecoder3.e(wb3Var3);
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
                wb3 wb3Var4 = this.T;
                wb3Var4.a = this.O;
                FfmpegAudioDecoder ffmpegAudioDecoder4 = this.S;
                ffmpegAudioDecoder4.getClass();
                ffmpegAudioDecoder4.e(wb3Var4);
                this.Y = true;
                this.N.c++;
                this.T = null;
                return true;
            }
            if (A != -3) {
                fpb.b();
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
        fj2 fj2Var = this.K;
        if (this.S == null) {
            qt3 qt3Var = this.W;
            gu2.C(this.V, qt3Var);
            this.V = qt3Var;
            if (qt3Var != null && qt3Var.h() == null && this.V.g() == null) {
                return;
            }
            byte b = 0;
            try {
                if (this.q0 == null) {
                    this.q0 = new k50(new Handler(Looper.myLooper()), (byte) 0);
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                Trace.beginSection("createAudioDecoder");
                rb3 K = K(this.O);
                this.S = (FfmpegAudioDecoder) K;
                ((nta) K).a(this.x);
                this.S.p(this, this.q0);
                Trace.endSection();
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                String name = this.S.getName();
                long j = elapsedRealtime2 - elapsedRealtime;
                Handler handler = (Handler) fj2Var.b;
                if (handler != null) {
                    handler.post(new q40((Object) fj2Var, (Object) name, elapsedRealtime2, j, (byte) 0));
                }
                this.N.a++;
            } catch (OutOfMemoryError e) {
                throw e(e, this.O, false, 4001);
            } catch (ub3 e2) {
                vnd.d("DecoderAudioRenderer", "Audio codec error", e2);
                Handler handler2 = (Handler) fj2Var.b;
                if (handler2 != null) {
                    handler2.post(new m40(fj2Var, e2, b));
                }
                throw e(e2, this.O, false, 4001);
            }
        }
    }

    public final void O(xp4 xp4Var) {
        or4 or4Var = (or4) xp4Var.c;
        or4Var.getClass();
        qt3 qt3Var = (qt3) xp4Var.b;
        gu2.C(this.W, qt3Var);
        this.W = qt3Var;
        or4 or4Var2 = this.O;
        this.O = or4Var;
        this.P = or4Var.R;
        this.Q = or4Var.S;
        FfmpegAudioDecoder ffmpegAudioDecoder = this.S;
        byte b = 13;
        fj2 fj2Var = this.K;
        if (ffmpegAudioDecoder == null) {
            N();
            or4 or4Var3 = this.O;
            Handler handler = (Handler) fj2Var.b;
            if (handler != null) {
                handler.post(new rw6(fj2Var, or4Var3, (Object) null, b));
                return;
            }
            return;
        }
        ac3 ac3Var = qt3Var != this.V ? new ac3(ffmpegAudioDecoder.getName(), or4Var2, or4Var, 0, 128) : new ac3(ffmpegAudioDecoder.getName(), or4Var2, or4Var, 0, 1);
        if (ac3Var.d == 0) {
            if (this.Y) {
                this.X = (byte) 1;
            } else {
                P();
                N();
                this.Z = true;
            }
        }
        or4 or4Var4 = this.O;
        Handler handler2 = (Handler) fj2Var.b;
        if (handler2 != null) {
            handler2.post(new rw6(fj2Var, or4Var4, ac3Var, b));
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
            fj2 fj2Var = this.K;
            Handler handler = (Handler) fj2Var.b;
            if (handler != null) {
                handler.post(new c40(fj2Var, name, b));
            }
            this.S = null;
        }
        gu2.C(this.V, null);
        this.V = null;
    }

    public final void Q(long j) {
        this.e0 = j;
        if (j != -9223372036854775807L) {
            ((nc3) this.L).J = j;
        }
    }

    public final void R() {
        n();
        long h = ((nc3) this.L).h();
        if (h != Long.MIN_VALUE) {
            if (!this.b0) {
                h = Math.max(this.a0, h);
            }
            this.a0 = h;
            this.b0 = false;
        }
    }

    @Override // qb3
    public final void a() {
        b94 b94Var = this.p0;
        if (b94Var != null) {
            b94Var.a();
        }
    }

    @Override // qb3
    public final void b() {
        b94 b94Var = this.p0;
        if (b94Var != null) {
            b94Var.a();
        }
    }

    @Override // yq6
    public final void c(im8 im8Var) {
        ((nc3) this.L).C(im8Var);
    }

    @Override // yh0, fn8
    public final void d(int i, Object obj) {
        a50 a50Var = this.L;
        if (i == 2) {
            float floatValue = ((Float) obj).floatValue();
            nc3 nc3Var = (nc3) a50Var;
            if (nc3Var.K != floatValue) {
                nc3Var.K = floatValue;
                if (nc3Var.p()) {
                    nc3Var.t.a.setVolume(nc3Var.K);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            t00 t00Var = (t00) obj;
            nc3 nc3Var2 = (nc3) a50Var;
            if (nc3Var2.u.equals(t00Var)) {
                return;
            }
            nc3Var2.u = t00Var;
            if (nc3Var2.Y) {
                return;
            }
            nc3Var2.v();
            return;
        }
        if (i == 6) {
            ((nc3) a50Var).A((yb0) obj);
            return;
        }
        if (i == 19) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            nc3 nc3Var3 = (nc3) a50Var;
            nc3Var3.getClass();
            if (intValue == 0 || intValue == -1) {
                intValue = -1;
            }
            if (nc3Var3.X != intValue) {
                nc3Var3.X = intValue;
                nc3Var3.v();
                return;
            }
            return;
        }
        if (i == 20) {
            obj.getClass();
            ((nc3) a50Var).y((w10) obj);
            return;
        }
        switch (i) {
            case 9:
                nc3 nc3Var4 = (nc3) a50Var;
                nc3Var4.y = ((Boolean) obj).booleanValue();
                mc3 mc3Var = new mc3(nc3Var4.E() ? im8.d : nc3Var4.x, -9223372036854775807L, -9223372036854775807L);
                if (!nc3Var4.p()) {
                    nc3Var4.w = mc3Var;
                    break;
                } else {
                    nc3Var4.v = mc3Var;
                    break;
                }
            case 10:
                ((nc3) a50Var).z(((Integer) obj).intValue());
                break;
            case 11:
                this.p0 = (b94) obj;
                break;
            case 12:
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                nc3 nc3Var5 = (nc3) a50Var;
                nc3Var5.W = audioDeviceInfo;
                n50 n50Var = nc3Var5.t;
                if (n50Var != null) {
                    n50Var.a.setPreferredDevice(audioDeviceInfo);
                    break;
                }
                break;
        }
    }

    @Override // yh0
    public final long g(long j, long j2) {
        nc3 nc3Var = (nc3) this.L;
        boolean z = nc3Var.n() && this.m0 != -9223372036854775807L;
        if (this.j0) {
            long g = nc3Var.g();
            if (this.i0 && z && g != -9223372036854775807L) {
                return Math.max(10000L, (long) ((Math.min(g, this.m0 - j) / (j() != null ? j().a : 1.0f)) / 2.0f));
            }
        } else if (z || this.d0) {
            return 1000000L;
        }
        return 10000L;
    }

    @Override // yh0
    public final String i() {
        return "FfmpegAudioRenderer";
    }

    @Override // yq6
    public final im8 j() {
        return ((nc3) this.L).x;
    }

    @Override // yq6
    public final long k() {
        if (this.n == 2) {
            R();
        }
        return this.a0;
    }

    @Override // yq6
    public final boolean l() {
        boolean z = this.h0;
        this.h0 = false;
        return z;
    }

    @Override // yh0
    public final boolean n() {
        if (!this.d0) {
            return false;
        }
        nc3 nc3Var = (nc3) this.L;
        if (nc3Var.p()) {
            return nc3Var.O && !nc3Var.n();
        }
        return true;
    }

    @Override // yh0
    public final boolean o() {
        if (((nc3) this.L).n()) {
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

    @Override // yh0
    public final void q() {
        fj2 fj2Var = this.K;
        this.O = null;
        this.Z = true;
        Q(-9223372036854775807L);
        this.h0 = false;
        this.i0 = false;
        this.m0 = -9223372036854775807L;
        try {
            gu2.C(this.W, null);
            this.W = null;
            P();
            ((nc3) this.L).w();
        } finally {
            fj2Var.s(this.N);
        }
    }

    @Override // yh0
    public final void r(boolean z, boolean z2) {
        tb3 tb3Var = new tb3();
        this.N = tb3Var;
        fj2 fj2Var = this.K;
        Handler handler = (Handler) fj2Var.b;
        byte b = 1;
        if (handler != null) {
            handler.post(new n40(fj2Var, tb3Var, b));
        }
        qh9 qh9Var = this.d;
        qh9Var.getClass();
        boolean z3 = qh9Var.b;
        a50 a50Var = this.L;
        if (z3) {
            nc3 nc3Var = (nc3) a50Var;
            u4f.p(nc3Var.S);
            if (!nc3Var.Y) {
                nc3Var.Y = true;
                nc3Var.v();
            }
        } else {
            nc3 nc3Var2 = (nc3) a50Var;
            if (nc3Var2.Y) {
                nc3Var2.Y = false;
                nc3Var2.v();
            }
        }
        cn8 cn8Var = this.f;
        cn8Var.getClass();
        nc3 nc3Var3 = (nc3) a50Var;
        nc3Var3.m = cn8Var;
        mob mobVar = this.h;
        mobVar.getClass();
        ((p50) nc3Var3.r).f = mobVar;
        nc3Var3.n = new v35(this, (byte) 22);
    }

    @Override // yh0
    public final void s(long j, boolean z, boolean z2) {
        ((nc3) this.L).f();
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

    @Override // yh0
    public final void w() {
        ((nc3) this.L).r();
        this.j0 = true;
    }

    @Override // yh0
    public final void x() {
        R();
        ((nc3) this.L).q();
        this.j0 = false;
        this.i0 = false;
        this.n0 = -9223372036854775807L;
        this.o0 = false;
    }

    @Override // yh0
    public final void y(or4[] or4VarArr, long j, long j2, j47 j47Var) {
        this.R = false;
        if (this.e0 == -9223372036854775807L) {
            Q(j2);
            return;
        }
        int i = this.g0;
        long[] jArr = this.f0;
        if (i == jArr.length) {
            vnd.f("DecoderAudioRenderer", "Too many stream changes, so dropping offset: " + jArr[this.g0 - 1]);
        } else {
            this.g0 = i + 1;
        }
        jArr[this.g0 - 1] = j2;
    }

    @Override // yh0
    public final yq6 h() {
        return this;
    }
}
