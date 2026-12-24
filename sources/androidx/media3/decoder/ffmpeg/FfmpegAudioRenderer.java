package androidx.media3.decoder.ffmpeg;

import android.media.AudioDeviceInfo;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class FfmpegAudioRenderer extends ei0 implements eu6, cc3 {
    public final vj2 K;
    public final g50 L;
    public final ic3 M;
    public fc3 N;
    public is4 O;
    public int P;
    public int Q;
    public boolean R;
    public FfmpegAudioDecoder S;
    public ic3 T;
    public SimpleDecoderOutputBuffer U;
    public ku3 V;
    public ku3 W;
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
    public s94 p0;
    public q50 q0;

    public FfmpegAudioRenderer(Handler handler, x40 x40Var, g50 g50Var) {
        super(1);
        this.K = new vj2(handler, x40Var);
        this.L = g50Var;
        this.M = new ic3(0, 0);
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
                ((zc3) this.L).t();
                this.m0 = this.l0;
                return;
            } catch (f50 e) {
                throw e(e, e.c, e.b, 5002);
            }
        }
        byte b = 0;
        if (this.O == null) {
            fn4 fn4Var = this.c;
            fn4Var.k();
            this.M.clear();
            int A = A(fn4Var, this.M, 2);
            if (A != -5) {
                if (A == -4) {
                    vaf.p(this.M.isEndOfStream());
                    this.c0 = true;
                    try {
                        this.d0 = true;
                        ((zc3) this.L).t();
                        this.m0 = this.l0;
                        return;
                    } catch (f50 e2) {
                        throw e(e2, null, false, 5002);
                    }
                }
                return;
            }
            O(fn4Var);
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
            } catch (b50 e3) {
                throw e(e3, e3.a, false, 5001);
            } catch (c50 e4) {
                throw e(e4, e4.b, e4.a, 5001);
            } catch (f50 e5) {
                throw e(e5, e5.c, e5.b, 5002);
            } catch (gc3 e6) {
                rtd.d("DecoderAudioRenderer", "Audio codec error", e6);
                vj2 vj2Var = this.K;
                Handler handler = (Handler) vj2Var.b;
                if (handler != null) {
                    handler.post(new s40(vj2Var, e6, b));
                }
                throw e(e6, this.O, false, 4003);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
    
        if (((zc3) r6).j(spc.G(4, r2, r1)) != 0) goto L15;
     */
    @Override // ei0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int G(is4 is4Var) {
        int i;
        String str = is4Var.t;
        int i2 = is4Var.P;
        int i3 = is4Var.N;
        if (!yn7.i(str)) {
            return j47.a(0, 0, 0, 0);
        }
        String str2 = is4Var.t;
        str2.getClass();
        String str3 = FfmpegLibrary.a;
        if (yn7.i(str2)) {
            if (FfmpegLibrary.d(str2)) {
                is4 G = spc.G(2, i3, i2);
                g50 g50Var = this.L;
                i = 4;
                if (((zc3) g50Var).j(G) == 0) {
                }
                if (is4Var.X != 0) {
                    i = 2;
                }
            }
            i = 1;
        } else {
            i = 0;
        }
        return i <= 2 ? j47.a(i, 0, 0, 0) : i | xw7.x2;
    }

    @Override // ei0
    public final int H() {
        return 8;
    }

    public final dc3 K(is4 is4Var) {
        Trace.beginSection("createFfmpegAudioDecoder");
        int i = is4Var.u;
        int i2 = is4Var.P;
        int i3 = is4Var.N;
        if (i == -1) {
            i = 5760;
        }
        is4 G = spc.G(2, i3, i2);
        g50 g50Var = this.L;
        boolean z = true;
        if (((zc3) g50Var).j(G) != 0) {
            z = ((zc3) g50Var).j(spc.G(4, i3, i2)) != 2 ? false : true ^ "audio/ac3".equals(is4Var.t);
        }
        FfmpegAudioDecoder ffmpegAudioDecoder = new FfmpegAudioDecoder(i, is4Var, z);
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
                ((zc3) this.L).G = true;
            }
            if (simpleDecoderOutputBuffer.isFirstSample()) {
                long[] jArr = this.f0;
                ((zc3) this.L).G = true;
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
                ((zc3) this.L).t();
                this.m0 = this.l0;
                return false;
            } catch (f50 e) {
                throw e(e, e.c, e.b, 5002);
            }
        }
        this.m0 = -9223372036854775807L;
        if (this.Z) {
            FfmpegAudioDecoder ffmpegAudioDecoder = this.S;
            ffmpegAudioDecoder.getClass();
            hs4 hs4Var = new hs4();
            hs4Var.s = yn7.n("audio/raw");
            hs4Var.M = ffmpegAudioDecoder.x;
            hs4Var.O = ffmpegAudioDecoder.y;
            hs4Var.P = ffmpegAudioDecoder.t;
            hs4 a = new is4(hs4Var).a();
            a.Q = this.P;
            a.R = this.Q;
            is4 is4Var = this.O;
            a.l = is4Var.m;
            a.a = is4Var.a;
            a.b = is4Var.b;
            a.c = lv5.q(is4Var.c);
            is4 is4Var2 = this.O;
            a.d = is4Var2.d;
            a.e = is4Var2.e;
            a.f = is4Var2.f;
            is4 is4Var3 = new is4(a);
            g50 g50Var = this.L;
            yja yjaVar = new yja(is4Var3);
            yjaVar.c = null;
            yjaVar.d = this.G;
            yjaVar.e = this.H;
            ((zc3) g50Var).c(yjaVar.i());
            this.Z = false;
        }
        g50 g50Var2 = this.L;
        SimpleDecoderOutputBuffer simpleDecoderOutputBuffer2 = this.U;
        if (!((zc3) g50Var2).m(simpleDecoderOutputBuffer2.timeUs, 1, simpleDecoderOutputBuffer2.b)) {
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
            ic3 ic3Var = this.T;
            if (ic3Var == null) {
                ic3Var = (ic3) ffmpegAudioDecoder.d();
                this.T = ic3Var;
            }
            if (this.X == 1) {
                ic3Var.setFlags(4);
                FfmpegAudioDecoder ffmpegAudioDecoder2 = this.S;
                ic3 ic3Var2 = this.T;
                ffmpegAudioDecoder2.getClass();
                ffmpegAudioDecoder2.e(ic3Var2);
                this.T = null;
                this.X = (byte) 2;
                return false;
            }
            fn4 fn4Var = this.c;
            fn4Var.k();
            int A = A(fn4Var, this.T, 0);
            if (A == -5) {
                O(fn4Var);
                return true;
            }
            if (A == -4) {
                if (this.T.isEndOfStream()) {
                    this.c0 = true;
                    this.l0 = this.k0;
                    FfmpegAudioDecoder ffmpegAudioDecoder3 = this.S;
                    ic3 ic3Var3 = this.T;
                    ffmpegAudioDecoder3.getClass();
                    ffmpegAudioDecoder3.e(ic3Var3);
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
                ic3 ic3Var4 = this.T;
                ic3Var4.a = this.O;
                FfmpegAudioDecoder ffmpegAudioDecoder4 = this.S;
                ffmpegAudioDecoder4.getClass();
                ffmpegAudioDecoder4.e(ic3Var4);
                this.Y = true;
                this.N.c++;
                this.T = null;
                return true;
            }
            if (A != -3) {
                cub.a();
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
        vj2 vj2Var = this.K;
        if (this.S == null) {
            ku3 ku3Var = this.W;
            xu2.C(this.V, ku3Var);
            this.V = ku3Var;
            if (ku3Var != null && ku3Var.h() == null && this.V.g() == null) {
                return;
            }
            byte b = 0;
            try {
                if (this.q0 == null) {
                    this.q0 = new q50(new Handler(Looper.myLooper()), (byte) 0);
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                Trace.beginSection("createAudioDecoder");
                dc3 K = K(this.O);
                this.S = (FfmpegAudioDecoder) K;
                ((rxa) K).a(this.x);
                this.S.p(this, this.q0);
                Trace.endSection();
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                String name = this.S.getName();
                long j = elapsedRealtime2 - elapsedRealtime;
                Handler handler = (Handler) vj2Var.b;
                if (handler != null) {
                    handler.post(new w40((Object) vj2Var, (Object) name, elapsedRealtime2, j, (byte) 0));
                }
                this.N.a++;
            } catch (gc3 e) {
                rtd.d("DecoderAudioRenderer", "Audio codec error", e);
                Handler handler2 = (Handler) vj2Var.b;
                if (handler2 != null) {
                    handler2.post(new s40(vj2Var, e, b));
                }
                throw e(e, this.O, false, 4001);
            } catch (OutOfMemoryError e2) {
                throw e(e2, this.O, false, 4001);
            }
        }
    }

    public final void O(fn4 fn4Var) {
        is4 is4Var = (is4) fn4Var.c;
        is4Var.getClass();
        ku3 ku3Var = (ku3) fn4Var.b;
        xu2.C(this.W, ku3Var);
        this.W = ku3Var;
        is4 is4Var2 = this.O;
        this.O = is4Var;
        this.P = is4Var.R;
        this.Q = is4Var.S;
        FfmpegAudioDecoder ffmpegAudioDecoder = this.S;
        vj2 vj2Var = this.K;
        if (ffmpegAudioDecoder == null) {
            N();
            is4 is4Var3 = this.O;
            Handler handler = (Handler) vj2Var.b;
            if (handler != null) {
                handler.post(new lz6(vj2Var, is4Var3, (Object) null, (byte) 12));
                return;
            }
            return;
        }
        mc3 mc3Var = ku3Var != this.V ? new mc3(ffmpegAudioDecoder.getName(), is4Var2, is4Var, 0, 128) : new mc3(ffmpegAudioDecoder.getName(), is4Var2, is4Var, 0, 1);
        if (mc3Var.d == 0) {
            if (this.Y) {
                this.X = (byte) 1;
            } else {
                P();
                N();
                this.Z = true;
            }
        }
        is4 is4Var4 = this.O;
        Handler handler2 = (Handler) vj2Var.b;
        if (handler2 != null) {
            handler2.post(new lz6(vj2Var, is4Var4, mc3Var, (byte) 12));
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
            vj2 vj2Var = this.K;
            Handler handler = (Handler) vj2Var.b;
            if (handler != null) {
                handler.post(new d40(vj2Var, name, (byte) 2));
            }
            this.S = null;
        }
        xu2.C(this.V, null);
        this.V = null;
    }

    public final void Q(long j) {
        this.e0 = j;
        if (j != -9223372036854775807L) {
            ((zc3) this.L).J = j;
        }
    }

    public final void R() {
        n();
        long h = ((zc3) this.L).h();
        if (h != Long.MIN_VALUE) {
            if (!this.b0) {
                h = Math.max(this.a0, h);
            }
            this.a0 = h;
            this.b0 = false;
        }
    }

    @Override // cc3
    public final void a() {
        s94 s94Var = this.p0;
        if (s94Var != null) {
            s94Var.a();
        }
    }

    @Override // eu6
    public final void b(bq8 bq8Var) {
        ((zc3) this.L).C(bq8Var);
    }

    @Override // cc3
    public final void c() {
        s94 s94Var = this.p0;
        if (s94Var != null) {
            s94Var.a();
        }
    }

    @Override // ei0, yq8
    public final void d(int i, Object obj) {
        g50 g50Var = this.L;
        if (i == 2) {
            float floatValue = ((Float) obj).floatValue();
            zc3 zc3Var = (zc3) g50Var;
            if (zc3Var.K != floatValue) {
                zc3Var.K = floatValue;
                if (zc3Var.p()) {
                    zc3Var.t.a.setVolume(zc3Var.K);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            z00 z00Var = (z00) obj;
            zc3 zc3Var2 = (zc3) g50Var;
            if (zc3Var2.u.equals(z00Var)) {
                return;
            }
            zc3Var2.u = z00Var;
            if (zc3Var2.Y) {
                return;
            }
            zc3Var2.v();
            return;
        }
        if (i == 6) {
            ((zc3) g50Var).A((ec0) obj);
            return;
        }
        if (i == 19) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            zc3 zc3Var3 = (zc3) g50Var;
            zc3Var3.getClass();
            if (intValue == 0 || intValue == -1) {
                intValue = -1;
            }
            if (zc3Var3.X != intValue) {
                zc3Var3.X = intValue;
                zc3Var3.v();
                return;
            }
            return;
        }
        if (i == 20) {
            obj.getClass();
            ((zc3) g50Var).y((a20) obj);
            return;
        }
        switch (i) {
            case 9:
                zc3 zc3Var4 = (zc3) g50Var;
                zc3Var4.y = ((Boolean) obj).booleanValue();
                yc3 yc3Var = new yc3(zc3Var4.E() ? bq8.d : zc3Var4.x, -9223372036854775807L, -9223372036854775807L);
                if (!zc3Var4.p()) {
                    zc3Var4.w = yc3Var;
                    break;
                } else {
                    zc3Var4.v = yc3Var;
                    break;
                }
            case 10:
                ((zc3) g50Var).z(((Integer) obj).intValue());
                break;
            case 11:
                this.p0 = (s94) obj;
                break;
            case 12:
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                zc3 zc3Var5 = (zc3) g50Var;
                zc3Var5.W = audioDeviceInfo;
                t50 t50Var = zc3Var5.t;
                if (t50Var != null) {
                    t50Var.a.setPreferredDevice(audioDeviceInfo);
                    break;
                }
                break;
        }
    }

    @Override // eu6
    public final bq8 f() {
        return ((zc3) this.L).x;
    }

    @Override // eu6
    public final long g() {
        if (this.n == 2) {
            R();
        }
        return this.a0;
    }

    @Override // eu6
    public final boolean h() {
        boolean z = this.h0;
        this.h0 = false;
        return z;
    }

    @Override // ei0
    public final long j(long j, long j2) {
        zc3 zc3Var = (zc3) this.L;
        boolean z = zc3Var.n() && this.m0 != -9223372036854775807L;
        if (this.j0) {
            long g = zc3Var.g();
            if (this.i0 && z && g != -9223372036854775807L) {
                return Math.max(10000L, (long) ((Math.min(g, this.m0 - j) / (f() != null ? f().a : 1.0f)) / 2.0f));
            }
        } else if (z || this.d0) {
            return 1000000L;
        }
        return 10000L;
    }

    @Override // ei0
    public final String l() {
        return "FfmpegAudioRenderer";
    }

    @Override // ei0
    public final boolean n() {
        if (!this.d0) {
            return false;
        }
        zc3 zc3Var = (zc3) this.L;
        if (zc3Var.p()) {
            return zc3Var.O && !zc3Var.n();
        }
        return true;
    }

    @Override // ei0
    public final boolean o() {
        if (((zc3) this.L).n()) {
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
        vj2 vj2Var = this.K;
        this.O = null;
        this.Z = true;
        Q(-9223372036854775807L);
        this.h0 = false;
        this.i0 = false;
        this.m0 = -9223372036854775807L;
        try {
            xu2.C(this.W, null);
            this.W = null;
            P();
            ((zc3) this.L).w();
        } finally {
            vj2Var.A(this.N);
        }
    }

    @Override // ei0
    public final void r(boolean z, boolean z2) {
        fc3 fc3Var = new fc3();
        this.N = fc3Var;
        vj2 vj2Var = this.K;
        Handler handler = (Handler) vj2Var.b;
        byte b = 1;
        if (handler != null) {
            handler.post(new t40(vj2Var, fc3Var, b));
        }
        nl9 nl9Var = this.d;
        nl9Var.getClass();
        boolean z3 = nl9Var.b;
        g50 g50Var = this.L;
        if (z3) {
            zc3 zc3Var = (zc3) g50Var;
            vaf.p(zc3Var.S);
            if (!zc3Var.Y) {
                zc3Var.Y = true;
                zc3Var.v();
            }
        } else {
            zc3 zc3Var2 = (zc3) g50Var;
            if (zc3Var2.Y) {
                zc3Var2.Y = false;
                zc3Var2.v();
            }
        }
        vq8 vq8Var = this.f;
        vq8Var.getClass();
        zc3 zc3Var3 = (zc3) g50Var;
        zc3Var3.m = vq8Var;
        itb itbVar = this.h;
        itbVar.getClass();
        ((v50) zc3Var3.r).f = itbVar;
        zc3Var3.n = new vx9((Object) this, (byte) 29);
    }

    @Override // ei0
    public final void s(long j, boolean z, boolean z2) {
        ((zc3) this.L).f();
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
        ((zc3) this.L).r();
        this.j0 = true;
    }

    @Override // ei0
    public final void x() {
        R();
        ((zc3) this.L).q();
        this.j0 = false;
        this.i0 = false;
        this.n0 = -9223372036854775807L;
        this.o0 = false;
    }

    @Override // ei0
    public final void y(is4[] is4VarArr, long j, long j2, f77 f77Var) {
        this.R = false;
        if (this.e0 == -9223372036854775807L) {
            Q(j2);
            return;
        }
        int i = this.g0;
        long[] jArr = this.f0;
        if (i == jArr.length) {
            rtd.f("DecoderAudioRenderer", "Too many stream changes, so dropping offset: " + jArr[this.g0 - 1]);
        } else {
            this.g0 = i + 1;
        }
        jArr[this.g0 - 1] = j2;
    }

    @Override // ei0
    public final eu6 k() {
        return this;
    }
}
