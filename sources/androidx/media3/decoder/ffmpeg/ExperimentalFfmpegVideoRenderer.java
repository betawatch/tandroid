package androidx.media3.decoder.ffmpeg;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.view.Surface;
import androidx.media3.decoder.VideoDecoderOutputBuffer;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ExperimentalFfmpegVideoRenderer extends ei0 implements cc3 {
    public static final int y0 = ((spc.g(720, 64) * spc.g(1280, 64)) * 6144) / 2;
    public final long K;
    public final int L;
    public final zob M;
    public final ir N;
    public final ArrayDeque O;
    public final ic3 P;
    public is4 Q;
    public is4 R;
    public oc3 S;
    public dc3 T;
    public ic3 U;
    public long V;
    public VideoDecoderOutputBuffer W;
    public int X;
    public Object Y;
    public Surface Z;
    public ksc a0;
    public ku3 b0;
    public ku3 c0;
    public byte d0;
    public boolean e0;
    public int f0;
    public long g0;
    public long h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public buc l0;
    public long m0;
    public int n0;
    public int o0;
    public int p0;
    public long q0;
    public fc3 r0;
    public s94 s0;
    public q50 t0;
    public final byte u0;
    public final byte v0;
    public final int w0;
    public ExperimentalFfmpegVideoDecoder x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExperimentalFfmpegVideoRenderer(long j, Handler handler, qtc qtcVar, int i) {
        super(2);
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        this.K = j;
        this.L = i;
        this.h0 = -9223372036854775807L;
        this.N = new ir();
        this.O = new ArrayDeque();
        this.P = new ic3(0, 0);
        this.M = new zob(handler, qtcVar);
        this.d0 = (byte) 0;
        this.V = -9223372036854775807L;
        this.X = -1;
        this.f0 = 0;
        this.r0 = new fc3();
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
            fn4 fn4Var = this.c;
            fn4Var.k();
            this.P.clear();
            int A = A(fn4Var, this.P, 2);
            if (A != -5) {
                if (A == -4) {
                    vaf.p(this.P.isEndOfStream());
                    this.j0 = true;
                    this.k0 = true;
                    return;
                }
                return;
            }
            P(fn4Var);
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
            } catch (gc3 e) {
                rtd.d("DecoderVideoRenderer", "Video codec error", e);
                zob zobVar = this.M;
                Handler handler = (Handler) zobVar.b;
                if (handler != null) {
                    handler.post(new dtc(zobVar, e, (byte) 3));
                }
                throw e(e, this.Q, false, 4003);
            }
        }
    }

    @Override // ei0
    public final int G(is4 is4Var) {
        String str = is4Var.t;
        String str2 = FfmpegLibrary.a;
        return !yn7.m(str) ? j47.a(0, 0, 0, 0) : !FfmpegLibrary.d(str) ? j47.a(1, 0, 0, 0) : is4Var.X != 0 ? j47.a(2, 0, 0, 0) : xw7.V1;
    }

    public final dc3 K(is4 is4Var) {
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
            dc3 dc3Var = this.T;
            dc3Var.getClass();
            videoDecoderOutputBuffer = (VideoDecoderOutputBuffer) ((rxa) dc3Var).c();
            this.W = videoDecoderOutputBuffer;
            if (videoDecoderOutputBuffer == null) {
                return false;
            }
            fc3 fc3Var = this.r0;
            int i2 = fc3Var.f;
            int i3 = videoDecoderOutputBuffer.skippedOutputBufferCount;
            fc3Var.f = i2 + i3;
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
            oc3 oc3Var = this.S;
            long j6 = j4 - oc3Var.b;
            if ((oc3Var.d & 1) != 0) {
                long j7 = oc3Var.c;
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
                        cub.a();
                        return false;
                    }
                    i = 1;
                    j2 = j3;
                    long T = spc.T(SystemClock.elapsedRealtime()) - this.q0;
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
                if (arrayDeque.isEmpty() || j2 < ((oc3) arrayDeque.peek()).a) {
                    break;
                }
                oc3 oc3Var2 = (oc3) arrayDeque.poll();
                oc3Var2.getClass();
                this.S = oc3Var2;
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
        oc3 oc3Var = !arrayDeque.isEmpty() ? (oc3) arrayDeque.getLast() : this.S;
        oc3Var.getClass();
        t3a t3aVar = this.r;
        t3aVar.getClass();
        oc3Var.d = t3aVar.a();
        dc3 dc3Var = this.T;
        if (dc3Var != null && this.d0 != 2 && !this.j0) {
            ic3 ic3Var = this.U;
            if (ic3Var == null) {
                ic3Var = (ic3) ((rxa) dc3Var).d();
                this.U = ic3Var;
            }
            if (this.d0 == 1) {
                ic3Var.setFlags(4);
                dc3 dc3Var2 = this.T;
                dc3Var2.getClass();
                ((rxa) dc3Var2).e(ic3Var);
                this.U = null;
                this.d0 = (byte) 2;
                return false;
            }
            fn4 fn4Var = this.c;
            fn4Var.k();
            int A = A(fn4Var, ic3Var, 0);
            if (A == -5) {
                P(fn4Var);
                return true;
            }
            if (A == -4) {
                if (ic3Var.isEndOfStream()) {
                    this.j0 = true;
                    dc3 dc3Var3 = this.T;
                    dc3Var3.getClass();
                    ((rxa) dc3Var3).e(ic3Var);
                    this.U = null;
                    return false;
                }
                if (this.i0) {
                    long j = ic3Var.e;
                    is4 is4Var = this.Q;
                    is4Var.getClass();
                    this.N.b(j, is4Var);
                    this.i0 = false;
                }
                ic3Var.d();
                ic3Var.a = this.Q;
                dc3 dc3Var4 = this.T;
                dc3Var4.getClass();
                ((rxa) dc3Var4).e(ic3Var);
                this.p0++;
                this.e0 = true;
                this.r0.c++;
                this.V = Math.max(this.V, ic3Var.e);
                this.U = null;
                return true;
            }
            if (A != -3) {
                cub.a();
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
        dc3 dc3Var = this.T;
        dc3Var.getClass();
        rxa rxaVar = (rxa) dc3Var;
        rxaVar.flush();
        rxaVar.a(this.x);
        this.e0 = false;
    }

    public final void O() {
        zob zobVar = this.M;
        if (this.T == null) {
            ku3 ku3Var = this.c0;
            xu2.C(this.b0, ku3Var);
            this.b0 = ku3Var;
            if (ku3Var != null && ku3Var.h() == null && this.b0.g() == null) {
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
                dc3 K = K(is4Var);
                this.T = K;
                ((rxa) K).a(this.x);
                ((rxa) this.T).p(this, this.t0);
                S(this.X);
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                dc3 dc3Var = this.T;
                dc3Var.getClass();
                String name = dc3Var.getName();
                long j = elapsedRealtime2 - elapsedRealtime;
                Handler handler = (Handler) zobVar.b;
                if (handler != null) {
                    handler.post(new w40((Object) zobVar, (Object) name, elapsedRealtime2, j, (byte) 17));
                }
                this.r0.a++;
            } catch (gc3 e) {
                rtd.d("DecoderVideoRenderer", "Video codec error", e);
                Handler handler2 = (Handler) zobVar.b;
                if (handler2 != null) {
                    handler2.post(new dtc(zobVar, e, (byte) 3));
                }
                throw e(e, this.Q, false, 4001);
            } catch (OutOfMemoryError e2) {
                throw e(e2, this.Q, false, 4001);
            }
        }
    }

    public final void P(fn4 fn4Var) {
        mc3 mc3Var;
        zob zobVar = this.M;
        Handler handler = (Handler) zobVar.b;
        this.i0 = true;
        is4 is4Var = (is4) fn4Var.c;
        is4Var.getClass();
        ku3 ku3Var = (ku3) fn4Var.b;
        xu2.C(this.c0, ku3Var);
        this.c0 = ku3Var;
        is4 is4Var2 = this.Q;
        this.Q = is4Var;
        dc3 dc3Var = this.T;
        byte b = 0;
        if (dc3Var == null) {
            O();
            is4 is4Var3 = this.Q;
            is4Var3.getClass();
            if (handler != null) {
                handler.post(new ptc(zobVar, is4Var3, null, b));
                return;
            }
            return;
        }
        if (ku3Var != this.b0) {
            String name = dc3Var.getName();
            is4Var2.getClass();
            mc3Var = new mc3(name, is4Var2, is4Var, 0, 128);
        } else {
            String name2 = dc3Var.getName();
            is4Var2.getClass();
            mc3Var = new mc3(name2, is4Var2, is4Var, 0, 8);
        }
        if (mc3Var.d == 0) {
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
            handler.post(new ptc(zobVar, is4Var4, mc3Var, b));
        }
    }

    public final void Q() {
        this.U = null;
        this.W = null;
        this.d0 = (byte) 0;
        this.e0 = false;
        this.p0 = 0;
        dc3 dc3Var = this.T;
        if (dc3Var != null) {
            this.r0.b++;
            dc3Var.release();
            String name = this.T.getName();
            zob zobVar = this.M;
            Handler handler = (Handler) zobVar.b;
            if (handler != null) {
                handler.post(new dtc(zobVar, name, (byte) 4));
            }
            this.T = null;
        }
        xu2.C(this.b0, null);
        this.b0 = null;
    }

    public final void R(VideoDecoderOutputBuffer videoDecoderOutputBuffer, long j, is4 is4Var) {
        ksc kscVar = this.a0;
        if (kscVar != null) {
            this.h.getClass();
            kscVar.b(j, System.nanoTime(), is4Var, null);
        }
        this.q0 = spc.T(SystemClock.elapsedRealtime());
        if (videoDecoderOutputBuffer.mode != 1 || this.Z == null) {
            T(0, 1);
            return;
        }
        int i = videoDecoderOutputBuffer.width;
        int i2 = videoDecoderOutputBuffer.height;
        buc bucVar = this.l0;
        zob zobVar = this.M;
        if (bucVar == null || bucVar.a != i || bucVar.b != i2) {
            buc bucVar2 = new buc(i, i2);
            this.l0 = bucVar2;
            zobVar.z(bucVar2);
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
                    zobVar.x(obj);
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
        fc3 fc3Var = this.r0;
        fc3Var.h += i;
        int i4 = i + i2;
        fc3Var.g += i4;
        this.n0 += i4;
        int i5 = this.o0 + i4;
        this.o0 = i5;
        fc3Var.i = Math.max(i5, fc3Var.i);
        int i6 = this.L;
        if (i6 <= 0 || (i3 = this.n0) < i6 || i3 <= 0) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.m0;
        int i7 = this.n0;
        zob zobVar = this.M;
        Handler handler = (Handler) zobVar.b;
        if (handler != null) {
            handler.post(new ntc(zobVar, i7, j));
        }
        this.n0 = 0;
        this.m0 = elapsedRealtime;
    }

    @Override // cc3
    public final void a() {
        s94 s94Var = this.s0;
        if (s94Var != null) {
            s94Var.a();
        }
    }

    @Override // cc3
    public final void c() {
        s94 s94Var = this.s0;
        if (s94Var != null) {
            s94Var.a();
        }
    }

    @Override // ei0, yq8
    public final void d(int i, Object obj) {
        int i2;
        Object obj2;
        if (i != 1) {
            if (i == 7) {
                this.a0 = (ksc) obj;
                return;
            } else {
                if (i == 11) {
                    this.s0 = (s94) obj;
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
        zob zobVar = this.M;
        if (obj3 == obj) {
            if (obj != null) {
                buc bucVar = this.l0;
                if (bucVar != null) {
                    zobVar.z(bucVar);
                }
                if (this.f0 != 3 || (obj2 = this.Y) == null) {
                    return;
                }
                zobVar.x(obj2);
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
        buc bucVar2 = this.l0;
        if (bucVar2 != null) {
            zobVar.z(bucVar2);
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
        zob zobVar = this.M;
        this.Q = null;
        this.S = null;
        this.O.clear();
        this.V = -9223372036854775807L;
        this.l0 = null;
        this.f0 = Math.min(this.f0, 0);
        try {
            xu2.C(this.c0, null);
            this.c0 = null;
            Q();
        } finally {
            zobVar.p(this.r0);
        }
    }

    @Override // ei0
    public final void r(boolean z, boolean z2) {
        fc3 fc3Var = new fc3();
        this.r0 = fc3Var;
        zob zobVar = this.M;
        Handler handler = (Handler) zobVar.b;
        if (handler != null) {
            handler.post(new otc(zobVar, fc3Var, (byte) 0));
        }
        this.f0 = z2 ? 1 : 0;
    }

    @Override // ei0
    public final void s(long j, boolean z, boolean z2) {
        this.j0 = false;
        this.k0 = false;
        ArrayDeque arrayDeque = this.O;
        if (!arrayDeque.isEmpty()) {
            this.S = (oc3) arrayDeque.getLast();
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
        this.q0 = spc.T(SystemClock.elapsedRealtime());
    }

    @Override // ei0
    public final void x() {
        this.h0 = -9223372036854775807L;
        if (this.n0 > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = elapsedRealtime - this.m0;
            int i = this.n0;
            zob zobVar = this.M;
            Handler handler = (Handler) zobVar.b;
            if (handler != null) {
                handler.post(new ntc(zobVar, i, j));
            }
            this.n0 = 0;
            this.m0 = elapsedRealtime;
        }
    }

    @Override // ei0
    public final void y(is4[] is4VarArr, long j, long j2, f77 f77Var) {
        t3a t3aVar = this.r;
        t3aVar.getClass();
        int a = t3aVar.a();
        if (this.S != null) {
            ArrayDeque arrayDeque = this.O;
            if (!arrayDeque.isEmpty() || this.p0 != 0) {
                arrayDeque.add(new oc3(a, this.V, j2, this.I));
                return;
            }
        }
        this.S = new oc3(a, -9223372036854775807L, j2, this.I);
    }

    @Override // ei0
    public final void z() {
        ArrayDeque arrayDeque = this.O;
        oc3 oc3Var = !arrayDeque.isEmpty() ? (oc3) arrayDeque.getLast() : this.S;
        if (oc3Var != null) {
            oc3Var.c = this.I;
        }
    }
}
