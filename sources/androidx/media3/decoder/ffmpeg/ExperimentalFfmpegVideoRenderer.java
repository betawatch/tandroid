package androidx.media3.decoder.ffmpeg;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.view.Surface;
import androidx.media3.decoder.VideoDecoderOutputBuffer;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ExperimentalFfmpegVideoRenderer extends fh0 implements sa3 {
    public static final int y0 = ((jhc.g(720, 64) * jhc.g(1280, 64)) * 6144) / 2;
    public final long K;
    public final int L;
    public final whb M;
    public final hq N;
    public final ArrayDeque O;
    public final ya3 P;
    public kq4 Q;
    public kq4 R;
    public eb3 S;
    public ta3 T;
    public ya3 U;
    public long V;
    public VideoDecoderOutputBuffer W;
    public int X;
    public Object Y;
    public Surface Z;
    public wjc a0;
    public rs3 b0;
    public rs3 c0;
    public byte d0;
    public boolean e0;
    public int f0;
    public long g0;
    public long h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public klc l0;
    public long m0;
    public int n0;
    public int o0;
    public int p0;
    public long q0;
    public va3 r0;
    public d84 s0;
    public r40 t0;
    public final byte u0;
    public final byte v0;
    public final int w0;
    public ExperimentalFfmpegVideoDecoder x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExperimentalFfmpegVideoRenderer(long j, Handler handler, zkc zkcVar, int i) {
        super(2);
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        this.K = j;
        this.L = i;
        this.h0 = -9223372036854775807L;
        this.N = new hq();
        this.O = new ArrayDeque();
        this.P = new ya3(0, 0);
        this.M = new whb(handler, zkcVar);
        this.d0 = (byte) 0;
        this.V = -9223372036854775807L;
        this.X = -1;
        this.f0 = 0;
        this.r0 = new va3();
        this.w0 = availableProcessors;
        this.u0 = (byte) 4;
        this.v0 = (byte) 4;
    }

    @Override // fh0
    public final void B(long j, long j2) {
        if (this.k0) {
            return;
        }
        if (this.Q == null) {
            jl4 jl4Var = this.c;
            jl4Var.g();
            this.P.clear();
            int A = A(jl4Var, this.P, 2);
            if (A != -5) {
                if (A == -4) {
                    x1f.p(this.P.isEndOfStream());
                    this.j0 = true;
                    this.k0 = true;
                    return;
                }
                return;
            }
            P(jl4Var);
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
            } catch (wa3 e) {
                ald.d("DecoderVideoRenderer", "Video codec error", e);
                whb whbVar = this.M;
                Handler handler = (Handler) whbVar.b;
                if (handler != null) {
                    handler.post(new xbc(whbVar, e, (byte) 24));
                }
                throw e(e, this.Q, false, 4003);
            }
        }
    }

    @Override // fh0
    public final int G(kq4 kq4Var) {
        String str = kq4Var.t;
        String str2 = FfmpegLibrary.a;
        return !pj7.m(str) ? sw6.a(0, 0, 0, 0) : !FfmpegLibrary.d(str) ? sw6.a(1, 0, 0, 0) : kq4Var.X != 0 ? sw6.a(2, 0, 0, 0) : nr7.V1;
    }

    public final ta3 K(kq4 kq4Var) {
        Trace.beginSection("createFfmpegVideoDecoder");
        int i = kq4Var.u;
        if (i == -1) {
            i = y0;
        }
        int i2 = i;
        ExperimentalFfmpegVideoDecoder experimentalFfmpegVideoDecoder = new ExperimentalFfmpegVideoDecoder(this.u0, this.v0, i2, Math.max(this.w0, 1), kq4Var);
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
            ta3 ta3Var = this.T;
            ta3Var.getClass();
            videoDecoderOutputBuffer = (VideoDecoderOutputBuffer) ((xqa) ta3Var).c();
            this.W = videoDecoderOutputBuffer;
            if (videoDecoderOutputBuffer == null) {
                return false;
            }
            va3 va3Var = this.r0;
            int i2 = va3Var.f;
            int i3 = videoDecoderOutputBuffer.skippedOutputBufferCount;
            va3Var.f = i2 + i3;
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
            eb3 eb3Var = this.S;
            long j6 = j4 - eb3Var.b;
            if ((eb3Var.d & 1) != 0) {
                long j7 = eb3Var.c;
                if (j7 != -9223372036854775807L && j6 >= j7) {
                    this.r0.f++;
                    videoDecoderOutputBuffer3.release();
                    z = 1;
                    i = 1;
                    j2 = j3;
                }
            }
            hq hqVar = this.N;
            kq4 kq4Var = (kq4) hqVar.m(j4);
            if (kq4Var != null) {
                this.R = kq4Var;
            } else if (this.R == null) {
                this.R = (kq4) hqVar.l();
            }
            int i4 = this.n == 2 ? 1 : 0;
            int i5 = this.f0;
            if (i5 != 0) {
                if (i5 == 1) {
                    i = 1;
                    j2 = j3;
                } else {
                    if (i5 != 3) {
                        qmb.c();
                        return false;
                    }
                    i = 1;
                    j2 = j3;
                    long T = jhc.T(SystemClock.elapsedRealtime()) - this.q0;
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
                kq4 kq4Var2 = this.R;
                kq4Var2.getClass();
                R(videoDecoderOutputBuffer3, j6, kq4Var2);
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
                            kq4 kq4Var3 = this.R;
                            kq4Var3.getClass();
                            R(videoDecoderOutputBuffer3, j6, kq4Var3);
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
                if (arrayDeque.isEmpty() || j2 < ((eb3) arrayDeque.peek()).a) {
                    break;
                }
                eb3 eb3Var2 = (eb3) arrayDeque.poll();
                eb3Var2.getClass();
                this.S = eb3Var2;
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
        eb3 eb3Var = !arrayDeque.isEmpty() ? (eb3) arrayDeque.getLast() : this.S;
        eb3Var.getClass();
        tx9 tx9Var = this.r;
        tx9Var.getClass();
        eb3Var.d = tx9Var.a();
        ta3 ta3Var = this.T;
        if (ta3Var != null && this.d0 != 2 && !this.j0) {
            ya3 ya3Var = this.U;
            if (ya3Var == null) {
                ya3Var = (ya3) ((xqa) ta3Var).d();
                this.U = ya3Var;
            }
            if (this.d0 == 1) {
                ya3Var.setFlags(4);
                ta3 ta3Var2 = this.T;
                ta3Var2.getClass();
                ((xqa) ta3Var2).e(ya3Var);
                this.U = null;
                this.d0 = (byte) 2;
                return false;
            }
            jl4 jl4Var = this.c;
            jl4Var.g();
            int A = A(jl4Var, ya3Var, 0);
            if (A == -5) {
                P(jl4Var);
                return true;
            }
            if (A == -4) {
                if (ya3Var.isEndOfStream()) {
                    this.j0 = true;
                    ta3 ta3Var3 = this.T;
                    ta3Var3.getClass();
                    ((xqa) ta3Var3).e(ya3Var);
                    this.U = null;
                    return false;
                }
                if (this.i0) {
                    long j = ya3Var.e;
                    kq4 kq4Var = this.Q;
                    kq4Var.getClass();
                    this.N.b(j, kq4Var);
                    this.i0 = false;
                }
                ya3Var.c();
                ya3Var.a = this.Q;
                ta3 ta3Var4 = this.T;
                ta3Var4.getClass();
                ((xqa) ta3Var4).e(ya3Var);
                this.p0++;
                this.e0 = true;
                this.r0.c++;
                this.V = Math.max(this.V, ya3Var.e);
                this.U = null;
                return true;
            }
            if (A != -3) {
                qmb.c();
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
        ta3 ta3Var = this.T;
        ta3Var.getClass();
        xqa xqaVar = (xqa) ta3Var;
        xqaVar.flush();
        xqaVar.a(this.x);
        this.e0 = false;
    }

    public final void O() {
        whb whbVar = this.M;
        if (this.T == null) {
            rs3 rs3Var = this.c0;
            et2.C(this.b0, rs3Var);
            this.b0 = rs3Var;
            if (rs3Var != null && rs3Var.h() == null && this.b0.g() == null) {
                return;
            }
            try {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (this.t0 == null) {
                    Looper myLooper = Looper.myLooper();
                    myLooper.getClass();
                    this.t0 = new r40(new Handler(myLooper), (byte) 0);
                }
                kq4 kq4Var = this.Q;
                kq4Var.getClass();
                ta3 K = K(kq4Var);
                this.T = K;
                ((xqa) K).a(this.x);
                ((xqa) this.T).p(this, this.t0);
                S(this.X);
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                ta3 ta3Var = this.T;
                ta3Var.getClass();
                String name = ta3Var.getName();
                long j = elapsedRealtime2 - elapsedRealtime;
                Handler handler = (Handler) whbVar.b;
                if (handler != null) {
                    handler.post(new x30((Object) whbVar, (Object) name, elapsedRealtime2, j, (byte) 17));
                }
                this.r0.a++;
            } catch (OutOfMemoryError e) {
                throw e(e, this.Q, false, 4001);
            } catch (wa3 e2) {
                ald.d("DecoderVideoRenderer", "Video codec error", e2);
                Handler handler2 = (Handler) whbVar.b;
                if (handler2 != null) {
                    handler2.post(new xbc(whbVar, e2, (byte) 24));
                }
                throw e(e2, this.Q, false, 4001);
            }
        }
    }

    public final void P(jl4 jl4Var) {
        cb3 cb3Var;
        whb whbVar = this.M;
        Handler handler = (Handler) whbVar.b;
        this.i0 = true;
        kq4 kq4Var = (kq4) jl4Var.c;
        kq4Var.getClass();
        rs3 rs3Var = (rs3) jl4Var.b;
        et2.C(this.c0, rs3Var);
        this.c0 = rs3Var;
        kq4 kq4Var2 = this.Q;
        this.Q = kq4Var;
        ta3 ta3Var = this.T;
        byte b = 14;
        if (ta3Var == null) {
            O();
            kq4 kq4Var3 = this.Q;
            kq4Var3.getClass();
            if (handler != null) {
                handler.post(new jyb(whbVar, kq4Var3, null, b));
                return;
            }
            return;
        }
        if (rs3Var != this.b0) {
            String name = ta3Var.getName();
            kq4Var2.getClass();
            cb3Var = new cb3(name, kq4Var2, kq4Var, 0, 128);
        } else {
            String name2 = ta3Var.getName();
            kq4Var2.getClass();
            cb3Var = new cb3(name2, kq4Var2, kq4Var, 0, 8);
        }
        if (cb3Var.d == 0) {
            if (this.e0) {
                this.d0 = (byte) 1;
            } else {
                Q();
                O();
            }
        }
        kq4 kq4Var4 = this.Q;
        kq4Var4.getClass();
        if (handler != null) {
            handler.post(new jyb(whbVar, kq4Var4, cb3Var, b));
        }
    }

    public final void Q() {
        this.U = null;
        this.W = null;
        this.d0 = (byte) 0;
        this.e0 = false;
        this.p0 = 0;
        ta3 ta3Var = this.T;
        if (ta3Var != null) {
            this.r0.b++;
            ta3Var.release();
            String name = this.T.getName();
            whb whbVar = this.M;
            Handler handler = (Handler) whbVar.b;
            if (handler != null) {
                handler.post(new xbc(whbVar, name, (byte) 25));
            }
            this.T = null;
        }
        et2.C(this.b0, null);
        this.b0 = null;
    }

    public final void R(VideoDecoderOutputBuffer videoDecoderOutputBuffer, long j, kq4 kq4Var) {
        wjc wjcVar = this.a0;
        if (wjcVar != null) {
            this.h.getClass();
            wjcVar.b(j, System.nanoTime(), kq4Var, null);
        }
        this.q0 = jhc.T(SystemClock.elapsedRealtime());
        if (videoDecoderOutputBuffer.mode != 1 || this.Z == null) {
            T(0, 1);
            return;
        }
        int i = videoDecoderOutputBuffer.width;
        int i2 = videoDecoderOutputBuffer.height;
        klc klcVar = this.l0;
        whb whbVar = this.M;
        if (klcVar == null || klcVar.a != i || klcVar.b != i2) {
            klc klcVar2 = new klc(i, i2);
            this.l0 = klcVar2;
            whbVar.r(klcVar2);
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
                    whbVar.q(obj);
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
        va3 va3Var = this.r0;
        va3Var.h += i;
        int i4 = i + i2;
        va3Var.g += i4;
        this.n0 += i4;
        int i5 = this.o0 + i4;
        this.o0 = i5;
        va3Var.i = Math.max(i5, va3Var.i);
        int i6 = this.L;
        if (i6 <= 0 || (i3 = this.n0) < i6 || i3 <= 0) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.m0;
        int i7 = this.n0;
        whb whbVar = this.M;
        Handler handler = (Handler) whbVar.b;
        if (handler != null) {
            handler.post(new xkc(whbVar, i7, j));
        }
        this.n0 = 0;
        this.m0 = elapsedRealtime;
    }

    @Override // sa3
    public final void a() {
        d84 d84Var = this.s0;
        if (d84Var != null) {
            d84Var.a();
        }
    }

    @Override // sa3
    public final void b() {
        d84 d84Var = this.s0;
        if (d84Var != null) {
            d84Var.a();
        }
    }

    @Override // fh0, zk8
    public final void d(int i, Object obj) {
        int i2;
        Object obj2;
        if (i != 1) {
            if (i == 7) {
                this.a0 = (wjc) obj;
                return;
            } else {
                if (i == 11) {
                    this.s0 = (d84) obj;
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
        whb whbVar = this.M;
        if (obj3 == obj) {
            if (obj != null) {
                klc klcVar = this.l0;
                if (klcVar != null) {
                    whbVar.r(klcVar);
                }
                if (this.f0 != 3 || (obj2 = this.Y) == null) {
                    return;
                }
                whbVar.q(obj2);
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
        klc klcVar2 = this.l0;
        if (klcVar2 != null) {
            whbVar.r(klcVar2);
        }
        this.f0 = Math.min(this.f0, 1);
        if (this.n == 2) {
            long j = this.K;
            this.h0 = j > 0 ? SystemClock.elapsedRealtime() + j : -9223372036854775807L;
        }
    }

    @Override // fh0
    public final void f() {
        if (this.f0 == 0) {
            this.f0 = 1;
        }
    }

    @Override // fh0
    public final String l() {
        return "ExperimentalFfmpegVideoRenderer";
    }

    @Override // fh0
    public final boolean n() {
        return this.k0;
    }

    @Override // fh0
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

    @Override // fh0
    public final void q() {
        whb whbVar = this.M;
        this.Q = null;
        this.S = null;
        this.O.clear();
        this.V = -9223372036854775807L;
        this.l0 = null;
        this.f0 = Math.min(this.f0, 0);
        try {
            et2.C(this.c0, null);
            this.c0 = null;
            Q();
        } finally {
            whbVar.j(this.r0);
        }
    }

    @Override // fh0
    public final void r(boolean z, boolean z2) {
        va3 va3Var = new va3();
        this.r0 = va3Var;
        whb whbVar = this.M;
        Handler handler = (Handler) whbVar.b;
        if (handler != null) {
            handler.post(new ykc(whbVar, va3Var, (byte) 0));
        }
        this.f0 = z2 ? 1 : 0;
    }

    @Override // fh0
    public final void s(long j, boolean z, boolean z2) {
        this.j0 = false;
        this.k0 = false;
        ArrayDeque arrayDeque = this.O;
        if (!arrayDeque.isEmpty()) {
            this.S = (eb3) arrayDeque.getLast();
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
        hq hqVar = this.N;
        if (hqVar.s() > 0) {
            this.i0 = true;
        }
        hqVar.f();
    }

    @Override // fh0
    public final void w() {
        this.n0 = 0;
        this.m0 = SystemClock.elapsedRealtime();
        this.q0 = jhc.T(SystemClock.elapsedRealtime());
    }

    @Override // fh0
    public final void x() {
        this.h0 = -9223372036854775807L;
        if (this.n0 > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = elapsedRealtime - this.m0;
            int i = this.n0;
            whb whbVar = this.M;
            Handler handler = (Handler) whbVar.b;
            if (handler != null) {
                handler.post(new xkc(whbVar, i, j));
            }
            this.n0 = 0;
            this.m0 = elapsedRealtime;
        }
    }

    @Override // fh0
    public final void y(kq4[] kq4VarArr, long j, long j2, z27 z27Var) {
        tx9 tx9Var = this.r;
        tx9Var.getClass();
        int a = tx9Var.a();
        if (this.S != null) {
            ArrayDeque arrayDeque = this.O;
            if (!arrayDeque.isEmpty() || this.p0 != 0) {
                arrayDeque.add(new eb3(a, this.V, j2, this.I));
                return;
            }
        }
        this.S = new eb3(a, -9223372036854775807L, j2, this.I);
    }

    @Override // fh0
    public final void z() {
        ArrayDeque arrayDeque = this.O;
        eb3 eb3Var = !arrayDeque.isEmpty() ? (eb3) arrayDeque.getLast() : this.S;
        if (eb3Var != null) {
            eb3Var.c = this.I;
        }
    }
}
