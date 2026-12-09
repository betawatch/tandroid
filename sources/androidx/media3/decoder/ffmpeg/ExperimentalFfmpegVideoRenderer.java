package androidx.media3.decoder.ffmpeg;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.view.Surface;
import androidx.media3.decoder.VideoDecoderOutputBuffer;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ExperimentalFfmpegVideoRenderer extends di0 implements vb3 {
    public static final int y0 = ((wkc.g(720, 64) * wkc.g(1280, 64)) * 6144) / 2;
    public final long K;
    public final int L;
    public final vec M;
    public final hr N;
    public final ArrayDeque O;
    public final bc3 P;
    public ur4 Q;
    public ur4 R;
    public hc3 S;
    public wb3 T;
    public bc3 U;
    public long V;
    public VideoDecoderOutputBuffer W;
    public int X;
    public Object Y;
    public Surface Z;
    public lnc a0;
    public ut3 b0;
    public ut3 c0;
    public byte d0;
    public boolean e0;
    public int f0;
    public long g0;
    public long h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public zoc l0;
    public long m0;
    public int n0;
    public int o0;
    public int p0;
    public long q0;
    public yb3 r0;
    public f94 s0;
    public p50 t0;
    public final byte u0;
    public final byte v0;
    public final int w0;
    public ExperimentalFfmpegVideoDecoder x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExperimentalFfmpegVideoRenderer(long j, Handler handler, ooc oocVar, int i) {
        super(2);
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        this.K = j;
        this.L = i;
        this.h0 = -9223372036854775807L;
        this.N = new hr();
        this.O = new ArrayDeque();
        this.P = new bc3(0, 0);
        this.M = new vec(handler, oocVar);
        this.d0 = (byte) 0;
        this.V = -9223372036854775807L;
        this.X = -1;
        this.f0 = 0;
        this.r0 = new yb3();
        this.w0 = availableProcessors;
        this.u0 = (byte) 4;
        this.v0 = (byte) 4;
    }

    @Override // di0
    public final void B(long j, long j2) {
        if (this.k0) {
            return;
        }
        if (this.Q == null) {
            dq4 dq4Var = this.c;
            dq4Var.b();
            this.P.clear();
            int A = A(dq4Var, this.P, 2);
            if (A != -5) {
                if (A == -4) {
                    p5f.p(this.P.isEndOfStream());
                    this.j0 = true;
                    this.k0 = true;
                    return;
                }
                return;
            }
            P(dq4Var);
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
            } catch (zb3 e) {
                ood.d("DecoderVideoRenderer", "Video codec error", e);
                vec vecVar = this.M;
                Handler handler = (Handler) vecVar.b;
                if (handler != null) {
                    handler.post(new rjc(vecVar, e, (byte) 16));
                }
                throw e(e, this.Q, false, 4003);
            }
        }
    }

    @Override // di0
    public final int G(ur4 ur4Var) {
        String str = ur4Var.t;
        String str2 = FfmpegLibrary.a;
        return !gm7.m(str) ? j07.a(0, 0, 0, 0) : !FfmpegLibrary.d(str) ? j07.a(1, 0, 0, 0) : ur4Var.X != 0 ? j07.a(2, 0, 0, 0) : dv7.V1;
    }

    public final wb3 K(ur4 ur4Var) {
        Trace.beginSection("createFfmpegVideoDecoder");
        int i = ur4Var.u;
        if (i == -1) {
            i = y0;
        }
        int i2 = i;
        ExperimentalFfmpegVideoDecoder experimentalFfmpegVideoDecoder = new ExperimentalFfmpegVideoDecoder(this.u0, this.v0, i2, Math.max(this.w0, 1), ur4Var);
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
            wb3 wb3Var = this.T;
            wb3Var.getClass();
            videoDecoderOutputBuffer = (VideoDecoderOutputBuffer) ((kua) wb3Var).c();
            this.W = videoDecoderOutputBuffer;
            if (videoDecoderOutputBuffer == null) {
                return false;
            }
            yb3 yb3Var = this.r0;
            int i2 = yb3Var.f;
            int i3 = videoDecoderOutputBuffer.skippedOutputBufferCount;
            yb3Var.f = i2 + i3;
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
            hc3 hc3Var = this.S;
            long j6 = j4 - hc3Var.b;
            if ((hc3Var.d & 1) != 0) {
                long j7 = hc3Var.c;
                if (j7 != -9223372036854775807L && j6 >= j7) {
                    this.r0.f++;
                    videoDecoderOutputBuffer3.release();
                    z = 1;
                    i = 1;
                    j2 = j3;
                }
            }
            hr hrVar = this.N;
            ur4 ur4Var = (ur4) hrVar.m(j4);
            if (ur4Var != null) {
                this.R = ur4Var;
            } else if (this.R == null) {
                this.R = (ur4) hrVar.l();
            }
            int i4 = this.n == 2 ? 1 : 0;
            int i5 = this.f0;
            if (i5 != 0) {
                if (i5 == 1) {
                    i = 1;
                    j2 = j3;
                } else {
                    if (i5 != 3) {
                        bqb.b();
                        return false;
                    }
                    i = 1;
                    j2 = j3;
                    long T = wkc.T(SystemClock.elapsedRealtime()) - this.q0;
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
                ur4 ur4Var2 = this.R;
                ur4Var2.getClass();
                R(videoDecoderOutputBuffer3, j6, ur4Var2);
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
                            ur4 ur4Var3 = this.R;
                            ur4Var3.getClass();
                            R(videoDecoderOutputBuffer3, j6, ur4Var3);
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
                if (arrayDeque.isEmpty() || j2 < ((hc3) arrayDeque.peek()).a) {
                    break;
                }
                hc3 hc3Var2 = (hc3) arrayDeque.poll();
                hc3Var2.getClass();
                this.S = hc3Var2;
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
        hc3 hc3Var = !arrayDeque.isEmpty() ? (hc3) arrayDeque.getLast() : this.S;
        hc3Var.getClass();
        x0a x0aVar = this.r;
        x0aVar.getClass();
        hc3Var.d = x0aVar.a();
        wb3 wb3Var = this.T;
        if (wb3Var != null && this.d0 != 2 && !this.j0) {
            bc3 bc3Var = this.U;
            if (bc3Var == null) {
                bc3Var = (bc3) ((kua) wb3Var).d();
                this.U = bc3Var;
            }
            if (this.d0 == 1) {
                bc3Var.setFlags(4);
                wb3 wb3Var2 = this.T;
                wb3Var2.getClass();
                ((kua) wb3Var2).e(bc3Var);
                this.U = null;
                this.d0 = (byte) 2;
                return false;
            }
            dq4 dq4Var = this.c;
            dq4Var.b();
            int A = A(dq4Var, bc3Var, 0);
            if (A == -5) {
                P(dq4Var);
                return true;
            }
            if (A == -4) {
                if (bc3Var.isEndOfStream()) {
                    this.j0 = true;
                    wb3 wb3Var3 = this.T;
                    wb3Var3.getClass();
                    ((kua) wb3Var3).e(bc3Var);
                    this.U = null;
                    return false;
                }
                if (this.i0) {
                    long j = bc3Var.e;
                    ur4 ur4Var = this.Q;
                    ur4Var.getClass();
                    this.N.b(j, ur4Var);
                    this.i0 = false;
                }
                bc3Var.c();
                bc3Var.a = this.Q;
                wb3 wb3Var4 = this.T;
                wb3Var4.getClass();
                ((kua) wb3Var4).e(bc3Var);
                this.p0++;
                this.e0 = true;
                this.r0.c++;
                this.V = Math.max(this.V, bc3Var.e);
                this.U = null;
                return true;
            }
            if (A != -3) {
                bqb.b();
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
        wb3 wb3Var = this.T;
        wb3Var.getClass();
        kua kuaVar = (kua) wb3Var;
        kuaVar.flush();
        kuaVar.a(this.x);
        this.e0 = false;
    }

    public final void O() {
        vec vecVar = this.M;
        if (this.T == null) {
            ut3 ut3Var = this.c0;
            lu2.C(this.b0, ut3Var);
            this.b0 = ut3Var;
            if (ut3Var != null && ut3Var.h() == null && this.b0.g() == null) {
                return;
            }
            try {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (this.t0 == null) {
                    Looper myLooper = Looper.myLooper();
                    myLooper.getClass();
                    this.t0 = new p50(new Handler(myLooper), (byte) 0);
                }
                ur4 ur4Var = this.Q;
                ur4Var.getClass();
                wb3 K = K(ur4Var);
                this.T = K;
                ((kua) K).a(this.x);
                ((kua) this.T).p(this, this.t0);
                S(this.X);
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                wb3 wb3Var = this.T;
                wb3Var.getClass();
                String name = wb3Var.getName();
                long j = elapsedRealtime2 - elapsedRealtime;
                Handler handler = (Handler) vecVar.b;
                if (handler != null) {
                    handler.post(new v40((Object) vecVar, (Object) name, elapsedRealtime2, j, (byte) 17));
                }
                this.r0.a++;
            } catch (OutOfMemoryError e) {
                throw e(e, this.Q, false, 4001);
            } catch (zb3 e2) {
                ood.d("DecoderVideoRenderer", "Video codec error", e2);
                Handler handler2 = (Handler) vecVar.b;
                if (handler2 != null) {
                    handler2.post(new rjc(vecVar, e2, (byte) 16));
                }
                throw e(e2, this.Q, false, 4001);
            }
        }
    }

    public final void P(dq4 dq4Var) {
        fc3 fc3Var;
        vec vecVar = this.M;
        Handler handler = (Handler) vecVar.b;
        this.i0 = true;
        ur4 ur4Var = (ur4) dq4Var.c;
        ur4Var.getClass();
        ut3 ut3Var = (ut3) dq4Var.b;
        lu2.C(this.c0, ut3Var);
        this.c0 = ut3Var;
        ur4 ur4Var2 = this.Q;
        this.Q = ur4Var;
        wb3 wb3Var = this.T;
        byte b = 17;
        if (wb3Var == null) {
            O();
            ur4 ur4Var3 = this.Q;
            ur4Var3.getClass();
            if (handler != null) {
                handler.post(new izb(vecVar, ur4Var3, (Object) null, b));
                return;
            }
            return;
        }
        if (ut3Var != this.b0) {
            String name = wb3Var.getName();
            ur4Var2.getClass();
            fc3Var = new fc3(name, ur4Var2, ur4Var, 0, 128);
        } else {
            String name2 = wb3Var.getName();
            ur4Var2.getClass();
            fc3Var = new fc3(name2, ur4Var2, ur4Var, 0, 8);
        }
        if (fc3Var.d == 0) {
            if (this.e0) {
                this.d0 = (byte) 1;
            } else {
                Q();
                O();
            }
        }
        ur4 ur4Var4 = this.Q;
        ur4Var4.getClass();
        if (handler != null) {
            handler.post(new izb(vecVar, ur4Var4, fc3Var, b));
        }
    }

    public final void Q() {
        this.U = null;
        this.W = null;
        this.d0 = (byte) 0;
        this.e0 = false;
        this.p0 = 0;
        wb3 wb3Var = this.T;
        if (wb3Var != null) {
            this.r0.b++;
            wb3Var.release();
            String name = this.T.getName();
            vec vecVar = this.M;
            Handler handler = (Handler) vecVar.b;
            if (handler != null) {
                handler.post(new rjc(vecVar, name, (byte) 17));
            }
            this.T = null;
        }
        lu2.C(this.b0, null);
        this.b0 = null;
    }

    public final void R(VideoDecoderOutputBuffer videoDecoderOutputBuffer, long j, ur4 ur4Var) {
        lnc lncVar = this.a0;
        if (lncVar != null) {
            this.h.getClass();
            lncVar.b(j, System.nanoTime(), ur4Var, null);
        }
        this.q0 = wkc.T(SystemClock.elapsedRealtime());
        if (videoDecoderOutputBuffer.mode != 1 || this.Z == null) {
            T(0, 1);
            return;
        }
        int i = videoDecoderOutputBuffer.width;
        int i2 = videoDecoderOutputBuffer.height;
        zoc zocVar = this.l0;
        vec vecVar = this.M;
        if (zocVar == null || zocVar.a != i || zocVar.b != i2) {
            zoc zocVar2 = new zoc(i, i2);
            this.l0 = zocVar2;
            vecVar.v(zocVar2);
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
                    vecVar.u(obj);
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
        yb3 yb3Var = this.r0;
        yb3Var.h += i;
        int i4 = i + i2;
        yb3Var.g += i4;
        this.n0 += i4;
        int i5 = this.o0 + i4;
        this.o0 = i5;
        yb3Var.i = Math.max(i5, yb3Var.i);
        int i6 = this.L;
        if (i6 <= 0 || (i3 = this.n0) < i6 || i3 <= 0) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.m0;
        int i7 = this.n0;
        vec vecVar = this.M;
        Handler handler = (Handler) vecVar.b;
        if (handler != null) {
            handler.post(new moc(vecVar, i7, j));
        }
        this.n0 = 0;
        this.m0 = elapsedRealtime;
    }

    @Override // vb3
    public final void a() {
        f94 f94Var = this.s0;
        if (f94Var != null) {
            f94Var.a();
        }
    }

    @Override // vb3
    public final void b() {
        f94 f94Var = this.s0;
        if (f94Var != null) {
            f94Var.a();
        }
    }

    @Override // di0, mo8
    public final void d(int i, Object obj) {
        int i2;
        Object obj2;
        if (i != 1) {
            if (i == 7) {
                this.a0 = (lnc) obj;
                return;
            } else {
                if (i == 11) {
                    this.s0 = (f94) obj;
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
        vec vecVar = this.M;
        if (obj3 == obj) {
            if (obj != null) {
                zoc zocVar = this.l0;
                if (zocVar != null) {
                    vecVar.v(zocVar);
                }
                if (this.f0 != 3 || (obj2 = this.Y) == null) {
                    return;
                }
                vecVar.u(obj2);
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
        zoc zocVar2 = this.l0;
        if (zocVar2 != null) {
            vecVar.v(zocVar2);
        }
        this.f0 = Math.min(this.f0, 1);
        if (this.n == 2) {
            long j = this.K;
            this.h0 = j > 0 ? SystemClock.elapsedRealtime() + j : -9223372036854775807L;
        }
    }

    @Override // di0
    public final void f() {
        if (this.f0 == 0) {
            this.f0 = 1;
        }
    }

    @Override // di0
    public final String i() {
        return "ExperimentalFfmpegVideoRenderer";
    }

    @Override // di0
    public final boolean n() {
        return this.k0;
    }

    @Override // di0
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

    @Override // di0
    public final void q() {
        vec vecVar = this.M;
        this.Q = null;
        this.S = null;
        this.O.clear();
        this.V = -9223372036854775807L;
        this.l0 = null;
        this.f0 = Math.min(this.f0, 0);
        try {
            lu2.C(this.c0, null);
            this.c0 = null;
            Q();
        } finally {
            vecVar.n(this.r0);
        }
    }

    @Override // di0
    public final void r(boolean z, boolean z2) {
        yb3 yb3Var = new yb3();
        this.r0 = yb3Var;
        vec vecVar = this.M;
        Handler handler = (Handler) vecVar.b;
        if (handler != null) {
            handler.post(new noc(vecVar, yb3Var, (byte) 0));
        }
        this.f0 = z2 ? 1 : 0;
    }

    @Override // di0
    public final void s(long j, boolean z, boolean z2) {
        this.j0 = false;
        this.k0 = false;
        ArrayDeque arrayDeque = this.O;
        if (!arrayDeque.isEmpty()) {
            this.S = (hc3) arrayDeque.getLast();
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

    @Override // di0
    public final void w() {
        this.n0 = 0;
        this.m0 = SystemClock.elapsedRealtime();
        this.q0 = wkc.T(SystemClock.elapsedRealtime());
    }

    @Override // di0
    public final void x() {
        this.h0 = -9223372036854775807L;
        if (this.n0 > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = elapsedRealtime - this.m0;
            int i = this.n0;
            vec vecVar = this.M;
            Handler handler = (Handler) vecVar.b;
            if (handler != null) {
                handler.post(new moc(vecVar, i, j));
            }
            this.n0 = 0;
            this.m0 = elapsedRealtime;
        }
    }

    @Override // di0
    public final void y(ur4[] ur4VarArr, long j, long j2, n57 n57Var) {
        x0a x0aVar = this.r;
        x0aVar.getClass();
        int a = x0aVar.a();
        if (this.S != null) {
            ArrayDeque arrayDeque = this.O;
            if (!arrayDeque.isEmpty() || this.p0 != 0) {
                arrayDeque.add(new hc3(a, this.V, j2, this.I));
                return;
            }
        }
        this.S = new hc3(a, -9223372036854775807L, j2, this.I);
    }

    @Override // di0
    public final void z() {
        ArrayDeque arrayDeque = this.O;
        hc3 hc3Var = !arrayDeque.isEmpty() ? (hc3) arrayDeque.getLast() : this.S;
        if (hc3Var != null) {
            hc3Var.c = this.I;
        }
    }
}
