package androidx.media3.decoder.ffmpeg;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.view.Surface;
import androidx.media3.decoder.VideoDecoderOutputBuffer;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ExperimentalFfmpegVideoRenderer extends ei0 implements hc3 {
    public static final int y0 = ((pmc.g(720, 64) * pmc.g(1280, 64)) * 6144) / 2;
    public final long K;
    public final int L;
    public final sgc M;
    public final ir N;
    public final ArrayDeque O;
    public final nc3 P;
    public is4 Q;
    public is4 R;
    public tc3 S;
    public ic3 T;
    public nc3 U;
    public long V;
    public VideoDecoderOutputBuffer W;
    public int X;
    public Object Y;
    public Surface Z;
    public dpc a0;
    public ju3 b0;
    public ju3 c0;
    public byte d0;
    public boolean e0;
    public int f0;
    public long g0;
    public long h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public sqc l0;
    public long m0;
    public int n0;
    public int o0;
    public int p0;
    public long q0;
    public kc3 r0;
    public v94 s0;
    public q50 t0;
    public final byte u0;
    public final byte v0;
    public final int w0;
    public ExperimentalFfmpegVideoDecoder x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExperimentalFfmpegVideoRenderer(long j, Handler handler, hqc hqcVar, int i) {
        super(2);
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        this.K = j;
        this.L = i;
        this.h0 = -9223372036854775807L;
        this.N = new ir();
        this.O = new ArrayDeque();
        this.P = new nc3(0, 0);
        this.M = new sgc(handler, hqcVar);
        this.d0 = (byte) 0;
        this.V = -9223372036854775807L;
        this.X = -1;
        this.f0 = 0;
        this.r0 = new kc3();
        this.w0 = availableProcessors;
        this.u0 = (byte) 4;
        this.v0 = (byte) 4;
    }

    @Override // ei0
    public final void B(long j, long j2) {
        if (this.k0) {
            return;
        }
        if (this.Q == null) {
            rq4 rq4Var = this.c;
            rq4Var.h();
            this.P.clear();
            int A = A(rq4Var, this.P, 2);
            if (A != -5) {
                if (A == -4) {
                    m7f.p(this.P.isEndOfStream());
                    this.j0 = true;
                    this.k0 = true;
                    return;
                }
                return;
            }
            P(rq4Var);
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
            } catch (lc3 e) {
                lqd.d("DecoderVideoRenderer", "Video codec error", e);
                sgc sgcVar = this.M;
                Handler handler = (Handler) sgcVar.b;
                if (handler != null) {
                    handler.post(new flc(sgcVar, e, (byte) 17));
                }
                throw h(e, this.Q, false, 4003);
            }
        }
    }

    @Override // ei0
    public final int G(is4 is4Var) {
        String str = is4Var.t;
        String str2 = FfmpegLibrary.a;
        return !um7.m(str) ? e37.a(0, 0, 0, 0) : !FfmpegLibrary.d(str) ? e37.a(1, 0, 0, 0) : is4Var.X != 0 ? e37.a(2, 0, 0, 0) : sv7.V1;
    }

    public final ic3 K(is4 is4Var) {
        Trace.beginSection("createFfmpegVideoDecoder");
        int i = is4Var.u;
        if (i == -1) {
            i = y0;
        }
        int i2 = i;
        ExperimentalFfmpegVideoDecoder experimentalFfmpegVideoDecoder = new ExperimentalFfmpegVideoDecoder(this.u0, this.v0, i2, Math.max(this.w0, 1), is4Var);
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
            ic3 ic3Var = this.T;
            ic3Var.getClass();
            videoDecoderOutputBuffer = (VideoDecoderOutputBuffer) ((qva) ic3Var).c();
            this.W = videoDecoderOutputBuffer;
            if (videoDecoderOutputBuffer == null) {
                return false;
            }
            kc3 kc3Var = this.r0;
            int i2 = kc3Var.f;
            int i3 = videoDecoderOutputBuffer.skippedOutputBufferCount;
            kc3Var.f = i2 + i3;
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
            tc3 tc3Var = this.S;
            long j6 = j4 - tc3Var.b;
            if ((tc3Var.d & 1) != 0) {
                long j7 = tc3Var.c;
                if (j7 != -9223372036854775807L && j6 >= j7) {
                    this.r0.f++;
                    videoDecoderOutputBuffer3.release();
                    z = 1;
                    i = 1;
                    j2 = j3;
                }
            }
            ir irVar = this.N;
            is4 is4Var = (is4) irVar.m(j4);
            if (is4Var != null) {
                this.R = is4Var;
            } else if (this.R == null) {
                this.R = (is4) irVar.l();
            }
            int i4 = this.n == 2 ? 1 : 0;
            int i5 = this.f0;
            if (i5 != 0) {
                if (i5 == 1) {
                    i = 1;
                    j2 = j3;
                } else {
                    if (i5 != 3) {
                        trb.a();
                        return false;
                    }
                    i = 1;
                    j2 = j3;
                    long T = pmc.T(SystemClock.elapsedRealtime()) - this.q0;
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
                is4 is4Var2 = this.R;
                is4Var2.getClass();
                R(videoDecoderOutputBuffer3, j6, is4Var2);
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
                            is4 is4Var3 = this.R;
                            is4Var3.getClass();
                            R(videoDecoderOutputBuffer3, j6, is4Var3);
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
                if (arrayDeque.isEmpty() || j2 < ((tc3) arrayDeque.peek()).a) {
                    break;
                }
                tc3 tc3Var2 = (tc3) arrayDeque.poll();
                tc3Var2.getClass();
                this.S = tc3Var2;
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
        tc3 tc3Var = !arrayDeque.isEmpty() ? (tc3) arrayDeque.getLast() : this.S;
        tc3Var.getClass();
        y1a y1aVar = this.r;
        y1aVar.getClass();
        tc3Var.d = y1aVar.a();
        ic3 ic3Var = this.T;
        if (ic3Var != null && this.d0 != 2 && !this.j0) {
            nc3 nc3Var = this.U;
            if (nc3Var == null) {
                nc3Var = (nc3) ((qva) ic3Var).d();
                this.U = nc3Var;
            }
            if (this.d0 == 1) {
                nc3Var.setFlags(4);
                ic3 ic3Var2 = this.T;
                ic3Var2.getClass();
                ((qva) ic3Var2).e(nc3Var);
                this.U = null;
                this.d0 = (byte) 2;
                return false;
            }
            rq4 rq4Var = this.c;
            rq4Var.h();
            int A = A(rq4Var, nc3Var, 0);
            if (A == -5) {
                P(rq4Var);
                return true;
            }
            if (A == -4) {
                if (nc3Var.isEndOfStream()) {
                    this.j0 = true;
                    ic3 ic3Var3 = this.T;
                    ic3Var3.getClass();
                    ((qva) ic3Var3).e(nc3Var);
                    this.U = null;
                    return false;
                }
                if (this.i0) {
                    long j = nc3Var.e;
                    is4 is4Var = this.Q;
                    is4Var.getClass();
                    this.N.b(j, is4Var);
                    this.i0 = false;
                }
                nc3Var.e();
                nc3Var.a = this.Q;
                ic3 ic3Var4 = this.T;
                ic3Var4.getClass();
                ((qva) ic3Var4).e(nc3Var);
                this.p0++;
                this.e0 = true;
                this.r0.c++;
                this.V = Math.max(this.V, nc3Var.e);
                this.U = null;
                return true;
            }
            if (A != -3) {
                trb.a();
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
        ic3 ic3Var = this.T;
        ic3Var.getClass();
        qva qvaVar = (qva) ic3Var;
        qvaVar.flush();
        qvaVar.a(this.x);
        this.e0 = false;
    }

    public final void O() {
        sgc sgcVar = this.M;
        if (this.T == null) {
            ju3 ju3Var = this.c0;
            zu2.C(this.b0, ju3Var);
            this.b0 = ju3Var;
            if (ju3Var != null && ju3Var.h() == null && this.b0.g() == null) {
                return;
            }
            try {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (this.t0 == null) {
                    Looper myLooper = Looper.myLooper();
                    myLooper.getClass();
                    this.t0 = new q50(new Handler(myLooper), (byte) 0);
                }
                is4 is4Var = this.Q;
                is4Var.getClass();
                ic3 K = K(is4Var);
                this.T = K;
                ((qva) K).a(this.x);
                ((qva) this.T).p(this, this.t0);
                S(this.X);
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                ic3 ic3Var = this.T;
                ic3Var.getClass();
                String name = ic3Var.getName();
                long j = elapsedRealtime2 - elapsedRealtime;
                Handler handler = (Handler) sgcVar.b;
                if (handler != null) {
                    handler.post(new w40((Object) sgcVar, (Object) name, elapsedRealtime2, j, (byte) 17));
                }
                this.r0.a++;
            } catch (OutOfMemoryError e) {
                throw h(e, this.Q, false, 4001);
            } catch (lc3 e2) {
                lqd.d("DecoderVideoRenderer", "Video codec error", e2);
                Handler handler2 = (Handler) sgcVar.b;
                if (handler2 != null) {
                    handler2.post(new flc(sgcVar, e2, (byte) 17));
                }
                throw h(e2, this.Q, false, 4001);
            }
        }
    }

    public final void P(rq4 rq4Var) {
        rc3 rc3Var;
        sgc sgcVar = this.M;
        Handler handler = (Handler) sgcVar.b;
        this.i0 = true;
        is4 is4Var = (is4) rq4Var.c;
        is4Var.getClass();
        ju3 ju3Var = (ju3) rq4Var.b;
        zu2.C(this.c0, ju3Var);
        this.c0 = ju3Var;
        is4 is4Var2 = this.Q;
        this.Q = is4Var;
        ic3 ic3Var = this.T;
        byte b = 20;
        if (ic3Var == null) {
            O();
            is4 is4Var3 = this.Q;
            is4Var3.getClass();
            if (handler != null) {
                handler.post(new hub(sgcVar, is4Var3, null, b));
                return;
            }
            return;
        }
        if (ju3Var != this.b0) {
            String name = ic3Var.getName();
            is4Var2.getClass();
            rc3Var = new rc3(name, is4Var2, is4Var, 0, 128);
        } else {
            String name2 = ic3Var.getName();
            is4Var2.getClass();
            rc3Var = new rc3(name2, is4Var2, is4Var, 0, 8);
        }
        if (rc3Var.d == 0) {
            if (this.e0) {
                this.d0 = (byte) 1;
            } else {
                Q();
                O();
            }
        }
        is4 is4Var4 = this.Q;
        is4Var4.getClass();
        if (handler != null) {
            handler.post(new hub(sgcVar, is4Var4, rc3Var, b));
        }
    }

    public final void Q() {
        this.U = null;
        this.W = null;
        this.d0 = (byte) 0;
        this.e0 = false;
        this.p0 = 0;
        ic3 ic3Var = this.T;
        if (ic3Var != null) {
            this.r0.b++;
            ic3Var.release();
            String name = this.T.getName();
            sgc sgcVar = this.M;
            Handler handler = (Handler) sgcVar.b;
            if (handler != null) {
                handler.post(new flc(sgcVar, name, (byte) 18));
            }
            this.T = null;
        }
        zu2.C(this.b0, null);
        this.b0 = null;
    }

    public final void R(VideoDecoderOutputBuffer videoDecoderOutputBuffer, long j, is4 is4Var) {
        dpc dpcVar = this.a0;
        if (dpcVar != null) {
            this.h.getClass();
            dpcVar.b(j, System.nanoTime(), is4Var, null);
        }
        this.q0 = pmc.T(SystemClock.elapsedRealtime());
        if (videoDecoderOutputBuffer.mode != 1 || this.Z == null) {
            T(0, 1);
            return;
        }
        int i = videoDecoderOutputBuffer.width;
        int i2 = videoDecoderOutputBuffer.height;
        sqc sqcVar = this.l0;
        sgc sgcVar = this.M;
        if (sqcVar == null || sqcVar.a != i || sqcVar.b != i2) {
            sqc sqcVar2 = new sqc(i, i2);
            this.l0 = sqcVar2;
            sgcVar.x(sqcVar2);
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
                    sgcVar.w(obj);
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
        kc3 kc3Var = this.r0;
        kc3Var.h += i;
        int i4 = i + i2;
        kc3Var.g += i4;
        this.n0 += i4;
        int i5 = this.o0 + i4;
        this.o0 = i5;
        kc3Var.i = Math.max(i5, kc3Var.i);
        int i6 = this.L;
        if (i6 <= 0 || (i3 = this.n0) < i6 || i3 <= 0) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.m0;
        int i7 = this.n0;
        sgc sgcVar = this.M;
        Handler handler = (Handler) sgcVar.b;
        if (handler != null) {
            handler.post(new fqc(sgcVar, i7, j));
        }
        this.n0 = 0;
        this.m0 = elapsedRealtime;
    }

    @Override // hc3
    public final void a() {
        v94 v94Var = this.s0;
        if (v94Var != null) {
            v94Var.a();
        }
    }

    @Override // hc3
    public final void c() {
        v94 v94Var = this.s0;
        if (v94Var != null) {
            v94Var.a();
        }
    }

    @Override // ei0, gp8
    public final void d(int i, Object obj) {
        int i2;
        Object obj2;
        if (i != 1) {
            if (i == 7) {
                this.a0 = (dpc) obj;
                return;
            } else {
                if (i == 11) {
                    this.s0 = (v94) obj;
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
        sgc sgcVar = this.M;
        if (obj3 == obj) {
            if (obj != null) {
                sqc sqcVar = this.l0;
                if (sqcVar != null) {
                    sgcVar.x(sqcVar);
                }
                if (this.f0 != 3 || (obj2 = this.Y) == null) {
                    return;
                }
                sgcVar.w(obj2);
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
        sqc sqcVar2 = this.l0;
        if (sqcVar2 != null) {
            sgcVar.x(sqcVar2);
        }
        this.f0 = Math.min(this.f0, 1);
        if (this.n == 2) {
            long j = this.K;
            this.h0 = j > 0 ? SystemClock.elapsedRealtime() + j : -9223372036854775807L;
        }
    }

    @Override // ei0
    public final void i() {
        if (this.f0 == 0) {
            this.f0 = 1;
        }
    }

    @Override // ei0
    public final String l() {
        return "ExperimentalFfmpegVideoRenderer";
    }

    @Override // ei0
    public final boolean n() {
        return this.k0;
    }

    @Override // ei0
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

    @Override // ei0
    public final void q() {
        sgc sgcVar = this.M;
        this.Q = null;
        this.S = null;
        this.O.clear();
        this.V = -9223372036854775807L;
        this.l0 = null;
        this.f0 = Math.min(this.f0, 0);
        try {
            zu2.C(this.c0, null);
            this.c0 = null;
            Q();
        } finally {
            sgcVar.q(this.r0);
        }
    }

    @Override // ei0
    public final void r(boolean z, boolean z2) {
        kc3 kc3Var = new kc3();
        this.r0 = kc3Var;
        sgc sgcVar = this.M;
        Handler handler = (Handler) sgcVar.b;
        if (handler != null) {
            handler.post(new gqc(sgcVar, kc3Var, (byte) 0));
        }
        this.f0 = z2 ? 1 : 0;
    }

    @Override // ei0
    public final void s(long j, boolean z, boolean z2) {
        this.j0 = false;
        this.k0 = false;
        ArrayDeque arrayDeque = this.O;
        if (!arrayDeque.isEmpty()) {
            this.S = (tc3) arrayDeque.getLast();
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
        ir irVar = this.N;
        if (irVar.s() > 0) {
            this.i0 = true;
        }
        irVar.f();
    }

    @Override // ei0
    public final void w() {
        this.n0 = 0;
        this.m0 = SystemClock.elapsedRealtime();
        this.q0 = pmc.T(SystemClock.elapsedRealtime());
    }

    @Override // ei0
    public final void x() {
        this.h0 = -9223372036854775807L;
        if (this.n0 > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = elapsedRealtime - this.m0;
            int i = this.n0;
            sgc sgcVar = this.M;
            Handler handler = (Handler) sgcVar.b;
            if (handler != null) {
                handler.post(new fqc(sgcVar, i, j));
            }
            this.n0 = 0;
            this.m0 = elapsedRealtime;
        }
    }

    @Override // ei0
    public final void y(is4[] is4VarArr, long j, long j2, a67 a67Var) {
        y1a y1aVar = this.r;
        y1aVar.getClass();
        int a = y1aVar.a();
        if (this.S != null) {
            ArrayDeque arrayDeque = this.O;
            if (!arrayDeque.isEmpty() || this.p0 != 0) {
                arrayDeque.add(new tc3(a, this.V, j2, this.I));
                return;
            }
        }
        this.S = new tc3(a, -9223372036854775807L, j2, this.I);
    }

    @Override // ei0
    public final void z() {
        ArrayDeque arrayDeque = this.O;
        tc3 tc3Var = !arrayDeque.isEmpty() ? (tc3) arrayDeque.getLast() : this.S;
        if (tc3Var != null) {
            tc3Var.c = this.I;
        }
    }
}
