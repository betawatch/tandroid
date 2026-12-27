package androidx.media3.decoder.ffmpeg;

import android.media.AudioDeviceInfo;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class FfmpegAudioRenderer extends nj0 implements mz6, me3 {
    public final ea7 N;
    public final p60 O;
    public final se3 P;
    public pe3 Q;
    public bx4 R;
    public int S;
    public int T;
    public boolean U;
    public FfmpegAudioDecoder V;
    public se3 W;
    public SimpleDecoderOutputBuffer X;
    public yx3 Y;
    public yx3 Z;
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
    public wd4 s0;
    public z60 t0;

    public FfmpegAudioRenderer(Handler handler, f60 f60Var, p60 p60Var) {
        super(1);
        this.N = new ea7(handler, f60Var);
        this.O = p60Var;
        this.P = new se3(0, 0);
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

    @Override // nj0
    public final void B(long j, long j2) {
        if (this.g0) {
            try {
                ((nf3) this.O).t();
                this.p0 = this.o0;
                return;
            } catch (o60 e) {
                throw e(e, e.c, e.b, 5002);
            }
        }
        byte b = 0;
        if (this.R == null) {
            si4 si4Var = this.c;
            si4Var.k();
            this.P.clear();
            int A = A(si4Var, this.P, 2);
            if (A != -5) {
                if (A == -4) {
                    v2h.q(this.P.isEndOfStream());
                    this.f0 = true;
                    try {
                        this.g0 = true;
                        ((nf3) this.O).t();
                        this.p0 = this.o0;
                        return;
                    } catch (o60 e2) {
                        throw e(e2, null, false, 5002);
                    }
                }
                return;
            }
            O(si4Var);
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
            } catch (k60 e3) {
                throw e(e3, e3.a, false, 5001);
            } catch (l60 e4) {
                throw e(e4, e4.b, e4.a, 5001);
            } catch (o60 e5) {
                throw e(e5, e5.c, e5.b, 5002);
            } catch (qe3 e6) {
                flf.e("DecoderAudioRenderer", "Audio codec error", e6);
                ea7 ea7Var = this.N;
                Handler handler = (Handler) ea7Var.b;
                if (handler != null) {
                    handler.post(new a60(ea7Var, e6, b));
                }
                throw e(e6, this.R, false, 4003);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
    
        if (((nf3) r6).j(ufe.I(4, r2, r1)) != 0) goto L15;
     */
    @Override // nj0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int G(bx4 bx4Var) {
        int i;
        String str = bx4Var.t;
        int i2 = bx4Var.P;
        int i3 = bx4Var.N;
        if (!ht7.i(str)) {
            return dd9.b(0, 0, 0, 0);
        }
        String str2 = bx4Var.t;
        str2.getClass();
        String str3 = FfmpegLibrary.a;
        if (ht7.i(str2)) {
            if (FfmpegLibrary.d(str2)) {
                bx4 I = ufe.I(2, i3, i2);
                p60 p60Var = this.O;
                i = 4;
                if (((nf3) p60Var).j(I) == 0) {
                }
                if (bx4Var.X != 0) {
                    i = 2;
                }
            }
            i = 1;
        } else {
            i = 0;
        }
        return i <= 2 ? dd9.b(i, 0, 0, 0) : i | q28.x2;
    }

    @Override // nj0
    public final int H() {
        return 8;
    }

    public final ne3 K(bx4 bx4Var) {
        Trace.beginSection("createFfmpegAudioDecoder");
        int i = bx4Var.u;
        int i2 = bx4Var.P;
        int i3 = bx4Var.N;
        if (i == -1) {
            i = 5760;
        }
        bx4 I = ufe.I(2, i3, i2);
        p60 p60Var = this.O;
        boolean z = true;
        if (((nf3) p60Var).j(I) != 0) {
            z = ((nf3) p60Var).j(ufe.I(4, i3, i2)) != 2 ? false : true ^ "audio/ac3".equals(bx4Var.t);
        }
        FfmpegAudioDecoder ffmpegAudioDecoder = new FfmpegAudioDecoder(i, bx4Var, z);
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
                ((nf3) this.O).G = true;
            }
            if (simpleDecoderOutputBuffer.isFirstSample()) {
                long[] jArr = this.i0;
                ((nf3) this.O).G = true;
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
                ((nf3) this.O).t();
                this.p0 = this.o0;
                return false;
            } catch (o60 e) {
                throw e(e, e.c, e.b, 5002);
            }
        }
        this.p0 = -9223372036854775807L;
        if (this.c0) {
            FfmpegAudioDecoder ffmpegAudioDecoder = this.V;
            ffmpegAudioDecoder.getClass();
            ax4 ax4Var = new ax4();
            ax4Var.s = ht7.n("audio/raw");
            ax4Var.M = ffmpegAudioDecoder.x;
            ax4Var.O = ffmpegAudioDecoder.y;
            ax4Var.P = ffmpegAudioDecoder.t;
            ax4 a = new bx4(ax4Var).a();
            a.Q = this.S;
            a.R = this.T;
            bx4 bx4Var = this.R;
            a.l = bx4Var.m;
            a.a = bx4Var.a;
            a.b = bx4Var.b;
            a.c = r06.q(bx4Var.c);
            bx4 bx4Var2 = this.R;
            a.d = bx4Var2.d;
            a.e = bx4Var2.e;
            a.f = bx4Var2.f;
            bx4 bx4Var3 = new bx4(a);
            p60 p60Var = this.O;
            jqa jqaVar = new jqa(bx4Var3);
            jqaVar.c = null;
            jqaVar.d = this.J;
            jqaVar.e = this.K;
            ((nf3) p60Var).c(jqaVar.e());
            this.c0 = false;
        }
        p60 p60Var2 = this.O;
        SimpleDecoderOutputBuffer simpleDecoderOutputBuffer2 = this.X;
        if (!((nf3) p60Var2).m(simpleDecoderOutputBuffer2.timeUs, 1, simpleDecoderOutputBuffer2.b)) {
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
            se3 se3Var = this.W;
            if (se3Var == null) {
                se3Var = (se3) ffmpegAudioDecoder.d();
                this.W = se3Var;
            }
            if (this.a0 == 1) {
                se3Var.setFlags(4);
                FfmpegAudioDecoder ffmpegAudioDecoder2 = this.V;
                se3 se3Var2 = this.W;
                ffmpegAudioDecoder2.getClass();
                ffmpegAudioDecoder2.e(se3Var2);
                this.W = null;
                this.a0 = (byte) 2;
                return false;
            }
            si4 si4Var = this.c;
            si4Var.k();
            int A = A(si4Var, this.W, 0);
            if (A == -5) {
                O(si4Var);
                return true;
            }
            if (A == -4) {
                if (this.W.isEndOfStream()) {
                    this.f0 = true;
                    this.o0 = this.n0;
                    FfmpegAudioDecoder ffmpegAudioDecoder3 = this.V;
                    se3 se3Var3 = this.W;
                    ffmpegAudioDecoder3.getClass();
                    ffmpegAudioDecoder3.e(se3Var3);
                    this.W = null;
                    return false;
                }
                if (!this.U) {
                    this.U = true;
                    this.W.addFlag(TLObject.FLAG_27);
                }
                this.n0 = this.W.e;
                if (j() || this.W.isLastSample()) {
                    this.o0 = this.n0;
                }
                this.W.c();
                se3 se3Var4 = this.W;
                se3Var4.a = this.R;
                FfmpegAudioDecoder ffmpegAudioDecoder4 = this.V;
                ffmpegAudioDecoder4.getClass();
                ffmpegAudioDecoder4.e(se3Var4);
                this.b0 = true;
                this.Q.c++;
                this.W = null;
                return true;
            }
            if (A != -3) {
                ujd.a();
                return false;
            }
            if (j()) {
                this.o0 = this.n0;
                return false;
            }
        }
        return false;
    }

    public final void N() {
        ea7 ea7Var = this.N;
        if (this.V == null) {
            yx3 yx3Var = this.Z;
            rw2.D(this.Y, yx3Var);
            this.Y = yx3Var;
            if (yx3Var != null && yx3Var.h() == null && this.Y.g() == null) {
                return;
            }
            byte b = 0;
            try {
                if (this.t0 == null) {
                    this.t0 = new z60(new Handler(Looper.myLooper()), (byte) 0);
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                Trace.beginSection("createAudioDecoder");
                ne3 K = K(this.R);
                this.V = (FfmpegAudioDecoder) K;
                ((d4b) K).a(this.x);
                this.V.p(this, this.t0);
                Trace.endSection();
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                String name = this.V.getName();
                long j = elapsedRealtime2 - elapsedRealtime;
                Handler handler = (Handler) ea7Var.b;
                if (handler != null) {
                    handler.post(new e60((Object) ea7Var, (Object) name, elapsedRealtime2, j, (byte) 0));
                }
                this.Q.a++;
            } catch (OutOfMemoryError e) {
                throw e(e, this.R, false, 4001);
            } catch (qe3 e2) {
                flf.e("DecoderAudioRenderer", "Audio codec error", e2);
                Handler handler2 = (Handler) ea7Var.b;
                if (handler2 != null) {
                    handler2.post(new a60(ea7Var, e2, b));
                }
                throw e(e2, this.R, false, 4001);
            }
        }
    }

    public final void O(si4 si4Var) {
        bx4 bx4Var = (bx4) si4Var.c;
        bx4Var.getClass();
        yx3 yx3Var = (yx3) si4Var.b;
        rw2.D(this.Z, yx3Var);
        this.Z = yx3Var;
        bx4 bx4Var2 = this.R;
        this.R = bx4Var;
        this.S = bx4Var.R;
        this.T = bx4Var.S;
        FfmpegAudioDecoder ffmpegAudioDecoder = this.V;
        ea7 ea7Var = this.N;
        if (ffmpegAudioDecoder == null) {
            N();
            bx4 bx4Var3 = this.R;
            Handler handler = (Handler) ea7Var.b;
            if (handler != null) {
                handler.post(new t47(ea7Var, bx4Var3, (Object) null, (byte) 12));
                return;
            }
            return;
        }
        we3 we3Var = yx3Var != this.Y ? new we3(ffmpegAudioDecoder.getName(), bx4Var2, bx4Var, 0, 128) : new we3(ffmpegAudioDecoder.getName(), bx4Var2, bx4Var, 0, 1);
        if (we3Var.d == 0) {
            if (this.b0) {
                this.a0 = (byte) 1;
            } else {
                P();
                N();
                this.c0 = true;
            }
        }
        bx4 bx4Var4 = this.R;
        Handler handler2 = (Handler) ea7Var.b;
        if (handler2 != null) {
            handler2.post(new t47(ea7Var, bx4Var4, we3Var, (byte) 12));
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
            ea7 ea7Var = this.N;
            Handler handler = (Handler) ea7Var.b;
            if (handler != null) {
                handler.post(new y20(ea7Var, name, (byte) 3));
            }
            this.V = null;
        }
        rw2.D(this.Y, null);
        this.Y = null;
    }

    public final void Q(long j) {
        this.h0 = j;
        if (j != -9223372036854775807L) {
            ((nf3) this.O).J = j;
        }
    }

    public final void R() {
        l();
        long h = ((nf3) this.O).h();
        if (h != Long.MIN_VALUE) {
            if (!this.e0) {
                h = Math.max(this.d0, h);
            }
            this.d0 = h;
            this.e0 = false;
        }
    }

    @Override // mz6
    public final void a(jv8 jv8Var) {
        ((nf3) this.O).C(jv8Var);
    }

    @Override // me3
    public final void b() {
        wd4 wd4Var = this.s0;
        if (wd4Var != null) {
            wd4Var.a();
        }
    }

    @Override // me3
    public final void c() {
        wd4 wd4Var = this.s0;
        if (wd4Var != null) {
            wd4Var.a();
        }
    }

    @Override // nj0, hw8
    public final void d(int i, Object obj) {
        p60 p60Var = this.O;
        if (i == 2) {
            float floatValue = ((Float) obj).floatValue();
            nf3 nf3Var = (nf3) p60Var;
            if (nf3Var.K != floatValue) {
                nf3Var.K = floatValue;
                if (nf3Var.p()) {
                    nf3Var.t.a.setVolume(nf3Var.K);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            c20 c20Var = (c20) obj;
            nf3 nf3Var2 = (nf3) p60Var;
            if (nf3Var2.u.equals(c20Var)) {
                return;
            }
            nf3Var2.u = c20Var;
            if (nf3Var2.Y) {
                return;
            }
            nf3Var2.v();
            return;
        }
        if (i == 6) {
            ((nf3) p60Var).A((nd0) obj);
            return;
        }
        if (i == 19) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            nf3 nf3Var3 = (nf3) p60Var;
            nf3Var3.getClass();
            if (intValue == 0 || intValue == -1) {
                intValue = -1;
            }
            if (nf3Var3.X != intValue) {
                nf3Var3.X = intValue;
                nf3Var3.v();
                return;
            }
            return;
        }
        if (i == 20) {
            obj.getClass();
            ((nf3) p60Var).y((j30) obj);
            return;
        }
        switch (i) {
            case 9:
                nf3 nf3Var4 = (nf3) p60Var;
                nf3Var4.y = ((Boolean) obj).booleanValue();
                mf3 mf3Var = new mf3(nf3Var4.E() ? jv8.d : nf3Var4.x, -9223372036854775807L, -9223372036854775807L);
                if (!nf3Var4.p()) {
                    nf3Var4.w = mf3Var;
                    break;
                } else {
                    nf3Var4.v = mf3Var;
                    break;
                }
            case 10:
                ((nf3) p60Var).z(((Integer) obj).intValue());
                break;
            case 11:
                this.s0 = (wd4) obj;
                break;
            case 12:
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                nf3 nf3Var5 = (nf3) p60Var;
                nf3Var5.W = audioDeviceInfo;
                c70 c70Var = nf3Var5.t;
                if (c70Var != null) {
                    c70Var.a.setPreferredDevice(audioDeviceInfo);
                    break;
                }
                break;
        }
    }

    @Override // nj0
    public final long g(long j, long j2) {
        nf3 nf3Var = (nf3) this.O;
        boolean z = nf3Var.n() && this.p0 != -9223372036854775807L;
        if (this.m0) {
            long g = nf3Var.g();
            if (this.l0 && z && g != -9223372036854775807L) {
                return Math.max(10000L, (long) ((Math.min(g, this.p0 - j) / (k() != null ? k().a : 1.0f)) / 2.0f));
            }
        } else if (z || this.g0) {
            return 1000000L;
        }
        return 10000L;
    }

    @Override // mz6
    public final jv8 k() {
        return ((nf3) this.O).x;
    }

    @Override // nj0
    public final boolean l() {
        if (!this.g0) {
            return false;
        }
        nf3 nf3Var = (nf3) this.O;
        if (nf3Var.p()) {
            return nf3Var.O && !nf3Var.n();
        }
        return true;
    }

    @Override // nj0
    public final boolean m() {
        if (((nf3) this.O).n()) {
            this.q0 = -9223372036854775807L;
            this.r0 = true;
            return true;
        }
        if (!this.r0 || !this.m0 || !n() || j()) {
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

    @Override // mz6
    public final long o() {
        if (this.n == 2) {
            R();
        }
        return this.d0;
    }

    @Override // nj0
    public final void p() {
        ea7 ea7Var = this.N;
        this.R = null;
        this.c0 = true;
        Q(-9223372036854775807L);
        this.k0 = false;
        this.l0 = false;
        this.p0 = -9223372036854775807L;
        try {
            rw2.D(this.Z, null);
            this.Z = null;
            P();
            ((nf3) this.O).w();
        } finally {
            ea7Var.f(this.Q);
        }
    }

    @Override // mz6
    public final boolean q() {
        boolean z = this.k0;
        this.k0 = false;
        return z;
    }

    @Override // nj0
    public final void r(boolean z, boolean z2) {
        pe3 pe3Var = new pe3();
        this.Q = pe3Var;
        ea7 ea7Var = this.N;
        Handler handler = (Handler) ea7Var.b;
        byte b = 1;
        if (handler != null) {
            handler.post(new b60(ea7Var, pe3Var, b));
        }
        br9 br9Var = this.d;
        br9Var.getClass();
        boolean z3 = br9Var.b;
        p60 p60Var = this.O;
        if (z3) {
            nf3 nf3Var = (nf3) p60Var;
            v2h.q(nf3Var.S);
            if (!nf3Var.Y) {
                nf3Var.Y = true;
                nf3Var.v();
            }
        } else {
            nf3 nf3Var2 = (nf3) p60Var;
            if (nf3Var2.Y) {
                nf3Var2.Y = false;
                nf3Var2.v();
            }
        }
        ew8 ew8Var = this.f;
        ew8Var.getClass();
        nf3 nf3Var3 = (nf3) p60Var;
        nf3Var3.m = ew8Var;
        rzb rzbVar = this.h;
        rzbVar.getClass();
        ((e70) nf3Var3.r).f = rzbVar;
        nf3Var3.n = new jb5(this);
    }

    @Override // nj0
    public final void s(long j, boolean z, boolean z2) {
        ((nf3) this.O).f();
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

    @Override // nj0
    public final void w() {
        ((nf3) this.O).r();
        this.m0 = true;
    }

    @Override // nj0
    public final void x() {
        R();
        ((nf3) this.O).q();
        this.m0 = false;
        this.l0 = false;
        this.q0 = -9223372036854775807L;
        this.r0 = false;
    }

    @Override // nj0
    public final void y(bx4[] bx4VarArr, long j, long j2, jc7 jc7Var) {
        this.U = false;
        if (this.h0 == -9223372036854775807L) {
            Q(j2);
            return;
        }
        int i = this.j0;
        long[] jArr = this.i0;
        if (i == jArr.length) {
            flf.g("DecoderAudioRenderer", "Too many stream changes, so dropping offset: " + jArr[this.j0 - 1]);
        } else {
            this.j0 = i + 1;
        }
        jArr[this.j0 - 1] = j2;
    }

    @Override // nj0
    public final mz6 h() {
        return this;
    }
}
