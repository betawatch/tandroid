package androidx.media3.decoder.ffmpeg;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.view.Surface;
import androidx.media3.decoder.VideoDecoderOutputBuffer;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class ExperimentalFfmpegVideoRenderer extends th0 implements mb3 {
    public static final int y0 = ((hic.g(720, 64) * hic.g(1280, 64)) * 6144) / 2;
    public final long K;
    public final int L;
    public final qib M;
    public final vq N;
    public final ArrayDeque O;
    public final sb3 P;
    public er4 Q;
    public er4 R;
    public yb3 S;
    public nb3 T;
    public sb3 U;
    public long V;
    public VideoDecoderOutputBuffer W;
    public int X;
    public Object Y;
    public Surface Z;
    public ukc a0;
    public lt3 b0;
    public lt3 c0;
    public byte d0;
    public boolean e0;
    public int f0;
    public long g0;
    public long h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public imc l0;
    public long m0;
    public int n0;
    public int o0;
    public int p0;
    public long q0;
    public pb3 r0;
    public y84 s0;
    public f50 t0;
    public final byte u0;
    public final byte v0;
    public final int w0;
    public ExperimentalFfmpegVideoDecoder x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExperimentalFfmpegVideoRenderer(long j, Handler handler, xlc xlcVar, int i) {
        super(2);
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        this.K = j;
        this.L = i;
        this.h0 = -9223372036854775807L;
        this.N = new vq();
        this.O = new ArrayDeque();
        this.P = new sb3(0, 0);
        this.M = new qib(handler, xlcVar);
        this.d0 = (byte) 0;
        this.V = -9223372036854775807L;
        this.X = -1;
        this.f0 = 0;
        this.r0 = new pb3();
        this.w0 = availableProcessors;
        this.u0 = (byte) 4;
        this.v0 = (byte) 4;
    }

    @Override // th0
    public final void B(long j, long j2) {
        if (this.k0) {
            return;
        }
        if (this.Q == null) {
            em4 em4Var = this.c;
            em4Var.i();
            this.P.clear();
            int A = A(em4Var, this.P, 2);
            if (A != -5) {
                if (A == -4) {
                    v2f.p(this.P.isEndOfStream());
                    this.j0 = true;
                    this.k0 = true;
                    return;
                }
                return;
            }
            P(em4Var);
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
            } catch (qb3 e) {
                amd.d("DecoderVideoRenderer", "Video codec error", e);
                qib qibVar = this.M;
                Handler handler = (Handler) qibVar.b;
                if (handler != null) {
                    handler.post(new cac(qibVar, e, (byte) 25));
                }
                throw e(e, this.Q, false, 4003);
            }
        }
    }

    @Override // th0
    public final int G(er4 er4Var) {
        String str = er4Var.t;
        String str2 = FfmpegLibrary.a;
        return !jk7.m(str) ? x07.a(0, 0, 0, 0) : !FfmpegLibrary.d(str) ? x07.a(1, 0, 0, 0) : er4Var.X != 0 ? x07.a(2, 0, 0, 0) : es7.V1;
    }

    public final nb3 K(er4 er4Var) {
        Trace.beginSection("createFfmpegVideoDecoder");
        int i = er4Var.u;
        if (i == -1) {
            i = y0;
        }
        int i2 = i;
        ExperimentalFfmpegVideoDecoder experimentalFfmpegVideoDecoder = new ExperimentalFfmpegVideoDecoder(this.u0, this.v0, i2, Math.max(this.w0, 1), er4Var);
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
            nb3 nb3Var = this.T;
            nb3Var.getClass();
            videoDecoderOutputBuffer = (VideoDecoderOutputBuffer) ((ora) nb3Var).c();
            this.W = videoDecoderOutputBuffer;
            if (videoDecoderOutputBuffer == null) {
                return false;
            }
            pb3 pb3Var = this.r0;
            int i2 = pb3Var.f;
            int i3 = videoDecoderOutputBuffer.skippedOutputBufferCount;
            pb3Var.f = i2 + i3;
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
            yb3 yb3Var = this.S;
            long j6 = j4 - yb3Var.b;
            if ((yb3Var.d & 1) != 0) {
                long j7 = yb3Var.c;
                if (j7 != -9223372036854775807L && j6 >= j7) {
                    this.r0.f++;
                    videoDecoderOutputBuffer3.release();
                    z = 1;
                    i = 1;
                    j2 = j3;
                }
            }
            vq vqVar = this.N;
            er4 er4Var = (er4) vqVar.m(j4);
            if (er4Var != null) {
                this.R = er4Var;
            } else if (this.R == null) {
                this.R = (er4) vqVar.l();
            }
            int i4 = this.n == 2 ? 1 : 0;
            int i5 = this.f0;
            if (i5 != 0) {
                if (i5 == 1) {
                    i = 1;
                    j2 = j3;
                } else {
                    if (i5 != 3) {
                        knb.c();
                        return false;
                    }
                    i = 1;
                    j2 = j3;
                    long T = hic.T(SystemClock.elapsedRealtime()) - this.q0;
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
                er4 er4Var2 = this.R;
                er4Var2.getClass();
                R(videoDecoderOutputBuffer3, j6, er4Var2);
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
                            er4 er4Var3 = this.R;
                            er4Var3.getClass();
                            R(videoDecoderOutputBuffer3, j6, er4Var3);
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
                if (arrayDeque.isEmpty() || j2 < ((yb3) arrayDeque.peek()).a) {
                    break;
                }
                yb3 yb3Var2 = (yb3) arrayDeque.poll();
                yb3Var2.getClass();
                this.S = yb3Var2;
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
        yb3 yb3Var = !arrayDeque.isEmpty() ? (yb3) arrayDeque.getLast() : this.S;
        yb3Var.getClass();
        ky9 ky9Var = this.r;
        ky9Var.getClass();
        yb3Var.d = ky9Var.a();
        nb3 nb3Var = this.T;
        if (nb3Var != null && this.d0 != 2 && !this.j0) {
            sb3 sb3Var = this.U;
            if (sb3Var == null) {
                sb3Var = (sb3) ((ora) nb3Var).d();
                this.U = sb3Var;
            }
            if (this.d0 == 1) {
                sb3Var.setFlags(4);
                nb3 nb3Var2 = this.T;
                nb3Var2.getClass();
                ((ora) nb3Var2).e(sb3Var);
                this.U = null;
                this.d0 = (byte) 2;
                return false;
            }
            em4 em4Var = this.c;
            em4Var.i();
            int A = A(em4Var, sb3Var, 0);
            if (A == -5) {
                P(em4Var);
                return true;
            }
            if (A == -4) {
                if (sb3Var.isEndOfStream()) {
                    this.j0 = true;
                    nb3 nb3Var3 = this.T;
                    nb3Var3.getClass();
                    ((ora) nb3Var3).e(sb3Var);
                    this.U = null;
                    return false;
                }
                if (this.i0) {
                    long j = sb3Var.e;
                    er4 er4Var = this.Q;
                    er4Var.getClass();
                    this.N.b(j, er4Var);
                    this.i0 = false;
                }
                sb3Var.e();
                sb3Var.a = this.Q;
                nb3 nb3Var4 = this.T;
                nb3Var4.getClass();
                ((ora) nb3Var4).e(sb3Var);
                this.p0++;
                this.e0 = true;
                this.r0.c++;
                this.V = Math.max(this.V, sb3Var.e);
                this.U = null;
                return true;
            }
            if (A != -3) {
                knb.c();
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
        nb3 nb3Var = this.T;
        nb3Var.getClass();
        ora oraVar = (ora) nb3Var;
        oraVar.flush();
        oraVar.a(this.x);
        this.e0 = false;
    }

    public final void O() {
        qib qibVar = this.M;
        if (this.T == null) {
            lt3 lt3Var = this.c0;
            zt2.C(this.b0, lt3Var);
            this.b0 = lt3Var;
            if (lt3Var != null && lt3Var.h() == null && this.b0.g() == null) {
                return;
            }
            try {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (this.t0 == null) {
                    Looper myLooper = Looper.myLooper();
                    myLooper.getClass();
                    this.t0 = new f50(new Handler(myLooper), (byte) 0);
                }
                er4 er4Var = this.Q;
                er4Var.getClass();
                nb3 K = K(er4Var);
                this.T = K;
                ((ora) K).a(this.x);
                ((ora) this.T).p(this, this.t0);
                S(this.X);
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                nb3 nb3Var = this.T;
                nb3Var.getClass();
                String name = nb3Var.getName();
                long j = elapsedRealtime2 - elapsedRealtime;
                Handler handler = (Handler) qibVar.b;
                if (handler != null) {
                    handler.post(new l40((Object) qibVar, (Object) name, elapsedRealtime2, j, (byte) 17));
                }
                this.r0.a++;
            } catch (OutOfMemoryError e) {
                throw e(e, this.Q, false, 4001);
            } catch (qb3 e2) {
                amd.d("DecoderVideoRenderer", "Video codec error", e2);
                Handler handler2 = (Handler) qibVar.b;
                if (handler2 != null) {
                    handler2.post(new cac(qibVar, e2, (byte) 25));
                }
                throw e(e2, this.Q, false, 4001);
            }
        }
    }

    public final void P(em4 em4Var) {
        wb3 wb3Var;
        qib qibVar = this.M;
        Handler handler = (Handler) qibVar.b;
        this.i0 = true;
        er4 er4Var = (er4) em4Var.c;
        er4Var.getClass();
        lt3 lt3Var = (lt3) em4Var.b;
        zt2.C(this.c0, lt3Var);
        this.c0 = lt3Var;
        er4 er4Var2 = this.Q;
        this.Q = er4Var;
        nb3 nb3Var = this.T;
        byte b = 15;
        if (nb3Var == null) {
            O();
            er4 er4Var3 = this.Q;
            er4Var3.getClass();
            if (handler != null) {
                handler.post(new tyb(qibVar, er4Var3, (Object) null, b));
                return;
            }
            return;
        }
        if (lt3Var != this.b0) {
            String name = nb3Var.getName();
            er4Var2.getClass();
            wb3Var = new wb3(name, er4Var2, er4Var, 0, 128);
        } else {
            String name2 = nb3Var.getName();
            er4Var2.getClass();
            wb3Var = new wb3(name2, er4Var2, er4Var, 0, 8);
        }
        if (wb3Var.d == 0) {
            if (this.e0) {
                this.d0 = (byte) 1;
            } else {
                Q();
                O();
            }
        }
        er4 er4Var4 = this.Q;
        er4Var4.getClass();
        if (handler != null) {
            handler.post(new tyb(qibVar, er4Var4, wb3Var, b));
        }
    }

    public final void Q() {
        this.U = null;
        this.W = null;
        this.d0 = (byte) 0;
        this.e0 = false;
        this.p0 = 0;
        nb3 nb3Var = this.T;
        if (nb3Var != null) {
            this.r0.b++;
            nb3Var.release();
            String name = this.T.getName();
            qib qibVar = this.M;
            Handler handler = (Handler) qibVar.b;
            if (handler != null) {
                handler.post(new cac(qibVar, name, (byte) 26));
            }
            this.T = null;
        }
        zt2.C(this.b0, null);
        this.b0 = null;
    }

    public final void R(VideoDecoderOutputBuffer videoDecoderOutputBuffer, long j, er4 er4Var) {
        ukc ukcVar = this.a0;
        if (ukcVar != null) {
            this.h.getClass();
            ukcVar.b(j, System.nanoTime(), er4Var, null);
        }
        this.q0 = hic.T(SystemClock.elapsedRealtime());
        if (videoDecoderOutputBuffer.mode != 1 || this.Z == null) {
            T(0, 1);
            return;
        }
        int i = videoDecoderOutputBuffer.width;
        int i2 = videoDecoderOutputBuffer.height;
        imc imcVar = this.l0;
        qib qibVar = this.M;
        if (imcVar == null || imcVar.a != i || imcVar.b != i2) {
            imc imcVar2 = new imc(i, i2);
            this.l0 = imcVar2;
            qibVar.u(imcVar2);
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
                    qibVar.t(obj);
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
        pb3 pb3Var = this.r0;
        pb3Var.h += i;
        int i4 = i + i2;
        pb3Var.g += i4;
        this.n0 += i4;
        int i5 = this.o0 + i4;
        this.o0 = i5;
        pb3Var.i = Math.max(i5, pb3Var.i);
        int i6 = this.L;
        if (i6 <= 0 || (i3 = this.n0) < i6 || i3 <= 0) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.m0;
        int i7 = this.n0;
        qib qibVar = this.M;
        Handler handler = (Handler) qibVar.b;
        if (handler != null) {
            handler.post(new vlc(qibVar, i7, j));
        }
        this.n0 = 0;
        this.m0 = elapsedRealtime;
    }

    @Override // mb3
    public final void a() {
        y84 y84Var = this.s0;
        if (y84Var != null) {
            y84Var.a();
        }
    }

    @Override // mb3
    public final void b() {
        y84 y84Var = this.s0;
        if (y84Var != null) {
            y84Var.a();
        }
    }

    @Override // th0, rl8
    public final void d(int i, Object obj) {
        int i2;
        Object obj2;
        if (i != 1) {
            if (i == 7) {
                this.a0 = (ukc) obj;
                return;
            } else {
                if (i == 11) {
                    this.s0 = (y84) obj;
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
        qib qibVar = this.M;
        if (obj3 == obj) {
            if (obj != null) {
                imc imcVar = this.l0;
                if (imcVar != null) {
                    qibVar.u(imcVar);
                }
                if (this.f0 != 3 || (obj2 = this.Y) == null) {
                    return;
                }
                qibVar.t(obj2);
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
        imc imcVar2 = this.l0;
        if (imcVar2 != null) {
            qibVar.u(imcVar2);
        }
        this.f0 = Math.min(this.f0, 1);
        if (this.n == 2) {
            long j = this.K;
            this.h0 = j > 0 ? SystemClock.elapsedRealtime() + j : -9223372036854775807L;
        }
    }

    @Override // th0
    public final void f() {
        if (this.f0 == 0) {
            this.f0 = 1;
        }
    }

    @Override // th0
    public final String l() {
        return "ExperimentalFfmpegVideoRenderer";
    }

    @Override // th0
    public final boolean n() {
        return this.k0;
    }

    @Override // th0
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

    @Override // th0
    public final void q() {
        qib qibVar = this.M;
        this.Q = null;
        this.S = null;
        this.O.clear();
        this.V = -9223372036854775807L;
        this.l0 = null;
        this.f0 = Math.min(this.f0, 0);
        try {
            zt2.C(this.c0, null);
            this.c0 = null;
            Q();
        } finally {
            qibVar.l(this.r0);
        }
    }

    @Override // th0
    public final void r(boolean z, boolean z2) {
        pb3 pb3Var = new pb3();
        this.r0 = pb3Var;
        qib qibVar = this.M;
        Handler handler = (Handler) qibVar.b;
        if (handler != null) {
            handler.post(new wlc(qibVar, pb3Var, (byte) 0));
        }
        this.f0 = z2 ? 1 : 0;
    }

    @Override // th0
    public final void s(long j, boolean z, boolean z2) {
        this.j0 = false;
        this.k0 = false;
        ArrayDeque arrayDeque = this.O;
        if (!arrayDeque.isEmpty()) {
            this.S = (yb3) arrayDeque.getLast();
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
        vq vqVar = this.N;
        if (vqVar.s() > 0) {
            this.i0 = true;
        }
        vqVar.f();
    }

    @Override // th0
    public final void w() {
        this.n0 = 0;
        this.m0 = SystemClock.elapsedRealtime();
        this.q0 = hic.T(SystemClock.elapsedRealtime());
    }

    @Override // th0
    public final void x() {
        this.h0 = -9223372036854775807L;
        if (this.n0 > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = elapsedRealtime - this.m0;
            int i = this.n0;
            qib qibVar = this.M;
            Handler handler = (Handler) qibVar.b;
            if (handler != null) {
                handler.post(new vlc(qibVar, i, j));
            }
            this.n0 = 0;
            this.m0 = elapsedRealtime;
        }
    }

    @Override // th0
    public final void y(er4[] er4VarArr, long j, long j2, t37 t37Var) {
        ky9 ky9Var = this.r;
        ky9Var.getClass();
        int a = ky9Var.a();
        if (this.S != null) {
            ArrayDeque arrayDeque = this.O;
            if (!arrayDeque.isEmpty() || this.p0 != 0) {
                arrayDeque.add(new yb3(a, this.V, j2, this.I));
                return;
            }
        }
        this.S = new yb3(a, -9223372036854775807L, j2, this.I);
    }

    @Override // th0
    public final void z() {
        ArrayDeque arrayDeque = this.O;
        yb3 yb3Var = !arrayDeque.isEmpty() ? (yb3) arrayDeque.getLast() : this.S;
        if (yb3Var != null) {
            yb3Var.c = this.I;
        }
    }
}
