package androidx.media3.decoder.ffmpeg;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.view.Surface;
import androidx.media3.decoder.VideoDecoderOutputBuffer;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ExperimentalFfmpegVideoRenderer extends ei0 implements tb3 {
    public static final int y0 = ((nkc.g(720, 64) * nkc.g(1280, 64)) * 6144) / 2;
    public final long K;
    public final int L;
    public final qec M;
    public final hr N;
    public final ArrayDeque O;
    public final zb3 P;
    public sr4 Q;
    public sr4 R;
    public fc3 S;
    public ub3 T;
    public zb3 U;
    public long V;
    public VideoDecoderOutputBuffer W;
    public int X;
    public Object Y;
    public Surface Z;
    public anc a0;
    public st3 b0;
    public st3 c0;
    public byte d0;
    public boolean e0;
    public int f0;
    public long g0;
    public long h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public poc l0;
    public long m0;
    public int n0;
    public int o0;
    public int p0;
    public long q0;
    public wb3 r0;
    public e94 s0;
    public p50 t0;
    public final byte u0;
    public final byte v0;
    public final int w0;
    public ExperimentalFfmpegVideoDecoder x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExperimentalFfmpegVideoRenderer(long j, Handler handler, eoc eocVar, int i) {
        super(2);
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        this.K = j;
        this.L = i;
        this.h0 = -9223372036854775807L;
        this.N = new hr();
        this.O = new ArrayDeque();
        this.P = new zb3(0, 0);
        this.M = new qec(handler, eocVar);
        this.d0 = (byte) 0;
        this.V = -9223372036854775807L;
        this.X = -1;
        this.f0 = 0;
        this.r0 = new wb3();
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
            bq4 bq4Var = this.c;
            bq4Var.b();
            this.P.clear();
            int A = A(bq4Var, this.P, 2);
            if (A != -5) {
                if (A == -4) {
                    g5f.p(this.P.isEndOfStream());
                    this.j0 = true;
                    this.k0 = true;
                    return;
                }
                return;
            }
            P(bq4Var);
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
            } catch (xb3 e) {
                hod.d("DecoderVideoRenderer", "Video codec error", e);
                qec qecVar = this.M;
                Handler handler = (Handler) qecVar.b;
                if (handler != null) {
                    handler.post(new hjc(qecVar, e, (byte) 16));
                }
                throw e(e, this.Q, false, 4003);
            }
        }
    }

    @Override // ei0
    public final int G(sr4 sr4Var) {
        String str = sr4Var.t;
        String str2 = FfmpegLibrary.a;
        return !tl7.m(str) ? xz6.a(0, 0, 0, 0) : !FfmpegLibrary.d(str) ? xz6.a(1, 0, 0, 0) : sr4Var.X != 0 ? xz6.a(2, 0, 0, 0) : ru7.V1;
    }

    public final ub3 K(sr4 sr4Var) {
        Trace.beginSection("createFfmpegVideoDecoder");
        int i = sr4Var.u;
        if (i == -1) {
            i = y0;
        }
        int i2 = i;
        ExperimentalFfmpegVideoDecoder experimentalFfmpegVideoDecoder = new ExperimentalFfmpegVideoDecoder(this.u0, this.v0, i2, Math.max(this.w0, 1), sr4Var);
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
            ub3 ub3Var = this.T;
            ub3Var.getClass();
            videoDecoderOutputBuffer = (VideoDecoderOutputBuffer) ((eua) ub3Var).c();
            this.W = videoDecoderOutputBuffer;
            if (videoDecoderOutputBuffer == null) {
                return false;
            }
            wb3 wb3Var = this.r0;
            int i2 = wb3Var.f;
            int i3 = videoDecoderOutputBuffer.skippedOutputBufferCount;
            wb3Var.f = i2 + i3;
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
            fc3 fc3Var = this.S;
            long j6 = j4 - fc3Var.b;
            if ((fc3Var.d & 1) != 0) {
                long j7 = fc3Var.c;
                if (j7 != -9223372036854775807L && j6 >= j7) {
                    this.r0.f++;
                    videoDecoderOutputBuffer3.release();
                    z = 1;
                    i = 1;
                    j2 = j3;
                }
            }
            hr hrVar = this.N;
            sr4 sr4Var = (sr4) hrVar.m(j4);
            if (sr4Var != null) {
                this.R = sr4Var;
            } else if (this.R == null) {
                this.R = (sr4) hrVar.l();
            }
            int i4 = this.n == 2 ? 1 : 0;
            int i5 = this.f0;
            if (i5 != 0) {
                if (i5 == 1) {
                    i = 1;
                    j2 = j3;
                } else {
                    if (i5 != 3) {
                        xpb.b();
                        return false;
                    }
                    i = 1;
                    j2 = j3;
                    long T = nkc.T(SystemClock.elapsedRealtime()) - this.q0;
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
                sr4 sr4Var2 = this.R;
                sr4Var2.getClass();
                R(videoDecoderOutputBuffer3, j6, sr4Var2);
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
                            sr4 sr4Var3 = this.R;
                            sr4Var3.getClass();
                            R(videoDecoderOutputBuffer3, j6, sr4Var3);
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
                if (arrayDeque.isEmpty() || j2 < ((fc3) arrayDeque.peek()).a) {
                    break;
                }
                fc3 fc3Var2 = (fc3) arrayDeque.poll();
                fc3Var2.getClass();
                this.S = fc3Var2;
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
        fc3 fc3Var = !arrayDeque.isEmpty() ? (fc3) arrayDeque.getLast() : this.S;
        fc3Var.getClass();
        o0a o0aVar = this.r;
        o0aVar.getClass();
        fc3Var.d = o0aVar.a();
        ub3 ub3Var = this.T;
        if (ub3Var != null && this.d0 != 2 && !this.j0) {
            zb3 zb3Var = this.U;
            if (zb3Var == null) {
                zb3Var = (zb3) ((eua) ub3Var).d();
                this.U = zb3Var;
            }
            if (this.d0 == 1) {
                zb3Var.setFlags(4);
                ub3 ub3Var2 = this.T;
                ub3Var2.getClass();
                ((eua) ub3Var2).e(zb3Var);
                this.U = null;
                this.d0 = (byte) 2;
                return false;
            }
            bq4 bq4Var = this.c;
            bq4Var.b();
            int A = A(bq4Var, zb3Var, 0);
            if (A == -5) {
                P(bq4Var);
                return true;
            }
            if (A == -4) {
                if (zb3Var.isEndOfStream()) {
                    this.j0 = true;
                    ub3 ub3Var3 = this.T;
                    ub3Var3.getClass();
                    ((eua) ub3Var3).e(zb3Var);
                    this.U = null;
                    return false;
                }
                if (this.i0) {
                    long j = zb3Var.e;
                    sr4 sr4Var = this.Q;
                    sr4Var.getClass();
                    this.N.b(j, sr4Var);
                    this.i0 = false;
                }
                zb3Var.c();
                zb3Var.a = this.Q;
                ub3 ub3Var4 = this.T;
                ub3Var4.getClass();
                ((eua) ub3Var4).e(zb3Var);
                this.p0++;
                this.e0 = true;
                this.r0.c++;
                this.V = Math.max(this.V, zb3Var.e);
                this.U = null;
                return true;
            }
            if (A != -3) {
                xpb.b();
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
        ub3 ub3Var = this.T;
        ub3Var.getClass();
        eua euaVar = (eua) ub3Var;
        euaVar.flush();
        euaVar.a(this.x);
        this.e0 = false;
    }

    public final void O() {
        qec qecVar = this.M;
        if (this.T == null) {
            st3 st3Var = this.c0;
            ku2.C(this.b0, st3Var);
            this.b0 = st3Var;
            if (st3Var != null && st3Var.h() == null && this.b0.g() == null) {
                return;
            }
            try {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (this.t0 == null) {
                    Looper myLooper = Looper.myLooper();
                    myLooper.getClass();
                    this.t0 = new p50(new Handler(myLooper), (byte) 0);
                }
                sr4 sr4Var = this.Q;
                sr4Var.getClass();
                ub3 K = K(sr4Var);
                this.T = K;
                ((eua) K).a(this.x);
                ((eua) this.T).p(this, this.t0);
                S(this.X);
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                ub3 ub3Var = this.T;
                ub3Var.getClass();
                String name = ub3Var.getName();
                long j = elapsedRealtime2 - elapsedRealtime;
                Handler handler = (Handler) qecVar.b;
                if (handler != null) {
                    handler.post(new v40((Object) qecVar, (Object) name, elapsedRealtime2, j, (byte) 17));
                }
                this.r0.a++;
            } catch (OutOfMemoryError e) {
                throw e(e, this.Q, false, 4001);
            } catch (xb3 e2) {
                hod.d("DecoderVideoRenderer", "Video codec error", e2);
                Handler handler2 = (Handler) qecVar.b;
                if (handler2 != null) {
                    handler2.post(new hjc(qecVar, e2, (byte) 16));
                }
                throw e(e2, this.Q, false, 4001);
            }
        }
    }

    public final void P(bq4 bq4Var) {
        dc3 dc3Var;
        qec qecVar = this.M;
        Handler handler = (Handler) qecVar.b;
        this.i0 = true;
        sr4 sr4Var = (sr4) bq4Var.c;
        sr4Var.getClass();
        st3 st3Var = (st3) bq4Var.b;
        ku2.C(this.c0, st3Var);
        this.c0 = st3Var;
        sr4 sr4Var2 = this.Q;
        this.Q = sr4Var;
        ub3 ub3Var = this.T;
        byte b = 18;
        if (ub3Var == null) {
            O();
            sr4 sr4Var3 = this.Q;
            sr4Var3.getClass();
            if (handler != null) {
                handler.post(new ezb(qecVar, sr4Var3, null, b));
                return;
            }
            return;
        }
        if (st3Var != this.b0) {
            String name = ub3Var.getName();
            sr4Var2.getClass();
            dc3Var = new dc3(name, sr4Var2, sr4Var, 0, 128);
        } else {
            String name2 = ub3Var.getName();
            sr4Var2.getClass();
            dc3Var = new dc3(name2, sr4Var2, sr4Var, 0, 8);
        }
        if (dc3Var.d == 0) {
            if (this.e0) {
                this.d0 = (byte) 1;
            } else {
                Q();
                O();
            }
        }
        sr4 sr4Var4 = this.Q;
        sr4Var4.getClass();
        if (handler != null) {
            handler.post(new ezb(qecVar, sr4Var4, dc3Var, b));
        }
    }

    public final void Q() {
        this.U = null;
        this.W = null;
        this.d0 = (byte) 0;
        this.e0 = false;
        this.p0 = 0;
        ub3 ub3Var = this.T;
        if (ub3Var != null) {
            this.r0.b++;
            ub3Var.release();
            String name = this.T.getName();
            qec qecVar = this.M;
            Handler handler = (Handler) qecVar.b;
            if (handler != null) {
                handler.post(new hjc(qecVar, name, (byte) 17));
            }
            this.T = null;
        }
        ku2.C(this.b0, null);
        this.b0 = null;
    }

    public final void R(VideoDecoderOutputBuffer videoDecoderOutputBuffer, long j, sr4 sr4Var) {
        anc ancVar = this.a0;
        if (ancVar != null) {
            this.h.getClass();
            ancVar.b(j, System.nanoTime(), sr4Var, null);
        }
        this.q0 = nkc.T(SystemClock.elapsedRealtime());
        if (videoDecoderOutputBuffer.mode != 1 || this.Z == null) {
            T(0, 1);
            return;
        }
        int i = videoDecoderOutputBuffer.width;
        int i2 = videoDecoderOutputBuffer.height;
        poc pocVar = this.l0;
        qec qecVar = this.M;
        if (pocVar == null || pocVar.a != i || pocVar.b != i2) {
            poc pocVar2 = new poc(i, i2);
            this.l0 = pocVar2;
            qecVar.x(pocVar2);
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
                    qecVar.w(obj);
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
        wb3 wb3Var = this.r0;
        wb3Var.h += i;
        int i4 = i + i2;
        wb3Var.g += i4;
        this.n0 += i4;
        int i5 = this.o0 + i4;
        this.o0 = i5;
        wb3Var.i = Math.max(i5, wb3Var.i);
        int i6 = this.L;
        if (i6 <= 0 || (i3 = this.n0) < i6 || i3 <= 0) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.m0;
        int i7 = this.n0;
        qec qecVar = this.M;
        Handler handler = (Handler) qecVar.b;
        if (handler != null) {
            handler.post(new coc(qecVar, i7, j));
        }
        this.n0 = 0;
        this.m0 = elapsedRealtime;
    }

    @Override // tb3
    public final void a() {
        e94 e94Var = this.s0;
        if (e94Var != null) {
            e94Var.a();
        }
    }

    @Override // tb3
    public final void b() {
        e94 e94Var = this.s0;
        if (e94Var != null) {
            e94Var.a();
        }
    }

    @Override // ei0, co8
    public final void d(int i, Object obj) {
        int i2;
        Object obj2;
        if (i != 1) {
            if (i == 7) {
                this.a0 = (anc) obj;
                return;
            } else {
                if (i == 11) {
                    this.s0 = (e94) obj;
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
        qec qecVar = this.M;
        if (obj3 == obj) {
            if (obj != null) {
                poc pocVar = this.l0;
                if (pocVar != null) {
                    qecVar.x(pocVar);
                }
                if (this.f0 != 3 || (obj2 = this.Y) == null) {
                    return;
                }
                qecVar.w(obj2);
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
        poc pocVar2 = this.l0;
        if (pocVar2 != null) {
            qecVar.x(pocVar2);
        }
        this.f0 = Math.min(this.f0, 1);
        if (this.n == 2) {
            long j = this.K;
            this.h0 = j > 0 ? SystemClock.elapsedRealtime() + j : -9223372036854775807L;
        }
    }

    @Override // ei0
    public final void f() {
        if (this.f0 == 0) {
            this.f0 = 1;
        }
    }

    @Override // ei0
    public final String i() {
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
        qec qecVar = this.M;
        this.Q = null;
        this.S = null;
        this.O.clear();
        this.V = -9223372036854775807L;
        this.l0 = null;
        this.f0 = Math.min(this.f0, 0);
        try {
            ku2.C(this.c0, null);
            this.c0 = null;
            Q();
        } finally {
            qecVar.o(this.r0);
        }
    }

    @Override // ei0
    public final void r(boolean z, boolean z2) {
        wb3 wb3Var = new wb3();
        this.r0 = wb3Var;
        qec qecVar = this.M;
        Handler handler = (Handler) qecVar.b;
        if (handler != null) {
            handler.post(new doc(qecVar, wb3Var, (byte) 0));
        }
        this.f0 = z2 ? 1 : 0;
    }

    @Override // ei0
    public final void s(long j, boolean z, boolean z2) {
        this.j0 = false;
        this.k0 = false;
        ArrayDeque arrayDeque = this.O;
        if (!arrayDeque.isEmpty()) {
            this.S = (fc3) arrayDeque.getLast();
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
        hr hrVar = this.N;
        if (hrVar.s() > 0) {
            this.i0 = true;
        }
        hrVar.f();
    }

    @Override // ei0
    public final void w() {
        this.n0 = 0;
        this.m0 = SystemClock.elapsedRealtime();
        this.q0 = nkc.T(SystemClock.elapsedRealtime());
    }

    @Override // ei0
    public final void x() {
        this.h0 = -9223372036854775807L;
        if (this.n0 > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = elapsedRealtime - this.m0;
            int i = this.n0;
            qec qecVar = this.M;
            Handler handler = (Handler) qecVar.b;
            if (handler != null) {
                handler.post(new coc(qecVar, i, j));
            }
            this.n0 = 0;
            this.m0 = elapsedRealtime;
        }
    }

    @Override // ei0
    public final void y(sr4[] sr4VarArr, long j, long j2, b57 b57Var) {
        o0a o0aVar = this.r;
        o0aVar.getClass();
        int a = o0aVar.a();
        if (this.S != null) {
            ArrayDeque arrayDeque = this.O;
            if (!arrayDeque.isEmpty() || this.p0 != 0) {
                arrayDeque.add(new fc3(a, this.V, j2, this.I));
                return;
            }
        }
        this.S = new fc3(a, -9223372036854775807L, j2, this.I);
    }

    @Override // ei0
    public final void z() {
        ArrayDeque arrayDeque = this.O;
        fc3 fc3Var = !arrayDeque.isEmpty() ? (fc3) arrayDeque.getLast() : this.S;
        if (fc3Var != null) {
            fc3Var.c = this.I;
        }
    }
}
