package androidx.media3.decoder.ffmpeg;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.view.Surface;
import androidx.media3.decoder.VideoDecoderOutputBuffer;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ExperimentalFfmpegVideoRenderer extends ui0 implements qb3 {
    public static final int B0 = ((t7f.g(720, 64) * t7f.g(1280, 64)) * 6144) / 2;
    public ExperimentalFfmpegVideoDecoder A0;
    public final long N;
    public final int O;
    public final cj9 P;
    public final ur Q;
    public final ArrayDeque R;
    public final wb3 S;
    public dt4 T;
    public dt4 U;
    public cc3 V;
    public rb3 W;
    public wb3 X;
    public long Y;
    public VideoDecoderOutputBuffer Z;
    public int a0;
    public Object b0;
    public Surface c0;
    public kaf d0;
    public yu3 e0;
    public yu3 f0;
    public byte g0;
    public boolean h0;
    public int i0;
    public long j0;
    public long k0;
    public boolean l0;
    public boolean m0;
    public boolean n0;
    public edf o0;
    public long p0;
    public int q0;
    public int r0;
    public int s0;
    public long t0;
    public tb3 u0;
    public ia4 v0;
    public k60 w0;
    public final byte x0;
    public final byte y0;
    public final int z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExperimentalFfmpegVideoRenderer(long j, Handler handler, pcf pcfVar, int i) {
        super(2);
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        this.N = j;
        this.O = i;
        this.k0 = -9223372036854775807L;
        this.Q = new ur();
        this.R = new ArrayDeque();
        this.S = new wb3(0, 0);
        this.P = new cj9(handler, pcfVar);
        this.g0 = (byte) 0;
        this.Y = -9223372036854775807L;
        this.a0 = -1;
        this.i0 = 0;
        this.u0 = new tb3();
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
            dy3 dy3Var = this.c;
            dy3Var.b();
            this.S.clear();
            int A = A(dy3Var, this.S, 2);
            if (A != -5) {
                if (A == -4) {
                    evh.q(this.S.isEndOfStream());
                    this.m0 = true;
                    this.n0 = true;
                    return;
                }
                return;
            }
            P(dy3Var);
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
            } catch (ub3 e) {
                cdg.e("DecoderVideoRenderer", "Video codec error", e);
                cj9 cj9Var = this.P;
                Handler handler = (Handler) cj9Var.b;
                if (handler != null) {
                    handler.post(new g7f((Object) cj9Var, (Object) e, (byte) 15));
                }
                throw e(e, this.T, false, 4003);
            }
        }
    }

    public final rb3 K(dt4 dt4Var) {
        Trace.beginSection("createFfmpegVideoDecoder");
        int i = dt4Var.u;
        if (i == -1) {
            i = B0;
        }
        int i2 = i;
        ExperimentalFfmpegVideoDecoder experimentalFfmpegVideoDecoder = new ExperimentalFfmpegVideoDecoder(this.x0, this.y0, i2, Math.max(this.z0, 1), dt4Var);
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
            rb3 rb3Var = this.W;
            rb3Var.getClass();
            videoDecoderOutputBuffer = (VideoDecoderOutputBuffer) ((bua) rb3Var).c();
            this.Z = videoDecoderOutputBuffer;
            if (videoDecoderOutputBuffer == null) {
                return false;
            }
            tb3 tb3Var = this.u0;
            int i2 = tb3Var.f;
            int i3 = videoDecoderOutputBuffer.skippedOutputBufferCount;
            tb3Var.f = i2 + i3;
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
            cc3 cc3Var = this.V;
            long j6 = j4 - cc3Var.b;
            if ((cc3Var.d & 1) != 0) {
                long j7 = cc3Var.c;
                if (j7 != -9223372036854775807L && j6 >= j7) {
                    this.u0.f++;
                    videoDecoderOutputBuffer3.release();
                    z = 1;
                    i = 1;
                    j2 = j3;
                }
            }
            ur urVar = this.Q;
            dt4 dt4Var = (dt4) urVar.n(j4);
            if (dt4Var != null) {
                this.U = dt4Var;
            } else if (this.U == null) {
                this.U = (dt4) urVar.m();
            }
            int i4 = this.n == 2 ? 1 : 0;
            int i5 = this.i0;
            if (i5 != 0) {
                if (i5 == 1) {
                    i = 1;
                    j2 = j3;
                } else {
                    if (i5 != 3) {
                        vce.a();
                        return false;
                    }
                    i = 1;
                    j2 = j3;
                    long X = t7f.X(SystemClock.elapsedRealtime()) - this.t0;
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
                dt4 dt4Var2 = this.U;
                dt4Var2.getClass();
                R(videoDecoderOutputBuffer3, j6, dt4Var2);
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
                            dt4 dt4Var3 = this.U;
                            dt4Var3.getClass();
                            R(videoDecoderOutputBuffer3, j6, dt4Var3);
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
                if (arrayDeque.isEmpty() || j2 < ((cc3) arrayDeque.peek()).a) {
                    break;
                }
                cc3 cc3Var2 = (cc3) arrayDeque.poll();
                cc3Var2.getClass();
                this.V = cc3Var2;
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
        cc3 cc3Var = !arrayDeque.isEmpty() ? (cc3) arrayDeque.getLast() : this.V;
        cc3Var.getClass();
        f1a f1aVar = this.r;
        f1aVar.getClass();
        cc3Var.d = f1aVar.a();
        rb3 rb3Var = this.W;
        if (rb3Var != null && this.g0 != 2 && !this.m0) {
            wb3 wb3Var = this.X;
            if (wb3Var == null) {
                wb3Var = (wb3) ((bua) rb3Var).d();
                this.X = wb3Var;
            }
            if (this.g0 == 1) {
                wb3Var.setFlags(4);
                rb3 rb3Var2 = this.W;
                rb3Var2.getClass();
                ((bua) rb3Var2).e(wb3Var);
                this.X = null;
                this.g0 = (byte) 2;
                return false;
            }
            dy3 dy3Var = this.c;
            dy3Var.b();
            int A = A(dy3Var, wb3Var, 0);
            if (A == -5) {
                P(dy3Var);
                return true;
            }
            if (A == -4) {
                if (wb3Var.isEndOfStream()) {
                    this.m0 = true;
                    rb3 rb3Var3 = this.W;
                    rb3Var3.getClass();
                    ((bua) rb3Var3).e(wb3Var);
                    this.X = null;
                    return false;
                }
                if (this.l0) {
                    long j = wb3Var.e;
                    dt4 dt4Var = this.T;
                    dt4Var.getClass();
                    this.Q.b(j, dt4Var);
                    this.l0 = false;
                }
                wb3Var.c();
                wb3Var.a = this.T;
                rb3 rb3Var4 = this.W;
                rb3Var4.getClass();
                ((bua) rb3Var4).e(wb3Var);
                this.s0++;
                this.h0 = true;
                this.u0.c++;
                this.Y = Math.max(this.Y, wb3Var.e);
                this.X = null;
                return true;
            }
            if (A != -3) {
                vce.a();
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
        rb3 rb3Var = this.W;
        rb3Var.getClass();
        bua buaVar = (bua) rb3Var;
        buaVar.flush();
        buaVar.a(this.x);
        this.h0 = false;
    }

    public final void O() {
        cj9 cj9Var = this.P;
        if (this.W == null) {
            yu3 yu3Var = this.f0;
            du2.D(this.e0, yu3Var);
            this.e0 = yu3Var;
            if (yu3Var != null && yu3Var.h() == null && this.e0.g() == null) {
                return;
            }
            try {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (this.w0 == null) {
                    Looper myLooper = Looper.myLooper();
                    myLooper.getClass();
                    this.w0 = new k60(new Handler(myLooper), (byte) 0);
                }
                dt4 dt4Var = this.T;
                dt4Var.getClass();
                rb3 K = K(dt4Var);
                this.W = K;
                ((bua) K).a(this.x);
                ((bua) this.W).p(this, this.w0);
                S(this.a0);
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                rb3 rb3Var = this.W;
                rb3Var.getClass();
                String name = rb3Var.getName();
                long j = elapsedRealtime2 - elapsedRealtime;
                Handler handler = (Handler) cj9Var.b;
                if (handler != null) {
                    handler.post(new p50((Object) cj9Var, (Object) name, elapsedRealtime2, j, (byte) 17));
                }
                this.u0.a++;
            } catch (OutOfMemoryError e) {
                throw e(e, this.T, false, 4001);
            } catch (ub3 e2) {
                cdg.e("DecoderVideoRenderer", "Video codec error", e2);
                Handler handler2 = (Handler) cj9Var.b;
                if (handler2 != null) {
                    handler2.post(new g7f((Object) cj9Var, (Object) e2, (byte) 15));
                }
                throw e(e2, this.T, false, 4001);
            }
        }
    }

    public final void P(dy3 dy3Var) {
        ac3 ac3Var;
        cj9 cj9Var = this.P;
        Handler handler = (Handler) cj9Var.b;
        this.l0 = true;
        dt4 dt4Var = (dt4) dy3Var.c;
        dt4Var.getClass();
        yu3 yu3Var = (yu3) dy3Var.b;
        du2.D(this.f0, yu3Var);
        this.f0 = yu3Var;
        dt4 dt4Var2 = this.T;
        this.T = dt4Var;
        rb3 rb3Var = this.W;
        byte b = 0;
        if (rb3Var == null) {
            O();
            dt4 dt4Var3 = this.T;
            dt4Var3.getClass();
            if (handler != null) {
                handler.post(new ocf(cj9Var, dt4Var3, null, b));
                return;
            }
            return;
        }
        if (yu3Var != this.e0) {
            String name = rb3Var.getName();
            dt4Var2.getClass();
            ac3Var = new ac3(name, dt4Var2, dt4Var, 0, 128);
        } else {
            String name2 = rb3Var.getName();
            dt4Var2.getClass();
            ac3Var = new ac3(name2, dt4Var2, dt4Var, 0, 8);
        }
        if (ac3Var.d == 0) {
            if (this.h0) {
                this.g0 = (byte) 1;
            } else {
                Q();
                O();
            }
        }
        dt4 dt4Var4 = this.T;
        dt4Var4.getClass();
        if (handler != null) {
            handler.post(new ocf(cj9Var, dt4Var4, ac3Var, b));
        }
    }

    public final void Q() {
        this.X = null;
        this.Z = null;
        this.g0 = (byte) 0;
        this.h0 = false;
        this.s0 = 0;
        rb3 rb3Var = this.W;
        if (rb3Var != null) {
            this.u0.b++;
            rb3Var.release();
            String name = this.W.getName();
            cj9 cj9Var = this.P;
            Handler handler = (Handler) cj9Var.b;
            if (handler != null) {
                handler.post(new g7f((Object) cj9Var, name, (byte) 16));
            }
            this.W = null;
        }
        du2.D(this.e0, null);
        this.e0 = null;
    }

    public final void R(VideoDecoderOutputBuffer videoDecoderOutputBuffer, long j, dt4 dt4Var) {
        kaf kafVar = this.d0;
        if (kafVar != null) {
            this.h.getClass();
            kafVar.a(j, System.nanoTime(), dt4Var, null);
        }
        this.t0 = t7f.X(SystemClock.elapsedRealtime());
        if (videoDecoderOutputBuffer.mode != 1 || this.c0 == null) {
            T(0, 1);
            return;
        }
        int i = videoDecoderOutputBuffer.width;
        int i2 = videoDecoderOutputBuffer.height;
        edf edfVar = this.o0;
        cj9 cj9Var = this.P;
        if (edfVar == null || edfVar.a != i || edfVar.b != i2) {
            edf edfVar2 = new edf(i, i2);
            this.o0 = edfVar2;
            cj9Var.N0(edfVar2);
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
                    cj9Var.M0(obj);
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
        tb3 tb3Var = this.u0;
        tb3Var.h += i;
        int i4 = i + i2;
        tb3Var.g += i4;
        this.q0 += i4;
        int i5 = this.r0 + i4;
        this.r0 = i5;
        tb3Var.i = Math.max(i5, tb3Var.i);
        int i6 = this.O;
        if (i6 <= 0 || (i3 = this.q0) < i6 || i3 <= 0) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.p0;
        int i7 = this.q0;
        cj9 cj9Var = this.P;
        Handler handler = (Handler) cj9Var.b;
        if (handler != null) {
            handler.post(new mcf(cj9Var, i7, j));
        }
        this.q0 = 0;
        this.p0 = elapsedRealtime;
    }

    @Override // qb3
    public final void a() {
        ia4 ia4Var = this.v0;
        if (ia4Var != null) {
            ia4Var.a();
        }
    }

    @Override // qb3
    public final void b() {
        ia4 ia4Var = this.v0;
        if (ia4Var != null) {
            ia4Var.a();
        }
    }

    @Override // ui0, xo8
    public final void d(int i, Object obj) {
        int i2;
        Object obj2;
        if (i != 1) {
            if (i == 7) {
                this.d0 = (kaf) obj;
                return;
            } else {
                if (i == 11) {
                    this.v0 = (ia4) obj;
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
        cj9 cj9Var = this.P;
        if (obj3 == obj) {
            if (obj != null) {
                edf edfVar = this.o0;
                if (edfVar != null) {
                    cj9Var.N0(edfVar);
                }
                if (this.i0 != 3 || (obj2 = this.b0) == null) {
                    return;
                }
                cj9Var.M0(obj2);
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
        edf edfVar2 = this.o0;
        if (edfVar2 != null) {
            cj9Var.N0(edfVar2);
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
        cj9 cj9Var = this.P;
        this.T = null;
        this.V = null;
        this.R.clear();
        this.Y = -9223372036854775807L;
        this.o0 = null;
        this.i0 = Math.min(this.i0, 0);
        try {
            du2.D(this.f0, null);
            this.f0 = null;
            Q();
        } finally {
            cj9Var.u0(this.u0);
        }
    }

    @Override // ui0
    public final void q(boolean z, boolean z2) {
        tb3 tb3Var = new tb3();
        this.u0 = tb3Var;
        cj9 cj9Var = this.P;
        Handler handler = (Handler) cj9Var.b;
        if (handler != null) {
            handler.post(new ncf(cj9Var, tb3Var, (byte) 0));
        }
        this.i0 = z2 ? 1 : 0;
    }

    @Override // ui0
    public final void r(long j, boolean z, boolean z2) {
        this.m0 = false;
        this.n0 = false;
        ArrayDeque arrayDeque = this.R;
        if (!arrayDeque.isEmpty()) {
            this.V = (cc3) arrayDeque.getLast();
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
        this.t0 = t7f.X(SystemClock.elapsedRealtime());
    }

    @Override // ui0
    public final void x() {
        this.k0 = -9223372036854775807L;
        if (this.q0 > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = elapsedRealtime - this.p0;
            int i = this.q0;
            cj9 cj9Var = this.P;
            Handler handler = (Handler) cj9Var.b;
            if (handler != null) {
                handler.post(new mcf(cj9Var, i, j));
            }
            this.q0 = 0;
            this.p0 = elapsedRealtime;
        }
    }

    @Override // ui0
    public final void y(dt4[] dt4VarArr, long j, long j2, a67 a67Var) {
        f1a f1aVar = this.r;
        f1aVar.getClass();
        int a = f1aVar.a();
        if (this.V != null) {
            ArrayDeque arrayDeque = this.R;
            if (!arrayDeque.isEmpty() || this.s0 != 0) {
                arrayDeque.add(new cc3(a, this.Y, j2, this.L));
                return;
            }
        }
        this.V = new cc3(a, -9223372036854775807L, j2, this.L);
    }

    @Override // ui0
    public final void z() {
        ArrayDeque arrayDeque = this.R;
        cc3 cc3Var = !arrayDeque.isEmpty() ? (cc3) arrayDeque.getLast() : this.V;
        if (cc3Var != null) {
            cc3Var.c = this.L;
        }
    }
}
