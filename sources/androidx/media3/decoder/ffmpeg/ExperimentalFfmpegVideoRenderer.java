package androidx.media3.decoder.ffmpeg;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.view.Surface;
import androidx.media3.decoder.VideoDecoderOutputBuffer;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ExperimentalFfmpegVideoRenderer extends nj0 implements ne3 {
    public static final int B0 = ((ghe.g(720, 64) * ghe.g(1280, 64)) * 6144) / 2;
    public ExperimentalFfmpegVideoDecoder A0;
    public final long N;
    public final int O;
    public final l8b P;
    public final hs Q;
    public final ArrayDeque R;
    public final te3 S;
    public cx4 T;
    public cx4 U;
    public ze3 V;
    public oe3 W;
    public te3 X;
    public long Y;
    public VideoDecoderOutputBuffer Z;
    public int a0;
    public Object b0;
    public Surface c0;
    public zje d0;
    public zx3 e0;
    public zx3 f0;
    public byte g0;
    public boolean h0;
    public int i0;
    public long j0;
    public long k0;
    public boolean l0;
    public boolean m0;
    public boolean n0;
    public rme o0;
    public long p0;
    public int q0;
    public int r0;
    public int s0;
    public long t0;
    public qe3 u0;
    public xd4 v0;
    public z60 w0;
    public final byte x0;
    public final byte y0;
    public final int z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExperimentalFfmpegVideoRenderer(long j, Handler handler, dme dmeVar, int i) {
        super(2);
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        this.N = j;
        this.O = i;
        this.k0 = -9223372036854775807L;
        this.Q = new hs();
        this.R = new ArrayDeque();
        this.S = new te3(0, 0);
        this.P = new l8b(handler, dmeVar);
        this.g0 = (byte) 0;
        this.Y = -9223372036854775807L;
        this.a0 = -1;
        this.i0 = 0;
        this.u0 = new qe3();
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
            ti4 ti4Var = this.c;
            ti4Var.k();
            this.S.clear();
            int A = A(ti4Var, this.S, 2);
            if (A != -5) {
                if (A == -4) {
                    i4h.q(this.S.isEndOfStream());
                    this.m0 = true;
                    this.n0 = true;
                    return;
                }
                return;
            }
            P(ti4Var);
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
            } catch (re3 e) {
                rmf.e("DecoderVideoRenderer", "Video codec error", e);
                l8b l8bVar = this.P;
                Handler handler = (Handler) l8bVar.b;
                if (handler != null) {
                    handler.post(new mge(l8bVar, e, (byte) 18));
                }
                throw e(e, this.T, false, 4003);
            }
        }
    }

    public final oe3 K(cx4 cx4Var) {
        Trace.beginSection("createFfmpegVideoDecoder");
        int i = cx4Var.u;
        if (i == -1) {
            i = B0;
        }
        int i2 = i;
        ExperimentalFfmpegVideoDecoder experimentalFfmpegVideoDecoder = new ExperimentalFfmpegVideoDecoder(this.x0, this.y0, i2, Math.max(this.z0, 1), cx4Var);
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
            oe3 oe3Var = this.W;
            oe3Var.getClass();
            videoDecoderOutputBuffer = (VideoDecoderOutputBuffer) ((c5b) oe3Var).c();
            this.Z = videoDecoderOutputBuffer;
            if (videoDecoderOutputBuffer == null) {
                return false;
            }
            qe3 qe3Var = this.u0;
            int i2 = qe3Var.f;
            int i3 = videoDecoderOutputBuffer.skippedOutputBufferCount;
            qe3Var.f = i2 + i3;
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
            ze3 ze3Var = this.V;
            long j6 = j4 - ze3Var.b;
            if ((ze3Var.d & 1) != 0) {
                long j7 = ze3Var.c;
                if (j7 != -9223372036854775807L && j6 >= j7) {
                    this.u0.f++;
                    videoDecoderOutputBuffer3.release();
                    z = 1;
                    i = 1;
                    j2 = j3;
                }
            }
            hs hsVar = this.Q;
            cx4 cx4Var = (cx4) hsVar.n(j4);
            if (cx4Var != null) {
                this.U = cx4Var;
            } else if (this.U == null) {
                this.U = (cx4) hsVar.m();
            }
            int i4 = this.n == 2 ? 1 : 0;
            int i5 = this.i0;
            if (i5 != 0) {
                if (i5 == 1) {
                    i = 1;
                    j2 = j3;
                } else {
                    if (i5 != 3) {
                        dld.a();
                        return false;
                    }
                    i = 1;
                    j2 = j3;
                    long X = ghe.X(SystemClock.elapsedRealtime()) - this.t0;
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
                cx4 cx4Var2 = this.U;
                cx4Var2.getClass();
                R(videoDecoderOutputBuffer3, j6, cx4Var2);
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
                            cx4 cx4Var3 = this.U;
                            cx4Var3.getClass();
                            R(videoDecoderOutputBuffer3, j6, cx4Var3);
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
                if (arrayDeque.isEmpty() || j2 < ((ze3) arrayDeque.peek()).a) {
                    break;
                }
                ze3 ze3Var2 = (ze3) arrayDeque.poll();
                ze3Var2.getClass();
                this.V = ze3Var2;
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
        ze3 ze3Var = !arrayDeque.isEmpty() ? (ze3) arrayDeque.getLast() : this.V;
        ze3Var.getClass();
        uaa uaaVar = this.r;
        uaaVar.getClass();
        ze3Var.d = uaaVar.a();
        oe3 oe3Var = this.W;
        if (oe3Var != null && this.g0 != 2 && !this.m0) {
            te3 te3Var = this.X;
            if (te3Var == null) {
                te3Var = (te3) ((c5b) oe3Var).d();
                this.X = te3Var;
            }
            if (this.g0 == 1) {
                te3Var.setFlags(4);
                oe3 oe3Var2 = this.W;
                oe3Var2.getClass();
                ((c5b) oe3Var2).e(te3Var);
                this.X = null;
                this.g0 = (byte) 2;
                return false;
            }
            ti4 ti4Var = this.c;
            ti4Var.k();
            int A = A(ti4Var, te3Var, 0);
            if (A == -5) {
                P(ti4Var);
                return true;
            }
            if (A == -4) {
                if (te3Var.isEndOfStream()) {
                    this.m0 = true;
                    oe3 oe3Var3 = this.W;
                    oe3Var3.getClass();
                    ((c5b) oe3Var3).e(te3Var);
                    this.X = null;
                    return false;
                }
                if (this.l0) {
                    long j = te3Var.e;
                    cx4 cx4Var = this.T;
                    cx4Var.getClass();
                    this.Q.b(j, cx4Var);
                    this.l0 = false;
                }
                te3Var.c();
                te3Var.a = this.T;
                oe3 oe3Var4 = this.W;
                oe3Var4.getClass();
                ((c5b) oe3Var4).e(te3Var);
                this.s0++;
                this.h0 = true;
                this.u0.c++;
                this.Y = Math.max(this.Y, te3Var.e);
                this.X = null;
                return true;
            }
            if (A != -3) {
                dld.a();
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
        oe3 oe3Var = this.W;
        oe3Var.getClass();
        c5b c5bVar = (c5b) oe3Var;
        c5bVar.flush();
        c5bVar.a(this.x);
        this.h0 = false;
    }

    public final void O() {
        l8b l8bVar = this.P;
        if (this.W == null) {
            zx3 zx3Var = this.f0;
            sw2.D(this.e0, zx3Var);
            this.e0 = zx3Var;
            if (zx3Var != null && zx3Var.h() == null && this.e0.g() == null) {
                return;
            }
            try {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (this.w0 == null) {
                    Looper myLooper = Looper.myLooper();
                    myLooper.getClass();
                    this.w0 = new z60(new Handler(myLooper), (byte) 0);
                }
                cx4 cx4Var = this.T;
                cx4Var.getClass();
                oe3 K = K(cx4Var);
                this.W = K;
                ((c5b) K).a(this.x);
                ((c5b) this.W).p(this, this.w0);
                S(this.a0);
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                oe3 oe3Var = this.W;
                oe3Var.getClass();
                String name = oe3Var.getName();
                long j = elapsedRealtime2 - elapsedRealtime;
                Handler handler = (Handler) l8bVar.b;
                if (handler != null) {
                    handler.post(new e60((Object) l8bVar, (Object) name, elapsedRealtime2, j, (byte) 17));
                }
                this.u0.a++;
            } catch (OutOfMemoryError e) {
                throw e(e, this.T, false, 4001);
            } catch (re3 e2) {
                rmf.e("DecoderVideoRenderer", "Video codec error", e2);
                Handler handler2 = (Handler) l8bVar.b;
                if (handler2 != null) {
                    handler2.post(new mge(l8bVar, e2, (byte) 18));
                }
                throw e(e2, this.T, false, 4001);
            }
        }
    }

    public final void P(ti4 ti4Var) {
        xe3 xe3Var;
        l8b l8bVar = this.P;
        Handler handler = (Handler) l8bVar.b;
        byte b = 1;
        this.l0 = true;
        cx4 cx4Var = (cx4) ti4Var.c;
        cx4Var.getClass();
        zx3 zx3Var = (zx3) ti4Var.b;
        sw2.D(this.f0, zx3Var);
        this.f0 = zx3Var;
        cx4 cx4Var2 = this.T;
        this.T = cx4Var;
        oe3 oe3Var = this.W;
        if (oe3Var == null) {
            O();
            cx4 cx4Var3 = this.T;
            cx4Var3.getClass();
            if (handler != null) {
                handler.post(new yle(l8bVar, cx4Var3, null, b));
                return;
            }
            return;
        }
        if (zx3Var != this.e0) {
            String name = oe3Var.getName();
            cx4Var2.getClass();
            xe3Var = new xe3(name, cx4Var2, cx4Var, 0, 128);
        } else {
            String name2 = oe3Var.getName();
            cx4Var2.getClass();
            xe3Var = new xe3(name2, cx4Var2, cx4Var, 0, 8);
        }
        if (xe3Var.d == 0) {
            if (this.h0) {
                this.g0 = (byte) 1;
            } else {
                Q();
                O();
            }
        }
        cx4 cx4Var4 = this.T;
        cx4Var4.getClass();
        if (handler != null) {
            handler.post(new yle(l8bVar, cx4Var4, xe3Var, b));
        }
    }

    public final void Q() {
        this.X = null;
        this.Z = null;
        this.g0 = (byte) 0;
        this.h0 = false;
        this.s0 = 0;
        oe3 oe3Var = this.W;
        if (oe3Var != null) {
            this.u0.b++;
            oe3Var.release();
            String name = this.W.getName();
            l8b l8bVar = this.P;
            Handler handler = (Handler) l8bVar.b;
            if (handler != null) {
                handler.post(new mge(l8bVar, name, (byte) 19));
            }
            this.W = null;
        }
        sw2.D(this.e0, null);
        this.e0 = null;
    }

    public final void R(VideoDecoderOutputBuffer videoDecoderOutputBuffer, long j, cx4 cx4Var) {
        zje zjeVar = this.d0;
        if (zjeVar != null) {
            this.h.getClass();
            zjeVar.a(j, System.nanoTime(), cx4Var, null);
        }
        this.t0 = ghe.X(SystemClock.elapsedRealtime());
        if (videoDecoderOutputBuffer.mode != 1 || this.c0 == null) {
            T(0, 1);
            return;
        }
        int i = videoDecoderOutputBuffer.width;
        int i2 = videoDecoderOutputBuffer.height;
        rme rmeVar = this.o0;
        l8b l8bVar = this.P;
        if (rmeVar == null || rmeVar.a != i || rmeVar.b != i2) {
            rme rmeVar2 = new rme(i, i2);
            this.o0 = rmeVar2;
            l8bVar.E(rmeVar2);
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
                    l8bVar.C(obj);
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
        qe3 qe3Var = this.u0;
        qe3Var.h += i;
        int i4 = i + i2;
        qe3Var.g += i4;
        this.q0 += i4;
        int i5 = this.r0 + i4;
        this.r0 = i5;
        qe3Var.i = Math.max(i5, qe3Var.i);
        int i6 = this.O;
        if (i6 <= 0 || (i3 = this.q0) < i6 || i3 <= 0) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.p0;
        int i7 = this.q0;
        l8b l8bVar = this.P;
        Handler handler = (Handler) l8bVar.b;
        if (handler != null) {
            handler.post(new bme(l8bVar, i7, j));
        }
        this.q0 = 0;
        this.p0 = elapsedRealtime;
    }

    @Override // ne3
    public final void b() {
        xd4 xd4Var = this.v0;
        if (xd4Var != null) {
            xd4Var.a();
        }
    }

    @Override // ne3
    public final void c() {
        xd4 xd4Var = this.v0;
        if (xd4Var != null) {
            xd4Var.a();
        }
    }

    @Override // nj0, hx8
    public final void d(int i, Object obj) {
        int i2;
        Object obj2;
        if (i != 1) {
            if (i == 7) {
                this.d0 = (zje) obj;
                return;
            } else {
                if (i == 11) {
                    this.v0 = (xd4) obj;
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
        l8b l8bVar = this.P;
        if (obj3 == obj) {
            if (obj != null) {
                rme rmeVar = this.o0;
                if (rmeVar != null) {
                    l8bVar.E(rmeVar);
                }
                if (this.i0 != 3 || (obj2 = this.b0) == null) {
                    return;
                }
                l8bVar.C(obj2);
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
        rme rmeVar2 = this.o0;
        if (rmeVar2 != null) {
            l8bVar.E(rmeVar2);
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
        l8b l8bVar = this.P;
        this.T = null;
        this.V = null;
        this.R.clear();
        this.Y = -9223372036854775807L;
        this.o0 = null;
        this.i0 = Math.min(this.i0, 0);
        try {
            sw2.D(this.f0, null);
            this.f0 = null;
            Q();
        } finally {
            l8bVar.r(this.u0);
        }
    }

    @Override // nj0
    public final void r(boolean z, boolean z2) {
        qe3 qe3Var = new qe3();
        this.u0 = qe3Var;
        l8b l8bVar = this.P;
        Handler handler = (Handler) l8bVar.b;
        if (handler != null) {
            handler.post(new cme(l8bVar, qe3Var, (byte) 0));
        }
        this.i0 = z2 ? 1 : 0;
    }

    @Override // nj0
    public final void s(long j, boolean z, boolean z2) {
        this.m0 = false;
        this.n0 = false;
        ArrayDeque arrayDeque = this.R;
        if (!arrayDeque.isEmpty()) {
            this.V = (ze3) arrayDeque.getLast();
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
        this.t0 = ghe.X(SystemClock.elapsedRealtime());
    }

    @Override // nj0
    public final void x() {
        this.k0 = -9223372036854775807L;
        if (this.q0 > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = elapsedRealtime - this.p0;
            int i = this.q0;
            l8b l8bVar = this.P;
            Handler handler = (Handler) l8bVar.b;
            if (handler != null) {
                handler.post(new bme(l8bVar, i, j));
            }
            this.q0 = 0;
            this.p0 = elapsedRealtime;
        }
    }

    @Override // nj0
    public final void y(cx4[] cx4VarArr, long j, long j2, xc7 xc7Var) {
        uaa uaaVar = this.r;
        uaaVar.getClass();
        int a = uaaVar.a();
        if (this.V != null) {
            ArrayDeque arrayDeque = this.R;
            if (!arrayDeque.isEmpty() || this.s0 != 0) {
                arrayDeque.add(new ze3(a, this.Y, j2, this.L));
                return;
            }
        }
        this.V = new ze3(a, -9223372036854775807L, j2, this.L);
    }

    @Override // nj0
    public final void z() {
        ArrayDeque arrayDeque = this.R;
        ze3 ze3Var = !arrayDeque.isEmpty() ? (ze3) arrayDeque.getLast() : this.V;
        if (ze3Var != null) {
            ze3Var.c = this.L;
        }
    }
}
