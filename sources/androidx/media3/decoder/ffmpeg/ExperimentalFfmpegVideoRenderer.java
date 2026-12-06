package androidx.media3.decoder.ffmpeg;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.view.Surface;
import androidx.media3.decoder.VideoDecoderOutputBuffer;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ExperimentalFfmpegVideoRenderer extends yh0 implements qb3 {
    public static final int y0 = ((dkc.g(720, 64) * dkc.g(1280, 64)) * 6144) / 2;
    public final long K;
    public final int L;
    public final bec M;
    public final ar N;
    public final ArrayDeque O;
    public final wb3 P;
    public or4 Q;
    public or4 R;
    public cc3 S;
    public rb3 T;
    public wb3 U;
    public long V;
    public VideoDecoderOutputBuffer W;
    public int X;
    public Object Y;
    public Surface Z;
    public pmc a0;
    public qt3 b0;
    public qt3 c0;
    public byte d0;
    public boolean e0;
    public int f0;
    public long g0;
    public long h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public foc l0;
    public long m0;
    public int n0;
    public int o0;
    public int p0;
    public long q0;
    public tb3 r0;
    public b94 s0;
    public k50 t0;
    public final byte u0;
    public final byte v0;
    public final int w0;
    public ExperimentalFfmpegVideoDecoder x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExperimentalFfmpegVideoRenderer(long j, Handler handler, tnc tncVar, int i) {
        super(2);
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        this.K = j;
        this.L = i;
        this.h0 = -9223372036854775807L;
        this.N = new ar();
        this.O = new ArrayDeque();
        this.P = new wb3(0, 0);
        this.M = new bec(handler, tncVar);
        this.d0 = (byte) 0;
        this.V = -9223372036854775807L;
        this.X = -1;
        this.f0 = 0;
        this.r0 = new tb3();
        this.w0 = availableProcessors;
        this.u0 = (byte) 4;
        this.v0 = (byte) 4;
    }

    @Override // yh0
    public final void B(long j, long j2) {
        if (this.k0) {
            return;
        }
        if (this.Q == null) {
            xp4 xp4Var = this.c;
            xp4Var.b();
            this.P.clear();
            int A = A(xp4Var, this.P, 2);
            if (A != -5) {
                if (A == -4) {
                    u4f.p(this.P.isEndOfStream());
                    this.j0 = true;
                    this.k0 = true;
                    return;
                }
                return;
            }
            P(xp4Var);
        }
        O();
        if (this.T != null) {
            try {
                Trace.beginSection("drainAndFeed");
                while (L(j)) {
                }
                while (M()) {
                }
                Trace.endSection();
                synchronized (this.r0) {
                }
            } catch (ub3 e) {
                vnd.d("DecoderVideoRenderer", "Video codec error", e);
                bec becVar = this.M;
                Handler handler = (Handler) becVar.b;
                if (handler != null) {
                    handler.post(new bnc(becVar, e, (byte) 6));
                }
                throw e(e, this.Q, false, 4003);
            }
        }
    }

    @Override // yh0
    public final int G(or4 or4Var) {
        String str = or4Var.t;
        String str2 = FfmpegLibrary.a;
        return !al7.m(str) ? ez6.a(0, 0, 0, 0) : !FfmpegLibrary.d(str) ? ez6.a(1, 0, 0, 0) : or4Var.X != 0 ? ez6.a(2, 0, 0, 0) : yt7.V1;
    }

    public final rb3 K(or4 or4Var) {
        Trace.beginSection("createFfmpegVideoDecoder");
        int i = or4Var.u;
        if (i == -1) {
            i = y0;
        }
        int i2 = i;
        ExperimentalFfmpegVideoDecoder experimentalFfmpegVideoDecoder = new ExperimentalFfmpegVideoDecoder(this.u0, this.v0, i2, Math.max(this.w0, 1), or4Var);
        this.x0 = experimentalFfmpegVideoDecoder;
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
        VideoDecoderOutputBuffer videoDecoderOutputBuffer = this.W;
        if (videoDecoderOutputBuffer == null) {
            rb3 rb3Var = this.T;
            rb3Var.getClass();
            videoDecoderOutputBuffer = (VideoDecoderOutputBuffer) ((nta) rb3Var).c();
            this.W = videoDecoderOutputBuffer;
            if (videoDecoderOutputBuffer == null) {
                return false;
            }
            tb3 tb3Var = this.r0;
            int i2 = tb3Var.f;
            int i3 = videoDecoderOutputBuffer.skippedOutputBufferCount;
            tb3Var.f = i2 + i3;
            this.p0 -= i3;
        }
        if (videoDecoderOutputBuffer.isEndOfStream()) {
            if (this.d0 == 2) {
                Q();
                O();
                return false;
            }
            this.W.release();
            this.W = null;
            this.k0 = true;
            return false;
        }
        VideoDecoderOutputBuffer videoDecoderOutputBuffer2 = this.W;
        videoDecoderOutputBuffer2.getClass();
        long j3 = videoDecoderOutputBuffer2.timeUs;
        if (this.g0 == -9223372036854775807L) {
            this.g0 = j;
        }
        VideoDecoderOutputBuffer videoDecoderOutputBuffer3 = this.W;
        videoDecoderOutputBuffer3.getClass();
        long j4 = videoDecoderOutputBuffer3.timeUs;
        long j5 = j4 - j;
        if (this.X != -1) {
            this.S.getClass();
            cc3 cc3Var = this.S;
            long j6 = j4 - cc3Var.b;
            if ((cc3Var.d & 1) != 0) {
                long j7 = cc3Var.c;
                if (j7 != -9223372036854775807L && j6 >= j7) {
                    this.r0.f++;
                    videoDecoderOutputBuffer3.release();
                    z = 1;
                    i = 1;
                    j2 = j3;
                }
            }
            ar arVar = this.N;
            or4 or4Var = (or4) arVar.m(j4);
            if (or4Var != null) {
                this.R = or4Var;
            } else if (this.R == null) {
                this.R = (or4) arVar.l();
            }
            int i4 = this.n == 2 ? 1 : 0;
            int i5 = this.f0;
            if (i5 != 0) {
                if (i5 == 1) {
                    i = 1;
                    j2 = j3;
                } else {
                    if (i5 != 3) {
                        fpb.b();
                        return false;
                    }
                    i = 1;
                    j2 = j3;
                    long T = dkc.T(SystemClock.elapsedRealtime()) - this.q0;
                    if (i4 == 0 || j5 >= -30000 || T <= 100000) {
                        i4 = 0;
                    }
                }
                i4 = i;
            } else {
                i = 1;
                j2 = j3;
            }
            if (i4 != 0) {
                or4 or4Var2 = this.R;
                or4Var2.getClass();
                R(videoDecoderOutputBuffer3, j6, or4Var2);
                z = i;
            } else {
                if (this.n != 2 || j == this.g0) {
                    z2 = false;
                } else if (j5 >= -500000 || (F = F(j)) == 0) {
                    if (j5 < -30000) {
                        T(0, i);
                        videoDecoderOutputBuffer3.release();
                    } else {
                        z2 = false;
                        if (j5 < 30000) {
                            or4 or4Var3 = this.R;
                            or4Var3.getClass();
                            R(videoDecoderOutputBuffer3, j6, or4Var3);
                        }
                    }
                    z3 = true;
                    i = 1;
                    z = z3;
                } else {
                    this.r0.j += i;
                    T(F, this.p0);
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
                this.r0.f++;
                videoDecoderOutputBuffer3.release();
                z = i;
            } else {
                i = 1;
                z = 0;
            }
        }
        if (z != 0) {
            this.p0 -= i;
            while (true) {
                ArrayDeque arrayDeque = this.O;
                if (arrayDeque.isEmpty() || j2 < ((cc3) arrayDeque.peek()).a) {
                    break;
                }
                cc3 cc3Var2 = (cc3) arrayDeque.poll();
                cc3Var2.getClass();
                this.S = cc3Var2;
            }
            this.W = null;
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
        ArrayDeque arrayDeque = this.O;
        cc3 cc3Var = !arrayDeque.isEmpty() ? (cc3) arrayDeque.getLast() : this.S;
        cc3Var.getClass();
        c0a c0aVar = this.r;
        c0aVar.getClass();
        cc3Var.d = c0aVar.a();
        rb3 rb3Var = this.T;
        if (rb3Var != null && this.d0 != 2 && !this.j0) {
            wb3 wb3Var = this.U;
            if (wb3Var == null) {
                wb3Var = (wb3) ((nta) rb3Var).d();
                this.U = wb3Var;
            }
            if (this.d0 == 1) {
                wb3Var.setFlags(4);
                rb3 rb3Var2 = this.T;
                rb3Var2.getClass();
                ((nta) rb3Var2).e(wb3Var);
                this.U = null;
                this.d0 = (byte) 2;
                return false;
            }
            xp4 xp4Var = this.c;
            xp4Var.b();
            int A = A(xp4Var, wb3Var, 0);
            if (A == -5) {
                P(xp4Var);
                return true;
            }
            if (A == -4) {
                if (wb3Var.isEndOfStream()) {
                    this.j0 = true;
                    rb3 rb3Var3 = this.T;
                    rb3Var3.getClass();
                    ((nta) rb3Var3).e(wb3Var);
                    this.U = null;
                    return false;
                }
                if (this.i0) {
                    long j = wb3Var.e;
                    or4 or4Var = this.Q;
                    or4Var.getClass();
                    this.N.b(j, or4Var);
                    this.i0 = false;
                }
                wb3Var.e();
                wb3Var.a = this.Q;
                rb3 rb3Var4 = this.T;
                rb3Var4.getClass();
                ((nta) rb3Var4).e(wb3Var);
                this.p0++;
                this.e0 = true;
                this.r0.c++;
                this.V = Math.max(this.V, wb3Var.e);
                this.U = null;
                return true;
            }
            if (A != -3) {
                fpb.b();
                return false;
            }
        }
        return false;
    }

    public final void N() {
        this.p0 = 0;
        if (this.d0 != 0) {
            Q();
            O();
            return;
        }
        this.U = null;
        VideoDecoderOutputBuffer videoDecoderOutputBuffer = this.W;
        if (videoDecoderOutputBuffer != null) {
            videoDecoderOutputBuffer.release();
            this.W = null;
        }
        rb3 rb3Var = this.T;
        rb3Var.getClass();
        nta ntaVar = (nta) rb3Var;
        ntaVar.flush();
        ntaVar.a(this.x);
        this.e0 = false;
    }

    public final void O() {
        bec becVar = this.M;
        if (this.T == null) {
            qt3 qt3Var = this.c0;
            gu2.C(this.b0, qt3Var);
            this.b0 = qt3Var;
            if (qt3Var != null && qt3Var.h() == null && this.b0.g() == null) {
                return;
            }
            try {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (this.t0 == null) {
                    Looper myLooper = Looper.myLooper();
                    myLooper.getClass();
                    this.t0 = new k50(new Handler(myLooper), (byte) 0);
                }
                or4 or4Var = this.Q;
                or4Var.getClass();
                rb3 K = K(or4Var);
                this.T = K;
                ((nta) K).a(this.x);
                ((nta) this.T).p(this, this.t0);
                S(this.X);
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                rb3 rb3Var = this.T;
                rb3Var.getClass();
                String name = rb3Var.getName();
                long j = elapsedRealtime2 - elapsedRealtime;
                Handler handler = (Handler) becVar.b;
                if (handler != null) {
                    handler.post(new q40((Object) becVar, (Object) name, elapsedRealtime2, j, (byte) 17));
                }
                this.r0.a++;
            } catch (OutOfMemoryError e) {
                throw e(e, this.Q, false, 4001);
            } catch (ub3 e2) {
                vnd.d("DecoderVideoRenderer", "Video codec error", e2);
                Handler handler2 = (Handler) becVar.b;
                if (handler2 != null) {
                    handler2.post(new bnc(becVar, e2, (byte) 6));
                }
                throw e(e2, this.Q, false, 4001);
            }
        }
    }

    public final void P(xp4 xp4Var) {
        ac3 ac3Var;
        bec becVar = this.M;
        Handler handler = (Handler) becVar.b;
        this.i0 = true;
        or4 or4Var = (or4) xp4Var.c;
        or4Var.getClass();
        qt3 qt3Var = (qt3) xp4Var.b;
        gu2.C(this.c0, qt3Var);
        this.c0 = qt3Var;
        or4 or4Var2 = this.Q;
        this.Q = or4Var;
        rb3 rb3Var = this.T;
        byte b = 17;
        if (rb3Var == null) {
            O();
            or4 or4Var3 = this.Q;
            or4Var3.getClass();
            if (handler != null) {
                handler.post(new oyb(becVar, or4Var3, (Object) null, b));
                return;
            }
            return;
        }
        if (qt3Var != this.b0) {
            String name = rb3Var.getName();
            or4Var2.getClass();
            ac3Var = new ac3(name, or4Var2, or4Var, 0, 128);
        } else {
            String name2 = rb3Var.getName();
            or4Var2.getClass();
            ac3Var = new ac3(name2, or4Var2, or4Var, 0, 8);
        }
        if (ac3Var.d == 0) {
            if (this.e0) {
                this.d0 = (byte) 1;
            } else {
                Q();
                O();
            }
        }
        or4 or4Var4 = this.Q;
        or4Var4.getClass();
        if (handler != null) {
            handler.post(new oyb(becVar, or4Var4, ac3Var, b));
        }
    }

    public final void Q() {
        this.U = null;
        this.W = null;
        this.d0 = (byte) 0;
        this.e0 = false;
        this.p0 = 0;
        rb3 rb3Var = this.T;
        if (rb3Var != null) {
            this.r0.b++;
            rb3Var.release();
            String name = this.T.getName();
            bec becVar = this.M;
            Handler handler = (Handler) becVar.b;
            if (handler != null) {
                handler.post(new bnc(becVar, name, (byte) 7));
            }
            this.T = null;
        }
        gu2.C(this.b0, null);
        this.b0 = null;
    }

    public final void R(VideoDecoderOutputBuffer videoDecoderOutputBuffer, long j, or4 or4Var) {
        pmc pmcVar = this.a0;
        if (pmcVar != null) {
            this.h.getClass();
            pmcVar.b(j, System.nanoTime(), or4Var, null);
        }
        this.q0 = dkc.T(SystemClock.elapsedRealtime());
        if (videoDecoderOutputBuffer.mode != 1 || this.Z == null) {
            T(0, 1);
            return;
        }
        int i = videoDecoderOutputBuffer.width;
        int i2 = videoDecoderOutputBuffer.height;
        foc focVar = this.l0;
        bec becVar = this.M;
        if (focVar == null || focVar.a != i || focVar.b != i2) {
            foc focVar2 = new foc(i, i2);
            this.l0 = focVar2;
            becVar.v(focVar2);
        }
        Surface surface = this.Z;
        surface.getClass();
        try {
            ExperimentalFfmpegVideoDecoder experimentalFfmpegVideoDecoder = this.x0;
            if (experimentalFfmpegVideoDecoder == null) {
                throw new FfmpegDecoderException("Failed to render output buffer to surface: decoder is not initialized.");
            }
            experimentalFfmpegVideoDecoder.r(videoDecoderOutputBuffer, surface);
            videoDecoderOutputBuffer.release();
            this.o0 = 0;
            this.r0.e++;
            if (this.f0 != 3) {
                this.f0 = 3;
                Object obj = this.Y;
                if (obj != null) {
                    becVar.t(obj);
                }
            }
        } finally {
            videoDecoderOutputBuffer.release();
        }
    }

    public final void S(int i) {
        ExperimentalFfmpegVideoDecoder experimentalFfmpegVideoDecoder = this.x0;
        if (experimentalFfmpegVideoDecoder != null) {
            experimentalFfmpegVideoDecoder.t = i;
        }
    }

    public final void T(int i, int i2) {
        int i3;
        tb3 tb3Var = this.r0;
        tb3Var.h += i;
        int i4 = i + i2;
        tb3Var.g += i4;
        this.n0 += i4;
        int i5 = this.o0 + i4;
        this.o0 = i5;
        tb3Var.i = Math.max(i5, tb3Var.i);
        int i6 = this.L;
        if (i6 <= 0 || (i3 = this.n0) < i6 || i3 <= 0) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.m0;
        int i7 = this.n0;
        bec becVar = this.M;
        Handler handler = (Handler) becVar.b;
        if (handler != null) {
            handler.post(new rnc(becVar, i7, j));
        }
        this.n0 = 0;
        this.m0 = elapsedRealtime;
    }

    @Override // qb3
    public final void a() {
        b94 b94Var = this.s0;
        if (b94Var != null) {
            b94Var.a();
        }
    }

    @Override // qb3
    public final void b() {
        b94 b94Var = this.s0;
        if (b94Var != null) {
            b94Var.a();
        }
    }

    @Override // yh0, fn8
    public final void d(int i, Object obj) {
        int i2;
        Object obj2;
        if (i != 1) {
            if (i == 7) {
                this.a0 = (pmc) obj;
                return;
            } else {
                if (i == 11) {
                    this.s0 = (b94) obj;
                    return;
                }
                return;
            }
        }
        if (obj instanceof Surface) {
            this.Z = (Surface) obj;
            this.X = 1;
            i2 = 1;
        } else {
            this.Z = null;
            i2 = -1;
            this.X = -1;
            obj = null;
        }
        Object obj3 = this.Y;
        bec becVar = this.M;
        if (obj3 == obj) {
            if (obj != null) {
                foc focVar = this.l0;
                if (focVar != null) {
                    becVar.v(focVar);
                }
                if (this.f0 != 3 || (obj2 = this.Y) == null) {
                    return;
                }
                becVar.t(obj2);
                return;
            }
            return;
        }
        this.Y = obj;
        if (obj == null) {
            this.l0 = null;
            this.f0 = Math.min(this.f0, 1);
            return;
        }
        if (this.T != null) {
            S(i2);
        }
        foc focVar2 = this.l0;
        if (focVar2 != null) {
            becVar.v(focVar2);
        }
        this.f0 = Math.min(this.f0, 1);
        if (this.n == 2) {
            long j = this.K;
            this.h0 = j > 0 ? SystemClock.elapsedRealtime() + j : -9223372036854775807L;
        }
    }

    @Override // yh0
    public final void f() {
        if (this.f0 == 0) {
            this.f0 = 1;
        }
    }

    @Override // yh0
    public final String i() {
        return "ExperimentalFfmpegVideoRenderer";
    }

    @Override // yh0
    public final boolean n() {
        return this.k0;
    }

    @Override // yh0
    public final boolean o() {
        if (this.Q != null && ((p() || this.W != null) && (this.f0 == 3 || this.X == -1))) {
            this.h0 = -9223372036854775807L;
            return true;
        }
        if (this.h0 == -9223372036854775807L) {
            return false;
        }
        if (SystemClock.elapsedRealtime() < this.h0) {
            return true;
        }
        this.h0 = -9223372036854775807L;
        return false;
    }

    @Override // yh0
    public final void q() {
        bec becVar = this.M;
        this.Q = null;
        this.S = null;
        this.O.clear();
        this.V = -9223372036854775807L;
        this.l0 = null;
        this.f0 = Math.min(this.f0, 0);
        try {
            gu2.C(this.c0, null);
            this.c0 = null;
            Q();
        } finally {
            becVar.l(this.r0);
        }
    }

    @Override // yh0
    public final void r(boolean z, boolean z2) {
        tb3 tb3Var = new tb3();
        this.r0 = tb3Var;
        bec becVar = this.M;
        Handler handler = (Handler) becVar.b;
        if (handler != null) {
            handler.post(new snc(becVar, tb3Var, (byte) 0));
        }
        this.f0 = z2 ? 1 : 0;
    }

    @Override // yh0
    public final void s(long j, boolean z, boolean z2) {
        this.j0 = false;
        this.k0 = false;
        ArrayDeque arrayDeque = this.O;
        if (!arrayDeque.isEmpty()) {
            this.S = (cc3) arrayDeque.getLast();
        }
        arrayDeque.clear();
        this.V = -9223372036854775807L;
        this.f0 = Math.min(this.f0, 1);
        this.g0 = -9223372036854775807L;
        this.o0 = 0;
        if (this.T != null) {
            N();
        }
        if (z) {
            long j2 = this.K;
            this.h0 = j2 > 0 ? SystemClock.elapsedRealtime() + j2 : -9223372036854775807L;
        } else {
            this.h0 = -9223372036854775807L;
        }
        ar arVar = this.N;
        if (arVar.s() > 0) {
            this.i0 = true;
        }
        arVar.f();
    }

    @Override // yh0
    public final void w() {
        this.n0 = 0;
        this.m0 = SystemClock.elapsedRealtime();
        this.q0 = dkc.T(SystemClock.elapsedRealtime());
    }

    @Override // yh0
    public final void x() {
        this.h0 = -9223372036854775807L;
        if (this.n0 > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = elapsedRealtime - this.m0;
            int i = this.n0;
            bec becVar = this.M;
            Handler handler = (Handler) becVar.b;
            if (handler != null) {
                handler.post(new rnc(becVar, i, j));
            }
            this.n0 = 0;
            this.m0 = elapsedRealtime;
        }
    }

    @Override // yh0
    public final void y(or4[] or4VarArr, long j, long j2, j47 j47Var) {
        c0a c0aVar = this.r;
        c0aVar.getClass();
        int a = c0aVar.a();
        if (this.S != null) {
            ArrayDeque arrayDeque = this.O;
            if (!arrayDeque.isEmpty() || this.p0 != 0) {
                arrayDeque.add(new cc3(a, this.V, j2, this.I));
                return;
            }
        }
        this.S = new cc3(a, -9223372036854775807L, j2, this.I);
    }

    @Override // yh0
    public final void z() {
        ArrayDeque arrayDeque = this.O;
        cc3 cc3Var = !arrayDeque.isEmpty() ? (cc3) arrayDeque.getLast() : this.S;
        if (cc3Var != null) {
            cc3Var.c = this.I;
        }
    }
}
