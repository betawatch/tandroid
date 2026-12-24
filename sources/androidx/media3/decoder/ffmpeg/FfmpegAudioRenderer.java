package androidx.media3.decoder.ffmpeg;

import android.media.AudioDeviceInfo;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class FfmpegAudioRenderer extends qj0 implements i07, ve3 {
    public final ab7 N;
    public final r60 O;
    public final bf3 P;
    public ye3 Q;
    public ix4 R;
    public int S;
    public int T;
    public boolean U;
    public FfmpegAudioDecoder V;
    public bf3 W;
    public SimpleDecoderOutputBuffer X;
    public fy3 Y;
    public fy3 Z;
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
    public ee4 s0;
    public b70 t0;

    public FfmpegAudioRenderer(Handler handler, h60 h60Var, r60 r60Var) {
        super(1);
        this.N = new ab7(handler, h60Var);
        this.O = r60Var;
        this.P = new bf3(0, 0);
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
                ((wf3) this.O).t();
                this.p0 = this.o0;
                return;
            } catch (q60 e) {
                throw e(e, e.c, e.b, 5002);
            }
        }
        byte b = 0;
        if (this.R == null) {
            aj4 aj4Var = this.c;
            aj4Var.k();
            this.P.clear();
            int A = A(aj4Var, this.P, 2);
            if (A != -5) {
                if (A == -4) {
                    alf.q(this.P.isEndOfStream());
                    this.f0 = true;
                    try {
                        this.g0 = true;
                        ((wf3) this.O).t();
                        this.p0 = this.o0;
                        return;
                    } catch (q60 e2) {
                        throw e(e2, null, false, 5002);
                    }
                }
                return;
            }
            O(aj4Var);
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
            } catch (ze3 e6) {
                j3e.e("DecoderAudioRenderer", "Audio codec error", e6);
                ab7 ab7Var = this.N;
                Handler handler = (Handler) ab7Var.b;
                if (handler != null) {
                    handler.post(new c60(ab7Var, e6, b));
                }
                throw e(e6, this.R, false, 4003);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
    
        if (((wf3) r6).j(ayc.I(4, r2, r1)) != 0) goto L15;
     */
    @Override // qj0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int G(ix4 ix4Var) {
        int i;
        String str = ix4Var.t;
        int i2 = ix4Var.P;
        int i3 = ix4Var.N;
        if (!zt7.i(str)) {
            return dg9.b(0, 0, 0, 0);
        }
        String str2 = ix4Var.t;
        str2.getClass();
        String str3 = FfmpegLibrary.a;
        if (zt7.i(str2)) {
            if (FfmpegLibrary.d(str2)) {
                ix4 I = ayc.I(2, i3, i2);
                r60 r60Var = this.O;
                i = 4;
                if (((wf3) r60Var).j(I) == 0) {
                }
                if (ix4Var.X != 0) {
                    i = 2;
                }
            }
            i = 1;
        } else {
            i = 0;
        }
        return i <= 2 ? dg9.b(i, 0, 0, 0) : i | j38.x2;
    }

    @Override // qj0
    public final int H() {
        return 8;
    }

    public final we3 K(ix4 ix4Var) {
        Trace.beginSection("createFfmpegAudioDecoder");
        int i = ix4Var.u;
        int i2 = ix4Var.P;
        int i3 = ix4Var.N;
        if (i == -1) {
            i = 5760;
        }
        ix4 I = ayc.I(2, i3, i2);
        r60 r60Var = this.O;
        boolean z = true;
        if (((wf3) r60Var).j(I) != 0) {
            z = ((wf3) r60Var).j(ayc.I(4, i3, i2)) != 2 ? false : true ^ "audio/ac3".equals(ix4Var.t);
        }
        FfmpegAudioDecoder ffmpegAudioDecoder = new FfmpegAudioDecoder(i, ix4Var, z);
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
                ((wf3) this.O).G = true;
            }
            if (simpleDecoderOutputBuffer.isFirstSample()) {
                long[] jArr = this.i0;
                ((wf3) this.O).G = true;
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
                ((wf3) this.O).t();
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
            hx4 hx4Var = new hx4();
            hx4Var.s = zt7.n("audio/raw");
            hx4Var.M = ffmpegAudioDecoder.x;
            hx4Var.O = ffmpegAudioDecoder.y;
            hx4Var.P = ffmpegAudioDecoder.t;
            hx4 a = new ix4(hx4Var).a();
            a.Q = this.S;
            a.R = this.T;
            ix4 ix4Var = this.R;
            a.l = ix4Var.m;
            a.a = ix4Var.a;
            a.b = ix4Var.b;
            a.c = b16.q(ix4Var.c);
            ix4 ix4Var2 = this.R;
            a.d = ix4Var2.d;
            a.e = ix4Var2.e;
            a.f = ix4Var2.f;
            ix4 ix4Var3 = new ix4(a);
            r60 r60Var = this.O;
            qra qraVar = new qra(ix4Var3);
            qraVar.c = null;
            qraVar.d = this.J;
            qraVar.e = this.K;
            ((wf3) r60Var).c(qraVar.i());
            this.c0 = false;
        }
        r60 r60Var2 = this.O;
        SimpleDecoderOutputBuffer simpleDecoderOutputBuffer2 = this.X;
        if (!((wf3) r60Var2).m(simpleDecoderOutputBuffer2.timeUs, 1, simpleDecoderOutputBuffer2.b)) {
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
            bf3 bf3Var = this.W;
            if (bf3Var == null) {
                bf3Var = (bf3) ffmpegAudioDecoder.d();
                this.W = bf3Var;
            }
            if (this.a0 == 1) {
                bf3Var.setFlags(4);
                FfmpegAudioDecoder ffmpegAudioDecoder2 = this.V;
                bf3 bf3Var2 = this.W;
                ffmpegAudioDecoder2.getClass();
                ffmpegAudioDecoder2.e(bf3Var2);
                this.W = null;
                this.a0 = (byte) 2;
                return false;
            }
            aj4 aj4Var = this.c;
            aj4Var.k();
            int A = A(aj4Var, this.W, 0);
            if (A == -5) {
                O(aj4Var);
                return true;
            }
            if (A == -4) {
                if (this.W.isEndOfStream()) {
                    this.f0 = true;
                    this.o0 = this.n0;
                    FfmpegAudioDecoder ffmpegAudioDecoder3 = this.V;
                    bf3 bf3Var3 = this.W;
                    ffmpegAudioDecoder3.getClass();
                    ffmpegAudioDecoder3.e(bf3Var3);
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
                bf3 bf3Var4 = this.W;
                bf3Var4.a = this.R;
                FfmpegAudioDecoder ffmpegAudioDecoder4 = this.V;
                ffmpegAudioDecoder4.getClass();
                ffmpegAudioDecoder4.e(bf3Var4);
                this.b0 = true;
                this.Q.c++;
                this.W = null;
                return true;
            }
            if (A != -3) {
                w5c.e();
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
        ab7 ab7Var = this.N;
        if (this.V == null) {
            fy3 fy3Var = this.Z;
            ax2.D(this.Y, fy3Var);
            this.Y = fy3Var;
            if (fy3Var != null && fy3Var.h() == null && this.Y.g() == null) {
                return;
            }
            byte b = 0;
            try {
                if (this.t0 == null) {
                    this.t0 = new b70(new Handler(Looper.myLooper()), (byte) 0);
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                Trace.beginSection("createAudioDecoder");
                we3 K = K(this.R);
                this.V = (FfmpegAudioDecoder) K;
                ((j5b) K).a(this.x);
                this.V.p(this, this.t0);
                Trace.endSection();
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                String name = this.V.getName();
                long j = elapsedRealtime2 - elapsedRealtime;
                Handler handler = (Handler) ab7Var.b;
                if (handler != null) {
                    handler.post(new g60((Object) ab7Var, (Object) name, elapsedRealtime2, j, (byte) 0));
                }
                this.Q.a++;
            } catch (OutOfMemoryError e) {
                throw e(e, this.R, false, 4001);
            } catch (ze3 e2) {
                j3e.e("DecoderAudioRenderer", "Audio codec error", e2);
                Handler handler2 = (Handler) ab7Var.b;
                if (handler2 != null) {
                    handler2.post(new c60(ab7Var, e2, b));
                }
                throw e(e2, this.R, false, 4001);
            }
        }
    }

    public final void O(aj4 aj4Var) {
        ix4 ix4Var = (ix4) aj4Var.c;
        ix4Var.getClass();
        fy3 fy3Var = (fy3) aj4Var.b;
        ax2.D(this.Z, fy3Var);
        this.Z = fy3Var;
        ix4 ix4Var2 = this.R;
        this.R = ix4Var;
        this.S = ix4Var.R;
        this.T = ix4Var.S;
        FfmpegAudioDecoder ffmpegAudioDecoder = this.V;
        ab7 ab7Var = this.N;
        if (ffmpegAudioDecoder == null) {
            N();
            ix4 ix4Var3 = this.R;
            Handler handler = (Handler) ab7Var.b;
            if (handler != null) {
                handler.post(new o57(ab7Var, ix4Var3, (Object) null, (byte) 12));
                return;
            }
            return;
        }
        ff3 ff3Var = fy3Var != this.Y ? new ff3(ffmpegAudioDecoder.getName(), ix4Var2, ix4Var, 0, 128) : new ff3(ffmpegAudioDecoder.getName(), ix4Var2, ix4Var, 0, 1);
        if (ff3Var.d == 0) {
            if (this.b0) {
                this.a0 = (byte) 1;
            } else {
                P();
                N();
                this.c0 = true;
            }
        }
        ix4 ix4Var4 = this.R;
        Handler handler2 = (Handler) ab7Var.b;
        if (handler2 != null) {
            handler2.post(new o57(ab7Var, ix4Var4, ff3Var, (byte) 12));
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
            ab7 ab7Var = this.N;
            Handler handler = (Handler) ab7Var.b;
            if (handler != null) {
                handler.post(new a30(ab7Var, name, (byte) 3));
            }
            this.V = null;
        }
        ax2.D(this.Y, null);
        this.Y = null;
    }

    public final void Q(long j) {
        this.h0 = j;
        if (j != -9223372036854775807L) {
            ((wf3) this.O).J = j;
        }
    }

    public final void R() {
        l();
        long h = ((wf3) this.O).h();
        if (h != Long.MIN_VALUE) {
            if (!this.e0) {
                h = Math.max(this.d0, h);
            }
            this.d0 = h;
            this.e0 = false;
        }
    }

    @Override // ve3
    public final void a() {
        ee4 ee4Var = this.s0;
        if (ee4Var != null) {
            ee4Var.a();
        }
    }

    @Override // i07
    public final void b(ow8 ow8Var) {
        ((wf3) this.O).C(ow8Var);
    }

    @Override // ve3
    public final void c() {
        ee4 ee4Var = this.s0;
        if (ee4Var != null) {
            ee4Var.a();
        }
    }

    @Override // qj0, mx8
    public final void d(int i, Object obj) {
        r60 r60Var = this.O;
        if (i == 2) {
            float floatValue = ((Float) obj).floatValue();
            wf3 wf3Var = (wf3) r60Var;
            if (wf3Var.K != floatValue) {
                wf3Var.K = floatValue;
                if (wf3Var.p()) {
                    wf3Var.t.a.setVolume(wf3Var.K);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            e20 e20Var = (e20) obj;
            wf3 wf3Var2 = (wf3) r60Var;
            if (wf3Var2.u.equals(e20Var)) {
                return;
            }
            wf3Var2.u = e20Var;
            if (wf3Var2.Y) {
                return;
            }
            wf3Var2.v();
            return;
        }
        if (i == 6) {
            ((wf3) r60Var).A((pd0) obj);
            return;
        }
        if (i == 19) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            wf3 wf3Var3 = (wf3) r60Var;
            wf3Var3.getClass();
            if (intValue == 0 || intValue == -1) {
                intValue = -1;
            }
            if (wf3Var3.X != intValue) {
                wf3Var3.X = intValue;
                wf3Var3.v();
                return;
            }
            return;
        }
        if (i == 20) {
            obj.getClass();
            ((wf3) r60Var).y((l30) obj);
            return;
        }
        switch (i) {
            case 9:
                wf3 wf3Var4 = (wf3) r60Var;
                wf3Var4.y = ((Boolean) obj).booleanValue();
                vf3 vf3Var = new vf3(wf3Var4.E() ? ow8.d : wf3Var4.x, -9223372036854775807L, -9223372036854775807L);
                if (!wf3Var4.p()) {
                    wf3Var4.w = vf3Var;
                    break;
                } else {
                    wf3Var4.v = vf3Var;
                    break;
                }
            case 10:
                ((wf3) r60Var).z(((Integer) obj).intValue());
                break;
            case 11:
                this.s0 = (ee4) obj;
                break;
            case 12:
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                wf3 wf3Var5 = (wf3) r60Var;
                wf3Var5.W = audioDeviceInfo;
                e70 e70Var = wf3Var5.t;
                if (e70Var != null) {
                    e70Var.a.setPreferredDevice(audioDeviceInfo);
                    break;
                }
                break;
        }
    }

    @Override // qj0
    public final long g(long j, long j2) {
        wf3 wf3Var = (wf3) this.O;
        boolean z = wf3Var.n() && this.p0 != -9223372036854775807L;
        if (this.m0) {
            long g = wf3Var.g();
            if (this.l0 && z && g != -9223372036854775807L) {
                return Math.max(10000L, (long) ((Math.min(g, this.p0 - j) / (j() != null ? j().a : 1.0f)) / 2.0f));
            }
        } else if (z || this.g0) {
            return 1000000L;
        }
        return 10000L;
    }

    @Override // i07
    public final ow8 j() {
        return ((wf3) this.O).x;
    }

    @Override // qj0
    public final boolean l() {
        if (!this.g0) {
            return false;
        }
        wf3 wf3Var = (wf3) this.O;
        if (wf3Var.p()) {
            return wf3Var.O && !wf3Var.n();
        }
        return true;
    }

    @Override // qj0
    public final boolean m() {
        if (((wf3) this.O).n()) {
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
        ab7 ab7Var = this.N;
        this.R = null;
        this.c0 = true;
        Q(-9223372036854775807L);
        this.k0 = false;
        this.l0 = false;
        this.p0 = -9223372036854775807L;
        try {
            ax2.D(this.Z, null);
            this.Z = null;
            P();
            ((wf3) this.O).w();
        } finally {
            ab7Var.l(this.Q);
        }
    }

    @Override // i07
    public final long p() {
        if (this.n == 2) {
            R();
        }
        return this.d0;
    }

    @Override // qj0
    public final void q(boolean z, boolean z2) {
        ye3 ye3Var = new ye3();
        this.Q = ye3Var;
        ab7 ab7Var = this.N;
        Handler handler = (Handler) ab7Var.b;
        byte b = 1;
        if (handler != null) {
            handler.post(new d60(ab7Var, ye3Var, b));
        }
        gs9 gs9Var = this.d;
        gs9Var.getClass();
        boolean z3 = gs9Var.b;
        r60 r60Var = this.O;
        if (z3) {
            wf3 wf3Var = (wf3) r60Var;
            alf.q(wf3Var.S);
            if (!wf3Var.Y) {
                wf3Var.Y = true;
                wf3Var.v();
            }
        } else {
            wf3 wf3Var2 = (wf3) r60Var;
            if (wf3Var2.Y) {
                wf3Var2.Y = false;
                wf3Var2.v();
            }
        }
        jx8 jx8Var = this.f;
        jx8Var.getClass();
        wf3 wf3Var3 = (wf3) r60Var;
        wf3Var3.m = jx8Var;
        f1c f1cVar = this.h;
        f1cVar.getClass();
        ((g70) wf3Var3.r).f = f1cVar;
        wf3Var3.n = new n4a((Object) this, (byte) 28);
    }

    @Override // qj0
    public final void r(long j, boolean z, boolean z2) {
        ((wf3) this.O).f();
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

    @Override // i07
    public final boolean s() {
        boolean z = this.k0;
        this.k0 = false;
        return z;
    }

    @Override // qj0
    public final void w() {
        ((wf3) this.O).r();
        this.m0 = true;
    }

    @Override // qj0
    public final void x() {
        R();
        ((wf3) this.O).q();
        this.m0 = false;
        this.l0 = false;
        this.q0 = -9223372036854775807L;
        this.r0 = false;
    }

    @Override // qj0
    public final void y(ix4[] ix4VarArr, long j, long j2, fd7 fd7Var) {
        this.U = false;
        if (this.h0 == -9223372036854775807L) {
            Q(j2);
            return;
        }
        int i = this.j0;
        long[] jArr = this.i0;
        if (i == jArr.length) {
            j3e.g("DecoderAudioRenderer", "Too many stream changes, so dropping offset: " + jArr[this.j0 - 1]);
        } else {
            this.j0 = i + 1;
        }
        jArr[this.j0 - 1] = j2;
    }

    @Override // qj0
    public final i07 h() {
        return this;
    }
}
