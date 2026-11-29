package androidx.media3.decoder.ffmpeg;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.view.Surface;
import androidx.media3.decoder.VideoDecoderOutputBuffer;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ExperimentalFfmpegVideoRenderer extends vh0 implements ua3 {
    public static final int y0 = ((ifc.g(720, 64) * ifc.g(1280, 64)) * 6144) / 2;
    public final long K;
    public final int L;
    public final ufb M;
    public final ir N;
    public final ArrayDeque O;
    public final ab3 P;
    public np4 Q;
    public np4 R;
    public gb3 S;
    public va3 T;
    public ab3 U;
    public long V;
    public VideoDecoderOutputBuffer W;
    public int X;
    public Object Y;
    public Surface Z;
    public uhc a0;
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
    public ijc l0;
    public long m0;
    public int n0;
    public int o0;
    public int p0;
    public long q0;
    public xa3 r0;
    public z74 s0;
    public h50 t0;
    public final byte u0;
    public final byte v0;
    public final int w0;
    public ExperimentalFfmpegVideoDecoder x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExperimentalFfmpegVideoRenderer(long j, Handler handler, xic xicVar, int i) {
        super(2);
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        this.K = j;
        this.L = i;
        this.h0 = -9223372036854775807L;
        this.N = new ir();
        this.O = new ArrayDeque();
        this.P = new ab3(0, 0);
        this.M = new ufb(handler, xicVar);
        this.d0 = (byte) 0;
        this.V = -9223372036854775807L;
        this.X = -1;
        this.f0 = 0;
        this.r0 = new xa3();
        this.w0 = availableProcessors;
        this.u0 = (byte) 4;
        this.v0 = (byte) 4;
    }

    @Override // vh0
    public final void B(long j, long j2) {
        if (this.k0) {
            return;
        }
        if (this.Q == null) {
            pk4 pk4Var = this.c;
            pk4Var.h();
            this.P.clear();
            int A = A(pk4Var, this.P, 2);
            if (A != -5) {
                if (A == -4) {
                    kze.p(this.P.isEndOfStream());
                    this.j0 = true;
                    this.k0 = true;
                    return;
                }
                return;
            }
            P(pk4Var);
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
            } catch (ya3 e) {
                rid.d("DecoderVideoRenderer", "Video codec error", e);
                ufb ufbVar = this.M;
                Handler handler = (Handler) ufbVar.b;
                if (handler != null) {
                    handler.post(new mac(ufbVar, e, (byte) 21));
                }
                throw e(e, this.Q, false, 4003);
            }
        }
    }

    @Override // vh0
    public final int G(np4 np4Var) {
        String str = np4Var.t;
        String str2 = FfmpegLibrary.a;
        return !hi7.m(str) ? ow6.a(0, 0, 0, 0) : !FfmpegLibrary.d(str) ? ow6.a(1, 0, 0, 0) : np4Var.X != 0 ? ow6.a(2, 0, 0, 0) : op7.V1;
    }

    public final va3 K(np4 np4Var) {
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
            va3 va3Var = this.T;
            va3Var.getClass();
            videoDecoderOutputBuffer = (VideoDecoderOutputBuffer) ((soa) va3Var).c();
            this.W = videoDecoderOutputBuffer;
            if (videoDecoderOutputBuffer == null) {
                return false;
            }
            xa3 xa3Var = this.r0;
            int i2 = xa3Var.f;
            int i3 = videoDecoderOutputBuffer.skippedOutputBufferCount;
            xa3Var.f = i2 + i3;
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
            gb3 gb3Var = this.S;
            long j6 = j4 - gb3Var.b;
            if ((gb3Var.d & 1) != 0) {
                long j7 = gb3Var.c;
                if (j7 != -9223372036854775807L && j6 >= j7) {
                    this.r0.f++;
                    videoDecoderOutputBuffer3.release();
                    z = 1;
                    i = 1;
                    j2 = j3;
                }
            }
            ir irVar = this.N;
            np4 np4Var = (np4) irVar.j(j4);
            if (np4Var != null) {
                this.R = np4Var;
            } else if (this.R == null) {
                this.R = (np4) irVar.i();
            }
            int i4 = this.n == 2 ? 1 : 0;
            int i5 = this.f0;
            if (i5 != 0) {
                if (i5 == 1) {
                    i = 1;
                    j2 = j3;
                } else {
                    if (i5 != 3) {
                        okb.c();
                        return false;
                    }
                    i = 1;
                    j2 = j3;
                    long T = ifc.T(SystemClock.elapsedRealtime()) - this.q0;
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
                if (arrayDeque.isEmpty() || j2 < ((gb3) arrayDeque.peek()).a) {
                    break;
                }
                gb3 gb3Var2 = (gb3) arrayDeque.poll();
                gb3Var2.getClass();
                this.S = gb3Var2;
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
        gb3 gb3Var = !arrayDeque.isEmpty() ? (gb3) arrayDeque.getLast() : this.S;
        gb3Var.getClass();
        tv9 tv9Var = this.r;
        tv9Var.getClass();
        gb3Var.d = tv9Var.a();
        va3 va3Var = this.T;
        if (va3Var != null && this.d0 != 2 && !this.j0) {
            ab3 ab3Var = this.U;
            if (ab3Var == null) {
                ab3Var = (ab3) ((soa) va3Var).d();
                this.U = ab3Var;
            }
            if (this.d0 == 1) {
                ab3Var.setFlags(4);
                va3 va3Var2 = this.T;
                va3Var2.getClass();
                ((soa) va3Var2).e(ab3Var);
                this.U = null;
                this.d0 = (byte) 2;
                return false;
            }
            pk4 pk4Var = this.c;
            pk4Var.h();
            int A = A(pk4Var, ab3Var, 0);
            if (A == -5) {
                P(pk4Var);
                return true;
            }
            if (A == -4) {
                if (ab3Var.isEndOfStream()) {
                    this.j0 = true;
                    va3 va3Var3 = this.T;
                    va3Var3.getClass();
                    ((soa) va3Var3).e(ab3Var);
                    this.U = null;
                    return false;
                }
                if (this.i0) {
                    long j = ab3Var.e;
                    np4 np4Var = this.Q;
                    np4Var.getClass();
                    this.N.a(j, np4Var);
                    this.i0 = false;
                }
                ab3Var.d();
                ab3Var.a = this.Q;
                va3 va3Var4 = this.T;
                va3Var4.getClass();
                ((soa) va3Var4).e(ab3Var);
                this.p0++;
                this.e0 = true;
                this.r0.c++;
                this.V = Math.max(this.V, ab3Var.e);
                this.U = null;
                return true;
            }
            if (A != -3) {
                okb.c();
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
        va3 va3Var = this.T;
        va3Var.getClass();
        soa soaVar = (soa) va3Var;
        soaVar.flush();
        soaVar.a(this.x);
        this.e0 = false;
    }

    public final void O() {
        ufb ufbVar = this.M;
        if (this.T == null) {
            rs3 rs3Var = this.c0;
            ht2.C(this.b0, rs3Var);
            this.b0 = rs3Var;
            if (rs3Var != null && rs3Var.h() == null && this.b0.g() == null) {
                return;
            }
            try {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (this.t0 == null) {
                    Looper myLooper = Looper.myLooper();
                    myLooper.getClass();
                    this.t0 = new h50(new Handler(myLooper), (byte) 0);
                }
                np4 np4Var = this.Q;
                np4Var.getClass();
                va3 K = K(np4Var);
                this.T = K;
                ((soa) K).a(this.x);
                ((soa) this.T).p(this, this.t0);
                S(this.X);
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                va3 va3Var = this.T;
                va3Var.getClass();
                String name = va3Var.getName();
                long j = elapsedRealtime2 - elapsedRealtime;
                Handler handler = (Handler) ufbVar.b;
                if (handler != null) {
                    handler.post(new n40((Object) ufbVar, (Object) name, elapsedRealtime2, j, (byte) 17));
                }
                this.r0.a++;
            } catch (OutOfMemoryError e) {
                throw e(e, this.Q, false, 4001);
            } catch (ya3 e2) {
                rid.d("DecoderVideoRenderer", "Video codec error", e2);
                Handler handler2 = (Handler) ufbVar.b;
                if (handler2 != null) {
                    handler2.post(new mac(ufbVar, e2, (byte) 21));
                }
                throw e(e2, this.Q, false, 4001);
            }
        }
    }

    public final void P(pk4 pk4Var) {
        eb3 eb3Var;
        ufb ufbVar = this.M;
        Handler handler = (Handler) ufbVar.b;
        this.i0 = true;
        np4 np4Var = (np4) pk4Var.c;
        np4Var.getClass();
        rs3 rs3Var = (rs3) pk4Var.b;
        ht2.C(this.c0, rs3Var);
        this.c0 = rs3Var;
        np4 np4Var2 = this.Q;
        this.Q = np4Var;
        va3 va3Var = this.T;
        byte b = 9;
        if (va3Var == null) {
            O();
            np4 np4Var3 = this.Q;
            np4Var3.getClass();
            if (handler != null) {
                handler.post(new c9c(ufbVar, np4Var3, null, b));
                return;
            }
            return;
        }
        if (rs3Var != this.b0) {
            String name = va3Var.getName();
            np4Var2.getClass();
            eb3Var = new eb3(name, np4Var2, np4Var, 0, 128);
        } else {
            String name2 = va3Var.getName();
            np4Var2.getClass();
            eb3Var = new eb3(name2, np4Var2, np4Var, 0, 8);
        }
        if (eb3Var.d == 0) {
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
            handler.post(new c9c(ufbVar, np4Var4, eb3Var, b));
        }
    }

    public final void Q() {
        this.U = null;
        this.W = null;
        this.d0 = (byte) 0;
        this.e0 = false;
        this.p0 = 0;
        va3 va3Var = this.T;
        if (va3Var != null) {
            this.r0.b++;
            va3Var.release();
            String name = this.T.getName();
            ufb ufbVar = this.M;
            Handler handler = (Handler) ufbVar.b;
            if (handler != null) {
                handler.post(new mac(ufbVar, name, (byte) 22));
            }
            this.T = null;
        }
        ht2.C(this.b0, null);
        this.b0 = null;
    }

    public final void R(VideoDecoderOutputBuffer videoDecoderOutputBuffer, long j, np4 np4Var) {
        uhc uhcVar = this.a0;
        if (uhcVar != null) {
            this.h.getClass();
            uhcVar.b(j, System.nanoTime(), np4Var, null);
        }
        this.q0 = ifc.T(SystemClock.elapsedRealtime());
        if (videoDecoderOutputBuffer.mode != 1 || this.Z == null) {
            T(0, 1);
            return;
        }
        int i = videoDecoderOutputBuffer.width;
        int i2 = videoDecoderOutputBuffer.height;
        ijc ijcVar = this.l0;
        ufb ufbVar = this.M;
        if (ijcVar == null || ijcVar.a != i || ijcVar.b != i2) {
            ijc ijcVar2 = new ijc(i, i2);
            this.l0 = ijcVar2;
            ufbVar.r(ijcVar2);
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
                    ufbVar.q(obj);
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
        xa3 xa3Var = this.r0;
        xa3Var.h += i;
        int i4 = i + i2;
        xa3Var.g += i4;
        this.n0 += i4;
        int i5 = this.o0 + i4;
        this.o0 = i5;
        xa3Var.i = Math.max(i5, xa3Var.i);
        int i6 = this.L;
        if (i6 <= 0 || (i3 = this.n0) < i6 || i3 <= 0) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.m0;
        int i7 = this.n0;
        ufb ufbVar = this.M;
        Handler handler = (Handler) ufbVar.b;
        if (handler != null) {
            handler.post(new vic(ufbVar, i7, j));
        }
        this.n0 = 0;
        this.m0 = elapsedRealtime;
    }

    @Override // ua3
    public final void a() {
        z74 z74Var = this.s0;
        if (z74Var != null) {
            z74Var.a();
        }
    }

    @Override // ua3
    public final void b() {
        z74 z74Var = this.s0;
        if (z74Var != null) {
            z74Var.a();
        }
    }

    @Override // vh0, wi8
    public final void d(int i, Object obj) {
        int i2;
        Object obj2;
        if (i != 1) {
            if (i == 7) {
                this.a0 = (uhc) obj;
                return;
            } else {
                if (i == 11) {
                    this.s0 = (z74) obj;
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
        ufb ufbVar = this.M;
        if (obj3 == obj) {
            if (obj != null) {
                ijc ijcVar = this.l0;
                if (ijcVar != null) {
                    ufbVar.r(ijcVar);
                }
                if (this.f0 != 3 || (obj2 = this.Y) == null) {
                    return;
                }
                ufbVar.q(obj2);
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
        ijc ijcVar2 = this.l0;
        if (ijcVar2 != null) {
            ufbVar.r(ijcVar2);
        }
        this.f0 = Math.min(this.f0, 1);
        if (this.n == 2) {
            long j = this.K;
            this.h0 = j > 0 ? SystemClock.elapsedRealtime() + j : -9223372036854775807L;
        }
    }

    @Override // vh0
    public final void i() {
        if (this.f0 == 0) {
            this.f0 = 1;
        }
    }

    @Override // vh0
    public final String l() {
        return "ExperimentalFfmpegVideoRenderer";
    }

    @Override // vh0
    public final boolean n() {
        return this.k0;
    }

    @Override // vh0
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

    @Override // vh0
    public final void q() {
        ufb ufbVar = this.M;
        this.Q = null;
        this.S = null;
        this.O.clear();
        this.V = -9223372036854775807L;
        this.l0 = null;
        this.f0 = Math.min(this.f0, 0);
        try {
            ht2.C(this.c0, null);
            this.c0 = null;
            Q();
        } finally {
            ufbVar.j(this.r0);
        }
    }

    @Override // vh0
    public final void r(boolean z, boolean z2) {
        xa3 xa3Var = new xa3();
        this.r0 = xa3Var;
        ufb ufbVar = this.M;
        Handler handler = (Handler) ufbVar.b;
        if (handler != null) {
            handler.post(new wic(ufbVar, xa3Var, (byte) 0));
        }
        this.f0 = z2 ? 1 : 0;
    }

    @Override // vh0
    public final void s(long j, boolean z, boolean z2) {
        this.j0 = false;
        this.k0 = false;
        ArrayDeque arrayDeque = this.O;
        if (!arrayDeque.isEmpty()) {
            this.S = (gb3) arrayDeque.getLast();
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
        if (irVar.p() > 0) {
            this.i0 = true;
        }
        irVar.c();
    }

    @Override // vh0
    public final void w() {
        this.n0 = 0;
        this.m0 = SystemClock.elapsedRealtime();
        this.q0 = ifc.T(SystemClock.elapsedRealtime());
    }

    @Override // vh0
    public final void x() {
        this.h0 = -9223372036854775807L;
        if (this.n0 > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = elapsedRealtime - this.m0;
            int i = this.n0;
            ufb ufbVar = this.M;
            Handler handler = (Handler) ufbVar.b;
            if (handler != null) {
                handler.post(new vic(ufbVar, i, j));
            }
            this.n0 = 0;
            this.m0 = elapsedRealtime;
        }
    }

    @Override // vh0
    public final void y(np4[] np4VarArr, long j, long j2, s17 s17Var) {
        tv9 tv9Var = this.r;
        tv9Var.getClass();
        int a = tv9Var.a();
        if (this.S != null) {
            ArrayDeque arrayDeque = this.O;
            if (!arrayDeque.isEmpty() || this.p0 != 0) {
                arrayDeque.add(new gb3(a, this.V, j2, this.I));
                return;
            }
        }
        this.S = new gb3(a, -9223372036854775807L, j2, this.I);
    }

    @Override // vh0
    public final void z() {
        ArrayDeque arrayDeque = this.O;
        gb3 gb3Var = !arrayDeque.isEmpty() ? (gb3) arrayDeque.getLast() : this.S;
        if (gb3Var != null) {
            gb3Var.c = this.I;
        }
    }
}
