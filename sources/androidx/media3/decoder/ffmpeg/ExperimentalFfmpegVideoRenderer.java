package androidx.media3.decoder.ffmpeg;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.view.Surface;
import androidx.media3.decoder.VideoDecoderOutputBuffer;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ExperimentalFfmpegVideoRenderer extends nj0 implements me3 {
    public static final int B0 = ((ufe.g(720, 64) * ufe.g(1280, 64)) * 6144) / 2;
    public ExperimentalFfmpegVideoDecoder A0;
    public final long N;
    public final int O;
    public final m7b P;
    public final hs Q;
    public final ArrayDeque R;
    public final se3 S;
    public bx4 T;
    public bx4 U;
    public ye3 V;
    public ne3 W;
    public se3 X;
    public long Y;
    public VideoDecoderOutputBuffer Z;
    public int a0;
    public Object b0;
    public Surface c0;
    public kie d0;
    public yx3 e0;
    public yx3 f0;
    public byte g0;
    public boolean h0;
    public int i0;
    public long j0;
    public long k0;
    public boolean l0;
    public boolean m0;
    public boolean n0;
    public cle o0;
    public long p0;
    public int q0;
    public int r0;
    public int s0;
    public long t0;
    public pe3 u0;
    public wd4 v0;
    public z60 w0;
    public final byte x0;
    public final byte y0;
    public final int z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExperimentalFfmpegVideoRenderer(long j, Handler handler, oke okeVar, int i) {
        super(2);
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        this.N = j;
        this.O = i;
        this.k0 = -9223372036854775807L;
        this.Q = new hs();
        this.R = new ArrayDeque();
        this.S = new se3(0, 0);
        this.P = new m7b(handler, okeVar);
        this.g0 = (byte) 0;
        this.Y = -9223372036854775807L;
        this.a0 = -1;
        this.i0 = 0;
        this.u0 = new pe3();
        this.z0 = availableProcessors;
        this.x0 = (byte) 4;
        this.y0 = (byte) 4;
    }

    @Override // nj0
    public final void B(long j, long j2) {
        if (this.n0) {
            return;
        }
        if (this.T == null) {
            si4 si4Var = this.c;
            si4Var.k();
            this.S.clear();
            int A = A(si4Var, this.S, 2);
            if (A != -5) {
                if (A == -4) {
                    v2h.q(this.S.isEndOfStream());
                    this.m0 = true;
                    this.n0 = true;
                    return;
                }
                return;
            }
            P(si4Var);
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
            } catch (qe3 e) {
                flf.e("DecoderVideoRenderer", "Video codec error", e);
                m7b m7bVar = this.P;
                Handler handler = (Handler) m7bVar.b;
                if (handler != null) {
                    handler.post(new hfe((Object) m7bVar, (Object) e, (byte) 15));
                }
                throw e(e, this.T, false, 4003);
            }
        }
    }

    public final ne3 K(bx4 bx4Var) {
        Trace.beginSection("createFfmpegVideoDecoder");
        int i = bx4Var.u;
        if (i == -1) {
            i = B0;
        }
        int i2 = i;
        ExperimentalFfmpegVideoDecoder experimentalFfmpegVideoDecoder = new ExperimentalFfmpegVideoDecoder(this.x0, this.y0, i2, Math.max(this.z0, 1), bx4Var);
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
            ne3 ne3Var = this.W;
            ne3Var.getClass();
            videoDecoderOutputBuffer = (VideoDecoderOutputBuffer) ((d4b) ne3Var).c();
            this.Z = videoDecoderOutputBuffer;
            if (videoDecoderOutputBuffer == null) {
                return false;
            }
            pe3 pe3Var = this.u0;
            int i2 = pe3Var.f;
            int i3 = videoDecoderOutputBuffer.skippedOutputBufferCount;
            pe3Var.f = i2 + i3;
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
            ye3 ye3Var = this.V;
            long j6 = j4 - ye3Var.b;
            if ((ye3Var.d & 1) != 0) {
                long j7 = ye3Var.c;
                if (j7 != -9223372036854775807L && j6 >= j7) {
                    this.u0.f++;
                    videoDecoderOutputBuffer3.release();
                    z = 1;
                    i = 1;
                    j2 = j3;
                }
            }
            hs hsVar = this.Q;
            bx4 bx4Var = (bx4) hsVar.n(j4);
            if (bx4Var != null) {
                this.U = bx4Var;
            } else if (this.U == null) {
                this.U = (bx4) hsVar.m();
            }
            int i4 = this.n == 2 ? 1 : 0;
            int i5 = this.i0;
            if (i5 != 0) {
                if (i5 == 1) {
                    i = 1;
                    j2 = j3;
                } else {
                    if (i5 != 3) {
                        ujd.a();
                        return false;
                    }
                    i = 1;
                    j2 = j3;
                    long X = ufe.X(SystemClock.elapsedRealtime()) - this.t0;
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
                bx4 bx4Var2 = this.U;
                bx4Var2.getClass();
                R(videoDecoderOutputBuffer3, j6, bx4Var2);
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
                            bx4 bx4Var3 = this.U;
                            bx4Var3.getClass();
                            R(videoDecoderOutputBuffer3, j6, bx4Var3);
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
                if (arrayDeque.isEmpty() || j2 < ((ye3) arrayDeque.peek()).a) {
                    break;
                }
                ye3 ye3Var2 = (ye3) arrayDeque.poll();
                ye3Var2.getClass();
                this.V = ye3Var2;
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
        ye3 ye3Var = !arrayDeque.isEmpty() ? (ye3) arrayDeque.getLast() : this.V;
        ye3Var.getClass();
        v9a v9aVar = this.r;
        v9aVar.getClass();
        ye3Var.d = v9aVar.a();
        ne3 ne3Var = this.W;
        if (ne3Var != null && this.g0 != 2 && !this.m0) {
            se3 se3Var = this.X;
            if (se3Var == null) {
                se3Var = (se3) ((d4b) ne3Var).d();
                this.X = se3Var;
            }
            if (this.g0 == 1) {
                se3Var.setFlags(4);
                ne3 ne3Var2 = this.W;
                ne3Var2.getClass();
                ((d4b) ne3Var2).e(se3Var);
                this.X = null;
                this.g0 = (byte) 2;
                return false;
            }
            si4 si4Var = this.c;
            si4Var.k();
            int A = A(si4Var, se3Var, 0);
            if (A == -5) {
                P(si4Var);
                return true;
            }
            if (A == -4) {
                if (se3Var.isEndOfStream()) {
                    this.m0 = true;
                    ne3 ne3Var3 = this.W;
                    ne3Var3.getClass();
                    ((d4b) ne3Var3).e(se3Var);
                    this.X = null;
                    return false;
                }
                if (this.l0) {
                    long j = se3Var.e;
                    bx4 bx4Var = this.T;
                    bx4Var.getClass();
                    this.Q.b(j, bx4Var);
                    this.l0 = false;
                }
                se3Var.c();
                se3Var.a = this.T;
                ne3 ne3Var4 = this.W;
                ne3Var4.getClass();
                ((d4b) ne3Var4).e(se3Var);
                this.s0++;
                this.h0 = true;
                this.u0.c++;
                this.Y = Math.max(this.Y, se3Var.e);
                this.X = null;
                return true;
            }
            if (A != -3) {
                ujd.a();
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
        ne3 ne3Var = this.W;
        ne3Var.getClass();
        d4b d4bVar = (d4b) ne3Var;
        d4bVar.flush();
        d4bVar.a(this.x);
        this.h0 = false;
    }

    public final void O() {
        m7b m7bVar = this.P;
        if (this.W == null) {
            yx3 yx3Var = this.f0;
            rw2.D(this.e0, yx3Var);
            this.e0 = yx3Var;
            if (yx3Var != null && yx3Var.h() == null && this.e0.g() == null) {
                return;
            }
            try {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (this.w0 == null) {
                    Looper myLooper = Looper.myLooper();
                    myLooper.getClass();
                    this.w0 = new z60(new Handler(myLooper), (byte) 0);
                }
                bx4 bx4Var = this.T;
                bx4Var.getClass();
                ne3 K = K(bx4Var);
                this.W = K;
                ((d4b) K).a(this.x);
                ((d4b) this.W).p(this, this.w0);
                S(this.a0);
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                ne3 ne3Var = this.W;
                ne3Var.getClass();
                String name = ne3Var.getName();
                long j = elapsedRealtime2 - elapsedRealtime;
                Handler handler = (Handler) m7bVar.b;
                if (handler != null) {
                    handler.post(new e60((Object) m7bVar, (Object) name, elapsedRealtime2, j, (byte) 17));
                }
                this.u0.a++;
            } catch (OutOfMemoryError e) {
                throw e(e, this.T, false, 4001);
            } catch (qe3 e2) {
                flf.e("DecoderVideoRenderer", "Video codec error", e2);
                Handler handler2 = (Handler) m7bVar.b;
                if (handler2 != null) {
                    handler2.post(new hfe((Object) m7bVar, (Object) e2, (byte) 15));
                }
                throw e(e2, this.T, false, 4001);
            }
        }
    }

    public final void P(si4 si4Var) {
        we3 we3Var;
        m7b m7bVar = this.P;
        Handler handler = (Handler) m7bVar.b;
        this.l0 = true;
        bx4 bx4Var = (bx4) si4Var.c;
        bx4Var.getClass();
        yx3 yx3Var = (yx3) si4Var.b;
        rw2.D(this.f0, yx3Var);
        this.f0 = yx3Var;
        bx4 bx4Var2 = this.T;
        this.T = bx4Var;
        ne3 ne3Var = this.W;
        byte b = 0;
        if (ne3Var == null) {
            O();
            bx4 bx4Var3 = this.T;
            bx4Var3.getClass();
            if (handler != null) {
                handler.post(new nke(m7bVar, bx4Var3, null, b));
                return;
            }
            return;
        }
        if (yx3Var != this.e0) {
            String name = ne3Var.getName();
            bx4Var2.getClass();
            we3Var = new we3(name, bx4Var2, bx4Var, 0, 128);
        } else {
            String name2 = ne3Var.getName();
            bx4Var2.getClass();
            we3Var = new we3(name2, bx4Var2, bx4Var, 0, 8);
        }
        if (we3Var.d == 0) {
            if (this.h0) {
                this.g0 = (byte) 1;
            } else {
                Q();
                O();
            }
        }
        bx4 bx4Var4 = this.T;
        bx4Var4.getClass();
        if (handler != null) {
            handler.post(new nke(m7bVar, bx4Var4, we3Var, b));
        }
    }

    public final void Q() {
        this.X = null;
        this.Z = null;
        this.g0 = (byte) 0;
        this.h0 = false;
        this.s0 = 0;
        ne3 ne3Var = this.W;
        if (ne3Var != null) {
            this.u0.b++;
            ne3Var.release();
            String name = this.W.getName();
            m7b m7bVar = this.P;
            Handler handler = (Handler) m7bVar.b;
            if (handler != null) {
                handler.post(new hfe((byte) 16, (Object) m7bVar, name));
            }
            this.W = null;
        }
        rw2.D(this.e0, null);
        this.e0 = null;
    }

    public final void R(VideoDecoderOutputBuffer videoDecoderOutputBuffer, long j, bx4 bx4Var) {
        kie kieVar = this.d0;
        if (kieVar != null) {
            this.h.getClass();
            kieVar.a(j, System.nanoTime(), bx4Var, null);
        }
        this.t0 = ufe.X(SystemClock.elapsedRealtime());
        if (videoDecoderOutputBuffer.mode != 1 || this.c0 == null) {
            T(0, 1);
            return;
        }
        int i = videoDecoderOutputBuffer.width;
        int i2 = videoDecoderOutputBuffer.height;
        cle cleVar = this.o0;
        m7b m7bVar = this.P;
        if (cleVar == null || cleVar.a != i || cleVar.b != i2) {
            cle cleVar2 = new cle(i, i2);
            this.o0 = cleVar2;
            m7bVar.E(cleVar2);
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
                    m7bVar.C(obj);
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
        pe3 pe3Var = this.u0;
        pe3Var.h += i;
        int i4 = i + i2;
        pe3Var.g += i4;
        this.q0 += i4;
        int i5 = this.r0 + i4;
        this.r0 = i5;
        pe3Var.i = Math.max(i5, pe3Var.i);
        int i6 = this.O;
        if (i6 <= 0 || (i3 = this.q0) < i6 || i3 <= 0) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.p0;
        int i7 = this.q0;
        m7b m7bVar = this.P;
        Handler handler = (Handler) m7bVar.b;
        if (handler != null) {
            handler.post(new lke(m7bVar, i7, j));
        }
        this.q0 = 0;
        this.p0 = elapsedRealtime;
    }

    @Override // me3
    public final void b() {
        wd4 wd4Var = this.v0;
        if (wd4Var != null) {
            wd4Var.a();
        }
    }

    @Override // me3
    public final void c() {
        wd4 wd4Var = this.v0;
        if (wd4Var != null) {
            wd4Var.a();
        }
    }

    @Override // nj0, hw8
    public final void d(int i, Object obj) {
        int i2;
        Object obj2;
        if (i != 1) {
            if (i == 7) {
                this.d0 = (kie) obj;
                return;
            } else {
                if (i == 11) {
                    this.v0 = (wd4) obj;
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
        m7b m7bVar = this.P;
        if (obj3 == obj) {
            if (obj != null) {
                cle cleVar = this.o0;
                if (cleVar != null) {
                    m7bVar.E(cleVar);
                }
                if (this.i0 != 3 || (obj2 = this.b0) == null) {
                    return;
                }
                m7bVar.C(obj2);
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
        cle cleVar2 = this.o0;
        if (cleVar2 != null) {
            m7bVar.E(cleVar2);
        }
        this.i0 = Math.min(this.i0, 1);
        if (this.n == 2) {
            long j = this.N;
            this.k0 = j > 0 ? SystemClock.elapsedRealtime() + j : -9223372036854775807L;
        }
    }

    @Override // nj0
    public final void f() {
        if (this.i0 == 0) {
            this.i0 = 1;
        }
    }

    @Override // nj0
    public final String i() {
        return "ExperimentalFfmpegVideoRenderer";
    }

    @Override // nj0
    public final boolean l() {
        return this.n0;
    }

    @Override // nj0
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

    @Override // nj0
    public final void p() {
        m7b m7bVar = this.P;
        this.T = null;
        this.V = null;
        this.R.clear();
        this.Y = -9223372036854775807L;
        this.o0 = null;
        this.i0 = Math.min(this.i0, 0);
        try {
            rw2.D(this.f0, null);
            this.f0 = null;
            Q();
        } finally {
            m7bVar.r(this.u0);
        }
    }

    @Override // nj0
    public final void r(boolean z, boolean z2) {
        pe3 pe3Var = new pe3();
        this.u0 = pe3Var;
        m7b m7bVar = this.P;
        Handler handler = (Handler) m7bVar.b;
        if (handler != null) {
            handler.post(new mke(m7bVar, pe3Var, (byte) 0));
        }
        this.i0 = z2 ? 1 : 0;
    }

    @Override // nj0
    public final void s(long j, boolean z, boolean z2) {
        this.m0 = false;
        this.n0 = false;
        ArrayDeque arrayDeque = this.R;
        if (!arrayDeque.isEmpty()) {
            this.V = (ye3) arrayDeque.getLast();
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
        hs hsVar = this.Q;
        if (hsVar.u() > 0) {
            this.l0 = true;
        }
        hsVar.g();
    }

    @Override // nj0
    public final void w() {
        this.q0 = 0;
        this.p0 = SystemClock.elapsedRealtime();
        this.t0 = ufe.X(SystemClock.elapsedRealtime());
    }

    @Override // nj0
    public final void x() {
        this.k0 = -9223372036854775807L;
        if (this.q0 > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = elapsedRealtime - this.p0;
            int i = this.q0;
            m7b m7bVar = this.P;
            Handler handler = (Handler) m7bVar.b;
            if (handler != null) {
                handler.post(new lke(m7bVar, i, j));
            }
            this.q0 = 0;
            this.p0 = elapsedRealtime;
        }
    }

    @Override // nj0
    public final void y(bx4[] bx4VarArr, long j, long j2, jc7 jc7Var) {
        v9a v9aVar = this.r;
        v9aVar.getClass();
        int a = v9aVar.a();
        if (this.V != null) {
            ArrayDeque arrayDeque = this.R;
            if (!arrayDeque.isEmpty() || this.s0 != 0) {
                arrayDeque.add(new ye3(a, this.Y, j2, this.L));
                return;
            }
        }
        this.V = new ye3(a, -9223372036854775807L, j2, this.L);
    }

    @Override // nj0
    public final void z() {
        ArrayDeque arrayDeque = this.R;
        ye3 ye3Var = !arrayDeque.isEmpty() ? (ye3) arrayDeque.getLast() : this.V;
        if (ye3Var != null) {
            ye3Var.c = this.L;
        }
    }
}
