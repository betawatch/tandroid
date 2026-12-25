package androidx.media3.decoder.ffmpeg;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.view.Surface;
import androidx.media3.decoder.VideoDecoderOutputBuffer;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ExperimentalFfmpegVideoRenderer extends qj0 implements te3 {
    public static final int B0 = ((swc.g(720, 64) * swc.g(1280, 64)) * 6144) / 2;
    public ExperimentalFfmpegVideoDecoder A0;
    public final long N;
    public final int O;
    public final t7b P;
    public final js Q;
    public final ArrayDeque R;
    public final ze3 S;
    public gx4 T;
    public gx4 U;
    public ff3 V;
    public ue3 W;
    public ze3 X;
    public long Y;
    public VideoDecoderOutputBuffer Z;
    public int a0;
    public Object b0;
    public Surface c0;
    public izc d0;
    public dy3 e0;
    public dy3 f0;
    public byte g0;
    public boolean h0;
    public int i0;
    public long j0;
    public long k0;
    public boolean l0;
    public boolean m0;
    public boolean n0;
    public a2d o0;
    public long p0;
    public int q0;
    public int r0;
    public int s0;
    public long t0;
    public we3 u0;
    public ce4 v0;
    public b70 w0;
    public final byte x0;
    public final byte y0;
    public final int z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExperimentalFfmpegVideoRenderer(long j, Handler handler, m1d m1dVar, int i) {
        super(2);
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        this.N = j;
        this.O = i;
        this.k0 = -9223372036854775807L;
        this.Q = new js();
        this.R = new ArrayDeque();
        this.S = new ze3(0, 0);
        this.P = new t7b(handler, m1dVar);
        this.g0 = (byte) 0;
        this.Y = -9223372036854775807L;
        this.a0 = -1;
        this.i0 = 0;
        this.u0 = new we3();
        this.z0 = availableProcessors;
        this.x0 = (byte) 4;
        this.y0 = (byte) 4;
    }

    @Override // qj0
    public final void B(long j, long j2) {
        if (this.n0) {
            return;
        }
        if (this.T == null) {
            yi4 yi4Var = this.c;
            yi4Var.k();
            this.S.clear();
            int A = A(yi4Var, this.S, 2);
            if (A != -5) {
                if (A == -4) {
                    tjf.q(this.S.isEndOfStream());
                    this.m0 = true;
                    this.n0 = true;
                    return;
                }
                return;
            }
            P(yi4Var);
        }
        O();
        if (this.W != null) {
            try {
                Trace.beginSection("drainAndFeed");
                while (L(j)) {
                }
                while (M()) {
                }
                Trace.endSection();
                synchronized (this.u0) {
                }
            } catch (xe3 e) {
                b2e.e("DecoderVideoRenderer", "Video codec error", e);
                t7b t7bVar = this.P;
                Handler handler = (Handler) t7bVar.b;
                if (handler != null) {
                    handler.post(new yvc(t7bVar, e, (byte) 16));
                }
                throw e(e, this.T, false, 4003);
            }
        }
    }

    public final ue3 K(gx4 gx4Var) {
        Trace.beginSection("createFfmpegVideoDecoder");
        int i = gx4Var.u;
        if (i == -1) {
            i = B0;
        }
        int i2 = i;
        ExperimentalFfmpegVideoDecoder experimentalFfmpegVideoDecoder = new ExperimentalFfmpegVideoDecoder(this.x0, this.y0, i2, Math.max(this.z0, 1), gx4Var);
        this.A0 = experimentalFfmpegVideoDecoder;
        Trace.endSection();
        return experimentalFfmpegVideoDecoder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean L(long j) {
        long j2;
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        int F;
        VideoDecoderOutputBuffer videoDecoderOutputBuffer = this.Z;
        if (videoDecoderOutputBuffer == null) {
            ue3 ue3Var = this.W;
            ue3Var.getClass();
            videoDecoderOutputBuffer = (VideoDecoderOutputBuffer) ((k4b) ue3Var).c();
            this.Z = videoDecoderOutputBuffer;
            if (videoDecoderOutputBuffer == null) {
                return false;
            }
            we3 we3Var = this.u0;
            int i2 = we3Var.f;
            int i3 = videoDecoderOutputBuffer.skippedOutputBufferCount;
            we3Var.f = i2 + i3;
            this.s0 -= i3;
        }
        if (videoDecoderOutputBuffer.isEndOfStream()) {
            if (this.g0 == 2) {
                Q();
                O();
                return false;
            }
            this.Z.release();
            this.Z = null;
            this.n0 = true;
            return false;
        }
        VideoDecoderOutputBuffer videoDecoderOutputBuffer2 = this.Z;
        videoDecoderOutputBuffer2.getClass();
        long j3 = videoDecoderOutputBuffer2.timeUs;
        if (this.j0 == -9223372036854775807L) {
            this.j0 = j;
        }
        VideoDecoderOutputBuffer videoDecoderOutputBuffer3 = this.Z;
        videoDecoderOutputBuffer3.getClass();
        long j4 = videoDecoderOutputBuffer3.timeUs;
        long j5 = j4 - j;
        if (this.a0 != -1) {
            this.V.getClass();
            ff3 ff3Var = this.V;
            long j6 = j4 - ff3Var.b;
            if ((ff3Var.d & 1) != 0) {
                long j7 = ff3Var.c;
                if (j7 != -9223372036854775807L && j6 >= j7) {
                    this.u0.f++;
                    videoDecoderOutputBuffer3.release();
                    z = 1;
                    i = 1;
                    j2 = j3;
                }
            }
            js jsVar = this.Q;
            gx4 gx4Var = (gx4) jsVar.n(j4);
            if (gx4Var != null) {
                this.U = gx4Var;
            } else if (this.U == null) {
                this.U = (gx4) jsVar.m();
            }
            int i4 = this.n == 2 ? 1 : 0;
            int i5 = this.i0;
            if (i5 != 0) {
                if (i5 == 1) {
                    i = 1;
                    j2 = j3;
                } else {
                    if (i5 != 3) {
                        qac.e();
                        return false;
                    }
                    i = 1;
                    j2 = j3;
                    long X = swc.X(SystemClock.elapsedRealtime()) - this.t0;
                    if (i4 == 0 || j5 >= -30000 || X <= 100000) {
                        i4 = 0;
                    }
                }
                i4 = i;
            } else {
                i = 1;
                j2 = j3;
            }
            if (i4 != 0) {
                gx4 gx4Var2 = this.U;
                gx4Var2.getClass();
                R(videoDecoderOutputBuffer3, j6, gx4Var2);
                z = i;
            } else {
                if (this.n != 2 || j == this.j0) {
                    z2 = false;
                } else if (j5 >= -500000 || (F = F(j)) == 0) {
                    if (j5 < -30000) {
                        T(0, i);
                        videoDecoderOutputBuffer3.release();
                    } else {
                        z2 = false;
                        if (j5 < 30000) {
                            gx4 gx4Var3 = this.U;
                            gx4Var3.getClass();
                            R(videoDecoderOutputBuffer3, j6, gx4Var3);
                        }
                    }
                    z3 = true;
                    i = 1;
                    z = z3;
                } else {
                    this.u0.j += i;
                    T(F, this.s0);
                    N();
                    z = 0;
                }
                z3 = z2;
                i = 1;
                z = z3;
            }
        } else {
            j2 = j3;
            if (j5 < -30000) {
                i = 1;
                this.u0.f++;
                videoDecoderOutputBuffer3.release();
                z = i;
            } else {
                i = 1;
                z = 0;
            }
        }
        if (z != 0) {
            this.s0 -= i;
            while (true) {
                ArrayDeque arrayDeque = this.R;
                if (arrayDeque.isEmpty() || j2 < ((ff3) arrayDeque.peek()).a) {
                    break;
                }
                ff3 ff3Var2 = (ff3) arrayDeque.poll();
                ff3Var2.getClass();
                this.V = ff3Var2;
            }
            this.Z = null;
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003c, code lost:
    
        if (r2 != null) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean M() {
        ArrayDeque arrayDeque = this.R;
        ff3 ff3Var = !arrayDeque.isEmpty() ? (ff3) arrayDeque.getLast() : this.V;
        ff3Var.getClass();
        caa caaVar = this.r;
        caaVar.getClass();
        ff3Var.d = caaVar.a();
        ue3 ue3Var = this.W;
        if (ue3Var != null && this.g0 != 2 && !this.m0) {
            ze3 ze3Var = this.X;
            if (ze3Var == null) {
                ze3Var = (ze3) ((k4b) ue3Var).d();
                this.X = ze3Var;
            }
            if (this.g0 == 1) {
                ze3Var.setFlags(4);
                ue3 ue3Var2 = this.W;
                ue3Var2.getClass();
                ((k4b) ue3Var2).e(ze3Var);
                this.X = null;
                this.g0 = (byte) 2;
                return false;
            }
            yi4 yi4Var = this.c;
            yi4Var.k();
            int A = A(yi4Var, ze3Var, 0);
            if (A == -5) {
                P(yi4Var);
                return true;
            }
            if (A == -4) {
                if (ze3Var.isEndOfStream()) {
                    this.m0 = true;
                    ue3 ue3Var3 = this.W;
                    ue3Var3.getClass();
                    ((k4b) ue3Var3).e(ze3Var);
                    this.X = null;
                    return false;
                }
                if (this.l0) {
                    long j = ze3Var.e;
                    gx4 gx4Var = this.T;
                    gx4Var.getClass();
                    this.Q.b(j, gx4Var);
                    this.l0 = false;
                }
                ze3Var.c();
                ze3Var.a = this.T;
                ue3 ue3Var4 = this.W;
                ue3Var4.getClass();
                ((k4b) ue3Var4).e(ze3Var);
                this.s0++;
                this.h0 = true;
                this.u0.c++;
                this.Y = Math.max(this.Y, ze3Var.e);
                this.X = null;
                return true;
            }
            if (A != -3) {
                qac.e();
                return false;
            }
        }
        return false;
    }

    public final void N() {
        this.s0 = 0;
        if (this.g0 != 0) {
            Q();
            O();
            return;
        }
        this.X = null;
        VideoDecoderOutputBuffer videoDecoderOutputBuffer = this.Z;
        if (videoDecoderOutputBuffer != null) {
            videoDecoderOutputBuffer.release();
            this.Z = null;
        }
        ue3 ue3Var = this.W;
        ue3Var.getClass();
        k4b k4bVar = (k4b) ue3Var;
        k4bVar.flush();
        k4bVar.a(this.x);
        this.h0 = false;
    }

    public final void O() {
        t7b t7bVar = this.P;
        if (this.W == null) {
            dy3 dy3Var = this.f0;
            yw2.D(this.e0, dy3Var);
            this.e0 = dy3Var;
            if (dy3Var != null && dy3Var.h() == null && this.e0.g() == null) {
                return;
            }
            try {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (this.w0 == null) {
                    Looper myLooper = Looper.myLooper();
                    myLooper.getClass();
                    this.w0 = new b70(new Handler(myLooper), (byte) 0);
                }
                gx4 gx4Var = this.T;
                gx4Var.getClass();
                ue3 K = K(gx4Var);
                this.W = K;
                ((k4b) K).a(this.x);
                ((k4b) this.W).p(this, this.w0);
                S(this.a0);
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                ue3 ue3Var = this.W;
                ue3Var.getClass();
                String name = ue3Var.getName();
                long j = elapsedRealtime2 - elapsedRealtime;
                Handler handler = (Handler) t7bVar.b;
                if (handler != null) {
                    handler.post(new g60((Object) t7bVar, (Object) name, elapsedRealtime2, j, (byte) 17));
                }
                this.u0.a++;
            } catch (OutOfMemoryError e) {
                throw e(e, this.T, false, 4001);
            } catch (xe3 e2) {
                b2e.e("DecoderVideoRenderer", "Video codec error", e2);
                Handler handler2 = (Handler) t7bVar.b;
                if (handler2 != null) {
                    handler2.post(new yvc(t7bVar, e2, (byte) 16));
                }
                throw e(e2, this.T, false, 4001);
            }
        }
    }

    public final void P(yi4 yi4Var) {
        df3 df3Var;
        t7b t7bVar = this.P;
        Handler handler = (Handler) t7bVar.b;
        this.l0 = true;
        gx4 gx4Var = (gx4) yi4Var.c;
        gx4Var.getClass();
        dy3 dy3Var = (dy3) yi4Var.b;
        yw2.D(this.f0, dy3Var);
        this.f0 = dy3Var;
        gx4 gx4Var2 = this.T;
        this.T = gx4Var;
        ue3 ue3Var = this.W;
        byte b = 0;
        if (ue3Var == null) {
            O();
            gx4 gx4Var3 = this.T;
            gx4Var3.getClass();
            if (handler != null) {
                handler.post(new l1d(t7bVar, gx4Var3, null, b));
                return;
            }
            return;
        }
        if (dy3Var != this.e0) {
            String name = ue3Var.getName();
            gx4Var2.getClass();
            df3Var = new df3(name, gx4Var2, gx4Var, 0, 128);
        } else {
            String name2 = ue3Var.getName();
            gx4Var2.getClass();
            df3Var = new df3(name2, gx4Var2, gx4Var, 0, 8);
        }
        if (df3Var.d == 0) {
            if (this.h0) {
                this.g0 = (byte) 1;
            } else {
                Q();
                O();
            }
        }
        gx4 gx4Var4 = this.T;
        gx4Var4.getClass();
        if (handler != null) {
            handler.post(new l1d(t7bVar, gx4Var4, df3Var, b));
        }
    }

    public final void Q() {
        this.X = null;
        this.Z = null;
        this.g0 = (byte) 0;
        this.h0 = false;
        this.s0 = 0;
        ue3 ue3Var = this.W;
        if (ue3Var != null) {
            this.u0.b++;
            ue3Var.release();
            String name = this.W.getName();
            t7b t7bVar = this.P;
            Handler handler = (Handler) t7bVar.b;
            if (handler != null) {
                handler.post(new yvc(t7bVar, name, (byte) 17));
            }
            this.W = null;
        }
        yw2.D(this.e0, null);
        this.e0 = null;
    }

    public final void R(VideoDecoderOutputBuffer videoDecoderOutputBuffer, long j, gx4 gx4Var) {
        izc izcVar = this.d0;
        if (izcVar != null) {
            this.h.getClass();
            izcVar.a(j, System.nanoTime(), gx4Var, null);
        }
        this.t0 = swc.X(SystemClock.elapsedRealtime());
        if (videoDecoderOutputBuffer.mode != 1 || this.c0 == null) {
            T(0, 1);
            return;
        }
        int i = videoDecoderOutputBuffer.width;
        int i2 = videoDecoderOutputBuffer.height;
        a2d a2dVar = this.o0;
        t7b t7bVar = this.P;
        if (a2dVar == null || a2dVar.a != i || a2dVar.b != i2) {
            a2d a2dVar2 = new a2d(i, i2);
            this.o0 = a2dVar2;
            t7bVar.F(a2dVar2);
        }
        Surface surface = this.c0;
        surface.getClass();
        try {
            ExperimentalFfmpegVideoDecoder experimentalFfmpegVideoDecoder = this.A0;
            if (experimentalFfmpegVideoDecoder == null) {
                throw new FfmpegDecoderException("Failed to render output buffer to surface: decoder is not initialized.");
            }
            experimentalFfmpegVideoDecoder.r(videoDecoderOutputBuffer, surface);
            videoDecoderOutputBuffer.release();
            this.r0 = 0;
            this.u0.e++;
            if (this.i0 != 3) {
                this.i0 = 3;
                Object obj = this.b0;
                if (obj != null) {
                    t7bVar.D(obj);
                }
            }
        } finally {
            videoDecoderOutputBuffer.release();
        }
    }

    public final void S(int i) {
        ExperimentalFfmpegVideoDecoder experimentalFfmpegVideoDecoder = this.A0;
        if (experimentalFfmpegVideoDecoder != null) {
            experimentalFfmpegVideoDecoder.t = i;
        }
    }

    public final void T(int i, int i2) {
        int i3;
        we3 we3Var = this.u0;
        we3Var.h += i;
        int i4 = i + i2;
        we3Var.g += i4;
        this.q0 += i4;
        int i5 = this.r0 + i4;
        this.r0 = i5;
        we3Var.i = Math.max(i5, we3Var.i);
        int i6 = this.O;
        if (i6 <= 0 || (i3 = this.q0) < i6 || i3 <= 0) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.p0;
        int i7 = this.q0;
        t7b t7bVar = this.P;
        Handler handler = (Handler) t7bVar.b;
        if (handler != null) {
            handler.post(new j1d(t7bVar, i7, j));
        }
        this.q0 = 0;
        this.p0 = elapsedRealtime;
    }

    @Override // te3
    public final void a() {
        ce4 ce4Var = this.v0;
        if (ce4Var != null) {
            ce4Var.a();
        }
    }

    @Override // te3
    public final void c() {
        ce4 ce4Var = this.v0;
        if (ce4Var != null) {
            ce4Var.a();
        }
    }

    @Override // qj0, mw8
    public final void d(int i, Object obj) {
        int i2;
        Object obj2;
        if (i != 1) {
            if (i == 7) {
                this.d0 = (izc) obj;
                return;
            } else {
                if (i == 11) {
                    this.v0 = (ce4) obj;
                    return;
                }
                return;
            }
        }
        if (obj instanceof Surface) {
            this.c0 = (Surface) obj;
            this.a0 = 1;
            i2 = 1;
        } else {
            this.c0 = null;
            i2 = -1;
            this.a0 = -1;
            obj = null;
        }
        Object obj3 = this.b0;
        t7b t7bVar = this.P;
        if (obj3 == obj) {
            if (obj != null) {
                a2d a2dVar = this.o0;
                if (a2dVar != null) {
                    t7bVar.F(a2dVar);
                }
                if (this.i0 != 3 || (obj2 = this.b0) == null) {
                    return;
                }
                t7bVar.D(obj2);
                return;
            }
            return;
        }
        this.b0 = obj;
        if (obj == null) {
            this.o0 = null;
            this.i0 = Math.min(this.i0, 1);
            return;
        }
        if (this.W != null) {
            S(i2);
        }
        a2d a2dVar2 = this.o0;
        if (a2dVar2 != null) {
            t7bVar.F(a2dVar2);
        }
        this.i0 = Math.min(this.i0, 1);
        if (this.n == 2) {
            long j = this.N;
            this.k0 = j > 0 ? SystemClock.elapsedRealtime() + j : -9223372036854775807L;
        }
    }

    @Override // qj0
    public final void f() {
        if (this.i0 == 0) {
            this.i0 = 1;
        }
    }

    @Override // qj0
    public final String i() {
        return "ExperimentalFfmpegVideoRenderer";
    }

    @Override // qj0
    public final boolean l() {
        return this.n0;
    }

    @Override // qj0
    public final boolean m() {
        if (this.T != null && ((n() || this.Z != null) && (this.i0 == 3 || this.a0 == -1))) {
            this.k0 = -9223372036854775807L;
            return true;
        }
        if (this.k0 == -9223372036854775807L) {
            return false;
        }
        if (SystemClock.elapsedRealtime() < this.k0) {
            return true;
        }
        this.k0 = -9223372036854775807L;
        return false;
    }

    @Override // qj0
    public final void o() {
        t7b t7bVar = this.P;
        this.T = null;
        this.V = null;
        this.R.clear();
        this.Y = -9223372036854775807L;
        this.o0 = null;
        this.i0 = Math.min(this.i0, 0);
        try {
            yw2.D(this.f0, null);
            this.f0 = null;
            Q();
        } finally {
            t7bVar.u(this.u0);
        }
    }

    @Override // qj0
    public final void q(boolean z, boolean z2) {
        we3 we3Var = new we3();
        this.u0 = we3Var;
        t7b t7bVar = this.P;
        Handler handler = (Handler) t7bVar.b;
        if (handler != null) {
            handler.post(new k1d(t7bVar, we3Var, (byte) 0));
        }
        this.i0 = z2 ? 1 : 0;
    }

    @Override // qj0
    public final void r(long j, boolean z, boolean z2) {
        this.m0 = false;
        this.n0 = false;
        ArrayDeque arrayDeque = this.R;
        if (!arrayDeque.isEmpty()) {
            this.V = (ff3) arrayDeque.getLast();
        }
        arrayDeque.clear();
        this.Y = -9223372036854775807L;
        this.i0 = Math.min(this.i0, 1);
        this.j0 = -9223372036854775807L;
        this.r0 = 0;
        if (this.W != null) {
            N();
        }
        if (z) {
            long j2 = this.N;
            this.k0 = j2 > 0 ? SystemClock.elapsedRealtime() + j2 : -9223372036854775807L;
        } else {
            this.k0 = -9223372036854775807L;
        }
        js jsVar = this.Q;
        if (jsVar.u() > 0) {
            this.l0 = true;
        }
        jsVar.g();
    }

    @Override // qj0
    public final void w() {
        this.q0 = 0;
        this.p0 = SystemClock.elapsedRealtime();
        this.t0 = swc.X(SystemClock.elapsedRealtime());
    }

    @Override // qj0
    public final void x() {
        this.k0 = -9223372036854775807L;
        if (this.q0 > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = elapsedRealtime - this.p0;
            int i = this.q0;
            t7b t7bVar = this.P;
            Handler handler = (Handler) t7bVar.b;
            if (handler != null) {
                handler.post(new j1d(t7bVar, i, j));
            }
            this.q0 = 0;
            this.p0 = elapsedRealtime;
        }
    }

    @Override // qj0
    public final void y(gx4[] gx4VarArr, long j, long j2, qc7 qc7Var) {
        caa caaVar = this.r;
        caaVar.getClass();
        int a = caaVar.a();
        if (this.V != null) {
            ArrayDeque arrayDeque = this.R;
            if (!arrayDeque.isEmpty() || this.s0 != 0) {
                arrayDeque.add(new ff3(a, this.Y, j2, this.L));
                return;
            }
        }
        this.V = new ff3(a, -9223372036854775807L, j2, this.L);
    }

    @Override // qj0
    public final void z() {
        ArrayDeque arrayDeque = this.R;
        ff3 ff3Var = !arrayDeque.isEmpty() ? (ff3) arrayDeque.getLast() : this.V;
        if (ff3Var != null) {
            ff3Var.c = this.L;
        }
    }
}
