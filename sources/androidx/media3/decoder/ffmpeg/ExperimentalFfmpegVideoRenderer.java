package androidx.media3.decoder.ffmpeg;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.view.Surface;
import androidx.media3.decoder.VideoDecoderOutputBuffer;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ExperimentalFfmpegVideoRenderer extends ni0 implements x83 {
    public static final int B0 = ((ojf.g(720, 64) * ojf.g(1280, 64)) * 6144) / 2;
    public ExperimentalFfmpegVideoDecoder A0;
    public final long N;
    public final int O;
    public final lq8 P;
    public final wr Q;
    public final ArrayDeque R;
    public final d93 S;
    public wo4 T;
    public wo4 U;
    public j93 V;
    public y83 W;
    public d93 X;
    public long Y;
    public VideoDecoderOutputBuffer Z;
    public int a0;
    public Object b0;
    public Surface c0;
    public jmf d0;
    public zr3 e0;
    public zr3 f0;
    public byte g0;
    public boolean h0;
    public int i0;
    public long j0;
    public long k0;
    public boolean l0;
    public boolean m0;
    public boolean n0;
    public bpf o0;
    public long p0;
    public int q0;
    public int r0;
    public int s0;
    public long t0;
    public a93 u0;
    public q64 v0;
    public e60 w0;
    public final byte x0;
    public final byte y0;
    public final int z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExperimentalFfmpegVideoRenderer(long j, Handler handler, mof mofVar, int i) {
        super(2);
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        this.N = j;
        this.O = i;
        this.k0 = -9223372036854775807L;
        this.Q = new wr();
        this.R = new ArrayDeque();
        this.S = new d93(0, 0);
        this.P = new lq8(handler, mofVar);
        this.g0 = (byte) 0;
        this.Y = -9223372036854775807L;
        this.a0 = -1;
        this.i0 = 0;
        this.u0 = new a93();
        this.z0 = availableProcessors;
        this.x0 = (byte) 4;
        this.y0 = (byte) 4;
    }

    @Override // ni0
    public final void B(long j, long j2) {
        if (this.n0) {
            return;
        }
        if (this.T == null) {
            nf3 nf3Var = this.c;
            nf3Var.t();
            this.S.clear();
            int A = A(nf3Var, this.S, 2);
            if (A != -5) {
                if (A == -4) {
                    d7i.q(this.S.isEndOfStream());
                    this.m0 = true;
                    this.n0 = true;
                    return;
                }
                return;
            }
            P(nf3Var);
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
            } catch (b93 e) {
                dog.e("DecoderVideoRenderer", "Video codec error", e);
                lq8 lq8Var = this.P;
                Handler handler = (Handler) lq8Var.b;
                if (handler != null) {
                    handler.post(new mif(lq8Var, e, (byte) 22));
                }
                throw d(e, this.T, false, 4003);
            }
        }
    }

    public final y83 K(wo4 wo4Var) {
        Trace.beginSection("createFfmpegVideoDecoder");
        int i = wo4Var.u;
        if (i == -1) {
            i = B0;
        }
        int i2 = i;
        ExperimentalFfmpegVideoDecoder experimentalFfmpegVideoDecoder = new ExperimentalFfmpegVideoDecoder(this.x0, this.y0, i2, Math.max(this.z0, 1), wo4Var);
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
            y83 y83Var = this.W;
            y83Var.getClass();
            videoDecoderOutputBuffer = (VideoDecoderOutputBuffer) ((hka) y83Var).c();
            this.Z = videoDecoderOutputBuffer;
            if (videoDecoderOutputBuffer == null) {
                return false;
            }
            a93 a93Var = this.u0;
            int i2 = a93Var.f;
            int i3 = videoDecoderOutputBuffer.skippedOutputBufferCount;
            a93Var.f = i2 + i3;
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
            j93 j93Var = this.V;
            long j6 = j4 - j93Var.b;
            if ((j93Var.d & 1) != 0) {
                long j7 = j93Var.c;
                if (j7 != -9223372036854775807L && j6 >= j7) {
                    this.u0.f++;
                    videoDecoderOutputBuffer3.release();
                    z = 1;
                    i = 1;
                    j2 = j3;
                }
            }
            wr wrVar = this.Q;
            wo4 wo4Var = (wo4) wrVar.o(j4);
            if (wo4Var != null) {
                this.U = wo4Var;
            } else if (this.U == null) {
                this.U = (wo4) wrVar.n();
            }
            int i4 = this.n == 2 ? 1 : 0;
            int i5 = this.i0;
            if (i5 != 0) {
                if (i5 == 1) {
                    i = 1;
                    j2 = j3;
                } else {
                    if (i5 != 3) {
                        fce.a();
                        return false;
                    }
                    i = 1;
                    j2 = j3;
                    long X = ojf.X(SystemClock.elapsedRealtime()) - this.t0;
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
                wo4 wo4Var2 = this.U;
                wo4Var2.getClass();
                R(videoDecoderOutputBuffer3, j6, wo4Var2);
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
                            wo4 wo4Var3 = this.U;
                            wo4Var3.getClass();
                            R(videoDecoderOutputBuffer3, j6, wo4Var3);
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
                if (arrayDeque.isEmpty() || j2 < ((j93) arrayDeque.peek()).a) {
                    break;
                }
                j93 j93Var2 = (j93) arrayDeque.poll();
                j93Var2.getClass();
                this.V = j93Var2;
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
        j93 j93Var = !arrayDeque.isEmpty() ? (j93) arrayDeque.getLast() : this.V;
        j93Var.getClass();
        ss9 ss9Var = this.r;
        ss9Var.getClass();
        j93Var.d = ss9Var.a();
        y83 y83Var = this.W;
        if (y83Var != null && this.g0 != 2 && !this.m0) {
            d93 d93Var = this.X;
            if (d93Var == null) {
                d93Var = (d93) ((hka) y83Var).d();
                this.X = d93Var;
            }
            if (this.g0 == 1) {
                d93Var.setFlags(4);
                y83 y83Var2 = this.W;
                y83Var2.getClass();
                ((hka) y83Var2).e(d93Var);
                this.X = null;
                this.g0 = (byte) 2;
                return false;
            }
            nf3 nf3Var = this.c;
            nf3Var.t();
            int A = A(nf3Var, d93Var, 0);
            if (A == -5) {
                P(nf3Var);
                return true;
            }
            if (A == -4) {
                if (d93Var.isEndOfStream()) {
                    this.m0 = true;
                    y83 y83Var3 = this.W;
                    y83Var3.getClass();
                    ((hka) y83Var3).e(d93Var);
                    this.X = null;
                    return false;
                }
                if (this.l0) {
                    long j = d93Var.e;
                    wo4 wo4Var = this.T;
                    wo4Var.getClass();
                    this.Q.b(j, wo4Var);
                    this.l0 = false;
                }
                d93Var.d();
                d93Var.a = this.T;
                y83 y83Var4 = this.W;
                y83Var4.getClass();
                ((hka) y83Var4).e(d93Var);
                this.s0++;
                this.h0 = true;
                this.u0.c++;
                this.Y = Math.max(this.Y, d93Var.e);
                this.X = null;
                return true;
            }
            if (A != -3) {
                fce.a();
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
        y83 y83Var = this.W;
        y83Var.getClass();
        hka hkaVar = (hka) y83Var;
        hkaVar.flush();
        hkaVar.a(this.x);
        this.h0 = false;
    }

    public final void O() {
        lq8 lq8Var = this.P;
        if (this.W == null) {
            zr3 zr3Var = this.f0;
            sr2.D(this.e0, zr3Var);
            this.e0 = zr3Var;
            if (zr3Var != null && zr3Var.h() == null && this.e0.g() == null) {
                return;
            }
            try {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (this.w0 == null) {
                    Looper myLooper = Looper.myLooper();
                    myLooper.getClass();
                    this.w0 = new e60(new Handler(myLooper), (byte) 0);
                }
                wo4 wo4Var = this.T;
                wo4Var.getClass();
                y83 K = K(wo4Var);
                this.W = K;
                ((hka) K).a(this.x);
                ((hka) this.W).p(this, this.w0);
                S(this.a0);
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                y83 y83Var = this.W;
                y83Var.getClass();
                String name = y83Var.getName();
                long j = elapsedRealtime2 - elapsedRealtime;
                Handler handler = (Handler) lq8Var.b;
                if (handler != null) {
                    handler.post(new j50((Object) lq8Var, (Object) name, elapsedRealtime2, j, (byte) 18));
                }
                this.u0.a++;
            } catch (b93 e) {
                dog.e("DecoderVideoRenderer", "Video codec error", e);
                Handler handler2 = (Handler) lq8Var.b;
                if (handler2 != null) {
                    handler2.post(new mif(lq8Var, e, (byte) 22));
                }
                throw d(e, this.T, false, 4001);
            } catch (OutOfMemoryError e2) {
                throw d(e2, this.T, false, 4001);
            }
        }
    }

    public final void P(nf3 nf3Var) {
        h93 h93Var;
        lq8 lq8Var = this.P;
        Handler handler = (Handler) lq8Var.b;
        this.l0 = true;
        wo4 wo4Var = (wo4) nf3Var.c;
        wo4Var.getClass();
        zr3 zr3Var = (zr3) nf3Var.b;
        sr2.D(this.f0, zr3Var);
        this.f0 = zr3Var;
        wo4 wo4Var2 = this.T;
        this.T = wo4Var;
        y83 y83Var = this.W;
        byte b = 2;
        if (y83Var == null) {
            O();
            wo4 wo4Var3 = this.T;
            wo4Var3.getClass();
            if (handler != null) {
                handler.post(new gmf(lq8Var, wo4Var3, null, b));
                return;
            }
            return;
        }
        if (zr3Var != this.e0) {
            String name = y83Var.getName();
            wo4Var2.getClass();
            h93Var = new h93(name, wo4Var2, wo4Var, 0, 128);
        } else {
            String name2 = y83Var.getName();
            wo4Var2.getClass();
            h93Var = new h93(name2, wo4Var2, wo4Var, 0, 8);
        }
        if (h93Var.d == 0) {
            if (this.h0) {
                this.g0 = (byte) 1;
            } else {
                Q();
                O();
            }
        }
        wo4 wo4Var4 = this.T;
        wo4Var4.getClass();
        if (handler != null) {
            handler.post(new gmf(lq8Var, wo4Var4, h93Var, b));
        }
    }

    public final void Q() {
        this.X = null;
        this.Z = null;
        this.g0 = (byte) 0;
        this.h0 = false;
        this.s0 = 0;
        y83 y83Var = this.W;
        if (y83Var != null) {
            this.u0.b++;
            y83Var.release();
            String name = this.W.getName();
            lq8 lq8Var = this.P;
            Handler handler = (Handler) lq8Var.b;
            if (handler != null) {
                handler.post(new mif(lq8Var, name, (byte) 23));
            }
            this.W = null;
        }
        sr2.D(this.e0, null);
        this.e0 = null;
    }

    public final void R(VideoDecoderOutputBuffer videoDecoderOutputBuffer, long j, wo4 wo4Var) {
        jmf jmfVar = this.d0;
        if (jmfVar != null) {
            this.h.getClass();
            jmfVar.b(j, System.nanoTime(), wo4Var, null);
        }
        this.t0 = ojf.X(SystemClock.elapsedRealtime());
        if (videoDecoderOutputBuffer.mode != 1 || this.c0 == null) {
            T(0, 1);
            return;
        }
        int i = videoDecoderOutputBuffer.width;
        int i2 = videoDecoderOutputBuffer.height;
        bpf bpfVar = this.o0;
        lq8 lq8Var = this.P;
        if (bpfVar == null || bpfVar.a != i || bpfVar.b != i2) {
            bpf bpfVar2 = new bpf(i, i2);
            this.o0 = bpfVar2;
            lq8Var.T(bpfVar2);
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
                    lq8Var.R(obj);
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
        a93 a93Var = this.u0;
        a93Var.h += i;
        int i4 = i + i2;
        a93Var.g += i4;
        this.q0 += i4;
        int i5 = this.r0 + i4;
        this.r0 = i5;
        a93Var.i = Math.max(i5, a93Var.i);
        int i6 = this.O;
        if (i6 <= 0 || (i3 = this.q0) < i6 || i3 <= 0) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.p0;
        int i7 = this.q0;
        lq8 lq8Var = this.P;
        Handler handler = (Handler) lq8Var.b;
        if (handler != null) {
            handler.post(new kof(lq8Var, i7, j));
        }
        this.q0 = 0;
        this.p0 = elapsedRealtime;
    }

    @Override // x83
    public final void a() {
        q64 q64Var = this.v0;
        if (q64Var != null) {
            q64Var.a();
        }
    }

    @Override // x83
    public final void b() {
        q64 q64Var = this.v0;
        if (q64Var != null) {
            q64Var.a();
        }
    }

    @Override // ni0, bj8
    public final void c(int i, Object obj) {
        int i2;
        Object obj2;
        if (i != 1) {
            if (i == 7) {
                this.d0 = (jmf) obj;
                return;
            } else {
                if (i == 11) {
                    this.v0 = (q64) obj;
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
        lq8 lq8Var = this.P;
        if (obj3 == obj) {
            if (obj != null) {
                bpf bpfVar = this.o0;
                if (bpfVar != null) {
                    lq8Var.T(bpfVar);
                }
                if (this.i0 != 3 || (obj2 = this.b0) == null) {
                    return;
                }
                lq8Var.R(obj2);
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
        bpf bpfVar2 = this.o0;
        if (bpfVar2 != null) {
            lq8Var.T(bpfVar2);
        }
        this.i0 = Math.min(this.i0, 1);
        if (this.n == 2) {
            long j = this.N;
            this.k0 = j > 0 ? SystemClock.elapsedRealtime() + j : -9223372036854775807L;
        }
    }

    @Override // ni0
    public final void f() {
        if (this.i0 == 0) {
            this.i0 = 1;
        }
    }

    @Override // ni0
    public final String j() {
        return "ExperimentalFfmpegVideoRenderer";
    }

    @Override // ni0
    public final boolean l() {
        return this.n0;
    }

    @Override // ni0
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

    @Override // ni0
    public final void o() {
        lq8 lq8Var = this.P;
        this.T = null;
        this.V = null;
        this.R.clear();
        this.Y = -9223372036854775807L;
        this.o0 = null;
        this.i0 = Math.min(this.i0, 0);
        try {
            sr2.D(this.f0, null);
            this.f0 = null;
            Q();
        } finally {
            lq8Var.s(this.u0);
        }
    }

    @Override // ni0
    public final void p(boolean z, boolean z2) {
        a93 a93Var = new a93();
        this.u0 = a93Var;
        lq8 lq8Var = this.P;
        Handler handler = (Handler) lq8Var.b;
        if (handler != null) {
            handler.post(new lof(lq8Var, a93Var, (byte) 0));
        }
        this.i0 = z2 ? 1 : 0;
    }

    @Override // ni0
    public final void q(long j, boolean z, boolean z2) {
        this.m0 = false;
        this.n0 = false;
        ArrayDeque arrayDeque = this.R;
        if (!arrayDeque.isEmpty()) {
            this.V = (j93) arrayDeque.getLast();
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
        if (wrVar.v() > 0) {
            this.l0 = true;
        }
        wrVar.g();
    }

    @Override // ni0
    public final void w() {
        this.q0 = 0;
        this.p0 = SystemClock.elapsedRealtime();
        this.t0 = ojf.X(SystemClock.elapsedRealtime());
    }

    @Override // ni0
    public final void x() {
        this.k0 = -9223372036854775807L;
        if (this.q0 > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = elapsedRealtime - this.p0;
            int i = this.q0;
            lq8 lq8Var = this.P;
            Handler handler = (Handler) lq8Var.b;
            if (handler != null) {
                handler.post(new kof(lq8Var, i, j));
            }
            this.q0 = 0;
            this.p0 = elapsedRealtime;
        }
    }

    @Override // ni0
    public final void y(wo4[] wo4VarArr, long j, long j2, c17 c17Var) {
        ss9 ss9Var = this.r;
        ss9Var.getClass();
        int a = ss9Var.a();
        if (this.V != null) {
            ArrayDeque arrayDeque = this.R;
            if (!arrayDeque.isEmpty() || this.s0 != 0) {
                arrayDeque.add(new j93(a, this.Y, j2, this.L));
                return;
            }
        }
        this.V = new j93(a, -9223372036854775807L, j2, this.L);
    }

    @Override // ni0
    public final void z() {
        ArrayDeque arrayDeque = this.R;
        j93 j93Var = !arrayDeque.isEmpty() ? (j93) arrayDeque.getLast() : this.V;
        if (j93Var != null) {
            j93Var.c = this.L;
        }
    }
}
