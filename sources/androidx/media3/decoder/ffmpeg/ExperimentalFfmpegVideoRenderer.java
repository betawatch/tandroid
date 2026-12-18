package androidx.media3.decoder.ffmpeg;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.view.Surface;
import androidx.media3.decoder.VideoDecoderOutputBuffer;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ExperimentalFfmpegVideoRenderer extends qi0 implements rd3 {
    public static final int B0 = ((ovc.g(720, 64) * ovc.g(1280, 64)) * 6144) / 2;
    public ExperimentalFfmpegVideoDecoder A0;
    public final long N;
    public final int O;
    public final iga P;
    public final jr Q;
    public final ArrayDeque R;
    public final xd3 S;
    public ew4 T;
    public ew4 U;
    public de3 V;
    public sd3 W;
    public xd3 X;
    public long Y;
    public VideoDecoderOutputBuffer Z;
    public int a0;
    public Object b0;
    public Surface c0;
    public jyc d0;
    public xw3 e0;
    public xw3 f0;
    public byte g0;
    public boolean h0;
    public int i0;
    public long j0;
    public long k0;
    public boolean l0;
    public boolean m0;
    public boolean n0;
    public b1d o0;
    public long p0;
    public int q0;
    public int r0;
    public int s0;
    public long t0;
    public ud3 u0;
    public zc4 v0;
    public b60 w0;
    public final byte x0;
    public final byte y0;
    public final int z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExperimentalFfmpegVideoRenderer(long j, Handler handler, n0d n0dVar, int i) {
        super(2);
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        this.N = j;
        this.O = i;
        this.k0 = -9223372036854775807L;
        this.Q = new jr();
        this.R = new ArrayDeque();
        this.S = new xd3(0, 0);
        this.P = new iga(handler, n0dVar);
        this.g0 = (byte) 0;
        this.Y = -9223372036854775807L;
        this.a0 = -1;
        this.i0 = 0;
        this.u0 = new ud3();
        this.z0 = availableProcessors;
        this.x0 = (byte) 4;
        this.y0 = (byte) 4;
    }

    @Override // qi0
    public final void B(long j, long j2) {
        if (this.n0) {
            return;
        }
        if (this.T == null) {
            bb4 bb4Var = this.c;
            bb4Var.b();
            this.S.clear();
            int A = A(bb4Var, this.S, 2);
            if (A != -5) {
                if (A == -4) {
                    nif.q(this.S.isEndOfStream());
                    this.m0 = true;
                    this.n0 = true;
                    return;
                }
                return;
            }
            P(bb4Var);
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
            } catch (vd3 e) {
                v0e.e("DecoderVideoRenderer", "Video codec error", e);
                iga igaVar = this.P;
                Handler handler = (Handler) igaVar.b;
                if (handler != null) {
                    handler.post(new gyc(igaVar, e, (byte) 8));
                }
                throw e(e, this.T, false, 4003);
            }
        }
    }

    public final sd3 K(ew4 ew4Var) {
        Trace.beginSection("createFfmpegVideoDecoder");
        int i = ew4Var.u;
        if (i == -1) {
            i = B0;
        }
        int i2 = i;
        ExperimentalFfmpegVideoDecoder experimentalFfmpegVideoDecoder = new ExperimentalFfmpegVideoDecoder(this.x0, this.y0, i2, Math.max(this.z0, 1), ew4Var);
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
            sd3 sd3Var = this.W;
            sd3Var.getClass();
            videoDecoderOutputBuffer = (VideoDecoderOutputBuffer) ((n3b) sd3Var).c();
            this.Z = videoDecoderOutputBuffer;
            if (videoDecoderOutputBuffer == null) {
                return false;
            }
            ud3 ud3Var = this.u0;
            int i2 = ud3Var.f;
            int i3 = videoDecoderOutputBuffer.skippedOutputBufferCount;
            ud3Var.f = i2 + i3;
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
            de3 de3Var = this.V;
            long j6 = j4 - de3Var.b;
            if ((de3Var.d & 1) != 0) {
                long j7 = de3Var.c;
                if (j7 != -9223372036854775807L && j6 >= j7) {
                    this.u0.f++;
                    videoDecoderOutputBuffer3.release();
                    z = 1;
                    i = 1;
                    j2 = j3;
                }
            }
            jr jrVar = this.Q;
            ew4 ew4Var = (ew4) jrVar.n(j4);
            if (ew4Var != null) {
                this.U = ew4Var;
            } else if (this.U == null) {
                this.U = (ew4) jrVar.m();
            }
            int i4 = this.n == 2 ? 1 : 0;
            int i5 = this.i0;
            if (i5 != 0) {
                if (i5 == 1) {
                    i = 1;
                    j2 = j3;
                } else {
                    if (i5 != 3) {
                        wzb.a();
                        return false;
                    }
                    i = 1;
                    j2 = j3;
                    long X = ovc.X(SystemClock.elapsedRealtime()) - this.t0;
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
                ew4 ew4Var2 = this.U;
                ew4Var2.getClass();
                R(videoDecoderOutputBuffer3, j6, ew4Var2);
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
                            ew4 ew4Var3 = this.U;
                            ew4Var3.getClass();
                            R(videoDecoderOutputBuffer3, j6, ew4Var3);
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
                if (arrayDeque.isEmpty() || j2 < ((de3) arrayDeque.peek()).a) {
                    break;
                }
                de3 de3Var2 = (de3) arrayDeque.poll();
                de3Var2.getClass();
                this.V = de3Var2;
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
        de3 de3Var = !arrayDeque.isEmpty() ? (de3) arrayDeque.getLast() : this.V;
        de3Var.getClass();
        o9a o9aVar = this.r;
        o9aVar.getClass();
        de3Var.d = o9aVar.a();
        sd3 sd3Var = this.W;
        if (sd3Var != null && this.g0 != 2 && !this.m0) {
            xd3 xd3Var = this.X;
            if (xd3Var == null) {
                xd3Var = (xd3) ((n3b) sd3Var).d();
                this.X = xd3Var;
            }
            if (this.g0 == 1) {
                xd3Var.setFlags(4);
                sd3 sd3Var2 = this.W;
                sd3Var2.getClass();
                ((n3b) sd3Var2).e(xd3Var);
                this.X = null;
                this.g0 = (byte) 2;
                return false;
            }
            bb4 bb4Var = this.c;
            bb4Var.b();
            int A = A(bb4Var, xd3Var, 0);
            if (A == -5) {
                P(bb4Var);
                return true;
            }
            if (A == -4) {
                if (xd3Var.isEndOfStream()) {
                    this.m0 = true;
                    sd3 sd3Var3 = this.W;
                    sd3Var3.getClass();
                    ((n3b) sd3Var3).e(xd3Var);
                    this.X = null;
                    return false;
                }
                if (this.l0) {
                    long j = xd3Var.e;
                    ew4 ew4Var = this.T;
                    ew4Var.getClass();
                    this.Q.b(j, ew4Var);
                    this.l0 = false;
                }
                xd3Var.e();
                xd3Var.a = this.T;
                sd3 sd3Var4 = this.W;
                sd3Var4.getClass();
                ((n3b) sd3Var4).e(xd3Var);
                this.s0++;
                this.h0 = true;
                this.u0.c++;
                this.Y = Math.max(this.Y, xd3Var.e);
                this.X = null;
                return true;
            }
            if (A != -3) {
                wzb.a();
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
        sd3 sd3Var = this.W;
        sd3Var.getClass();
        n3b n3bVar = (n3b) sd3Var;
        n3bVar.flush();
        n3bVar.a(this.x);
        this.h0 = false;
    }

    public final void O() {
        iga igaVar = this.P;
        if (this.W == null) {
            xw3 xw3Var = this.f0;
            xv2.D(this.e0, xw3Var);
            this.e0 = xw3Var;
            if (xw3Var != null && xw3Var.h() == null && this.e0.g() == null) {
                return;
            }
            try {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (this.w0 == null) {
                    Looper myLooper = Looper.myLooper();
                    myLooper.getClass();
                    this.w0 = new b60(new Handler(myLooper), (byte) 0);
                }
                ew4 ew4Var = this.T;
                ew4Var.getClass();
                sd3 K = K(ew4Var);
                this.W = K;
                ((n3b) K).a(this.x);
                ((n3b) this.W).p(this, this.w0);
                S(this.a0);
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                sd3 sd3Var = this.W;
                sd3Var.getClass();
                String name = sd3Var.getName();
                long j = elapsedRealtime2 - elapsedRealtime;
                Handler handler = (Handler) igaVar.b;
                if (handler != null) {
                    handler.post(new g50((Object) igaVar, (Object) name, elapsedRealtime2, j, (byte) 17));
                }
                this.u0.a++;
            } catch (OutOfMemoryError e) {
                throw e(e, this.T, false, 4001);
            } catch (vd3 e2) {
                v0e.e("DecoderVideoRenderer", "Video codec error", e2);
                Handler handler2 = (Handler) igaVar.b;
                if (handler2 != null) {
                    handler2.post(new gyc(igaVar, e2, (byte) 8));
                }
                throw e(e2, this.T, false, 4001);
            }
        }
    }

    public final void P(bb4 bb4Var) {
        be3 be3Var;
        iga igaVar = this.P;
        Handler handler = (Handler) igaVar.b;
        this.l0 = true;
        ew4 ew4Var = (ew4) bb4Var.c;
        ew4Var.getClass();
        xw3 xw3Var = (xw3) bb4Var.b;
        xv2.D(this.f0, xw3Var);
        this.f0 = xw3Var;
        ew4 ew4Var2 = this.T;
        this.T = ew4Var;
        sd3 sd3Var = this.W;
        byte b = 25;
        if (sd3Var == null) {
            O();
            ew4 ew4Var3 = this.T;
            ew4Var3.getClass();
            if (handler != null) {
                handler.post(new hsb(igaVar, ew4Var3, null, b));
                return;
            }
            return;
        }
        if (xw3Var != this.e0) {
            String name = sd3Var.getName();
            ew4Var2.getClass();
            be3Var = new be3(name, ew4Var2, ew4Var, 0, 128);
        } else {
            String name2 = sd3Var.getName();
            ew4Var2.getClass();
            be3Var = new be3(name2, ew4Var2, ew4Var, 0, 8);
        }
        if (be3Var.d == 0) {
            if (this.h0) {
                this.g0 = (byte) 1;
            } else {
                Q();
                O();
            }
        }
        ew4 ew4Var4 = this.T;
        ew4Var4.getClass();
        if (handler != null) {
            handler.post(new hsb(igaVar, ew4Var4, be3Var, b));
        }
    }

    public final void Q() {
        this.X = null;
        this.Z = null;
        this.g0 = (byte) 0;
        this.h0 = false;
        this.s0 = 0;
        sd3 sd3Var = this.W;
        if (sd3Var != null) {
            this.u0.b++;
            sd3Var.release();
            String name = this.W.getName();
            iga igaVar = this.P;
            Handler handler = (Handler) igaVar.b;
            if (handler != null) {
                handler.post(new gyc(igaVar, name, (byte) 9));
            }
            this.W = null;
        }
        xv2.D(this.e0, null);
        this.e0 = null;
    }

    public final void R(VideoDecoderOutputBuffer videoDecoderOutputBuffer, long j, ew4 ew4Var) {
        jyc jycVar = this.d0;
        if (jycVar != null) {
            this.h.getClass();
            jycVar.a(j, System.nanoTime(), ew4Var, null);
        }
        this.t0 = ovc.X(SystemClock.elapsedRealtime());
        if (videoDecoderOutputBuffer.mode != 1 || this.c0 == null) {
            T(0, 1);
            return;
        }
        int i = videoDecoderOutputBuffer.width;
        int i2 = videoDecoderOutputBuffer.height;
        b1d b1dVar = this.o0;
        iga igaVar = this.P;
        if (b1dVar == null || b1dVar.a != i || b1dVar.b != i2) {
            b1d b1dVar2 = new b1d(i, i2);
            this.o0 = b1dVar2;
            igaVar.M(b1dVar2);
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
                    igaVar.J(obj);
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
        ud3 ud3Var = this.u0;
        ud3Var.h += i;
        int i4 = i + i2;
        ud3Var.g += i4;
        this.q0 += i4;
        int i5 = this.r0 + i4;
        this.r0 = i5;
        ud3Var.i = Math.max(i5, ud3Var.i);
        int i6 = this.O;
        if (i6 <= 0 || (i3 = this.q0) < i6 || i3 <= 0) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.p0;
        int i7 = this.q0;
        iga igaVar = this.P;
        Handler handler = (Handler) igaVar.b;
        if (handler != null) {
            handler.post(new l0d(igaVar, i7, j));
        }
        this.q0 = 0;
        this.p0 = elapsedRealtime;
    }

    @Override // rd3
    public final void a() {
        zc4 zc4Var = this.v0;
        if (zc4Var != null) {
            zc4Var.a();
        }
    }

    @Override // rd3
    public final void c() {
        zc4 zc4Var = this.v0;
        if (zc4Var != null) {
            zc4Var.a();
        }
    }

    @Override // qi0, zv8
    public final void d(int i, Object obj) {
        int i2;
        Object obj2;
        if (i != 1) {
            if (i == 7) {
                this.d0 = (jyc) obj;
                return;
            } else {
                if (i == 11) {
                    this.v0 = (zc4) obj;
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
        iga igaVar = this.P;
        if (obj3 == obj) {
            if (obj != null) {
                b1d b1dVar = this.o0;
                if (b1dVar != null) {
                    igaVar.M(b1dVar);
                }
                if (this.i0 != 3 || (obj2 = this.b0) == null) {
                    return;
                }
                igaVar.J(obj2);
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
        b1d b1dVar2 = this.o0;
        if (b1dVar2 != null) {
            igaVar.M(b1dVar2);
        }
        this.i0 = Math.min(this.i0, 1);
        if (this.n == 2) {
            long j = this.N;
            this.k0 = j > 0 ? SystemClock.elapsedRealtime() + j : -9223372036854775807L;
        }
    }

    @Override // qi0
    public final void f() {
        if (this.i0 == 0) {
            this.i0 = 1;
        }
    }

    @Override // qi0
    public final String i() {
        return "ExperimentalFfmpegVideoRenderer";
    }

    @Override // qi0
    public final boolean l() {
        return this.n0;
    }

    @Override // qi0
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

    @Override // qi0
    public final void o() {
        iga igaVar = this.P;
        this.T = null;
        this.V = null;
        this.R.clear();
        this.Y = -9223372036854775807L;
        this.o0 = null;
        this.i0 = Math.min(this.i0, 0);
        try {
            xv2.D(this.f0, null);
            this.f0 = null;
            Q();
        } finally {
            igaVar.v(this.u0);
        }
    }

    @Override // qi0
    public final void q(boolean z, boolean z2) {
        ud3 ud3Var = new ud3();
        this.u0 = ud3Var;
        iga igaVar = this.P;
        Handler handler = (Handler) igaVar.b;
        if (handler != null) {
            handler.post(new m0d(igaVar, ud3Var, (byte) 0));
        }
        this.i0 = z2 ? 1 : 0;
    }

    @Override // qi0
    public final void s(long j, boolean z, boolean z2) {
        this.m0 = false;
        this.n0 = false;
        ArrayDeque arrayDeque = this.R;
        if (!arrayDeque.isEmpty()) {
            this.V = (de3) arrayDeque.getLast();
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
        jr jrVar = this.Q;
        if (jrVar.u() > 0) {
            this.l0 = true;
        }
        jrVar.g();
    }

    @Override // qi0
    public final void w() {
        this.q0 = 0;
        this.p0 = SystemClock.elapsedRealtime();
        this.t0 = ovc.X(SystemClock.elapsedRealtime());
    }

    @Override // qi0
    public final void x() {
        this.k0 = -9223372036854775807L;
        if (this.q0 > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = elapsedRealtime - this.p0;
            int i = this.q0;
            iga igaVar = this.P;
            Handler handler = (Handler) igaVar.b;
            if (handler != null) {
                handler.post(new l0d(igaVar, i, j));
            }
            this.q0 = 0;
            this.p0 = elapsedRealtime;
        }
    }

    @Override // qi0
    public final void y(ew4[] ew4VarArr, long j, long j2, sb7 sb7Var) {
        o9a o9aVar = this.r;
        o9aVar.getClass();
        int a = o9aVar.a();
        if (this.V != null) {
            ArrayDeque arrayDeque = this.R;
            if (!arrayDeque.isEmpty() || this.s0 != 0) {
                arrayDeque.add(new de3(a, this.Y, j2, this.L));
                return;
            }
        }
        this.V = new de3(a, -9223372036854775807L, j2, this.L);
    }

    @Override // qi0
    public final void z() {
        ArrayDeque arrayDeque = this.R;
        de3 de3Var = !arrayDeque.isEmpty() ? (de3) arrayDeque.getLast() : this.V;
        if (de3Var != null) {
            de3Var.c = this.L;
        }
    }
}
