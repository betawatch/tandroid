package androidx.media3.decoder.ffmpeg;

import android.media.AudioDeviceInfo;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class FfmpegAudioRenderer extends qj0 implements tz6, te3 {
    public final la7 N;
    public final r60 O;
    public final ze3 P;
    public we3 Q;
    public gx4 R;
    public int S;
    public int T;
    public boolean U;
    public FfmpegAudioDecoder V;
    public ze3 W;
    public SimpleDecoderOutputBuffer X;
    public dy3 Y;
    public dy3 Z;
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
    public ce4 s0;
    public b70 t0;

    public FfmpegAudioRenderer(Handler handler, h60 h60Var, r60 r60Var) {
        super(1);
        this.N = new la7(handler, h60Var);
        this.O = r60Var;
        this.P = new ze3(0, 0);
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

    @Override // qj0
    public final void B(long j, long j2) {
        if (this.g0) {
            try {
                ((uf3) this.O).t();
                this.p0 = this.o0;
                return;
            } catch (q60 e) {
                throw e(e, e.c, e.b, 5002);
            }
        }
        byte b = 0;
        if (this.R == null) {
            yi4 yi4Var = this.c;
            yi4Var.k();
            this.P.clear();
            int A = A(yi4Var, this.P, 2);
            if (A != -5) {
                if (A == -4) {
                    tjf.q(this.P.isEndOfStream());
                    this.f0 = true;
                    try {
                        this.g0 = true;
                        ((uf3) this.O).t();
                        this.p0 = this.o0;
                        return;
                    } catch (q60 e2) {
                        throw e(e2, null, false, 5002);
                    }
                }
                return;
            }
            O(yi4Var);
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
            } catch (m60 e3) {
                throw e(e3, e3.a, false, 5001);
            } catch (n60 e4) {
                throw e(e4, e4.b, e4.a, 5001);
            } catch (q60 e5) {
                throw e(e5, e5.c, e5.b, 5002);
            } catch (xe3 e6) {
                b2e.e("DecoderAudioRenderer", "Audio codec error", e6);
                la7 la7Var = this.N;
                Handler handler = (Handler) la7Var.b;
                if (handler != null) {
                    handler.post(new c60(la7Var, e6, b));
                }
                throw e(e6, this.R, false, 4003);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
    
        if (((uf3) r6).j(swc.I(4, r2, r1)) != 0) goto L15;
     */
    @Override // qj0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int G(gx4 gx4Var) {
        int i;
        String str = gx4Var.t;
        int i2 = gx4Var.P;
        int i3 = gx4Var.N;
        if (!lt7.i(str)) {
            return hd9.b(0, 0, 0, 0);
        }
        String str2 = gx4Var.t;
        str2.getClass();
        String str3 = FfmpegLibrary.a;
        if (lt7.i(str2)) {
            if (FfmpegLibrary.d(str2)) {
                gx4 I = swc.I(2, i3, i2);
                r60 r60Var = this.O;
                i = 4;
                if (((uf3) r60Var).j(I) == 0) {
                }
                if (gx4Var.X != 0) {
                    i = 2;
                }
            }
            i = 1;
        } else {
            i = 0;
        }
        return i <= 2 ? hd9.b(i, 0, 0, 0) : i | v28.x2;
    }

    @Override // qj0
    public final int H() {
        return 8;
    }

    public final ue3 K(gx4 gx4Var) {
        Trace.beginSection("createFfmpegAudioDecoder");
        int i = gx4Var.u;
        int i2 = gx4Var.P;
        int i3 = gx4Var.N;
        if (i == -1) {
            i = 5760;
        }
        gx4 I = swc.I(2, i3, i2);
        r60 r60Var = this.O;
        boolean z = true;
        if (((uf3) r60Var).j(I) != 0) {
            z = ((uf3) r60Var).j(swc.I(4, i3, i2)) != 2 ? false : true ^ "audio/ac3".equals(gx4Var.t);
        }
        FfmpegAudioDecoder ffmpegAudioDecoder = new FfmpegAudioDecoder(i, gx4Var, z);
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
                ((uf3) this.O).G = true;
            }
            if (simpleDecoderOutputBuffer.isFirstSample()) {
                long[] jArr = this.i0;
                ((uf3) this.O).G = true;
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
                ((uf3) this.O).t();
                this.p0 = this.o0;
                return false;
            } catch (q60 e) {
                throw e(e, e.c, e.b, 5002);
            }
        }
        this.p0 = -9223372036854775807L;
        if (this.c0) {
            FfmpegAudioDecoder ffmpegAudioDecoder = this.V;
            ffmpegAudioDecoder.getClass();
            fx4 fx4Var = new fx4();
            fx4Var.s = lt7.n("audio/raw");
            fx4Var.M = ffmpegAudioDecoder.x;
            fx4Var.O = ffmpegAudioDecoder.y;
            fx4Var.P = ffmpegAudioDecoder.t;
            fx4 a = new gx4(fx4Var).a();
            a.Q = this.S;
            a.R = this.T;
            gx4 gx4Var = this.R;
            a.l = gx4Var.m;
            a.a = gx4Var.a;
            a.b = gx4Var.b;
            a.c = x06.q(gx4Var.c);
            gx4 gx4Var2 = this.R;
            a.d = gx4Var2.d;
            a.e = gx4Var2.e;
            a.f = gx4Var2.f;
            gx4 gx4Var3 = new gx4(a);
            r60 r60Var = this.O;
            qqa qqaVar = new qqa(gx4Var3);
            qqaVar.c = null;
            qqaVar.d = this.J;
            qqaVar.e = this.K;
            ((uf3) r60Var).c(qqaVar.i());
            this.c0 = false;
        }
        r60 r60Var2 = this.O;
        SimpleDecoderOutputBuffer simpleDecoderOutputBuffer2 = this.X;
        if (!((uf3) r60Var2).m(simpleDecoderOutputBuffer2.timeUs, 1, simpleDecoderOutputBuffer2.b)) {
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
            ze3 ze3Var = this.W;
            if (ze3Var == null) {
                ze3Var = (ze3) ffmpegAudioDecoder.d();
                this.W = ze3Var;
            }
            if (this.a0 == 1) {
                ze3Var.setFlags(4);
                FfmpegAudioDecoder ffmpegAudioDecoder2 = this.V;
                ze3 ze3Var2 = this.W;
                ffmpegAudioDecoder2.getClass();
                ffmpegAudioDecoder2.e(ze3Var2);
                this.W = null;
                this.a0 = (byte) 2;
                return false;
            }
            yi4 yi4Var = this.c;
            yi4Var.k();
            int A = A(yi4Var, this.W, 0);
            if (A == -5) {
                O(yi4Var);
                return true;
            }
            if (A == -4) {
                if (this.W.isEndOfStream()) {
                    this.f0 = true;
                    this.o0 = this.n0;
                    FfmpegAudioDecoder ffmpegAudioDecoder3 = this.V;
                    ze3 ze3Var3 = this.W;
                    ffmpegAudioDecoder3.getClass();
                    ffmpegAudioDecoder3.e(ze3Var3);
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
                ze3 ze3Var4 = this.W;
                ze3Var4.a = this.R;
                FfmpegAudioDecoder ffmpegAudioDecoder4 = this.V;
                ffmpegAudioDecoder4.getClass();
                ffmpegAudioDecoder4.e(ze3Var4);
                this.b0 = true;
                this.Q.c++;
                this.W = null;
                return true;
            }
            if (A != -3) {
                qac.e();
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
        la7 la7Var = this.N;
        if (this.V == null) {
            dy3 dy3Var = this.Z;
            yw2.D(this.Y, dy3Var);
            this.Y = dy3Var;
            if (dy3Var != null && dy3Var.h() == null && this.Y.g() == null) {
                return;
            }
            byte b = 0;
            try {
                if (this.t0 == null) {
                    this.t0 = new b70(new Handler(Looper.myLooper()), (byte) 0);
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                Trace.beginSection("createAudioDecoder");
                ue3 K = K(this.R);
                this.V = (FfmpegAudioDecoder) K;
                ((k4b) K).a(this.x);
                this.V.p(this, this.t0);
                Trace.endSection();
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                String name = this.V.getName();
                long j = elapsedRealtime2 - elapsedRealtime;
                Handler handler = (Handler) la7Var.b;
                if (handler != null) {
                    handler.post(new g60((Object) la7Var, (Object) name, elapsedRealtime2, j, (byte) 0));
                }
                this.Q.a++;
            } catch (OutOfMemoryError e) {
                throw e(e, this.R, false, 4001);
            } catch (xe3 e2) {
                b2e.e("DecoderAudioRenderer", "Audio codec error", e2);
                Handler handler2 = (Handler) la7Var.b;
                if (handler2 != null) {
                    handler2.post(new c60(la7Var, e2, b));
                }
                throw e(e2, this.R, false, 4001);
            }
        }
    }

    public final void O(yi4 yi4Var) {
        gx4 gx4Var = (gx4) yi4Var.c;
        gx4Var.getClass();
        dy3 dy3Var = (dy3) yi4Var.b;
        yw2.D(this.Z, dy3Var);
        this.Z = dy3Var;
        gx4 gx4Var2 = this.R;
        this.R = gx4Var;
        this.S = gx4Var.R;
        this.T = gx4Var.S;
        FfmpegAudioDecoder ffmpegAudioDecoder = this.V;
        la7 la7Var = this.N;
        if (ffmpegAudioDecoder == null) {
            N();
            gx4 gx4Var3 = this.R;
            Handler handler = (Handler) la7Var.b;
            if (handler != null) {
                handler.post(new z47(la7Var, gx4Var3, (Object) null, (byte) 12));
                return;
            }
            return;
        }
        df3 df3Var = dy3Var != this.Y ? new df3(ffmpegAudioDecoder.getName(), gx4Var2, gx4Var, 0, 128) : new df3(ffmpegAudioDecoder.getName(), gx4Var2, gx4Var, 0, 1);
        if (df3Var.d == 0) {
            if (this.b0) {
                this.a0 = (byte) 1;
            } else {
                P();
                N();
                this.c0 = true;
            }
        }
        gx4 gx4Var4 = this.R;
        Handler handler2 = (Handler) la7Var.b;
        if (handler2 != null) {
            handler2.post(new z47(la7Var, gx4Var4, df3Var, (byte) 12));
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
            la7 la7Var = this.N;
            Handler handler = (Handler) la7Var.b;
            if (handler != null) {
                handler.post(new a30(la7Var, name, (byte) 3));
            }
            this.V = null;
        }
        yw2.D(this.Y, null);
        this.Y = null;
    }

    public final void Q(long j) {
        this.h0 = j;
        if (j != -9223372036854775807L) {
            ((uf3) this.O).J = j;
        }
    }

    public final void R() {
        l();
        long h = ((uf3) this.O).h();
        if (h != Long.MIN_VALUE) {
            if (!this.e0) {
                h = Math.max(this.d0, h);
            }
            this.d0 = h;
            this.e0 = false;
        }
    }

    @Override // te3
    public final void a() {
        ce4 ce4Var = this.s0;
        if (ce4Var != null) {
            ce4Var.a();
        }
    }

    @Override // tz6
    public final void b(ov8 ov8Var) {
        ((uf3) this.O).C(ov8Var);
    }

    @Override // te3
    public final void c() {
        ce4 ce4Var = this.s0;
        if (ce4Var != null) {
            ce4Var.a();
        }
    }

    @Override // qj0, mw8
    public final void d(int i, Object obj) {
        r60 r60Var = this.O;
        if (i == 2) {
            float floatValue = ((Float) obj).floatValue();
            uf3 uf3Var = (uf3) r60Var;
            if (uf3Var.K != floatValue) {
                uf3Var.K = floatValue;
                if (uf3Var.p()) {
                    uf3Var.t.a.setVolume(uf3Var.K);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            e20 e20Var = (e20) obj;
            uf3 uf3Var2 = (uf3) r60Var;
            if (uf3Var2.u.equals(e20Var)) {
                return;
            }
            uf3Var2.u = e20Var;
            if (uf3Var2.Y) {
                return;
            }
            uf3Var2.v();
            return;
        }
        if (i == 6) {
            ((uf3) r60Var).A((pd0) obj);
            return;
        }
        if (i == 19) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            uf3 uf3Var3 = (uf3) r60Var;
            uf3Var3.getClass();
            if (intValue == 0 || intValue == -1) {
                intValue = -1;
            }
            if (uf3Var3.X != intValue) {
                uf3Var3.X = intValue;
                uf3Var3.v();
                return;
            }
            return;
        }
        if (i == 20) {
            obj.getClass();
            ((uf3) r60Var).y((l30) obj);
            return;
        }
        switch (i) {
            case 9:
                uf3 uf3Var4 = (uf3) r60Var;
                uf3Var4.y = ((Boolean) obj).booleanValue();
                tf3 tf3Var = new tf3(uf3Var4.E() ? ov8.d : uf3Var4.x, -9223372036854775807L, -9223372036854775807L);
                if (!uf3Var4.p()) {
                    uf3Var4.w = tf3Var;
                    break;
                } else {
                    uf3Var4.v = tf3Var;
                    break;
                }
            case 10:
                ((uf3) r60Var).z(((Integer) obj).intValue());
                break;
            case 11:
                this.s0 = (ce4) obj;
                break;
            case 12:
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                uf3 uf3Var5 = (uf3) r60Var;
                uf3Var5.W = audioDeviceInfo;
                e70 e70Var = uf3Var5.t;
                if (e70Var != null) {
                    e70Var.a.setPreferredDevice(audioDeviceInfo);
                    break;
                }
                break;
        }
    }

    @Override // qj0
    public final long g(long j, long j2) {
        uf3 uf3Var = (uf3) this.O;
        boolean z = uf3Var.n() && this.p0 != -9223372036854775807L;
        if (this.m0) {
            long g = uf3Var.g();
            if (this.l0 && z && g != -9223372036854775807L) {
                return Math.max(10000L, (long) ((Math.min(g, this.p0 - j) / (j() != null ? j().a : 1.0f)) / 2.0f));
            }
        } else if (z || this.g0) {
            return 1000000L;
        }
        return 10000L;
    }

    @Override // tz6
    public final ov8 j() {
        return ((uf3) this.O).x;
    }

    @Override // qj0
    public final boolean l() {
        if (!this.g0) {
            return false;
        }
        uf3 uf3Var = (uf3) this.O;
        if (uf3Var.p()) {
            return uf3Var.O && !uf3Var.n();
        }
        return true;
    }

    @Override // qj0
    public final boolean m() {
        if (((uf3) this.O).n()) {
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

    @Override // qj0
    public final void o() {
        la7 la7Var = this.N;
        this.R = null;
        this.c0 = true;
        Q(-9223372036854775807L);
        this.k0 = false;
        this.l0 = false;
        this.p0 = -9223372036854775807L;
        try {
            yw2.D(this.Z, null);
            this.Z = null;
            P();
            ((uf3) this.O).w();
        } finally {
            la7Var.l(this.Q);
        }
    }

    @Override // tz6
    public final long p() {
        if (this.n == 2) {
            R();
        }
        return this.d0;
    }

    @Override // qj0
    public final void q(boolean z, boolean z2) {
        we3 we3Var = new we3();
        this.Q = we3Var;
        la7 la7Var = this.N;
        Handler handler = (Handler) la7Var.b;
        byte b = 1;
        if (handler != null) {
            handler.post(new d60(la7Var, we3Var, b));
        }
        gr9 gr9Var = this.d;
        gr9Var.getClass();
        boolean z3 = gr9Var.b;
        r60 r60Var = this.O;
        if (z3) {
            uf3 uf3Var = (uf3) r60Var;
            tjf.q(uf3Var.S);
            if (!uf3Var.Y) {
                uf3Var.Y = true;
                uf3Var.v();
            }
        } else {
            uf3 uf3Var2 = (uf3) r60Var;
            if (uf3Var2.Y) {
                uf3Var2.Y = false;
                uf3Var2.v();
            }
        }
        jw8 jw8Var = this.f;
        jw8Var.getClass();
        uf3 uf3Var3 = (uf3) r60Var;
        uf3Var3.m = jw8Var;
        yzb yzbVar = this.h;
        yzbVar.getClass();
        ((g70) uf3Var3.r).f = yzbVar;
        uf3Var3.n = new m3a((Object) this, (byte) 28);
    }

    @Override // qj0
    public final void r(long j, boolean z, boolean z2) {
        ((uf3) this.O).f();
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

    @Override // tz6
    public final boolean s() {
        boolean z = this.k0;
        this.k0 = false;
        return z;
    }

    @Override // qj0
    public final void w() {
        ((uf3) this.O).r();
        this.m0 = true;
    }

    @Override // qj0
    public final void x() {
        R();
        ((uf3) this.O).q();
        this.m0 = false;
        this.l0 = false;
        this.q0 = -9223372036854775807L;
        this.r0 = false;
    }

    @Override // qj0
    public final void y(gx4[] gx4VarArr, long j, long j2, qc7 qc7Var) {
        this.U = false;
        if (this.h0 == -9223372036854775807L) {
            Q(j2);
            return;
        }
        int i = this.j0;
        long[] jArr = this.i0;
        if (i == jArr.length) {
            b2e.g("DecoderAudioRenderer", "Too many stream changes, so dropping offset: " + jArr[this.j0 - 1]);
        } else {
            this.j0 = i + 1;
        }
        jArr[this.j0 - 1] = j2;
    }

    @Override // qj0
    public final tz6 h() {
        return this;
    }
}
