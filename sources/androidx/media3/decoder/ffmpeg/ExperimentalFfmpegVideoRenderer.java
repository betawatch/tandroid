package androidx.media3.decoder.ffmpeg;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.view.Surface;
import androidx.media3.decoder.VideoDecoderOutputBuffer;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ExperimentalFfmpegVideoRenderer extends vg0 implements v93 {
    public static final int y0 = ((xec.g(720, 64) * xec.g(1280, 64)) * 6144) / 2;
    public final long K;
    public final int L;
    public final z9b M;
    public final iq N;
    public final ArrayDeque O;
    public final ba3 P;
    public ip4 Q;
    public ip4 R;
    public ha3 S;
    public w93 T;
    public ba3 U;
    public long V;
    public VideoDecoderOutputBuffer W;
    public int X;
    public Object Y;
    public Surface Z;
    public jhc a0;
    public tr3 b0;
    public tr3 c0;
    public byte d0;
    public boolean e0;
    public int f0;
    public long g0;
    public long h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public xic l0;
    public long m0;
    public int n0;
    public int o0;
    public int p0;
    public long q0;
    public y93 r0;
    public f74 s0;
    public h40 t0;
    public final byte u0;
    public final byte v0;
    public final int w0;
    public ExperimentalFfmpegVideoDecoder x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExperimentalFfmpegVideoRenderer(long j, Handler handler, mic micVar, int i) {
        super(2);
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        this.K = j;
        this.L = i;
        this.h0 = -9223372036854775807L;
        this.N = new iq();
        this.O = new ArrayDeque();
        this.P = new ba3(0, 0);
        this.M = new z9b(handler, micVar);
        this.d0 = (byte) 0;
        this.V = -9223372036854775807L;
        this.X = -1;
        this.f0 = 0;
        this.r0 = new y93();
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
            vn4 vn4Var = this.c;
            vn4Var.t();
            this.P.clear();
            int A = A(vn4Var, this.P, 2);
            if (A != -5) {
                if (A == -4) {
                    yye.p(this.P.isEndOfStream());
                    this.j0 = true;
                    this.k0 = true;
                    return;
                }
                return;
            }
            P(vn4Var);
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
            } catch (z93 e) {
                bid.d("DecoderVideoRenderer", "Video codec error", e);
                z9b z9bVar = this.M;
                Handler handler = (Handler) z9bVar.b;
                if (handler != null) {
                    handler.post(new n9c(z9bVar, e, (byte) 23));
                }
                throw e(e, this.Q, false, 4003);
            }
        }
    }

    @Override // vg0
    public final int G(ip4 ip4Var) {
        String str = ip4Var.t;
        String str2 = FfmpegLibrary.a;
        return !lh7.m(str) ? uv6.a(0, 0, 0, 0) : !FfmpegLibrary.d(str) ? uv6.a(1, 0, 0, 0) : ip4Var.X != 0 ? uv6.a(2, 0, 0, 0) : ep7.V1;
    }

    public final w93 K(ip4 ip4Var) {
        Trace.beginSection("createFfmpegVideoDecoder");
        int i = ip4Var.u;
        if (i == -1) {
            i = y0;
        }
        int i2 = i;
        ExperimentalFfmpegVideoDecoder experimentalFfmpegVideoDecoder = new ExperimentalFfmpegVideoDecoder(this.u0, this.v0, i2, Math.max(this.w0, 1), ip4Var);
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
            w93 w93Var = this.T;
            w93Var.getClass();
            videoDecoderOutputBuffer = (VideoDecoderOutputBuffer) ((koa) w93Var).c();
            this.W = videoDecoderOutputBuffer;
            if (videoDecoderOutputBuffer == null) {
                return false;
            }
            y93 y93Var = this.r0;
            int i2 = y93Var.f;
            int i3 = videoDecoderOutputBuffer.skippedOutputBufferCount;
            y93Var.f = i2 + i3;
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
            ha3 ha3Var = this.S;
            long j6 = j4 - ha3Var.b;
            if ((ha3Var.d & 1) != 0) {
                long j7 = ha3Var.c;
                if (j7 != -9223372036854775807L && j6 >= j7) {
                    this.r0.f++;
                    videoDecoderOutputBuffer3.release();
                    z = 1;
                    i = 1;
                    j2 = j3;
                }
            }
            iq iqVar = this.N;
            ip4 ip4Var = (ip4) iqVar.j(j4);
            if (ip4Var != null) {
                this.R = ip4Var;
            } else if (this.R == null) {
                this.R = (ip4) iqVar.i();
            }
            int i4 = this.n == 2 ? 1 : 0;
            int i5 = this.f0;
            if (i5 != 0) {
                if (i5 == 1) {
                    i = 1;
                    j2 = j3;
                } else {
                    if (i5 != 3) {
                        wtb.g();
                        return false;
                    }
                    i = 1;
                    j2 = j3;
                    long T = xec.T(SystemClock.elapsedRealtime()) - this.q0;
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
                ip4 ip4Var2 = this.R;
                ip4Var2.getClass();
                R(videoDecoderOutputBuffer3, j6, ip4Var2);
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
                            ip4 ip4Var3 = this.R;
                            ip4Var3.getClass();
                            R(videoDecoderOutputBuffer3, j6, ip4Var3);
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
                if (arrayDeque.isEmpty() || j2 < ((ha3) arrayDeque.peek()).a) {
                    break;
                }
                ha3 ha3Var2 = (ha3) arrayDeque.poll();
                ha3Var2.getClass();
                this.S = ha3Var2;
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
        ha3 ha3Var = !arrayDeque.isEmpty() ? (ha3) arrayDeque.getLast() : this.S;
        ha3Var.getClass();
        jv9 jv9Var = this.r;
        jv9Var.getClass();
        ha3Var.d = jv9Var.a();
        w93 w93Var = this.T;
        if (w93Var != null && this.d0 != 2 && !this.j0) {
            ba3 ba3Var = this.U;
            if (ba3Var == null) {
                ba3Var = (ba3) ((koa) w93Var).d();
                this.U = ba3Var;
            }
            if (this.d0 == 1) {
                ba3Var.setFlags(4);
                w93 w93Var2 = this.T;
                w93Var2.getClass();
                ((koa) w93Var2).e(ba3Var);
                this.U = null;
                this.d0 = (byte) 2;
                return false;
            }
            vn4 vn4Var = this.c;
            vn4Var.t();
            int A = A(vn4Var, ba3Var, 0);
            if (A == -5) {
                P(vn4Var);
                return true;
            }
            if (A == -4) {
                if (ba3Var.isEndOfStream()) {
                    this.j0 = true;
                    w93 w93Var3 = this.T;
                    w93Var3.getClass();
                    ((koa) w93Var3).e(ba3Var);
                    this.U = null;
                    return false;
                }
                if (this.i0) {
                    long j = ba3Var.e;
                    ip4 ip4Var = this.Q;
                    ip4Var.getClass();
                    this.N.a(j, ip4Var);
                    this.i0 = false;
                }
                ba3Var.d();
                ba3Var.a = this.Q;
                w93 w93Var4 = this.T;
                w93Var4.getClass();
                ((koa) w93Var4).e(ba3Var);
                this.p0++;
                this.e0 = true;
                this.r0.c++;
                this.V = Math.max(this.V, ba3Var.e);
                this.U = null;
                return true;
            }
            if (A != -3) {
                wtb.g();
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
        w93 w93Var = this.T;
        w93Var.getClass();
        koa koaVar = (koa) w93Var;
        koaVar.flush();
        koaVar.a(this.x);
        this.e0 = false;
    }

    public final void O() {
        z9b z9bVar = this.M;
        if (this.T == null) {
            tr3 tr3Var = this.c0;
            ks2.C(this.b0, tr3Var);
            this.b0 = tr3Var;
            if (tr3Var != null && tr3Var.h() == null && this.b0.g() == null) {
                return;
            }
            try {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (this.t0 == null) {
                    Looper myLooper = Looper.myLooper();
                    myLooper.getClass();
                    this.t0 = new h40(new Handler(myLooper), (byte) 0);
                }
                ip4 ip4Var = this.Q;
                ip4Var.getClass();
                w93 K = K(ip4Var);
                this.T = K;
                ((koa) K).a(this.x);
                ((koa) this.T).p(this, this.t0);
                S(this.X);
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                w93 w93Var = this.T;
                w93Var.getClass();
                String name = w93Var.getName();
                long j = elapsedRealtime2 - elapsedRealtime;
                Handler handler = (Handler) z9bVar.b;
                if (handler != null) {
                    handler.post(new n30((Object) z9bVar, (Object) name, elapsedRealtime2, j, (byte) 17));
                }
                this.r0.a++;
            } catch (OutOfMemoryError e) {
                throw e(e, this.Q, false, 4001);
            } catch (z93 e2) {
                bid.d("DecoderVideoRenderer", "Video codec error", e2);
                Handler handler2 = (Handler) z9bVar.b;
                if (handler2 != null) {
                    handler2.post(new n9c(z9bVar, e2, (byte) 23));
                }
                throw e(e2, this.Q, false, 4001);
            }
        }
    }

    public final void P(vn4 vn4Var) {
        fa3 fa3Var;
        z9b z9bVar = this.M;
        Handler handler = (Handler) z9bVar.b;
        this.i0 = true;
        ip4 ip4Var = (ip4) vn4Var.c;
        ip4Var.getClass();
        tr3 tr3Var = (tr3) vn4Var.b;
        ks2.C(this.c0, tr3Var);
        this.c0 = tr3Var;
        ip4 ip4Var2 = this.Q;
        this.Q = ip4Var;
        w93 w93Var = this.T;
        byte b = 15;
        if (w93Var == null) {
            O();
            ip4 ip4Var3 = this.Q;
            ip4Var3.getClass();
            if (handler != null) {
                handler.post(new nvb(z9bVar, ip4Var3, (Object) null, b));
                return;
            }
            return;
        }
        if (tr3Var != this.b0) {
            String name = w93Var.getName();
            ip4Var2.getClass();
            fa3Var = new fa3(name, ip4Var2, ip4Var, 0, 128);
        } else {
            String name2 = w93Var.getName();
            ip4Var2.getClass();
            fa3Var = new fa3(name2, ip4Var2, ip4Var, 0, 8);
        }
        if (fa3Var.d == 0) {
            if (this.e0) {
                this.d0 = (byte) 1;
            } else {
                Q();
                O();
            }
        }
        ip4 ip4Var4 = this.Q;
        ip4Var4.getClass();
        if (handler != null) {
            handler.post(new nvb(z9bVar, ip4Var4, fa3Var, b));
        }
    }

    public final void Q() {
        this.U = null;
        this.W = null;
        this.d0 = (byte) 0;
        this.e0 = false;
        this.p0 = 0;
        w93 w93Var = this.T;
        if (w93Var != null) {
            this.r0.b++;
            w93Var.release();
            String name = this.T.getName();
            z9b z9bVar = this.M;
            Handler handler = (Handler) z9bVar.b;
            if (handler != null) {
                handler.post(new n9c(z9bVar, name, (byte) 24));
            }
            this.T = null;
        }
        ks2.C(this.b0, null);
        this.b0 = null;
    }

    public final void R(VideoDecoderOutputBuffer videoDecoderOutputBuffer, long j, ip4 ip4Var) {
        jhc jhcVar = this.a0;
        if (jhcVar != null) {
            this.h.getClass();
            jhcVar.b(j, System.nanoTime(), ip4Var, null);
        }
        this.q0 = xec.T(SystemClock.elapsedRealtime());
        if (videoDecoderOutputBuffer.mode != 1 || this.Z == null) {
            T(0, 1);
            return;
        }
        int i = videoDecoderOutputBuffer.width;
        int i2 = videoDecoderOutputBuffer.height;
        xic xicVar = this.l0;
        z9b z9bVar = this.M;
        if (xicVar == null || xicVar.a != i || xicVar.b != i2) {
            xic xicVar2 = new xic(i, i2);
            this.l0 = xicVar2;
            z9bVar.t(xicVar2);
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
                    z9bVar.s(obj);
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
        y93 y93Var = this.r0;
        y93Var.h += i;
        int i4 = i + i2;
        y93Var.g += i4;
        this.n0 += i4;
        int i5 = this.o0 + i4;
        this.o0 = i5;
        y93Var.i = Math.max(i5, y93Var.i);
        int i6 = this.L;
        if (i6 <= 0 || (i3 = this.n0) < i6 || i3 <= 0) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.m0;
        int i7 = this.n0;
        z9b z9bVar = this.M;
        Handler handler = (Handler) z9bVar.b;
        if (handler != null) {
            handler.post(new kic(z9bVar, i7, j));
        }
        this.n0 = 0;
        this.m0 = elapsedRealtime;
    }

    @Override // v93
    public final void a() {
        f74 f74Var = this.s0;
        if (f74Var != null) {
            f74Var.a();
        }
    }

    @Override // v93
    public final void b() {
        f74 f74Var = this.s0;
        if (f74Var != null) {
            f74Var.a();
        }
    }

    @Override // vg0, ni8
    public final void d(int i, Object obj) {
        int i2;
        Object obj2;
        if (i != 1) {
            if (i == 7) {
                this.a0 = (jhc) obj;
                return;
            } else {
                if (i == 11) {
                    this.s0 = (f74) obj;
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
        z9b z9bVar = this.M;
        if (obj3 == obj) {
            if (obj != null) {
                xic xicVar = this.l0;
                if (xicVar != null) {
                    z9bVar.t(xicVar);
                }
                if (this.f0 != 3 || (obj2 = this.Y) == null) {
                    return;
                }
                z9bVar.s(obj2);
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
        xic xicVar2 = this.l0;
        if (xicVar2 != null) {
            z9bVar.t(xicVar2);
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
        z9b z9bVar = this.M;
        this.Q = null;
        this.S = null;
        this.O.clear();
        this.V = -9223372036854775807L;
        this.l0 = null;
        this.f0 = Math.min(this.f0, 0);
        try {
            ks2.C(this.c0, null);
            this.c0 = null;
            Q();
        } finally {
            z9bVar.l(this.r0);
        }
    }

    @Override // vg0
    public final void r(boolean z, boolean z2) {
        y93 y93Var = new y93();
        this.r0 = y93Var;
        z9b z9bVar = this.M;
        Handler handler = (Handler) z9bVar.b;
        if (handler != null) {
            handler.post(new lic(z9bVar, y93Var, (byte) 0));
        }
        this.f0 = z2 ? 1 : 0;
    }

    @Override // vg0
    public final void s(long j, boolean z, boolean z2) {
        this.j0 = false;
        this.k0 = false;
        ArrayDeque arrayDeque = this.O;
        if (!arrayDeque.isEmpty()) {
            this.S = (ha3) arrayDeque.getLast();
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
        this.q0 = xec.T(SystemClock.elapsedRealtime());
    }

    @Override // vg0
    public final void x() {
        this.h0 = -9223372036854775807L;
        if (this.n0 > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = elapsedRealtime - this.m0;
            int i = this.n0;
            z9b z9bVar = this.M;
            Handler handler = (Handler) z9bVar.b;
            if (handler != null) {
                handler.post(new kic(z9bVar, i, j));
            }
            this.n0 = 0;
            this.m0 = elapsedRealtime;
        }
    }

    @Override // vg0
    public final void y(ip4[] ip4VarArr, long j, long j2, z07 z07Var) {
        jv9 jv9Var = this.r;
        jv9Var.getClass();
        int a = jv9Var.a();
        if (this.S != null) {
            ArrayDeque arrayDeque = this.O;
            if (!arrayDeque.isEmpty() || this.p0 != 0) {
                arrayDeque.add(new ha3(a, this.V, j2, this.I));
                return;
            }
        }
        this.S = new ha3(a, -9223372036854775807L, j2, this.I);
    }

    @Override // vg0
    public final void z() {
        ArrayDeque arrayDeque = this.O;
        ha3 ha3Var = !arrayDeque.isEmpty() ? (ha3) arrayDeque.getLast() : this.S;
        if (ha3Var != null) {
            ha3Var.c = this.I;
        }
    }
}
