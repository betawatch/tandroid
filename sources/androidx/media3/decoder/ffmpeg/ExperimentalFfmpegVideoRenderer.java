package androidx.media3.decoder.ffmpeg;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.view.Surface;
import androidx.media3.decoder.VideoDecoderOutputBuffer;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ExperimentalFfmpegVideoRenderer extends vg0 implements y93 {
    public static final int y0 = ((egc.g(720, 64) * egc.g(1280, 64)) * 6144) / 2;
    public final long K;
    public final int L;
    public final gbb M;
    public final iq N;
    public final ArrayDeque O;
    public final ea3 P;
    public np4 Q;
    public np4 R;
    public ka3 S;
    public z93 T;
    public ea3 U;
    public long V;
    public VideoDecoderOutputBuffer W;
    public int X;
    public Object Y;
    public Surface Z;
    public ric a0;
    public wr3 b0;
    public wr3 c0;
    public byte d0;
    public boolean e0;
    public int f0;
    public long g0;
    public long h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public fkc l0;
    public long m0;
    public int n0;
    public int o0;
    public int p0;
    public long q0;
    public ba3 r0;
    public h74 s0;
    public h40 t0;
    public final byte u0;
    public final byte v0;
    public final int w0;
    public ExperimentalFfmpegVideoDecoder x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExperimentalFfmpegVideoRenderer(long j, Handler handler, ujc ujcVar, int i) {
        super(2);
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        this.K = j;
        this.L = i;
        this.h0 = -9223372036854775807L;
        this.N = new iq();
        this.O = new ArrayDeque();
        this.P = new ea3(0, 0);
        this.M = new gbb(handler, ujcVar);
        this.d0 = (byte) 0;
        this.V = -9223372036854775807L;
        this.X = -1;
        this.f0 = 0;
        this.r0 = new ba3();
        this.w0 = availableProcessors;
        this.u0 = (byte) 4;
        this.v0 = (byte) 4;
    }

    @Override // vg0
    public final void B(long j, long j2) {
        if (this.k0) {
            return;
        }
        if (this.Q == null) {
            ao4 ao4Var = this.c;
            ao4Var.s();
            this.P.clear();
            int A = A(ao4Var, this.P, 2);
            if (A != -5) {
                if (A == -4) {
                    u0f.p(this.P.isEndOfStream());
                    this.j0 = true;
                    this.k0 = true;
                    return;
                }
                return;
            }
            P(ao4Var);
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
            } catch (ca3 e) {
                xjd.d("DecoderVideoRenderer", "Video codec error", e);
                gbb gbbVar = this.M;
                Handler handler = (Handler) gbbVar.b;
                if (handler != null) {
                    handler.post(new sac(gbbVar, e, (byte) 24));
                }
                throw e(e, this.Q, false, 4003);
            }
        }
    }

    @Override // vg0
    public final int G(np4 np4Var) {
        String str = np4Var.t;
        String str2 = FfmpegLibrary.a;
        return !oi7.m(str) ? uv6.a(0, 0, 0, 0) : !FfmpegLibrary.d(str) ? uv6.a(1, 0, 0, 0) : np4Var.X != 0 ? uv6.a(2, 0, 0, 0) : lq7.V1;
    }

    public final z93 K(np4 np4Var) {
        Trace.beginSection("createFfmpegVideoDecoder");
        int i = np4Var.u;
        if (i == -1) {
            i = y0;
        }
        int i2 = i;
        ExperimentalFfmpegVideoDecoder experimentalFfmpegVideoDecoder = new ExperimentalFfmpegVideoDecoder(this.u0, this.v0, i2, Math.max(this.w0, 1), np4Var);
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
            z93 z93Var = this.T;
            z93Var.getClass();
            videoDecoderOutputBuffer = (VideoDecoderOutputBuffer) ((rpa) z93Var).c();
            this.W = videoDecoderOutputBuffer;
            if (videoDecoderOutputBuffer == null) {
                return false;
            }
            ba3 ba3Var = this.r0;
            int i2 = ba3Var.f;
            int i3 = videoDecoderOutputBuffer.skippedOutputBufferCount;
            ba3Var.f = i2 + i3;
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
            ka3 ka3Var = this.S;
            long j6 = j4 - ka3Var.b;
            if ((ka3Var.d & 1) != 0) {
                long j7 = ka3Var.c;
                if (j7 != -9223372036854775807L && j6 >= j7) {
                    this.r0.f++;
                    videoDecoderOutputBuffer3.release();
                    z = 1;
                    i = 1;
                    j2 = j3;
                }
            }
            iq iqVar = this.N;
            np4 np4Var = (np4) iqVar.j(j4);
            if (np4Var != null) {
                this.R = np4Var;
            } else if (this.R == null) {
                this.R = (np4) iqVar.i();
            }
            int i4 = this.n == 2 ? 1 : 0;
            int i5 = this.f0;
            if (i5 != 0) {
                if (i5 == 1) {
                    i = 1;
                    j2 = j3;
                } else {
                    if (i5 != 3) {
                        llb.c();
                        return false;
                    }
                    i = 1;
                    j2 = j3;
                    long T = egc.T(SystemClock.elapsedRealtime()) - this.q0;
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
                np4 np4Var2 = this.R;
                np4Var2.getClass();
                R(videoDecoderOutputBuffer3, j6, np4Var2);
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
                            np4 np4Var3 = this.R;
                            np4Var3.getClass();
                            R(videoDecoderOutputBuffer3, j6, np4Var3);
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
                if (arrayDeque.isEmpty() || j2 < ((ka3) arrayDeque.peek()).a) {
                    break;
                }
                ka3 ka3Var2 = (ka3) arrayDeque.poll();
                ka3Var2.getClass();
                this.S = ka3Var2;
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
        ka3 ka3Var = !arrayDeque.isEmpty() ? (ka3) arrayDeque.getLast() : this.S;
        ka3Var.getClass();
        rw9 rw9Var = this.r;
        rw9Var.getClass();
        ka3Var.d = rw9Var.a();
        z93 z93Var = this.T;
        if (z93Var != null && this.d0 != 2 && !this.j0) {
            ea3 ea3Var = this.U;
            if (ea3Var == null) {
                ea3Var = (ea3) ((rpa) z93Var).d();
                this.U = ea3Var;
            }
            if (this.d0 == 1) {
                ea3Var.setFlags(4);
                z93 z93Var2 = this.T;
                z93Var2.getClass();
                ((rpa) z93Var2).e(ea3Var);
                this.U = null;
                this.d0 = (byte) 2;
                return false;
            }
            ao4 ao4Var = this.c;
            ao4Var.s();
            int A = A(ao4Var, ea3Var, 0);
            if (A == -5) {
                P(ao4Var);
                return true;
            }
            if (A == -4) {
                if (ea3Var.isEndOfStream()) {
                    this.j0 = true;
                    z93 z93Var3 = this.T;
                    z93Var3.getClass();
                    ((rpa) z93Var3).e(ea3Var);
                    this.U = null;
                    return false;
                }
                if (this.i0) {
                    long j = ea3Var.e;
                    np4 np4Var = this.Q;
                    np4Var.getClass();
                    this.N.a(j, np4Var);
                    this.i0 = false;
                }
                ea3Var.d();
                ea3Var.a = this.Q;
                z93 z93Var4 = this.T;
                z93Var4.getClass();
                ((rpa) z93Var4).e(ea3Var);
                this.p0++;
                this.e0 = true;
                this.r0.c++;
                this.V = Math.max(this.V, ea3Var.e);
                this.U = null;
                return true;
            }
            if (A != -3) {
                llb.c();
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
        z93 z93Var = this.T;
        z93Var.getClass();
        rpa rpaVar = (rpa) z93Var;
        rpaVar.flush();
        rpaVar.a(this.x);
        this.e0 = false;
    }

    public final void O() {
        gbb gbbVar = this.M;
        if (this.T == null) {
            wr3 wr3Var = this.c0;
            ls2.C(this.b0, wr3Var);
            this.b0 = wr3Var;
            if (wr3Var != null && wr3Var.h() == null && this.b0.g() == null) {
                return;
            }
            try {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (this.t0 == null) {
                    Looper myLooper = Looper.myLooper();
                    myLooper.getClass();
                    this.t0 = new h40(new Handler(myLooper), (byte) 0);
                }
                np4 np4Var = this.Q;
                np4Var.getClass();
                z93 K = K(np4Var);
                this.T = K;
                ((rpa) K).a(this.x);
                ((rpa) this.T).p(this, this.t0);
                S(this.X);
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                z93 z93Var = this.T;
                z93Var.getClass();
                String name = z93Var.getName();
                long j = elapsedRealtime2 - elapsedRealtime;
                Handler handler = (Handler) gbbVar.b;
                if (handler != null) {
                    handler.post(new n30((Object) gbbVar, (Object) name, elapsedRealtime2, j, (byte) 17));
                }
                this.r0.a++;
            } catch (ca3 e) {
                xjd.d("DecoderVideoRenderer", "Video codec error", e);
                Handler handler2 = (Handler) gbbVar.b;
                if (handler2 != null) {
                    handler2.post(new sac(gbbVar, e, (byte) 24));
                }
                throw e(e, this.Q, false, 4001);
            } catch (OutOfMemoryError e2) {
                throw e(e2, this.Q, false, 4001);
            }
        }
    }

    public final void P(ao4 ao4Var) {
        ia3 ia3Var;
        gbb gbbVar = this.M;
        Handler handler = (Handler) gbbVar.b;
        this.i0 = true;
        np4 np4Var = (np4) ao4Var.c;
        np4Var.getClass();
        wr3 wr3Var = (wr3) ao4Var.b;
        ls2.C(this.c0, wr3Var);
        this.c0 = wr3Var;
        np4 np4Var2 = this.Q;
        this.Q = np4Var;
        z93 z93Var = this.T;
        byte b = 15;
        if (z93Var == null) {
            O();
            np4 np4Var3 = this.Q;
            np4Var3.getClass();
            if (handler != null) {
                handler.post(new twb(gbbVar, np4Var3, (Object) null, b));
                return;
            }
            return;
        }
        if (wr3Var != this.b0) {
            String name = z93Var.getName();
            np4Var2.getClass();
            ia3Var = new ia3(name, np4Var2, np4Var, 0, 128);
        } else {
            String name2 = z93Var.getName();
            np4Var2.getClass();
            ia3Var = new ia3(name2, np4Var2, np4Var, 0, 8);
        }
        if (ia3Var.d == 0) {
            if (this.e0) {
                this.d0 = (byte) 1;
            } else {
                Q();
                O();
            }
        }
        np4 np4Var4 = this.Q;
        np4Var4.getClass();
        if (handler != null) {
            handler.post(new twb(gbbVar, np4Var4, ia3Var, b));
        }
    }

    public final void Q() {
        this.U = null;
        this.W = null;
        this.d0 = (byte) 0;
        this.e0 = false;
        this.p0 = 0;
        z93 z93Var = this.T;
        if (z93Var != null) {
            this.r0.b++;
            z93Var.release();
            String name = this.T.getName();
            gbb gbbVar = this.M;
            Handler handler = (Handler) gbbVar.b;
            if (handler != null) {
                handler.post(new sac(gbbVar, name, (byte) 25));
            }
            this.T = null;
        }
        ls2.C(this.b0, null);
        this.b0 = null;
    }

    public final void R(VideoDecoderOutputBuffer videoDecoderOutputBuffer, long j, np4 np4Var) {
        ric ricVar = this.a0;
        if (ricVar != null) {
            this.h.getClass();
            ricVar.b(j, System.nanoTime(), np4Var, null);
        }
        this.q0 = egc.T(SystemClock.elapsedRealtime());
        if (videoDecoderOutputBuffer.mode != 1 || this.Z == null) {
            T(0, 1);
            return;
        }
        int i = videoDecoderOutputBuffer.width;
        int i2 = videoDecoderOutputBuffer.height;
        fkc fkcVar = this.l0;
        gbb gbbVar = this.M;
        if (fkcVar == null || fkcVar.a != i || fkcVar.b != i2) {
            fkc fkcVar2 = new fkc(i, i2);
            this.l0 = fkcVar2;
            gbbVar.t(fkcVar2);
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
                    gbbVar.s(obj);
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
        ba3 ba3Var = this.r0;
        ba3Var.h += i;
        int i4 = i + i2;
        ba3Var.g += i4;
        this.n0 += i4;
        int i5 = this.o0 + i4;
        this.o0 = i5;
        ba3Var.i = Math.max(i5, ba3Var.i);
        int i6 = this.L;
        if (i6 <= 0 || (i3 = this.n0) < i6 || i3 <= 0) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.m0;
        int i7 = this.n0;
        gbb gbbVar = this.M;
        Handler handler = (Handler) gbbVar.b;
        if (handler != null) {
            handler.post(new sjc(gbbVar, i7, j));
        }
        this.n0 = 0;
        this.m0 = elapsedRealtime;
    }

    @Override // y93
    public final void a() {
        h74 h74Var = this.s0;
        if (h74Var != null) {
            h74Var.a();
        }
    }

    @Override // y93
    public final void b() {
        h74 h74Var = this.s0;
        if (h74Var != null) {
            h74Var.a();
        }
    }

    @Override // vg0, vj8
    public final void d(int i, Object obj) {
        int i2;
        Object obj2;
        if (i != 1) {
            if (i == 7) {
                this.a0 = (ric) obj;
                return;
            } else {
                if (i == 11) {
                    this.s0 = (h74) obj;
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
        gbb gbbVar = this.M;
        if (obj3 == obj) {
            if (obj != null) {
                fkc fkcVar = this.l0;
                if (fkcVar != null) {
                    gbbVar.t(fkcVar);
                }
                if (this.f0 != 3 || (obj2 = this.Y) == null) {
                    return;
                }
                gbbVar.s(obj2);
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
        fkc fkcVar2 = this.l0;
        if (fkcVar2 != null) {
            gbbVar.t(fkcVar2);
        }
        this.f0 = Math.min(this.f0, 1);
        if (this.n == 2) {
            long j = this.K;
            this.h0 = j > 0 ? SystemClock.elapsedRealtime() + j : -9223372036854775807L;
        }
    }

    @Override // vg0
    public final void i() {
        if (this.f0 == 0) {
            this.f0 = 1;
        }
    }

    @Override // vg0
    public final String l() {
        return "ExperimentalFfmpegVideoRenderer";
    }

    @Override // vg0
    public final boolean n() {
        return this.k0;
    }

    @Override // vg0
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

    @Override // vg0
    public final void q() {
        gbb gbbVar = this.M;
        this.Q = null;
        this.S = null;
        this.O.clear();
        this.V = -9223372036854775807L;
        this.l0 = null;
        this.f0 = Math.min(this.f0, 0);
        try {
            ls2.C(this.c0, null);
            this.c0 = null;
            Q();
        } finally {
            gbbVar.k(this.r0);
        }
    }

    @Override // vg0
    public final void r(boolean z, boolean z2) {
        ba3 ba3Var = new ba3();
        this.r0 = ba3Var;
        gbb gbbVar = this.M;
        Handler handler = (Handler) gbbVar.b;
        if (handler != null) {
            handler.post(new tjc(gbbVar, ba3Var, (byte) 0));
        }
        this.f0 = z2 ? 1 : 0;
    }

    @Override // vg0
    public final void s(long j, boolean z, boolean z2) {
        this.j0 = false;
        this.k0 = false;
        ArrayDeque arrayDeque = this.O;
        if (!arrayDeque.isEmpty()) {
            this.S = (ka3) arrayDeque.getLast();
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
        iq iqVar = this.N;
        if (iqVar.p() > 0) {
            this.i0 = true;
        }
        iqVar.c();
    }

    @Override // vg0
    public final void w() {
        this.n0 = 0;
        this.m0 = SystemClock.elapsedRealtime();
        this.q0 = egc.T(SystemClock.elapsedRealtime());
    }

    @Override // vg0
    public final void x() {
        this.h0 = -9223372036854775807L;
        if (this.n0 > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = elapsedRealtime - this.m0;
            int i = this.n0;
            gbb gbbVar = this.M;
            Handler handler = (Handler) gbbVar.b;
            if (handler != null) {
                handler.post(new sjc(gbbVar, i, j));
            }
            this.n0 = 0;
            this.m0 = elapsedRealtime;
        }
    }

    @Override // vg0
    public final void y(np4[] np4VarArr, long j, long j2, a27 a27Var) {
        rw9 rw9Var = this.r;
        rw9Var.getClass();
        int a = rw9Var.a();
        if (this.S != null) {
            ArrayDeque arrayDeque = this.O;
            if (!arrayDeque.isEmpty() || this.p0 != 0) {
                arrayDeque.add(new ka3(a, this.V, j2, this.I));
                return;
            }
        }
        this.S = new ka3(a, -9223372036854775807L, j2, this.I);
    }

    @Override // vg0
    public final void z() {
        ArrayDeque arrayDeque = this.O;
        ka3 ka3Var = !arrayDeque.isEmpty() ? (ka3) arrayDeque.getLast() : this.S;
        if (ka3Var != null) {
            ka3Var.c = this.I;
        }
    }
}
