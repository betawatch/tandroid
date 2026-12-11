package androidx.media3.decoder.ffmpeg;

import android.media.AudioDeviceInfo;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class FfmpegAudioRenderer extends ei0 implements cs6, tb3 {
    public final jj2 K;
    public final f50 L;
    public final zb3 M;
    public wb3 N;
    public sr4 O;
    public int P;
    public int Q;
    public boolean R;
    public FfmpegAudioDecoder S;
    public zb3 T;
    public SimpleDecoderOutputBuffer U;
    public st3 V;
    public st3 W;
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
    public e94 p0;
    public p50 q0;

    public FfmpegAudioRenderer(Handler handler, w40 w40Var, f50 f50Var) {
        super(1);
        this.K = new jj2(handler, w40Var);
        this.L = f50Var;
        this.M = new zb3(0, 0);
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

    @Override // ei0
    public final void B(long j, long j2) {
        if (this.d0) {
            try {
                ((qc3) this.L).t();
                this.m0 = this.l0;
                return;
            } catch (e50 e) {
                throw e(e, e.c, e.b, 5002);
            }
        }
        byte b = 0;
        if (this.O == null) {
            bq4 bq4Var = this.c;
            bq4Var.b();
            this.M.clear();
            int A = A(bq4Var, this.M, 2);
            if (A != -5) {
                if (A == -4) {
                    g5f.p(this.M.isEndOfStream());
                    this.c0 = true;
                    try {
                        this.d0 = true;
                        ((qc3) this.L).t();
                        this.m0 = this.l0;
                        return;
                    } catch (e50 e2) {
                        throw e(e2, null, false, 5002);
                    }
                }
                return;
            }
            O(bq4Var);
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
            } catch (a50 e3) {
                throw e(e3, e3.a, false, 5001);
            } catch (b50 e4) {
                throw e(e4, e4.b, e4.a, 5001);
            } catch (e50 e5) {
                throw e(e5, e5.c, e5.b, 5002);
            } catch (xb3 e6) {
                hod.d("DecoderAudioRenderer", "Audio codec error", e6);
                jj2 jj2Var = this.K;
                Handler handler = (Handler) jj2Var.b;
                if (handler != null) {
                    handler.post(new r40(jj2Var, e6, b));
                }
                throw e(e6, this.O, false, 4003);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
    
        if (((qc3) r6).j(nkc.G(4, r2, r1)) != 0) goto L15;
     */
    @Override // ei0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int G(sr4 sr4Var) {
        int i;
        String str = sr4Var.t;
        int i2 = sr4Var.P;
        int i3 = sr4Var.N;
        if (!tl7.i(str)) {
            return xz6.a(0, 0, 0, 0);
        }
        String str2 = sr4Var.t;
        str2.getClass();
        String str3 = FfmpegLibrary.a;
        if (tl7.i(str2)) {
            if (FfmpegLibrary.d(str2)) {
                sr4 G = nkc.G(2, i3, i2);
                f50 f50Var = this.L;
                i = 4;
                if (((qc3) f50Var).j(G) == 0) {
                }
                if (sr4Var.X != 0) {
                    i = 2;
                }
            }
            i = 1;
        } else {
            i = 0;
        }
        return i <= 2 ? xz6.a(i, 0, 0, 0) : i | ru7.x2;
    }

    @Override // ei0
    public final int H() {
        return 8;
    }

    public final ub3 K(sr4 sr4Var) {
        Trace.beginSection("createFfmpegAudioDecoder");
        int i = sr4Var.u;
        int i2 = sr4Var.P;
        int i3 = sr4Var.N;
        if (i == -1) {
            i = 5760;
        }
        sr4 G = nkc.G(2, i3, i2);
        f50 f50Var = this.L;
        boolean z = true;
        if (((qc3) f50Var).j(G) != 0) {
            z = ((qc3) f50Var).j(nkc.G(4, i3, i2)) != 2 ? false : true ^ "audio/ac3".equals(sr4Var.t);
        }
        FfmpegAudioDecoder ffmpegAudioDecoder = new FfmpegAudioDecoder(i, sr4Var, z);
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
                ((qc3) this.L).G = true;
            }
            if (simpleDecoderOutputBuffer.isFirstSample()) {
                long[] jArr = this.f0;
                ((qc3) this.L).G = true;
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
                ((qc3) this.L).t();
                this.m0 = this.l0;
                return false;
            } catch (e50 e) {
                throw e(e, e.c, e.b, 5002);
            }
        }
        this.m0 = -9223372036854775807L;
        if (this.Z) {
            FfmpegAudioDecoder ffmpegAudioDecoder = this.S;
            ffmpegAudioDecoder.getClass();
            rr4 rr4Var = new rr4();
            rr4Var.s = tl7.n("audio/raw");
            rr4Var.M = ffmpegAudioDecoder.x;
            rr4Var.O = ffmpegAudioDecoder.y;
            rr4Var.P = ffmpegAudioDecoder.t;
            rr4 a = new sr4(rr4Var).a();
            a.Q = this.P;
            a.R = this.Q;
            sr4 sr4Var = this.O;
            a.l = sr4Var.m;
            a.a = sr4Var.a;
            a.b = sr4Var.b;
            a.c = bu5.q(sr4Var.c);
            sr4 sr4Var2 = this.O;
            a.d = sr4Var2.d;
            a.e = sr4Var2.e;
            a.f = sr4Var2.f;
            sr4 sr4Var3 = new sr4(a);
            f50 f50Var = this.L;
            mga mgaVar = new mga(sr4Var3);
            mgaVar.c = null;
            mgaVar.d = this.G;
            mgaVar.e = this.H;
            ((qc3) f50Var).c(mgaVar.g());
            this.Z = false;
        }
        f50 f50Var2 = this.L;
        SimpleDecoderOutputBuffer simpleDecoderOutputBuffer2 = this.U;
        if (!((qc3) f50Var2).m(simpleDecoderOutputBuffer2.timeUs, 1, simpleDecoderOutputBuffer2.b)) {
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
            zb3 zb3Var = this.T;
            if (zb3Var == null) {
                zb3Var = (zb3) ffmpegAudioDecoder.d();
                this.T = zb3Var;
            }
            if (this.X == 1) {
                zb3Var.setFlags(4);
                FfmpegAudioDecoder ffmpegAudioDecoder2 = this.S;
                zb3 zb3Var2 = this.T;
                ffmpegAudioDecoder2.getClass();
                ffmpegAudioDecoder2.e(zb3Var2);
                this.T = null;
                this.X = (byte) 2;
                return false;
            }
            bq4 bq4Var = this.c;
            bq4Var.b();
            int A = A(bq4Var, this.T, 0);
            if (A == -5) {
                O(bq4Var);
                return true;
            }
            if (A == -4) {
                if (this.T.isEndOfStream()) {
                    this.c0 = true;
                    this.l0 = this.k0;
                    FfmpegAudioDecoder ffmpegAudioDecoder3 = this.S;
                    zb3 zb3Var3 = this.T;
                    ffmpegAudioDecoder3.getClass();
                    ffmpegAudioDecoder3.e(zb3Var3);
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
                zb3 zb3Var4 = this.T;
                zb3Var4.a = this.O;
                FfmpegAudioDecoder ffmpegAudioDecoder4 = this.S;
                ffmpegAudioDecoder4.getClass();
                ffmpegAudioDecoder4.e(zb3Var4);
                this.Y = true;
                this.N.c++;
                this.T = null;
                return true;
            }
            if (A != -3) {
                xpb.b();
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
        jj2 jj2Var = this.K;
        if (this.S == null) {
            st3 st3Var = this.W;
            ku2.C(this.V, st3Var);
            this.V = st3Var;
            if (st3Var != null && st3Var.h() == null && this.V.g() == null) {
                return;
            }
            byte b = 0;
            try {
                if (this.q0 == null) {
                    this.q0 = new p50(new Handler(Looper.myLooper()), (byte) 0);
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                Trace.beginSection("createAudioDecoder");
                ub3 K = K(this.O);
                this.S = (FfmpegAudioDecoder) K;
                ((eua) K).a(this.x);
                this.S.p(this, this.q0);
                Trace.endSection();
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                String name = this.S.getName();
                long j = elapsedRealtime2 - elapsedRealtime;
                Handler handler = (Handler) jj2Var.b;
                if (handler != null) {
                    handler.post(new v40((Object) jj2Var, (Object) name, elapsedRealtime2, j, (byte) 0));
                }
                this.N.a++;
            } catch (OutOfMemoryError e) {
                throw e(e, this.O, false, 4001);
            } catch (xb3 e2) {
                hod.d("DecoderAudioRenderer", "Audio codec error", e2);
                Handler handler2 = (Handler) jj2Var.b;
                if (handler2 != null) {
                    handler2.post(new r40(jj2Var, e2, b));
                }
                throw e(e2, this.O, false, 4001);
            }
        }
    }

    public final void O(bq4 bq4Var) {
        sr4 sr4Var = (sr4) bq4Var.c;
        sr4Var.getClass();
        st3 st3Var = (st3) bq4Var.b;
        ku2.C(this.W, st3Var);
        this.W = st3Var;
        sr4 sr4Var2 = this.O;
        this.O = sr4Var;
        this.P = sr4Var.R;
        this.Q = sr4Var.S;
        FfmpegAudioDecoder ffmpegAudioDecoder = this.S;
        byte b = 12;
        jj2 jj2Var = this.K;
        if (ffmpegAudioDecoder == null) {
            N();
            sr4 sr4Var3 = this.O;
            Handler handler = (Handler) jj2Var.b;
            if (handler != null) {
                handler.post(new kx6(jj2Var, sr4Var3, (Object) null, b));
                return;
            }
            return;
        }
        dc3 dc3Var = st3Var != this.V ? new dc3(ffmpegAudioDecoder.getName(), sr4Var2, sr4Var, 0, 128) : new dc3(ffmpegAudioDecoder.getName(), sr4Var2, sr4Var, 0, 1);
        if (dc3Var.d == 0) {
            if (this.Y) {
                this.X = (byte) 1;
            } else {
                P();
                N();
                this.Z = true;
            }
        }
        sr4 sr4Var4 = this.O;
        Handler handler2 = (Handler) jj2Var.b;
        if (handler2 != null) {
            handler2.post(new kx6(jj2Var, sr4Var4, dc3Var, b));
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
            this.N.b++;
            ffmpegAudioDecoder.release();
            String name = this.S.getName();
            jj2 jj2Var = this.K;
            Handler handler = (Handler) jj2Var.b;
            if (handler != null) {
                handler.post(new d40(jj2Var, name, (byte) 2));
            }
            this.S = null;
        }
        ku2.C(this.V, null);
        this.V = null;
    }

    public final void Q(long j) {
        this.e0 = j;
        if (j != -9223372036854775807L) {
            ((qc3) this.L).J = j;
        }
    }

    public final void R() {
        n();
        long h = ((qc3) this.L).h();
        if (h != Long.MIN_VALUE) {
            if (!this.b0) {
                h = Math.max(this.a0, h);
            }
            this.a0 = h;
            this.b0 = false;
        }
    }

    @Override // tb3
    public final void a() {
        e94 e94Var = this.p0;
        if (e94Var != null) {
            e94Var.a();
        }
    }

    @Override // tb3
    public final void b() {
        e94 e94Var = this.p0;
        if (e94Var != null) {
            e94Var.a();
        }
    }

    @Override // cs6
    public final void c(fn8 fn8Var) {
        ((qc3) this.L).C(fn8Var);
    }

    @Override // ei0, co8
    public final void d(int i, Object obj) {
        f50 f50Var = this.L;
        if (i == 2) {
            float floatValue = ((Float) obj).floatValue();
            qc3 qc3Var = (qc3) f50Var;
            if (qc3Var.K != floatValue) {
                qc3Var.K = floatValue;
                if (qc3Var.p()) {
                    qc3Var.t.a.setVolume(qc3Var.K);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            x00 x00Var = (x00) obj;
            qc3 qc3Var2 = (qc3) f50Var;
            if (qc3Var2.u.equals(x00Var)) {
                return;
            }
            qc3Var2.u = x00Var;
            if (qc3Var2.Y) {
                return;
            }
            qc3Var2.v();
            return;
        }
        if (i == 6) {
            ((qc3) f50Var).A((dc0) obj);
            return;
        }
        if (i == 19) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            qc3 qc3Var3 = (qc3) f50Var;
            qc3Var3.getClass();
            if (intValue == 0 || intValue == -1) {
                intValue = -1;
            }
            if (qc3Var3.X != intValue) {
                qc3Var3.X = intValue;
                qc3Var3.v();
                return;
            }
            return;
        }
        if (i == 20) {
            obj.getClass();
            ((qc3) f50Var).y((a20) obj);
            return;
        }
        switch (i) {
            case 9:
                qc3 qc3Var4 = (qc3) f50Var;
                qc3Var4.y = ((Boolean) obj).booleanValue();
                pc3 pc3Var = new pc3(qc3Var4.E() ? fn8.d : qc3Var4.x, -9223372036854775807L, -9223372036854775807L);
                if (!qc3Var4.p()) {
                    qc3Var4.w = pc3Var;
                    break;
                } else {
                    qc3Var4.v = pc3Var;
                    break;
                }
            case 10:
                ((qc3) f50Var).z(((Integer) obj).intValue());
                break;
            case 11:
                this.p0 = (e94) obj;
                break;
            case 12:
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                qc3 qc3Var5 = (qc3) f50Var;
                qc3Var5.W = audioDeviceInfo;
                s50 s50Var = qc3Var5.t;
                if (s50Var != null) {
                    s50Var.a.setPreferredDevice(audioDeviceInfo);
                    break;
                }
                break;
        }
    }

    @Override // ei0
    public final long g(long j, long j2) {
        qc3 qc3Var = (qc3) this.L;
        boolean z = qc3Var.n() && this.m0 != -9223372036854775807L;
        if (this.j0) {
            long g = qc3Var.g();
            if (this.i0 && z && g != -9223372036854775807L) {
                return Math.max(10000L, (long) ((Math.min(g, this.m0 - j) / (j() != null ? j().a : 1.0f)) / 2.0f));
            }
        } else if (z || this.d0) {
            return 1000000L;
        }
        return 10000L;
    }

    @Override // ei0
    public final String i() {
        return "FfmpegAudioRenderer";
    }

    @Override // cs6
    public final fn8 j() {
        return ((qc3) this.L).x;
    }

    @Override // cs6
    public final long k() {
        if (this.n == 2) {
            R();
        }
        return this.a0;
    }

    @Override // cs6
    public final boolean l() {
        boolean z = this.h0;
        this.h0 = false;
        return z;
    }

    @Override // ei0
    public final boolean n() {
        if (!this.d0) {
            return false;
        }
        qc3 qc3Var = (qc3) this.L;
        if (qc3Var.p()) {
            return qc3Var.O && !qc3Var.n();
        }
        return true;
    }

    @Override // ei0
    public final boolean o() {
        if (((qc3) this.L).n()) {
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

    @Override // ei0
    public final void q() {
        jj2 jj2Var = this.K;
        this.O = null;
        this.Z = true;
        Q(-9223372036854775807L);
        this.h0 = false;
        this.i0 = false;
        this.m0 = -9223372036854775807L;
        try {
            ku2.C(this.W, null);
            this.W = null;
            P();
            ((qc3) this.L).w();
        } finally {
            jj2Var.s(this.N);
        }
    }

    @Override // ei0
    public final void r(boolean z, boolean z2) {
        wb3 wb3Var = new wb3();
        this.N = wb3Var;
        jj2 jj2Var = this.K;
        Handler handler = (Handler) jj2Var.b;
        byte b = 1;
        if (handler != null) {
            handler.post(new s40(jj2Var, wb3Var, b));
        }
        ki9 ki9Var = this.d;
        ki9Var.getClass();
        boolean z3 = ki9Var.b;
        f50 f50Var = this.L;
        if (z3) {
            qc3 qc3Var = (qc3) f50Var;
            g5f.p(qc3Var.S);
            if (!qc3Var.Y) {
                qc3Var.Y = true;
                qc3Var.v();
            }
        } else {
            qc3 qc3Var2 = (qc3) f50Var;
            if (qc3Var2.Y) {
                qc3Var2.Y = false;
                qc3Var2.v();
            }
        }
        zn8 zn8Var = this.f;
        zn8Var.getClass();
        qc3 qc3Var3 = (qc3) f50Var;
        qc3Var3.m = zn8Var;
        epb epbVar = this.h;
        epbVar.getClass();
        ((u50) qc3Var3.r).f = epbVar;
        qc3Var3.n = new no6(this);
    }

    @Override // ei0
    public final void s(long j, boolean z, boolean z2) {
        ((qc3) this.L).f();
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

    @Override // ei0
    public final void w() {
        ((qc3) this.L).r();
        this.j0 = true;
    }

    @Override // ei0
    public final void x() {
        R();
        ((qc3) this.L).q();
        this.j0 = false;
        this.i0 = false;
        this.n0 = -9223372036854775807L;
        this.o0 = false;
    }

    @Override // ei0
    public final void y(sr4[] sr4VarArr, long j, long j2, b57 b57Var) {
        this.R = false;
        if (this.e0 == -9223372036854775807L) {
            Q(j2);
            return;
        }
        int i = this.g0;
        long[] jArr = this.f0;
        if (i == jArr.length) {
            hod.f("DecoderAudioRenderer", "Too many stream changes, so dropping offset: " + jArr[this.g0 - 1]);
        } else {
            this.g0 = i + 1;
        }
        jArr[this.g0 - 1] = j2;
    }

    @Override // ei0
    public final cs6 h() {
        return this;
    }
}
