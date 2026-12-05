package androidx.media3.decoder.ffmpeg;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.view.Surface;
import androidx.media3.decoder.VideoDecoderOutputBuffer;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ExperimentalFfmpegVideoRenderer extends th0 implements lb3 {
    public static final int y0 = ((wjc.g(720, 64) * wjc.g(1280, 64)) * 6144) / 2;
    public final long K;
    public final int L;
    public final dkb M;
    public final vq N;
    public final ArrayDeque O;
    public final rb3 P;
    public mr4 Q;
    public mr4 R;
    public xb3 S;
    public mb3 T;
    public rb3 U;
    public long V;
    public VideoDecoderOutputBuffer W;
    public int X;
    public Object Y;
    public Surface Z;
    public imc a0;
    public mt3 b0;
    public mt3 c0;
    public byte d0;
    public boolean e0;
    public int f0;
    public long g0;
    public long h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public ync l0;
    public long m0;
    public int n0;
    public int o0;
    public int p0;
    public long q0;
    public ob3 r0;
    public x84 s0;
    public f50 t0;
    public final byte u0;
    public final byte v0;
    public final int w0;
    public ExperimentalFfmpegVideoDecoder x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExperimentalFfmpegVideoRenderer(long j, Handler handler, mnc mncVar, int i) {
        super(2);
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        this.K = j;
        this.L = i;
        this.h0 = -9223372036854775807L;
        this.N = new vq();
        this.O = new ArrayDeque();
        this.P = new rb3(0, 0);
        this.M = new dkb(handler, mncVar);
        this.d0 = (byte) 0;
        this.V = -9223372036854775807L;
        this.X = -1;
        this.f0 = 0;
        this.r0 = new ob3();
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
            nm4 nm4Var = this.c;
            nm4Var.i();
            this.P.clear();
            int A = A(nm4Var, this.P, 2);
            if (A != -5) {
                if (A == -4) {
                    q4f.p(this.P.isEndOfStream());
                    this.j0 = true;
                    this.k0 = true;
                    return;
                }
                return;
            }
            P(nm4Var);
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
            } catch (pb3 e) {
                qnd.d("DecoderVideoRenderer", "Video codec error", e);
                dkb dkbVar = this.M;
                Handler handler = (Handler) dkbVar.b;
                if (handler != null) {
                    handler.post(new umc(dkbVar, e, (byte) 6));
                }
                throw e(e, this.Q, false, 4003);
            }
        }
    }

    @Override // th0
    public final int G(mr4 mr4Var) {
        String str = mr4Var.t;
        String str2 = FfmpegLibrary.a;
        return !uk7.m(str) ? wx6.a(0, 0, 0, 0) : !FfmpegLibrary.d(str) ? wx6.a(1, 0, 0, 0) : mr4Var.X != 0 ? wx6.a(2, 0, 0, 0) : rt7.V1;
    }

    public final mb3 K(mr4 mr4Var) {
        Trace.beginSection("createFfmpegVideoDecoder");
        int i = mr4Var.u;
        if (i == -1) {
            i = y0;
        }
        int i2 = i;
        ExperimentalFfmpegVideoDecoder experimentalFfmpegVideoDecoder = new ExperimentalFfmpegVideoDecoder(this.u0, this.v0, i2, Math.max(this.w0, 1), mr4Var);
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
            mb3 mb3Var = this.T;
            mb3Var.getClass();
            videoDecoderOutputBuffer = (VideoDecoderOutputBuffer) ((ata) mb3Var).c();
            this.W = videoDecoderOutputBuffer;
            if (videoDecoderOutputBuffer == null) {
                return false;
            }
            ob3 ob3Var = this.r0;
            int i2 = ob3Var.f;
            int i3 = videoDecoderOutputBuffer.skippedOutputBufferCount;
            ob3Var.f = i2 + i3;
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
            xb3 xb3Var = this.S;
            long j6 = j4 - xb3Var.b;
            if ((xb3Var.d & 1) != 0) {
                long j7 = xb3Var.c;
                if (j7 != -9223372036854775807L && j6 >= j7) {
                    this.r0.f++;
                    videoDecoderOutputBuffer3.release();
                    z = 1;
                    i = 1;
                    j2 = j3;
                }
            }
            vq vqVar = this.N;
            mr4 mr4Var = (mr4) vqVar.m(j4);
            if (mr4Var != null) {
                this.R = mr4Var;
            } else if (this.R == null) {
                this.R = (mr4) vqVar.l();
            }
            int i4 = this.n == 2 ? 1 : 0;
            int i5 = this.f0;
            if (i5 != 0) {
                if (i5 == 1) {
                    i = 1;
                    j2 = j3;
                } else {
                    if (i5 != 3) {
                        xob.b();
                        return false;
                    }
                    i = 1;
                    j2 = j3;
                    long T = wjc.T(SystemClock.elapsedRealtime()) - this.q0;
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
                mr4 mr4Var2 = this.R;
                mr4Var2.getClass();
                R(videoDecoderOutputBuffer3, j6, mr4Var2);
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
                            mr4 mr4Var3 = this.R;
                            mr4Var3.getClass();
                            R(videoDecoderOutputBuffer3, j6, mr4Var3);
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
                if (arrayDeque.isEmpty() || j2 < ((xb3) arrayDeque.peek()).a) {
                    break;
                }
                xb3 xb3Var2 = (xb3) arrayDeque.poll();
                xb3Var2.getClass();
                this.S = xb3Var2;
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
        xb3 xb3Var = !arrayDeque.isEmpty() ? (xb3) arrayDeque.getLast() : this.S;
        xb3Var.getClass();
        rz9 rz9Var = this.r;
        rz9Var.getClass();
        xb3Var.d = rz9Var.a();
        mb3 mb3Var = this.T;
        if (mb3Var != null && this.d0 != 2 && !this.j0) {
            rb3 rb3Var = this.U;
            if (rb3Var == null) {
                rb3Var = (rb3) ((ata) mb3Var).d();
                this.U = rb3Var;
            }
            if (this.d0 == 1) {
                rb3Var.setFlags(4);
                mb3 mb3Var2 = this.T;
                mb3Var2.getClass();
                ((ata) mb3Var2).e(rb3Var);
                this.U = null;
                this.d0 = (byte) 2;
                return false;
            }
            nm4 nm4Var = this.c;
            nm4Var.i();
            int A = A(nm4Var, rb3Var, 0);
            if (A == -5) {
                P(nm4Var);
                return true;
            }
            if (A == -4) {
                if (rb3Var.isEndOfStream()) {
                    this.j0 = true;
                    mb3 mb3Var3 = this.T;
                    mb3Var3.getClass();
                    ((ata) mb3Var3).e(rb3Var);
                    this.U = null;
                    return false;
                }
                if (this.i0) {
                    long j = rb3Var.e;
                    mr4 mr4Var = this.Q;
                    mr4Var.getClass();
                    this.N.b(j, mr4Var);
                    this.i0 = false;
                }
                rb3Var.c();
                rb3Var.a = this.Q;
                mb3 mb3Var4 = this.T;
                mb3Var4.getClass();
                ((ata) mb3Var4).e(rb3Var);
                this.p0++;
                this.e0 = true;
                this.r0.c++;
                this.V = Math.max(this.V, rb3Var.e);
                this.U = null;
                return true;
            }
            if (A != -3) {
                xob.b();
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
        mb3 mb3Var = this.T;
        mb3Var.getClass();
        ata ataVar = (ata) mb3Var;
        ataVar.flush();
        ataVar.a(this.x);
        this.e0 = false;
    }

    public final void O() {
        dkb dkbVar = this.M;
        if (this.T == null) {
            mt3 mt3Var = this.c0;
            zt2.C(this.b0, mt3Var);
            this.b0 = mt3Var;
            if (mt3Var != null && mt3Var.h() == null && this.b0.g() == null) {
                return;
            }
            try {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (this.t0 == null) {
                    Looper myLooper = Looper.myLooper();
                    myLooper.getClass();
                    this.t0 = new f50(new Handler(myLooper), (byte) 0);
                }
                mr4 mr4Var = this.Q;
                mr4Var.getClass();
                mb3 K = K(mr4Var);
                this.T = K;
                ((ata) K).a(this.x);
                ((ata) this.T).p(this, this.t0);
                S(this.X);
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                mb3 mb3Var = this.T;
                mb3Var.getClass();
                String name = mb3Var.getName();
                long j = elapsedRealtime2 - elapsedRealtime;
                Handler handler = (Handler) dkbVar.b;
                if (handler != null) {
                    handler.post(new l40((Object) dkbVar, (Object) name, elapsedRealtime2, j, (byte) 17));
                }
                this.r0.a++;
            } catch (OutOfMemoryError e) {
                throw e(e, this.Q, false, 4001);
            } catch (pb3 e2) {
                qnd.d("DecoderVideoRenderer", "Video codec error", e2);
                Handler handler2 = (Handler) dkbVar.b;
                if (handler2 != null) {
                    handler2.post(new umc(dkbVar, e2, (byte) 6));
                }
                throw e(e2, this.Q, false, 4001);
            }
        }
    }

    public final void P(nm4 nm4Var) {
        vb3 vb3Var;
        dkb dkbVar = this.M;
        Handler handler = (Handler) dkbVar.b;
        this.i0 = true;
        mr4 mr4Var = (mr4) nm4Var.c;
        mr4Var.getClass();
        mt3 mt3Var = (mt3) nm4Var.b;
        zt2.C(this.c0, mt3Var);
        this.c0 = mt3Var;
        mr4 mr4Var2 = this.Q;
        this.Q = mr4Var;
        mb3 mb3Var = this.T;
        byte b = 17;
        if (mb3Var == null) {
            O();
            mr4 mr4Var3 = this.Q;
            mr4Var3.getClass();
            if (handler != null) {
                handler.post(new hyb(dkbVar, mr4Var3, (Object) null, b));
                return;
            }
            return;
        }
        if (mt3Var != this.b0) {
            String name = mb3Var.getName();
            mr4Var2.getClass();
            vb3Var = new vb3(name, mr4Var2, mr4Var, 0, 128);
        } else {
            String name2 = mb3Var.getName();
            mr4Var2.getClass();
            vb3Var = new vb3(name2, mr4Var2, mr4Var, 0, 8);
        }
        if (vb3Var.d == 0) {
            if (this.e0) {
                this.d0 = (byte) 1;
            } else {
                Q();
                O();
            }
        }
        mr4 mr4Var4 = this.Q;
        mr4Var4.getClass();
        if (handler != null) {
            handler.post(new hyb(dkbVar, mr4Var4, vb3Var, b));
        }
    }

    public final void Q() {
        this.U = null;
        this.W = null;
        this.d0 = (byte) 0;
        this.e0 = false;
        this.p0 = 0;
        mb3 mb3Var = this.T;
        if (mb3Var != null) {
            this.r0.b++;
            mb3Var.release();
            String name = this.T.getName();
            dkb dkbVar = this.M;
            Handler handler = (Handler) dkbVar.b;
            if (handler != null) {
                handler.post(new umc(dkbVar, name, (byte) 7));
            }
            this.T = null;
        }
        zt2.C(this.b0, null);
        this.b0 = null;
    }

    public final void R(VideoDecoderOutputBuffer videoDecoderOutputBuffer, long j, mr4 mr4Var) {
        imc imcVar = this.a0;
        if (imcVar != null) {
            this.h.getClass();
            imcVar.b(j, System.nanoTime(), mr4Var, null);
        }
        this.q0 = wjc.T(SystemClock.elapsedRealtime());
        if (videoDecoderOutputBuffer.mode != 1 || this.Z == null) {
            T(0, 1);
            return;
        }
        int i = videoDecoderOutputBuffer.width;
        int i2 = videoDecoderOutputBuffer.height;
        ync yncVar = this.l0;
        dkb dkbVar = this.M;
        if (yncVar == null || yncVar.a != i || yncVar.b != i2) {
            ync yncVar2 = new ync(i, i2);
            this.l0 = yncVar2;
            dkbVar.y(yncVar2);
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
                    dkbVar.x(obj);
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
        ob3 ob3Var = this.r0;
        ob3Var.h += i;
        int i4 = i + i2;
        ob3Var.g += i4;
        this.n0 += i4;
        int i5 = this.o0 + i4;
        this.o0 = i5;
        ob3Var.i = Math.max(i5, ob3Var.i);
        int i6 = this.L;
        if (i6 <= 0 || (i3 = this.n0) < i6 || i3 <= 0) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.m0;
        int i7 = this.n0;
        dkb dkbVar = this.M;
        Handler handler = (Handler) dkbVar.b;
        if (handler != null) {
            handler.post(new knc(dkbVar, i7, j));
        }
        this.n0 = 0;
        this.m0 = elapsedRealtime;
    }

    @Override // lb3
    public final void a() {
        x84 x84Var = this.s0;
        if (x84Var != null) {
            x84Var.a();
        }
    }

    @Override // lb3
    public final void b() {
        x84 x84Var = this.s0;
        if (x84Var != null) {
            x84Var.a();
        }
    }

    @Override // th0, ym8
    public final void d(int i, Object obj) {
        int i2;
        Object obj2;
        if (i != 1) {
            if (i == 7) {
                this.a0 = (imc) obj;
                return;
            } else {
                if (i == 11) {
                    this.s0 = (x84) obj;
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
        dkb dkbVar = this.M;
        if (obj3 == obj) {
            if (obj != null) {
                ync yncVar = this.l0;
                if (yncVar != null) {
                    dkbVar.y(yncVar);
                }
                if (this.f0 != 3 || (obj2 = this.Y) == null) {
                    return;
                }
                dkbVar.x(obj2);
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
        ync yncVar2 = this.l0;
        if (yncVar2 != null) {
            dkbVar.y(yncVar2);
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
        dkb dkbVar = this.M;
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
            dkbVar.q(this.r0);
        }
    }

    @Override // th0
    public final void r(boolean z, boolean z2) {
        ob3 ob3Var = new ob3();
        this.r0 = ob3Var;
        dkb dkbVar = this.M;
        Handler handler = (Handler) dkbVar.b;
        if (handler != null) {
            handler.post(new lnc(dkbVar, ob3Var, (byte) 0));
        }
        this.f0 = z2 ? 1 : 0;
    }

    @Override // th0
    public final void s(long j, boolean z, boolean z2) {
        this.j0 = false;
        this.k0 = false;
        ArrayDeque arrayDeque = this.O;
        if (!arrayDeque.isEmpty()) {
            this.S = (xb3) arrayDeque.getLast();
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
        this.q0 = wjc.T(SystemClock.elapsedRealtime());
    }

    @Override // th0
    public final void x() {
        this.h0 = -9223372036854775807L;
        if (this.n0 > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = elapsedRealtime - this.m0;
            int i = this.n0;
            dkb dkbVar = this.M;
            Handler handler = (Handler) dkbVar.b;
            if (handler != null) {
                handler.post(new knc(dkbVar, i, j));
            }
            this.n0 = 0;
            this.m0 = elapsedRealtime;
        }
    }

    @Override // th0
    public final void y(mr4[] mr4VarArr, long j, long j2, d47 d47Var) {
        rz9 rz9Var = this.r;
        rz9Var.getClass();
        int a = rz9Var.a();
        if (this.S != null) {
            ArrayDeque arrayDeque = this.O;
            if (!arrayDeque.isEmpty() || this.p0 != 0) {
                arrayDeque.add(new xb3(a, this.V, j2, this.I));
                return;
            }
        }
        this.S = new xb3(a, -9223372036854775807L, j2, this.I);
    }

    @Override // th0
    public final void z() {
        ArrayDeque arrayDeque = this.O;
        xb3 xb3Var = !arrayDeque.isEmpty() ? (xb3) arrayDeque.getLast() : this.S;
        if (xb3Var != null) {
            xb3Var.c = this.I;
        }
    }
}
