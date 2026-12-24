package androidx.media3.decoder.ffmpeg;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.view.Surface;
import androidx.media3.decoder.VideoDecoderOutputBuffer;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ExperimentalFfmpegVideoRenderer extends qj0 implements ve3 {
    public static final int B0 = ((ayc.g(720, 64) * ayc.g(1280, 64)) * 6144) / 2;
    public ExperimentalFfmpegVideoDecoder A0;
    public final long N;
    public final int O;
    public final s8b P;
    public final js Q;
    public final ArrayDeque R;
    public final bf3 S;
    public ix4 T;
    public ix4 U;
    public hf3 V;
    public we3 W;
    public bf3 X;
    public long Y;
    public VideoDecoderOutputBuffer Z;
    public int a0;
    public Object b0;
    public Surface c0;
    public u0d d0;
    public fy3 e0;
    public fy3 f0;
    public byte g0;
    public boolean h0;
    public int i0;
    public long j0;
    public long k0;
    public boolean l0;
    public boolean m0;
    public boolean n0;
    public l3d o0;
    public long p0;
    public int q0;
    public int r0;
    public int s0;
    public long t0;
    public ye3 u0;
    public ee4 v0;
    public b70 w0;
    public final byte x0;
    public final byte y0;
    public final int z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExperimentalFfmpegVideoRenderer(long j, Handler handler, x2d x2dVar, int i) {
        super(2);
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        this.N = j;
        this.O = i;
        this.k0 = -9223372036854775807L;
        this.Q = new js();
        this.R = new ArrayDeque();
        this.S = new bf3(0, 0);
        this.P = new s8b(handler, x2dVar);
        this.g0 = (byte) 0;
        this.Y = -9223372036854775807L;
        this.a0 = -1;
        this.i0 = 0;
        this.u0 = new ye3();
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
            aj4 aj4Var = this.c;
            aj4Var.k();
            this.S.clear();
            int A = A(aj4Var, this.S, 2);
            if (A != -5) {
                if (A == -4) {
                    alf.q(this.S.isEndOfStream());
                    this.m0 = true;
                    this.n0 = true;
                    return;
                }
                return;
            }
            P(aj4Var);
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
            } catch (ze3 e) {
                j3e.e("DecoderVideoRenderer", "Video codec error", e);
                s8b s8bVar = this.P;
                Handler handler = (Handler) s8bVar.b;
                if (handler != null) {
                    handler.post(new fxc(s8bVar, e, (byte) 19));
                }
                throw e(e, this.T, false, 4003);
            }
        }
    }

    public final we3 K(ix4 ix4Var) {
        Trace.beginSection("createFfmpegVideoDecoder");
        int i = ix4Var.u;
        if (i == -1) {
            i = B0;
        }
        int i2 = i;
        ExperimentalFfmpegVideoDecoder experimentalFfmpegVideoDecoder = new ExperimentalFfmpegVideoDecoder(this.x0, this.y0, i2, Math.max(this.z0, 1), ix4Var);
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
            we3 we3Var = this.W;
            we3Var.getClass();
            videoDecoderOutputBuffer = (VideoDecoderOutputBuffer) ((j5b) we3Var).c();
            this.Z = videoDecoderOutputBuffer;
            if (videoDecoderOutputBuffer == null) {
                return false;
            }
            ye3 ye3Var = this.u0;
            int i2 = ye3Var.f;
            int i3 = videoDecoderOutputBuffer.skippedOutputBufferCount;
            ye3Var.f = i2 + i3;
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
            hf3 hf3Var = this.V;
            long j6 = j4 - hf3Var.b;
            if ((hf3Var.d & 1) != 0) {
                long j7 = hf3Var.c;
                if (j7 != -9223372036854775807L && j6 >= j7) {
                    this.u0.f++;
                    videoDecoderOutputBuffer3.release();
                    z = 1;
                    i = 1;
                    j2 = j3;
                }
            }
            js jsVar = this.Q;
            ix4 ix4Var = (ix4) jsVar.n(j4);
            if (ix4Var != null) {
                this.U = ix4Var;
            } else if (this.U == null) {
                this.U = (ix4) jsVar.m();
            }
            int i4 = this.n == 2 ? 1 : 0;
            int i5 = this.i0;
            if (i5 != 0) {
                if (i5 == 1) {
                    i = 1;
                    j2 = j3;
                } else {
                    if (i5 != 3) {
                        w5c.e();
                        return false;
                    }
                    i = 1;
                    j2 = j3;
                    long X = ayc.X(SystemClock.elapsedRealtime()) - this.t0;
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
                ix4 ix4Var2 = this.U;
                ix4Var2.getClass();
                R(videoDecoderOutputBuffer3, j6, ix4Var2);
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
                            ix4 ix4Var3 = this.U;
                            ix4Var3.getClass();
                            R(videoDecoderOutputBuffer3, j6, ix4Var3);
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
                if (arrayDeque.isEmpty() || j2 < ((hf3) arrayDeque.peek()).a) {
                    break;
                }
                hf3 hf3Var2 = (hf3) arrayDeque.poll();
                hf3Var2.getClass();
                this.V = hf3Var2;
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
        hf3 hf3Var = !arrayDeque.isEmpty() ? (hf3) arrayDeque.getLast() : this.V;
        hf3Var.getClass();
        cba cbaVar = this.r;
        cbaVar.getClass();
        hf3Var.d = cbaVar.a();
        we3 we3Var = this.W;
        if (we3Var != null && this.g0 != 2 && !this.m0) {
            bf3 bf3Var = this.X;
            if (bf3Var == null) {
                bf3Var = (bf3) ((j5b) we3Var).d();
                this.X = bf3Var;
            }
            if (this.g0 == 1) {
                bf3Var.setFlags(4);
                we3 we3Var2 = this.W;
                we3Var2.getClass();
                ((j5b) we3Var2).e(bf3Var);
                this.X = null;
                this.g0 = (byte) 2;
                return false;
            }
            aj4 aj4Var = this.c;
            aj4Var.k();
            int A = A(aj4Var, bf3Var, 0);
            if (A == -5) {
                P(aj4Var);
                return true;
            }
            if (A == -4) {
                if (bf3Var.isEndOfStream()) {
                    this.m0 = true;
                    we3 we3Var3 = this.W;
                    we3Var3.getClass();
                    ((j5b) we3Var3).e(bf3Var);
                    this.X = null;
                    return false;
                }
                if (this.l0) {
                    long j = bf3Var.e;
                    ix4 ix4Var = this.T;
                    ix4Var.getClass();
                    this.Q.b(j, ix4Var);
                    this.l0 = false;
                }
                bf3Var.c();
                bf3Var.a = this.T;
                we3 we3Var4 = this.W;
                we3Var4.getClass();
                ((j5b) we3Var4).e(bf3Var);
                this.s0++;
                this.h0 = true;
                this.u0.c++;
                this.Y = Math.max(this.Y, bf3Var.e);
                this.X = null;
                return true;
            }
            if (A != -3) {
                w5c.e();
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
        we3 we3Var = this.W;
        we3Var.getClass();
        j5b j5bVar = (j5b) we3Var;
        j5bVar.flush();
        j5bVar.a(this.x);
        this.h0 = false;
    }

    public final void O() {
        s8b s8bVar = this.P;
        if (this.W == null) {
            fy3 fy3Var = this.f0;
            ax2.D(this.e0, fy3Var);
            this.e0 = fy3Var;
            if (fy3Var != null && fy3Var.h() == null && this.e0.g() == null) {
                return;
            }
            try {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (this.w0 == null) {
                    Looper myLooper = Looper.myLooper();
                    myLooper.getClass();
                    this.w0 = new b70(new Handler(myLooper), (byte) 0);
                }
                ix4 ix4Var = this.T;
                ix4Var.getClass();
                we3 K = K(ix4Var);
                this.W = K;
                ((j5b) K).a(this.x);
                ((j5b) this.W).p(this, this.w0);
                S(this.a0);
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                we3 we3Var = this.W;
                we3Var.getClass();
                String name = we3Var.getName();
                long j = elapsedRealtime2 - elapsedRealtime;
                Handler handler = (Handler) s8bVar.b;
                if (handler != null) {
                    handler.post(new g60((Object) s8bVar, (Object) name, elapsedRealtime2, j, (byte) 17));
                }
                this.u0.a++;
            } catch (OutOfMemoryError e) {
                throw e(e, this.T, false, 4001);
            } catch (ze3 e2) {
                j3e.e("DecoderVideoRenderer", "Video codec error", e2);
                Handler handler2 = (Handler) s8bVar.b;
                if (handler2 != null) {
                    handler2.post(new fxc(s8bVar, e2, (byte) 19));
                }
                throw e(e2, this.T, false, 4001);
            }
        }
    }

    public final void P(aj4 aj4Var) {
        ff3 ff3Var;
        s8b s8bVar = this.P;
        Handler handler = (Handler) s8bVar.b;
        this.l0 = true;
        ix4 ix4Var = (ix4) aj4Var.c;
        ix4Var.getClass();
        fy3 fy3Var = (fy3) aj4Var.b;
        ax2.D(this.f0, fy3Var);
        this.f0 = fy3Var;
        ix4 ix4Var2 = this.T;
        this.T = ix4Var;
        we3 we3Var = this.W;
        byte b = 3;
        if (we3Var == null) {
            O();
            ix4 ix4Var3 = this.T;
            ix4Var3.getClass();
            if (handler != null) {
                handler.post(new d0d(s8bVar, ix4Var3, null, b));
                return;
            }
            return;
        }
        if (fy3Var != this.e0) {
            String name = we3Var.getName();
            ix4Var2.getClass();
            ff3Var = new ff3(name, ix4Var2, ix4Var, 0, 128);
        } else {
            String name2 = we3Var.getName();
            ix4Var2.getClass();
            ff3Var = new ff3(name2, ix4Var2, ix4Var, 0, 8);
        }
        if (ff3Var.d == 0) {
            if (this.h0) {
                this.g0 = (byte) 1;
            } else {
                Q();
                O();
            }
        }
        ix4 ix4Var4 = this.T;
        ix4Var4.getClass();
        if (handler != null) {
            handler.post(new d0d(s8bVar, ix4Var4, ff3Var, b));
        }
    }

    public final void Q() {
        this.X = null;
        this.Z = null;
        this.g0 = (byte) 0;
        this.h0 = false;
        this.s0 = 0;
        we3 we3Var = this.W;
        if (we3Var != null) {
            this.u0.b++;
            we3Var.release();
            String name = this.W.getName();
            s8b s8bVar = this.P;
            Handler handler = (Handler) s8bVar.b;
            if (handler != null) {
                handler.post(new fxc(s8bVar, name, (byte) 20));
            }
            this.W = null;
        }
        ax2.D(this.e0, null);
        this.e0 = null;
    }

    public final void R(VideoDecoderOutputBuffer videoDecoderOutputBuffer, long j, ix4 ix4Var) {
        u0d u0dVar = this.d0;
        if (u0dVar != null) {
            this.h.getClass();
            u0dVar.a(j, System.nanoTime(), ix4Var, null);
        }
        this.t0 = ayc.X(SystemClock.elapsedRealtime());
        if (videoDecoderOutputBuffer.mode != 1 || this.c0 == null) {
            T(0, 1);
            return;
        }
        int i = videoDecoderOutputBuffer.width;
        int i2 = videoDecoderOutputBuffer.height;
        l3d l3dVar = this.o0;
        s8b s8bVar = this.P;
        if (l3dVar == null || l3dVar.a != i || l3dVar.b != i2) {
            l3d l3dVar2 = new l3d(i, i2);
            this.o0 = l3dVar2;
            s8bVar.F(l3dVar2);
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
                    s8bVar.D(obj);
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
        ye3 ye3Var = this.u0;
        ye3Var.h += i;
        int i4 = i + i2;
        ye3Var.g += i4;
        this.q0 += i4;
        int i5 = this.r0 + i4;
        this.r0 = i5;
        ye3Var.i = Math.max(i5, ye3Var.i);
        int i6 = this.O;
        if (i6 <= 0 || (i3 = this.q0) < i6 || i3 <= 0) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.p0;
        int i7 = this.q0;
        s8b s8bVar = this.P;
        Handler handler = (Handler) s8bVar.b;
        if (handler != null) {
            handler.post(new v2d(s8bVar, i7, j));
        }
        this.q0 = 0;
        this.p0 = elapsedRealtime;
    }

    @Override // ve3
    public final void a() {
        ee4 ee4Var = this.v0;
        if (ee4Var != null) {
            ee4Var.a();
        }
    }

    @Override // ve3
    public final void c() {
        ee4 ee4Var = this.v0;
        if (ee4Var != null) {
            ee4Var.a();
        }
    }

    @Override // qj0, mx8
    public final void d(int i, Object obj) {
        int i2;
        Object obj2;
        if (i != 1) {
            if (i == 7) {
                this.d0 = (u0d) obj;
                return;
            } else {
                if (i == 11) {
                    this.v0 = (ee4) obj;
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
        s8b s8bVar = this.P;
        if (obj3 == obj) {
            if (obj != null) {
                l3d l3dVar = this.o0;
                if (l3dVar != null) {
                    s8bVar.F(l3dVar);
                }
                if (this.i0 != 3 || (obj2 = this.b0) == null) {
                    return;
                }
                s8bVar.D(obj2);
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
        l3d l3dVar2 = this.o0;
        if (l3dVar2 != null) {
            s8bVar.F(l3dVar2);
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
        s8b s8bVar = this.P;
        this.T = null;
        this.V = null;
        this.R.clear();
        this.Y = -9223372036854775807L;
        this.o0 = null;
        this.i0 = Math.min(this.i0, 0);
        try {
            ax2.D(this.f0, null);
            this.f0 = null;
            Q();
        } finally {
            s8bVar.u(this.u0);
        }
    }

    @Override // qj0
    public final void q(boolean z, boolean z2) {
        ye3 ye3Var = new ye3();
        this.u0 = ye3Var;
        s8b s8bVar = this.P;
        Handler handler = (Handler) s8bVar.b;
        if (handler != null) {
            handler.post(new w2d(s8bVar, ye3Var, (byte) 0));
        }
        this.i0 = z2 ? 1 : 0;
    }

    @Override // qj0
    public final void r(long j, boolean z, boolean z2) {
        this.m0 = false;
        this.n0 = false;
        ArrayDeque arrayDeque = this.R;
        if (!arrayDeque.isEmpty()) {
            this.V = (hf3) arrayDeque.getLast();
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
        this.t0 = ayc.X(SystemClock.elapsedRealtime());
    }

    @Override // qj0
    public final void x() {
        this.k0 = -9223372036854775807L;
        if (this.q0 > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = elapsedRealtime - this.p0;
            int i = this.q0;
            s8b s8bVar = this.P;
            Handler handler = (Handler) s8bVar.b;
            if (handler != null) {
                handler.post(new v2d(s8bVar, i, j));
            }
            this.q0 = 0;
            this.p0 = elapsedRealtime;
        }
    }

    @Override // qj0
    public final void y(ix4[] ix4VarArr, long j, long j2, fd7 fd7Var) {
        cba cbaVar = this.r;
        cbaVar.getClass();
        int a = cbaVar.a();
        if (this.V != null) {
            ArrayDeque arrayDeque = this.R;
            if (!arrayDeque.isEmpty() || this.s0 != 0) {
                arrayDeque.add(new hf3(a, this.Y, j2, this.L));
                return;
            }
        }
        this.V = new hf3(a, -9223372036854775807L, j2, this.L);
    }

    @Override // qj0
    public final void z() {
        ArrayDeque arrayDeque = this.R;
        hf3 hf3Var = !arrayDeque.isEmpty() ? (hf3) arrayDeque.getLast() : this.V;
        if (hf3Var != null) {
            hf3Var.c = this.L;
        }
    }
}
