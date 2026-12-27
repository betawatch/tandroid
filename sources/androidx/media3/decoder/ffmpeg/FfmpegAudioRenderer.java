package androidx.media3.decoder.ffmpeg;

import android.media.AudioDeviceInfo;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class FfmpegAudioRenderer extends nj0 implements a07, ne3 {
    public final sa7 N;
    public final p60 O;
    public final te3 P;
    public qe3 Q;
    public cx4 R;
    public int S;
    public int T;
    public boolean U;
    public FfmpegAudioDecoder V;
    public te3 W;
    public SimpleDecoderOutputBuffer X;
    public zx3 Y;
    public zx3 Z;
    public byte a0;
    public boolean b0;
    public boolean c0;
    public long d0;
    public boolean e0;
    public boolean f0;
    public boolean g0;
    public long h0;
    public final long[] i0;
    public int j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public long n0;
    public long o0;
    public long p0;
    public long q0;
    public boolean r0;
    public xd4 s0;
    public z60 t0;

    public FfmpegAudioRenderer(Handler handler, f60 f60Var, p60 p60Var) {
        super(1);
        this.N = new sa7(handler, f60Var);
        this.O = p60Var;
        this.P = new te3(0, 0);
        this.a0 = (byte) 0;
        this.c0 = true;
        Q(-9223372036854775807L);
        this.i0 = new long[10];
        this.n0 = -9223372036854775807L;
        this.o0 = -9223372036854775807L;
        this.p0 = -9223372036854775807L;
        this.q0 = -9223372036854775807L;
        this.r0 = false;
    }

    @Override // nj0
    public final void B(long j, long j2) {
        if (this.g0) {
            try {
                ((of3) this.O).t();
                this.p0 = this.o0;
                return;
            } catch (o60 e) {
                throw e(e, e.c, e.b, 5002);
            }
        }
        byte b = 0;
        if (this.R == null) {
            ti4 ti4Var = this.c;
            ti4Var.k();
            this.P.clear();
            int A = A(ti4Var, this.P, 2);
            if (A != -5) {
                if (A == -4) {
                    i4h.q(this.P.isEndOfStream());
                    this.f0 = true;
                    try {
                        this.g0 = true;
                        ((of3) this.O).t();
                        this.p0 = this.o0;
                        return;
                    } catch (o60 e2) {
                        throw e(e2, null, false, 5002);
                    }
                }
                return;
            }
            O(ti4Var);
        }
        N();
        if (this.V != null) {
            try {
                Trace.beginSection("drainAndFeed");
                while (L()) {
                }
                while (M()) {
                }
                Trace.endSection();
                synchronized (this.Q) {
                }
            } catch (k60 e3) {
                throw e(e3, e3.a, false, 5001);
            } catch (l60 e4) {
                throw e(e4, e4.b, e4.a, 5001);
            } catch (o60 e5) {
                throw e(e5, e5.c, e5.b, 5002);
            } catch (re3 e6) {
                rmf.e("DecoderAudioRenderer", "Audio codec error", e6);
                sa7 sa7Var = this.N;
                Handler handler = (Handler) sa7Var.b;
                if (handler != null) {
                    handler.post(new a60(sa7Var, e6, b));
                }
                throw e(e6, this.R, false, 4003);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
    
        if (((of3) r6).j(ghe.I(4, r2, r1)) != 0) goto L15;
     */
    @Override // nj0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int G(cx4 cx4Var) {
        int i;
        String str = cx4Var.t;
        int i2 = cx4Var.P;
        int i3 = cx4Var.N;
        if (!vt7.i(str)) {
            return de9.b(0, 0, 0, 0);
        }
        String str2 = cx4Var.t;
        str2.getClass();
        String str3 = FfmpegLibrary.a;
        if (vt7.i(str2)) {
            if (FfmpegLibrary.d(str2)) {
                cx4 I = ghe.I(2, i3, i2);
                p60 p60Var = this.O;
                i = 4;
                if (((of3) p60Var).j(I) == 0) {
                }
                if (cx4Var.X != 0) {
                    i = 2;
                }
            }
            i = 1;
        } else {
            i = 0;
        }
        return i <= 2 ? de9.b(i, 0, 0, 0) : i | e38.x2;
    }

    @Override // nj0
    public final int H() {
        return 8;
    }

    public final oe3 K(cx4 cx4Var) {
        Trace.beginSection("createFfmpegAudioDecoder");
        int i = cx4Var.u;
        int i2 = cx4Var.P;
        int i3 = cx4Var.N;
        if (i == -1) {
            i = 5760;
        }
        cx4 I = ghe.I(2, i3, i2);
        p60 p60Var = this.O;
        boolean z = true;
        if (((of3) p60Var).j(I) != 0) {
            z = ((of3) p60Var).j(ghe.I(4, i3, i2)) != 2 ? false : true ^ "audio/ac3".equals(cx4Var.t);
        }
        FfmpegAudioDecoder ffmpegAudioDecoder = new FfmpegAudioDecoder(i, cx4Var, z);
        Trace.endSection();
        return ffmpegAudioDecoder;
    }

    public final boolean L() {
        if (this.X == null) {
            SimpleDecoderOutputBuffer simpleDecoderOutputBuffer = (SimpleDecoderOutputBuffer) this.V.c();
            this.X = simpleDecoderOutputBuffer;
            if (simpleDecoderOutputBuffer == null) {
                return false;
            }
            int i = simpleDecoderOutputBuffer.skippedOutputBufferCount;
            if (i > 0) {
                this.Q.f += i;
                ((of3) this.O).G = true;
            }
            if (simpleDecoderOutputBuffer.isFirstSample()) {
                long[] jArr = this.i0;
                ((of3) this.O).G = true;
                if (this.j0 != 0) {
                    Q(jArr[0]);
                    int i2 = this.j0 - 1;
                    this.j0 = i2;
                    System.arraycopy(jArr, 1, jArr, 0, i2);
                }
            }
        }
        if (this.X.isEndOfStream()) {
            if (this.a0 == 2) {
                P();
                N();
                this.c0 = true;
                return false;
            }
            this.X.release();
            this.X = null;
            try {
                this.g0 = true;
                ((of3) this.O).t();
                this.p0 = this.o0;
                return false;
            } catch (o60 e) {
                throw e(e, e.c, e.b, 5002);
            }
        }
        this.p0 = -9223372036854775807L;
        if (this.c0) {
            FfmpegAudioDecoder ffmpegAudioDecoder = this.V;
            ffmpegAudioDecoder.getClass();
            bx4 bx4Var = new bx4();
            bx4Var.s = vt7.n("audio/raw");
            bx4Var.M = ffmpegAudioDecoder.x;
            bx4Var.O = ffmpegAudioDecoder.y;
            bx4Var.P = ffmpegAudioDecoder.t;
            bx4 a = new cx4(bx4Var).a();
            a.Q = this.S;
            a.R = this.T;
            cx4 cx4Var = this.R;
            a.l = cx4Var.m;
            a.a = cx4Var.a;
            a.b = cx4Var.b;
            a.c = t06.q(cx4Var.c);
            cx4 cx4Var2 = this.R;
            a.d = cx4Var2.d;
            a.e = cx4Var2.e;
            a.f = cx4Var2.f;
            cx4 cx4Var3 = new cx4(a);
            p60 p60Var = this.O;
            ira iraVar = new ira(cx4Var3);
            iraVar.c = null;
            iraVar.d = this.J;
            iraVar.e = this.K;
            ((of3) p60Var).c(iraVar.e());
            this.c0 = false;
        }
        p60 p60Var2 = this.O;
        SimpleDecoderOutputBuffer simpleDecoderOutputBuffer2 = this.X;
        if (!((of3) p60Var2).m(simpleDecoderOutputBuffer2.timeUs, 1, simpleDecoderOutputBuffer2.b)) {
            this.p0 = this.X.timeUs;
            return false;
        }
        this.Q.e++;
        this.X.release();
        this.X = null;
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if (r2 != null) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean M() {
        FfmpegAudioDecoder ffmpegAudioDecoder = this.V;
        if (ffmpegAudioDecoder != null && this.a0 != 2 && !this.f0) {
            te3 te3Var = this.W;
            if (te3Var == null) {
                te3Var = (te3) ffmpegAudioDecoder.d();
                this.W = te3Var;
            }
            if (this.a0 == 1) {
                te3Var.setFlags(4);
                FfmpegAudioDecoder ffmpegAudioDecoder2 = this.V;
                te3 te3Var2 = this.W;
                ffmpegAudioDecoder2.getClass();
                ffmpegAudioDecoder2.e(te3Var2);
                this.W = null;
                this.a0 = (byte) 2;
                return false;
            }
            ti4 ti4Var = this.c;
            ti4Var.k();
            int A = A(ti4Var, this.W, 0);
            if (A == -5) {
                O(ti4Var);
                return true;
            }
            if (A == -4) {
                if (this.W.isEndOfStream()) {
                    this.f0 = true;
                    this.o0 = this.n0;
                    FfmpegAudioDecoder ffmpegAudioDecoder3 = this.V;
                    te3 te3Var3 = this.W;
                    ffmpegAudioDecoder3.getClass();
                    ffmpegAudioDecoder3.e(te3Var3);
                    this.W = null;
                    return false;
                }
                if (!this.U) {
                    this.U = true;
                    this.W.addFlag(TLObject.FLAG_27);
                }
                this.n0 = this.W.e;
                if (j() || this.W.isLastSample()) {
                    this.o0 = this.n0;
                }
                this.W.c();
                te3 te3Var4 = this.W;
                te3Var4.a = this.R;
                FfmpegAudioDecoder ffmpegAudioDecoder4 = this.V;
                ffmpegAudioDecoder4.getClass();
                ffmpegAudioDecoder4.e(te3Var4);
                this.b0 = true;
                this.Q.c++;
                this.W = null;
                return true;
            }
            if (A != -3) {
                dld.a();
                return false;
            }
            if (j()) {
                this.o0 = this.n0;
                return false;
            }
        }
        return false;
    }

    public final void N() {
        sa7 sa7Var = this.N;
        if (this.V == null) {
            zx3 zx3Var = this.Z;
            sw2.D(this.Y, zx3Var);
            this.Y = zx3Var;
            if (zx3Var != null && zx3Var.h() == null && this.Y.g() == null) {
                return;
            }
            byte b = 0;
            try {
                if (this.t0 == null) {
                    this.t0 = new z60(new Handler(Looper.myLooper()), (byte) 0);
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                Trace.beginSection("createAudioDecoder");
                oe3 K = K(this.R);
                this.V = (FfmpegAudioDecoder) K;
                ((c5b) K).a(this.x);
                this.V.p(this, this.t0);
                Trace.endSection();
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                String name = this.V.getName();
                long j = elapsedRealtime2 - elapsedRealtime;
                Handler handler = (Handler) sa7Var.b;
                if (handler != null) {
                    handler.post(new e60((Object) sa7Var, (Object) name, elapsedRealtime2, j, (byte) 0));
                }
                this.Q.a++;
            } catch (OutOfMemoryError e) {
                throw e(e, this.R, false, 4001);
            } catch (re3 e2) {
                rmf.e("DecoderAudioRenderer", "Audio codec error", e2);
                Handler handler2 = (Handler) sa7Var.b;
                if (handler2 != null) {
                    handler2.post(new a60(sa7Var, e2, b));
                }
                throw e(e2, this.R, false, 4001);
            }
        }
    }

    public final void O(ti4 ti4Var) {
        cx4 cx4Var = (cx4) ti4Var.c;
        cx4Var.getClass();
        zx3 zx3Var = (zx3) ti4Var.b;
        sw2.D(this.Z, zx3Var);
        this.Z = zx3Var;
        cx4 cx4Var2 = this.R;
        this.R = cx4Var;
        this.S = cx4Var.R;
        this.T = cx4Var.S;
        FfmpegAudioDecoder ffmpegAudioDecoder = this.V;
        sa7 sa7Var = this.N;
        if (ffmpegAudioDecoder == null) {
            N();
            cx4 cx4Var3 = this.R;
            Handler handler = (Handler) sa7Var.b;
            if (handler != null) {
                handler.post(new h57(sa7Var, cx4Var3, (Object) null, (byte) 12));
                return;
            }
            return;
        }
        xe3 xe3Var = zx3Var != this.Y ? new xe3(ffmpegAudioDecoder.getName(), cx4Var2, cx4Var, 0, 128) : new xe3(ffmpegAudioDecoder.getName(), cx4Var2, cx4Var, 0, 1);
        if (xe3Var.d == 0) {
            if (this.b0) {
                this.a0 = (byte) 1;
            } else {
                P();
                N();
                this.c0 = true;
            }
        }
        cx4 cx4Var4 = this.R;
        Handler handler2 = (Handler) sa7Var.b;
        if (handler2 != null) {
            handler2.post(new h57(sa7Var, cx4Var4, xe3Var, (byte) 12));
        }
    }

    public final void P() {
        this.W = null;
        this.X = null;
        this.a0 = (byte) 0;
        this.b0 = false;
        this.n0 = -9223372036854775807L;
        this.o0 = -9223372036854775807L;
        FfmpegAudioDecoder ffmpegAudioDecoder = this.V;
        if (ffmpegAudioDecoder != null) {
            this.Q.b++;
            ffmpegAudioDecoder.release();
            String name = this.V.getName();
            sa7 sa7Var = this.N;
            Handler handler = (Handler) sa7Var.b;
            if (handler != null) {
                handler.post(new y20(sa7Var, name, (byte) 3));
            }
            this.V = null;
        }
        sw2.D(this.Y, null);
        this.Y = null;
    }

    public final void Q(long j) {
        this.h0 = j;
        if (j != -9223372036854775807L) {
            ((of3) this.O).J = j;
        }
    }

    public final void R() {
        l();
        long h = ((of3) this.O).h();
        if (h != Long.MIN_VALUE) {
            if (!this.e0) {
                h = Math.max(this.d0, h);
            }
            this.d0 = h;
            this.e0 = false;
        }
    }

    @Override // a07
    public final void a(jw8 jw8Var) {
        ((of3) this.O).C(jw8Var);
    }

    @Override // ne3
    public final void b() {
        xd4 xd4Var = this.s0;
        if (xd4Var != null) {
            xd4Var.a();
        }
    }

    @Override // ne3
    public final void c() {
        xd4 xd4Var = this.s0;
        if (xd4Var != null) {
            xd4Var.a();
        }
    }

    @Override // nj0, hx8
    public final void d(int i, Object obj) {
        p60 p60Var = this.O;
        if (i == 2) {
            float floatValue = ((Float) obj).floatValue();
            of3 of3Var = (of3) p60Var;
            if (of3Var.K != floatValue) {
                of3Var.K = floatValue;
                if (of3Var.p()) {
                    of3Var.t.a.setVolume(of3Var.K);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            c20 c20Var = (c20) obj;
            of3 of3Var2 = (of3) p60Var;
            if (of3Var2.u.equals(c20Var)) {
                return;
            }
            of3Var2.u = c20Var;
            if (of3Var2.Y) {
                return;
            }
            of3Var2.v();
            return;
        }
        if (i == 6) {
            ((of3) p60Var).A((nd0) obj);
            return;
        }
        if (i == 19) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            of3 of3Var3 = (of3) p60Var;
            of3Var3.getClass();
            if (intValue == 0 || intValue == -1) {
                intValue = -1;
            }
            if (of3Var3.X != intValue) {
                of3Var3.X = intValue;
                of3Var3.v();
                return;
            }
            return;
        }
        if (i == 20) {
            obj.getClass();
            ((of3) p60Var).y((j30) obj);
            return;
        }
        switch (i) {
            case 9:
                of3 of3Var4 = (of3) p60Var;
                of3Var4.y = ((Boolean) obj).booleanValue();
                nf3 nf3Var = new nf3(of3Var4.E() ? jw8.d : of3Var4.x, -9223372036854775807L, -9223372036854775807L);
                if (!of3Var4.p()) {
                    of3Var4.w = nf3Var;
                    break;
                } else {
                    of3Var4.v = nf3Var;
                    break;
                }
            case 10:
                ((of3) p60Var).z(((Integer) obj).intValue());
                break;
            case 11:
                this.s0 = (xd4) obj;
                break;
            case 12:
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                of3 of3Var5 = (of3) p60Var;
                of3Var5.W = audioDeviceInfo;
                c70 c70Var = of3Var5.t;
                if (c70Var != null) {
                    c70Var.a.setPreferredDevice(audioDeviceInfo);
                    break;
                }
                break;
        }
    }

    @Override // nj0
    public final long g(long j, long j2) {
        of3 of3Var = (of3) this.O;
        boolean z = of3Var.n() && this.p0 != -9223372036854775807L;
        if (this.m0) {
            long g = of3Var.g();
            if (this.l0 && z && g != -9223372036854775807L) {
                return Math.max(10000L, (long) ((Math.min(g, this.p0 - j) / (k() != null ? k().a : 1.0f)) / 2.0f));
            }
        } else if (z || this.g0) {
            return 1000000L;
        }
        return 10000L;
    }

    @Override // a07
    public final jw8 k() {
        return ((of3) this.O).x;
    }

    @Override // nj0
    public final boolean l() {
        if (!this.g0) {
            return false;
        }
        of3 of3Var = (of3) this.O;
        if (of3Var.p()) {
            return of3Var.O && !of3Var.n();
        }
        return true;
    }

    @Override // nj0
    public final boolean m() {
        if (((of3) this.O).n()) {
            this.q0 = -9223372036854775807L;
            this.r0 = true;
            return true;
        }
        if (!this.r0 || !this.m0 || !n() || j()) {
            return false;
        }
        this.h.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.q0;
        if (j != -9223372036854775807L) {
            return elapsedRealtime - j < 100;
        }
        this.q0 = elapsedRealtime;
        return true;
    }

    @Override // a07
    public final long o() {
        if (this.n == 2) {
            R();
        }
        return this.d0;
    }

    @Override // nj0
    public final void p() {
        sa7 sa7Var = this.N;
        this.R = null;
        this.c0 = true;
        Q(-9223372036854775807L);
        this.k0 = false;
        this.l0 = false;
        this.p0 = -9223372036854775807L;
        try {
            sw2.D(this.Z, null);
            this.Z = null;
            P();
            ((of3) this.O).w();
        } finally {
            sa7Var.f(this.Q);
        }
    }

    @Override // a07
    public final boolean q() {
        boolean z = this.k0;
        this.k0 = false;
        return z;
    }

    @Override // nj0
    public final void r(boolean z, boolean z2) {
        qe3 qe3Var = new qe3();
        this.Q = qe3Var;
        sa7 sa7Var = this.N;
        Handler handler = (Handler) sa7Var.b;
        byte b = 1;
        if (handler != null) {
            handler.post(new b60(sa7Var, qe3Var, b));
        }
        as9 as9Var = this.d;
        as9Var.getClass();
        boolean z3 = as9Var.b;
        p60 p60Var = this.O;
        if (z3) {
            of3 of3Var = (of3) p60Var;
            i4h.q(of3Var.S);
            if (!of3Var.Y) {
                of3Var.Y = true;
                of3Var.v();
            }
        } else {
            of3 of3Var2 = (of3) p60Var;
            if (of3Var2.Y) {
                of3Var2.Y = false;
                of3Var2.v();
            }
        }
        ex8 ex8Var = this.f;
        ex8Var.getClass();
        of3 of3Var3 = (of3) p60Var;
        of3Var3.m = ex8Var;
        y0c y0cVar = this.h;
        y0cVar.getClass();
        ((e70) of3Var3.r).f = y0cVar;
        of3Var3.n = new kb5(this);
    }

    @Override // nj0
    public final void s(long j, boolean z, boolean z2) {
        ((of3) this.O).f();
        this.d0 = j;
        this.p0 = -9223372036854775807L;
        this.q0 = -9223372036854775807L;
        this.r0 = false;
        this.k0 = false;
        this.l0 = false;
        this.e0 = true;
        this.f0 = false;
        this.g0 = false;
        if (this.V != null) {
            if (this.a0 != 0) {
                P();
                N();
                return;
            }
            this.W = null;
            SimpleDecoderOutputBuffer simpleDecoderOutputBuffer = this.X;
            if (simpleDecoderOutputBuffer != null) {
                simpleDecoderOutputBuffer.release();
                this.X = null;
            }
            FfmpegAudioDecoder ffmpegAudioDecoder = this.V;
            ffmpegAudioDecoder.getClass();
            ffmpegAudioDecoder.flush();
            ffmpegAudioDecoder.a(this.x);
            this.b0 = false;
        }
    }

    @Override // nj0
    public final void w() {
        ((of3) this.O).r();
        this.m0 = true;
    }

    @Override // nj0
    public final void x() {
        R();
        ((of3) this.O).q();
        this.m0 = false;
        this.l0 = false;
        this.q0 = -9223372036854775807L;
        this.r0 = false;
    }

    @Override // nj0
    public final void y(cx4[] cx4VarArr, long j, long j2, xc7 xc7Var) {
        this.U = false;
        if (this.h0 == -9223372036854775807L) {
            Q(j2);
            return;
        }
        int i = this.j0;
        long[] jArr = this.i0;
        if (i == jArr.length) {
            rmf.g("DecoderAudioRenderer", "Too many stream changes, so dropping offset: " + jArr[this.j0 - 1]);
        } else {
            this.j0 = i + 1;
        }
        jArr[this.j0 - 1] = j2;
    }

    @Override // nj0
    public final a07 h() {
        return this;
    }
}
