package androidx.media3.decoder.ffmpeg;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.view.Surface;
import androidx.media3.decoder.VideoDecoderOutputBuffer;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ExperimentalFfmpegVideoRenderer extends oi0 implements ca3 {
    public static final int B0 = ((pjf.g(720, 64) * pjf.g(1280, 64)) * 6144) / 2;
    public ExperimentalFfmpegVideoDecoder A0;
    public final long N;
    public final int O;
    public final xc9 P;
    public final wr Q;
    public final ArrayDeque R;
    public final ia3 S;
    public qq4 T;
    public qq4 U;
    public oa3 V;
    public da3 W;
    public ia3 X;
    public long Y;
    public VideoDecoderOutputBuffer Z;
    public int a0;
    public Object b0;
    public Surface c0;
    public jmf d0;
    public jt3 e0;
    public jt3 f0;
    public byte g0;
    public boolean h0;
    public int i0;
    public long j0;
    public long k0;
    public boolean l0;
    public boolean m0;
    public boolean n0;
    public dpf o0;
    public long p0;
    public int q0;
    public int r0;
    public int s0;
    public long t0;
    public fa3 u0;
    public i84 v0;
    public f60 w0;
    public final byte x0;
    public final byte y0;
    public final int z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExperimentalFfmpegVideoRenderer(long j, Handler handler, nof nofVar, int i) {
        super(2);
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        this.N = j;
        this.O = i;
        this.k0 = -9223372036854775807L;
        this.Q = new wr();
        this.R = new ArrayDeque();
        this.S = new ia3(0, 0);
        this.P = new xc9(handler, nofVar);
        this.g0 = (byte) 0;
        this.Y = -9223372036854775807L;
        this.a0 = -1;
        this.i0 = 0;
        this.u0 = new fa3();
        this.z0 = availableProcessors;
        this.x0 = (byte) 4;
        this.y0 = (byte) 4;
    }

    @Override // oi0
    public final void B(long j, long j2) {
        if (this.n0) {
            return;
        }
        if (this.T == null) {
            oj3 oj3Var = this.c;
            oj3Var.j();
            this.S.clear();
            int A = A(oj3Var, this.S, 2);
            if (A != -5) {
                if (A == -4) {
                    a7i.q(this.S.isEndOfStream());
                    this.m0 = true;
                    this.n0 = true;
                    return;
                }
                return;
            }
            P(oj3Var);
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
            } catch (ga3 e) {
                log.e("DecoderVideoRenderer", "Video codec error", e);
                xc9 xc9Var = this.P;
                Handler handler = (Handler) xc9Var.b;
                if (handler != null) {
                    handler.post(new nif(xc9Var, e, (byte) 22));
                }
                throw e(e, this.T, false, 4003);
            }
        }
    }

    public final da3 K(qq4 qq4Var) {
        Trace.beginSection("createFfmpegVideoDecoder");
        int i = qq4Var.u;
        if (i == -1) {
            i = B0;
        }
        int i2 = i;
        ExperimentalFfmpegVideoDecoder experimentalFfmpegVideoDecoder = new ExperimentalFfmpegVideoDecoder(this.x0, this.y0, i2, Math.max(this.z0, 1), qq4Var);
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
            da3 da3Var = this.W;
            da3Var.getClass();
            videoDecoderOutputBuffer = (VideoDecoderOutputBuffer) ((epa) da3Var).c();
            this.Z = videoDecoderOutputBuffer;
            if (videoDecoderOutputBuffer == null) {
                return false;
            }
            fa3 fa3Var = this.u0;
            int i2 = fa3Var.f;
            int i3 = videoDecoderOutputBuffer.skippedOutputBufferCount;
            fa3Var.f = i2 + i3;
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
            oa3 oa3Var = this.V;
            long j6 = j4 - oa3Var.b;
            if ((oa3Var.d & 1) != 0) {
                long j7 = oa3Var.c;
                if (j7 != -9223372036854775807L && j6 >= j7) {
                    this.u0.f++;
                    videoDecoderOutputBuffer3.release();
                    z = 1;
                    i = 1;
                    j2 = j3;
                }
            }
            wr wrVar = this.Q;
            qq4 qq4Var = (qq4) wrVar.n(j4);
            if (qq4Var != null) {
                this.U = qq4Var;
            } else if (this.U == null) {
                this.U = (qq4) wrVar.m();
            }
            int i4 = this.n == 2 ? 1 : 0;
            int i5 = this.i0;
            if (i5 != 0) {
                if (i5 == 1) {
                    i = 1;
                    j2 = j3;
                } else {
                    if (i5 != 3) {
                        une.a();
                        return false;
                    }
                    i = 1;
                    j2 = j3;
                    long X = pjf.X(SystemClock.elapsedRealtime()) - this.t0;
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
                qq4 qq4Var2 = this.U;
                qq4Var2.getClass();
                R(videoDecoderOutputBuffer3, j6, qq4Var2);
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
                            qq4 qq4Var3 = this.U;
                            qq4Var3.getClass();
                            R(videoDecoderOutputBuffer3, j6, qq4Var3);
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
                if (arrayDeque.isEmpty() || j2 < ((oa3) arrayDeque.peek()).a) {
                    break;
                }
                oa3 oa3Var2 = (oa3) arrayDeque.poll();
                oa3Var2.getClass();
                this.V = oa3Var2;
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
        oa3 oa3Var = !arrayDeque.isEmpty() ? (oa3) arrayDeque.getLast() : this.V;
        oa3Var.getClass();
        ax9 ax9Var = this.r;
        ax9Var.getClass();
        oa3Var.d = ax9Var.a();
        da3 da3Var = this.W;
        if (da3Var != null && this.g0 != 2 && !this.m0) {
            ia3 ia3Var = this.X;
            if (ia3Var == null) {
                ia3Var = (ia3) ((epa) da3Var).d();
                this.X = ia3Var;
            }
            if (this.g0 == 1) {
                ia3Var.setFlags(4);
                da3 da3Var2 = this.W;
                da3Var2.getClass();
                ((epa) da3Var2).e(ia3Var);
                this.X = null;
                this.g0 = (byte) 2;
                return false;
            }
            oj3 oj3Var = this.c;
            oj3Var.j();
            int A = A(oj3Var, ia3Var, 0);
            if (A == -5) {
                P(oj3Var);
                return true;
            }
            if (A == -4) {
                if (ia3Var.isEndOfStream()) {
                    this.m0 = true;
                    da3 da3Var3 = this.W;
                    da3Var3.getClass();
                    ((epa) da3Var3).e(ia3Var);
                    this.X = null;
                    return false;
                }
                if (this.l0) {
                    long j = ia3Var.e;
                    qq4 qq4Var = this.T;
                    qq4Var.getClass();
                    this.Q.b(j, qq4Var);
                    this.l0 = false;
                }
                ia3Var.c();
                ia3Var.a = this.T;
                da3 da3Var4 = this.W;
                da3Var4.getClass();
                ((epa) da3Var4).e(ia3Var);
                this.s0++;
                this.h0 = true;
                this.u0.c++;
                this.Y = Math.max(this.Y, ia3Var.e);
                this.X = null;
                return true;
            }
            if (A != -3) {
                une.a();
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
        da3 da3Var = this.W;
        da3Var.getClass();
        epa epaVar = (epa) da3Var;
        epaVar.flush();
        epaVar.a(this.x);
        this.h0 = false;
    }

    public final void O() {
        xc9 xc9Var = this.P;
        if (this.W == null) {
            jt3 jt3Var = this.f0;
            os2.D(this.e0, jt3Var);
            this.e0 = jt3Var;
            if (jt3Var != null && jt3Var.h() == null && this.e0.g() == null) {
                return;
            }
            try {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (this.w0 == null) {
                    Looper myLooper = Looper.myLooper();
                    myLooper.getClass();
                    this.w0 = new f60(new Handler(myLooper), (byte) 0);
                }
                qq4 qq4Var = this.T;
                qq4Var.getClass();
                da3 K = K(qq4Var);
                this.W = K;
                ((epa) K).a(this.x);
                ((epa) this.W).p(this, this.w0);
                S(this.a0);
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                da3 da3Var = this.W;
                da3Var.getClass();
                String name = da3Var.getName();
                long j = elapsedRealtime2 - elapsedRealtime;
                Handler handler = (Handler) xc9Var.b;
                if (handler != null) {
                    handler.post(new k50((Object) xc9Var, (Object) name, elapsedRealtime2, j, (byte) 18));
                }
                this.u0.a++;
            } catch (ga3 e) {
                log.e("DecoderVideoRenderer", "Video codec error", e);
                Handler handler2 = (Handler) xc9Var.b;
                if (handler2 != null) {
                    handler2.post(new nif(xc9Var, e, (byte) 22));
                }
                throw e(e, this.T, false, 4001);
            } catch (OutOfMemoryError e2) {
                throw e(e2, this.T, false, 4001);
            }
        }
    }

    public final void P(oj3 oj3Var) {
        ma3 ma3Var;
        xc9 xc9Var = this.P;
        Handler handler = (Handler) xc9Var.b;
        this.l0 = true;
        qq4 qq4Var = (qq4) oj3Var.c;
        qq4Var.getClass();
        jt3 jt3Var = (jt3) oj3Var.b;
        os2.D(this.f0, jt3Var);
        this.f0 = jt3Var;
        qq4 qq4Var2 = this.T;
        this.T = qq4Var;
        da3 da3Var = this.W;
        byte b = 2;
        if (da3Var == null) {
            O();
            qq4 qq4Var3 = this.T;
            qq4Var3.getClass();
            if (handler != null) {
                handler.post(new gmf(xc9Var, qq4Var3, null, b));
                return;
            }
            return;
        }
        if (jt3Var != this.e0) {
            String name = da3Var.getName();
            qq4Var2.getClass();
            ma3Var = new ma3(name, qq4Var2, qq4Var, 0, 128);
        } else {
            String name2 = da3Var.getName();
            qq4Var2.getClass();
            ma3Var = new ma3(name2, qq4Var2, qq4Var, 0, 8);
        }
        if (ma3Var.d == 0) {
            if (this.h0) {
                this.g0 = (byte) 1;
            } else {
                Q();
                O();
            }
        }
        qq4 qq4Var4 = this.T;
        qq4Var4.getClass();
        if (handler != null) {
            handler.post(new gmf(xc9Var, qq4Var4, ma3Var, b));
        }
    }

    public final void Q() {
        this.X = null;
        this.Z = null;
        this.g0 = (byte) 0;
        this.h0 = false;
        this.s0 = 0;
        da3 da3Var = this.W;
        if (da3Var != null) {
            this.u0.b++;
            da3Var.release();
            String name = this.W.getName();
            xc9 xc9Var = this.P;
            Handler handler = (Handler) xc9Var.b;
            if (handler != null) {
                handler.post(new nif(xc9Var, name, (byte) 23));
            }
            this.W = null;
        }
        os2.D(this.e0, null);
        this.e0 = null;
    }

    public final void R(VideoDecoderOutputBuffer videoDecoderOutputBuffer, long j, qq4 qq4Var) {
        jmf jmfVar = this.d0;
        if (jmfVar != null) {
            this.h.getClass();
            jmfVar.a(j, System.nanoTime(), qq4Var, null);
        }
        this.t0 = pjf.X(SystemClock.elapsedRealtime());
        if (videoDecoderOutputBuffer.mode != 1 || this.c0 == null) {
            T(0, 1);
            return;
        }
        int i = videoDecoderOutputBuffer.width;
        int i2 = videoDecoderOutputBuffer.height;
        dpf dpfVar = this.o0;
        xc9 xc9Var = this.P;
        if (dpfVar == null || dpfVar.a != i || dpfVar.b != i2) {
            dpf dpfVar2 = new dpf(i, i2);
            this.o0 = dpfVar2;
            xc9Var.U(dpfVar2);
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
                    xc9Var.S(obj);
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
        fa3 fa3Var = this.u0;
        fa3Var.h += i;
        int i4 = i + i2;
        fa3Var.g += i4;
        this.q0 += i4;
        int i5 = this.r0 + i4;
        this.r0 = i5;
        fa3Var.i = Math.max(i5, fa3Var.i);
        int i6 = this.O;
        if (i6 <= 0 || (i3 = this.q0) < i6 || i3 <= 0) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.p0;
        int i7 = this.q0;
        xc9 xc9Var = this.P;
        Handler handler = (Handler) xc9Var.b;
        if (handler != null) {
            handler.post(new lof(xc9Var, i7, j));
        }
        this.q0 = 0;
        this.p0 = elapsedRealtime;
    }

    @Override // ca3
    public final void a() {
        i84 i84Var = this.v0;
        if (i84Var != null) {
            i84Var.a();
        }
    }

    @Override // ca3
    public final void c() {
        i84 i84Var = this.v0;
        if (i84Var != null) {
            i84Var.a();
        }
    }

    @Override // oi0, vl8
    public final void d(int i, Object obj) {
        int i2;
        Object obj2;
        if (i != 1) {
            if (i == 7) {
                this.d0 = (jmf) obj;
                return;
            } else {
                if (i == 11) {
                    this.v0 = (i84) obj;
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
        xc9 xc9Var = this.P;
        if (obj3 == obj) {
            if (obj != null) {
                dpf dpfVar = this.o0;
                if (dpfVar != null) {
                    xc9Var.U(dpfVar);
                }
                if (this.i0 != 3 || (obj2 = this.b0) == null) {
                    return;
                }
                xc9Var.S(obj2);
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
        dpf dpfVar2 = this.o0;
        if (dpfVar2 != null) {
            xc9Var.U(dpfVar2);
        }
        this.i0 = Math.min(this.i0, 1);
        if (this.n == 2) {
            long j = this.N;
            this.k0 = j > 0 ? SystemClock.elapsedRealtime() + j : -9223372036854775807L;
        }
    }

    @Override // oi0
    public final void f() {
        if (this.i0 == 0) {
            this.i0 = 1;
        }
    }

    @Override // oi0
    public final String i() {
        return "ExperimentalFfmpegVideoRenderer";
    }

    @Override // oi0
    public final boolean l() {
        return this.n0;
    }

    @Override // oi0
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

    @Override // oi0
    public final void o() {
        xc9 xc9Var = this.P;
        this.T = null;
        this.V = null;
        this.R.clear();
        this.Y = -9223372036854775807L;
        this.o0 = null;
        this.i0 = Math.min(this.i0, 0);
        try {
            os2.D(this.f0, null);
            this.f0 = null;
            Q();
        } finally {
            xc9Var.t(this.u0);
        }
    }

    @Override // oi0
    public final void p(boolean z, boolean z2) {
        fa3 fa3Var = new fa3();
        this.u0 = fa3Var;
        xc9 xc9Var = this.P;
        Handler handler = (Handler) xc9Var.b;
        if (handler != null) {
            handler.post(new mof(xc9Var, fa3Var, (byte) 0));
        }
        this.i0 = z2 ? 1 : 0;
    }

    @Override // oi0
    public final void r(long j, boolean z, boolean z2) {
        this.m0 = false;
        this.n0 = false;
        ArrayDeque arrayDeque = this.R;
        if (!arrayDeque.isEmpty()) {
            this.V = (oa3) arrayDeque.getLast();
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
        wr wrVar = this.Q;
        if (wrVar.u() > 0) {
            this.l0 = true;
        }
        wrVar.g();
    }

    @Override // oi0
    public final void w() {
        this.q0 = 0;
        this.p0 = SystemClock.elapsedRealtime();
        this.t0 = pjf.X(SystemClock.elapsedRealtime());
    }

    @Override // oi0
    public final void x() {
        this.k0 = -9223372036854775807L;
        if (this.q0 > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = elapsedRealtime - this.p0;
            int i = this.q0;
            xc9 xc9Var = this.P;
            Handler handler = (Handler) xc9Var.b;
            if (handler != null) {
                handler.post(new lof(xc9Var, i, j));
            }
            this.q0 = 0;
            this.p0 = elapsedRealtime;
        }
    }

    @Override // oi0
    public final void y(qq4[] qq4VarArr, long j, long j2, k37 k37Var) {
        ax9 ax9Var = this.r;
        ax9Var.getClass();
        int a = ax9Var.a();
        if (this.V != null) {
            ArrayDeque arrayDeque = this.R;
            if (!arrayDeque.isEmpty() || this.s0 != 0) {
                arrayDeque.add(new oa3(a, this.Y, j2, this.L));
                return;
            }
        }
        this.V = new oa3(a, -9223372036854775807L, j2, this.L);
    }

    @Override // oi0
    public final void z() {
        ArrayDeque arrayDeque = this.R;
        oa3 oa3Var = !arrayDeque.isEmpty() ? (oa3) arrayDeque.getLast() : this.V;
        if (oa3Var != null) {
            oa3Var.c = this.L;
        }
    }
}
