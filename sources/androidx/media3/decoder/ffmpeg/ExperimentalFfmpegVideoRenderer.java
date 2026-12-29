package androidx.media3.decoder.ffmpeg;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.view.Surface;
import androidx.media3.decoder.VideoDecoderOutputBuffer;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ExperimentalFfmpegVideoRenderer extends ui0 implements rb3 {
    public static final int B0 = ((lbf.g(720, 64) * lbf.g(1280, 64)) * 6144) / 2;
    public ExperimentalFfmpegVideoDecoder A0;
    public final long N;
    public final int O;
    public final uk9 P;
    public final ur Q;
    public final ArrayDeque R;
    public final xb3 S;
    public et4 T;
    public et4 U;
    public dc3 V;
    public sb3 W;
    public xb3 X;
    public long Y;
    public VideoDecoderOutputBuffer Z;
    public int a0;
    public Object b0;
    public Surface c0;
    public gef d0;
    public zu3 e0;
    public zu3 f0;
    public byte g0;
    public boolean h0;
    public int i0;
    public long j0;
    public long k0;
    public boolean l0;
    public boolean m0;
    public boolean n0;
    public ahf o0;
    public long p0;
    public int q0;
    public int r0;
    public int s0;
    public long t0;
    public ub3 u0;
    public ja4 v0;
    public k60 w0;
    public final byte x0;
    public final byte y0;
    public final int z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExperimentalFfmpegVideoRenderer(long j, Handler handler, lgf lgfVar, int i) {
        super(2);
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        this.N = j;
        this.O = i;
        this.k0 = -9223372036854775807L;
        this.Q = new ur();
        this.R = new ArrayDeque();
        this.S = new xb3(0, 0);
        this.P = new uk9(handler, lgfVar);
        this.g0 = (byte) 0;
        this.Y = -9223372036854775807L;
        this.a0 = -1;
        this.i0 = 0;
        this.u0 = new ub3();
        this.z0 = availableProcessors;
        this.x0 = (byte) 4;
        this.y0 = (byte) 4;
    }

    @Override // ui0
    public final void B(long j, long j2) {
        if (this.n0) {
            return;
        }
        if (this.T == null) {
            ey3 ey3Var = this.c;
            ey3Var.b();
            this.S.clear();
            int A = A(ey3Var, this.S, 2);
            if (A != -5) {
                if (A == -4) {
                    wyh.q(this.S.isEndOfStream());
                    this.m0 = true;
                    this.n0 = true;
                    return;
                }
                return;
            }
            P(ey3Var);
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
            } catch (vb3 e) {
                tgg.e("DecoderVideoRenderer", "Video codec error", e);
                uk9 uk9Var = this.P;
                Handler handler = (Handler) uk9Var.b;
                if (handler != null) {
                    handler.post(new jaf(uk9Var, e, (byte) 22));
                }
                throw e(e, this.T, false, 4003);
            }
        }
    }

    public final sb3 K(et4 et4Var) {
        Trace.beginSection("createFfmpegVideoDecoder");
        int i = et4Var.u;
        if (i == -1) {
            i = B0;
        }
        int i2 = i;
        ExperimentalFfmpegVideoDecoder experimentalFfmpegVideoDecoder = new ExperimentalFfmpegVideoDecoder(this.x0, this.y0, i2, Math.max(this.z0, 1), et4Var);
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
            sb3 sb3Var = this.W;
            sb3Var.getClass();
            videoDecoderOutputBuffer = (VideoDecoderOutputBuffer) ((vva) sb3Var).c();
            this.Z = videoDecoderOutputBuffer;
            if (videoDecoderOutputBuffer == null) {
                return false;
            }
            ub3 ub3Var = this.u0;
            int i2 = ub3Var.f;
            int i3 = videoDecoderOutputBuffer.skippedOutputBufferCount;
            ub3Var.f = i2 + i3;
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
            dc3 dc3Var = this.V;
            long j6 = j4 - dc3Var.b;
            if ((dc3Var.d & 1) != 0) {
                long j7 = dc3Var.c;
                if (j7 != -9223372036854775807L && j6 >= j7) {
                    this.u0.f++;
                    videoDecoderOutputBuffer3.release();
                    z = 1;
                    i = 1;
                    j2 = j3;
                }
            }
            ur urVar = this.Q;
            et4 et4Var = (et4) urVar.n(j4);
            if (et4Var != null) {
                this.U = et4Var;
            } else if (this.U == null) {
                this.U = (et4) urVar.m();
            }
            int i4 = this.n == 2 ? 1 : 0;
            int i5 = this.i0;
            if (i5 != 0) {
                if (i5 == 1) {
                    i = 1;
                    j2 = j3;
                } else {
                    if (i5 != 3) {
                        rfe.a();
                        return false;
                    }
                    i = 1;
                    j2 = j3;
                    long X = lbf.X(SystemClock.elapsedRealtime()) - this.t0;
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
                et4 et4Var2 = this.U;
                et4Var2.getClass();
                R(videoDecoderOutputBuffer3, j6, et4Var2);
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
                            et4 et4Var3 = this.U;
                            et4Var3.getClass();
                            R(videoDecoderOutputBuffer3, j6, et4Var3);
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
                if (arrayDeque.isEmpty() || j2 < ((dc3) arrayDeque.peek()).a) {
                    break;
                }
                dc3 dc3Var2 = (dc3) arrayDeque.poll();
                dc3Var2.getClass();
                this.V = dc3Var2;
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
        dc3 dc3Var = !arrayDeque.isEmpty() ? (dc3) arrayDeque.getLast() : this.V;
        dc3Var.getClass();
        y2a y2aVar = this.r;
        y2aVar.getClass();
        dc3Var.d = y2aVar.a();
        sb3 sb3Var = this.W;
        if (sb3Var != null && this.g0 != 2 && !this.m0) {
            xb3 xb3Var = this.X;
            if (xb3Var == null) {
                xb3Var = (xb3) ((vva) sb3Var).d();
                this.X = xb3Var;
            }
            if (this.g0 == 1) {
                xb3Var.setFlags(4);
                sb3 sb3Var2 = this.W;
                sb3Var2.getClass();
                ((vva) sb3Var2).e(xb3Var);
                this.X = null;
                this.g0 = (byte) 2;
                return false;
            }
            ey3 ey3Var = this.c;
            ey3Var.b();
            int A = A(ey3Var, xb3Var, 0);
            if (A == -5) {
                P(ey3Var);
                return true;
            }
            if (A == -4) {
                if (xb3Var.isEndOfStream()) {
                    this.m0 = true;
                    sb3 sb3Var3 = this.W;
                    sb3Var3.getClass();
                    ((vva) sb3Var3).e(xb3Var);
                    this.X = null;
                    return false;
                }
                if (this.l0) {
                    long j = xb3Var.e;
                    et4 et4Var = this.T;
                    et4Var.getClass();
                    this.Q.b(j, et4Var);
                    this.l0 = false;
                }
                xb3Var.c();
                xb3Var.a = this.T;
                sb3 sb3Var4 = this.W;
                sb3Var4.getClass();
                ((vva) sb3Var4).e(xb3Var);
                this.s0++;
                this.h0 = true;
                this.u0.c++;
                this.Y = Math.max(this.Y, xb3Var.e);
                this.X = null;
                return true;
            }
            if (A != -3) {
                rfe.a();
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
        sb3 sb3Var = this.W;
        sb3Var.getClass();
        vva vvaVar = (vva) sb3Var;
        vvaVar.flush();
        vvaVar.a(this.x);
        this.h0 = false;
    }

    public final void O() {
        uk9 uk9Var = this.P;
        if (this.W == null) {
            zu3 zu3Var = this.f0;
            eu2.D(this.e0, zu3Var);
            this.e0 = zu3Var;
            if (zu3Var != null && zu3Var.h() == null && this.e0.g() == null) {
                return;
            }
            try {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (this.w0 == null) {
                    Looper myLooper = Looper.myLooper();
                    myLooper.getClass();
                    this.w0 = new k60(new Handler(myLooper), (byte) 0);
                }
                et4 et4Var = this.T;
                et4Var.getClass();
                sb3 K = K(et4Var);
                this.W = K;
                ((vva) K).a(this.x);
                ((vva) this.W).p(this, this.w0);
                S(this.a0);
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                sb3 sb3Var = this.W;
                sb3Var.getClass();
                String name = sb3Var.getName();
                long j = elapsedRealtime2 - elapsedRealtime;
                Handler handler = (Handler) uk9Var.b;
                if (handler != null) {
                    handler.post(new p50((Object) uk9Var, (Object) name, elapsedRealtime2, j, (byte) 18));
                }
                this.u0.a++;
            } catch (OutOfMemoryError e) {
                throw e(e, this.T, false, 4001);
            } catch (vb3 e2) {
                tgg.e("DecoderVideoRenderer", "Video codec error", e2);
                Handler handler2 = (Handler) uk9Var.b;
                if (handler2 != null) {
                    handler2.post(new jaf(uk9Var, e2, (byte) 22));
                }
                throw e(e2, this.T, false, 4001);
            }
        }
    }

    public final void P(ey3 ey3Var) {
        bc3 bc3Var;
        uk9 uk9Var = this.P;
        Handler handler = (Handler) uk9Var.b;
        this.l0 = true;
        et4 et4Var = (et4) ey3Var.c;
        et4Var.getClass();
        zu3 zu3Var = (zu3) ey3Var.b;
        eu2.D(this.f0, zu3Var);
        this.f0 = zu3Var;
        et4 et4Var2 = this.T;
        this.T = et4Var;
        sb3 sb3Var = this.W;
        byte b = 2;
        if (sb3Var == null) {
            O();
            et4 et4Var3 = this.T;
            et4Var3.getClass();
            if (handler != null) {
                handler.post(new def(uk9Var, et4Var3, null, b));
                return;
            }
            return;
        }
        if (zu3Var != this.e0) {
            String name = sb3Var.getName();
            et4Var2.getClass();
            bc3Var = new bc3(name, et4Var2, et4Var, 0, 128);
        } else {
            String name2 = sb3Var.getName();
            et4Var2.getClass();
            bc3Var = new bc3(name2, et4Var2, et4Var, 0, 8);
        }
        if (bc3Var.d == 0) {
            if (this.h0) {
                this.g0 = (byte) 1;
            } else {
                Q();
                O();
            }
        }
        et4 et4Var4 = this.T;
        et4Var4.getClass();
        if (handler != null) {
            handler.post(new def(uk9Var, et4Var4, bc3Var, b));
        }
    }

    public final void Q() {
        this.X = null;
        this.Z = null;
        this.g0 = (byte) 0;
        this.h0 = false;
        this.s0 = 0;
        sb3 sb3Var = this.W;
        if (sb3Var != null) {
            this.u0.b++;
            sb3Var.release();
            String name = this.W.getName();
            uk9 uk9Var = this.P;
            Handler handler = (Handler) uk9Var.b;
            if (handler != null) {
                handler.post(new jaf(uk9Var, name, (byte) 23));
            }
            this.W = null;
        }
        eu2.D(this.e0, null);
        this.e0 = null;
    }

    public final void R(VideoDecoderOutputBuffer videoDecoderOutputBuffer, long j, et4 et4Var) {
        gef gefVar = this.d0;
        if (gefVar != null) {
            this.h.getClass();
            gefVar.a(j, System.nanoTime(), et4Var, null);
        }
        this.t0 = lbf.X(SystemClock.elapsedRealtime());
        if (videoDecoderOutputBuffer.mode != 1 || this.c0 == null) {
            T(0, 1);
            return;
        }
        int i = videoDecoderOutputBuffer.width;
        int i2 = videoDecoderOutputBuffer.height;
        ahf ahfVar = this.o0;
        uk9 uk9Var = this.P;
        if (ahfVar == null || ahfVar.a != i || ahfVar.b != i2) {
            ahf ahfVar2 = new ahf(i, i2);
            this.o0 = ahfVar2;
            uk9Var.N0(ahfVar2);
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
                    uk9Var.M0(obj);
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
        ub3 ub3Var = this.u0;
        ub3Var.h += i;
        int i4 = i + i2;
        ub3Var.g += i4;
        this.q0 += i4;
        int i5 = this.r0 + i4;
        this.r0 = i5;
        ub3Var.i = Math.max(i5, ub3Var.i);
        int i6 = this.O;
        if (i6 <= 0 || (i3 = this.q0) < i6 || i3 <= 0) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.p0;
        int i7 = this.q0;
        uk9 uk9Var = this.P;
        Handler handler = (Handler) uk9Var.b;
        if (handler != null) {
            handler.post(new jgf(uk9Var, i7, j));
        }
        this.q0 = 0;
        this.p0 = elapsedRealtime;
    }

    @Override // rb3
    public final void a() {
        ja4 ja4Var = this.v0;
        if (ja4Var != null) {
            ja4Var.a();
        }
    }

    @Override // rb3
    public final void b() {
        ja4 ja4Var = this.v0;
        if (ja4Var != null) {
            ja4Var.a();
        }
    }

    @Override // ui0, pq8
    public final void d(int i, Object obj) {
        int i2;
        Object obj2;
        if (i != 1) {
            if (i == 7) {
                this.d0 = (gef) obj;
                return;
            } else {
                if (i == 11) {
                    this.v0 = (ja4) obj;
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
        uk9 uk9Var = this.P;
        if (obj3 == obj) {
            if (obj != null) {
                ahf ahfVar = this.o0;
                if (ahfVar != null) {
                    uk9Var.N0(ahfVar);
                }
                if (this.i0 != 3 || (obj2 = this.b0) == null) {
                    return;
                }
                uk9Var.M0(obj2);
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
        ahf ahfVar2 = this.o0;
        if (ahfVar2 != null) {
            uk9Var.N0(ahfVar2);
        }
        this.i0 = Math.min(this.i0, 1);
        if (this.n == 2) {
            long j = this.N;
            this.k0 = j > 0 ? SystemClock.elapsedRealtime() + j : -9223372036854775807L;
        }
    }

    @Override // ui0
    public final void f() {
        if (this.i0 == 0) {
            this.i0 = 1;
        }
    }

    @Override // ui0
    public final String i() {
        return "ExperimentalFfmpegVideoRenderer";
    }

    @Override // ui0
    public final boolean l() {
        return this.n0;
    }

    @Override // ui0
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

    @Override // ui0
    public final void p() {
        uk9 uk9Var = this.P;
        this.T = null;
        this.V = null;
        this.R.clear();
        this.Y = -9223372036854775807L;
        this.o0 = null;
        this.i0 = Math.min(this.i0, 0);
        try {
            eu2.D(this.f0, null);
            this.f0 = null;
            Q();
        } finally {
            uk9Var.o0(this.u0);
        }
    }

    @Override // ui0
    public final void q(boolean z, boolean z2) {
        ub3 ub3Var = new ub3();
        this.u0 = ub3Var;
        uk9 uk9Var = this.P;
        Handler handler = (Handler) uk9Var.b;
        if (handler != null) {
            handler.post(new kgf(uk9Var, ub3Var, (byte) 0));
        }
        this.i0 = z2 ? 1 : 0;
    }

    @Override // ui0
    public final void r(long j, boolean z, boolean z2) {
        this.m0 = false;
        this.n0 = false;
        ArrayDeque arrayDeque = this.R;
        if (!arrayDeque.isEmpty()) {
            this.V = (dc3) arrayDeque.getLast();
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
        ur urVar = this.Q;
        if (urVar.u() > 0) {
            this.l0 = true;
        }
        urVar.g();
    }

    @Override // ui0
    public final void w() {
        this.q0 = 0;
        this.p0 = SystemClock.elapsedRealtime();
        this.t0 = lbf.X(SystemClock.elapsedRealtime());
    }

    @Override // ui0
    public final void x() {
        this.k0 = -9223372036854775807L;
        if (this.q0 > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = elapsedRealtime - this.p0;
            int i = this.q0;
            uk9 uk9Var = this.P;
            Handler handler = (Handler) uk9Var.b;
            if (handler != null) {
                handler.post(new jgf(uk9Var, i, j));
            }
            this.q0 = 0;
            this.p0 = elapsedRealtime;
        }
    }

    @Override // ui0
    public final void y(et4[] et4VarArr, long j, long j2, h77 h77Var) {
        y2a y2aVar = this.r;
        y2aVar.getClass();
        int a = y2aVar.a();
        if (this.V != null) {
            ArrayDeque arrayDeque = this.R;
            if (!arrayDeque.isEmpty() || this.s0 != 0) {
                arrayDeque.add(new dc3(a, this.Y, j2, this.L));
                return;
            }
        }
        this.V = new dc3(a, -9223372036854775807L, j2, this.L);
    }

    @Override // ui0
    public final void z() {
        ArrayDeque arrayDeque = this.R;
        dc3 dc3Var = !arrayDeque.isEmpty() ? (dc3) arrayDeque.getLast() : this.V;
        if (dc3Var != null) {
            dc3Var.c = this.L;
        }
    }
}
