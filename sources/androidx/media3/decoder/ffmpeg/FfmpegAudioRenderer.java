package androidx.media3.decoder.ffmpeg;

import android.media.AudioDeviceInfo;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class FfmpegAudioRenderer extends qi0 implements xy6, rd3 {
    public final yk2 N;
    public final r50 O;
    public final xd3 P;
    public ud3 Q;
    public ew4 R;
    public int S;
    public int T;
    public boolean U;
    public FfmpegAudioDecoder V;
    public xd3 W;
    public SimpleDecoderOutputBuffer X;
    public xw3 Y;
    public xw3 Z;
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
    public zc4 s0;
    public b60 t0;

    public FfmpegAudioRenderer(Handler handler, h50 h50Var, r50 r50Var) {
        super(1);
        this.N = new yk2(handler, h50Var);
        this.O = r50Var;
        this.P = new xd3(0, 0);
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

    @Override // qi0
    public final void B(long j, long j2) {
        if (this.g0) {
            try {
                ((te3) this.O).t();
                this.p0 = this.o0;
                return;
            } catch (q50 e) {
                throw e(e, e.c, e.b, 5002);
            }
        }
        byte b = 0;
        if (this.R == null) {
            bb4 bb4Var = this.c;
            bb4Var.b();
            this.P.clear();
            int A = A(bb4Var, this.P, 2);
            if (A != -5) {
                if (A == -4) {
                    nif.q(this.P.isEndOfStream());
                    this.f0 = true;
                    try {
                        this.g0 = true;
                        ((te3) this.O).t();
                        this.p0 = this.o0;
                        return;
                    } catch (q50 e2) {
                        throw e(e2, null, false, 5002);
                    }
                }
                return;
            }
            O(bb4Var);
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
            } catch (m50 e3) {
                throw e(e3, e3.a, false, 5001);
            } catch (n50 e4) {
                throw e(e4, e4.b, e4.a, 5001);
            } catch (q50 e5) {
                throw e(e5, e5.c, e5.b, 5002);
            } catch (vd3 e6) {
                v0e.e("DecoderAudioRenderer", "Audio codec error", e6);
                yk2 yk2Var = this.N;
                Handler handler = (Handler) yk2Var.b;
                if (handler != null) {
                    handler.post(new c50(yk2Var, e6, b));
                }
                throw e(e6, this.R, false, 4003);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
    
        if (((te3) r6).j(ovc.I(4, r2, r1)) != 0) goto L15;
     */
    @Override // qi0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int G(ew4 ew4Var) {
        int i;
        String str = ew4Var.t;
        int i2 = ew4Var.P;
        int i3 = ew4Var.N;
        if (!ns7.i(str)) {
            return le9.c(0, 0, 0, 0);
        }
        String str2 = ew4Var.t;
        str2.getClass();
        String str3 = FfmpegLibrary.a;
        if (ns7.i(str2)) {
            if (FfmpegLibrary.d(str2)) {
                ew4 I = ovc.I(2, i3, i2);
                r50 r50Var = this.O;
                i = 4;
                if (((te3) r50Var).j(I) == 0) {
                }
                if (ew4Var.X != 0) {
                    i = 2;
                }
            }
            i = 1;
        } else {
            i = 0;
        }
        return i <= 2 ? le9.c(i, 0, 0, 0) : i | v18.x2;
    }

    @Override // qi0
    public final int H() {
        return 8;
    }

    public final sd3 K(ew4 ew4Var) {
        Trace.beginSection("createFfmpegAudioDecoder");
        int i = ew4Var.u;
        int i2 = ew4Var.P;
        int i3 = ew4Var.N;
        if (i == -1) {
            i = 5760;
        }
        ew4 I = ovc.I(2, i3, i2);
        r50 r50Var = this.O;
        boolean z = true;
        if (((te3) r50Var).j(I) != 0) {
            z = ((te3) r50Var).j(ovc.I(4, i3, i2)) != 2 ? false : true ^ "audio/ac3".equals(ew4Var.t);
        }
        FfmpegAudioDecoder ffmpegAudioDecoder = new FfmpegAudioDecoder(i, ew4Var, z);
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
                ((te3) this.O).G = true;
            }
            if (simpleDecoderOutputBuffer.isFirstSample()) {
                long[] jArr = this.i0;
                ((te3) this.O).G = true;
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
                ((te3) this.O).t();
                this.p0 = this.o0;
                return false;
            } catch (q50 e) {
                throw e(e, e.c, e.b, 5002);
            }
        }
        this.p0 = -9223372036854775807L;
        if (this.c0) {
            FfmpegAudioDecoder ffmpegAudioDecoder = this.V;
            ffmpegAudioDecoder.getClass();
            dw4 dw4Var = new dw4();
            dw4Var.s = ns7.n("audio/raw");
            dw4Var.M = ffmpegAudioDecoder.x;
            dw4Var.O = ffmpegAudioDecoder.y;
            dw4Var.P = ffmpegAudioDecoder.t;
            dw4 a = new ew4(dw4Var).a();
            a.Q = this.S;
            a.R = this.T;
            ew4 ew4Var = this.R;
            a.l = ew4Var.m;
            a.a = ew4Var.a;
            a.b = ew4Var.b;
            a.c = uz5.q(ew4Var.c);
            ew4 ew4Var2 = this.R;
            a.d = ew4Var2.d;
            a.e = ew4Var2.e;
            a.f = ew4Var2.f;
            ew4 ew4Var3 = new ew4(a);
            r50 r50Var = this.O;
            zpa zpaVar = new zpa(ew4Var3);
            zpaVar.c = null;
            zpaVar.d = this.J;
            zpaVar.e = this.K;
            ((te3) r50Var).c(zpaVar.i());
            this.c0 = false;
        }
        r50 r50Var2 = this.O;
        SimpleDecoderOutputBuffer simpleDecoderOutputBuffer2 = this.X;
        if (!((te3) r50Var2).m(simpleDecoderOutputBuffer2.timeUs, 1, simpleDecoderOutputBuffer2.b)) {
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
            xd3 xd3Var = this.W;
            if (xd3Var == null) {
                xd3Var = (xd3) ffmpegAudioDecoder.d();
                this.W = xd3Var;
            }
            if (this.a0 == 1) {
                xd3Var.setFlags(4);
                FfmpegAudioDecoder ffmpegAudioDecoder2 = this.V;
                xd3 xd3Var2 = this.W;
                ffmpegAudioDecoder2.getClass();
                ffmpegAudioDecoder2.e(xd3Var2);
                this.W = null;
                this.a0 = (byte) 2;
                return false;
            }
            bb4 bb4Var = this.c;
            bb4Var.b();
            int A = A(bb4Var, this.W, 0);
            if (A == -5) {
                O(bb4Var);
                return true;
            }
            if (A == -4) {
                if (this.W.isEndOfStream()) {
                    this.f0 = true;
                    this.o0 = this.n0;
                    FfmpegAudioDecoder ffmpegAudioDecoder3 = this.V;
                    xd3 xd3Var3 = this.W;
                    ffmpegAudioDecoder3.getClass();
                    ffmpegAudioDecoder3.e(xd3Var3);
                    this.W = null;
                    return false;
                }
                if (!this.U) {
                    this.U = true;
                    this.W.addFlag(TLObject.FLAG_27);
                }
                this.n0 = this.W.e;
                if (k() || this.W.isLastSample()) {
                    this.o0 = this.n0;
                }
                this.W.e();
                xd3 xd3Var4 = this.W;
                xd3Var4.a = this.R;
                FfmpegAudioDecoder ffmpegAudioDecoder4 = this.V;
                ffmpegAudioDecoder4.getClass();
                ffmpegAudioDecoder4.e(xd3Var4);
                this.b0 = true;
                this.Q.c++;
                this.W = null;
                return true;
            }
            if (A != -3) {
                wzb.a();
                return false;
            }
            if (k()) {
                this.o0 = this.n0;
                return false;
            }
        }
        return false;
    }

    public final void N() {
        yk2 yk2Var = this.N;
        if (this.V == null) {
            xw3 xw3Var = this.Z;
            xv2.D(this.Y, xw3Var);
            this.Y = xw3Var;
            if (xw3Var != null && xw3Var.h() == null && this.Y.g() == null) {
                return;
            }
            byte b = 0;
            try {
                if (this.t0 == null) {
                    this.t0 = new b60(new Handler(Looper.myLooper()), (byte) 0);
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                Trace.beginSection("createAudioDecoder");
                sd3 K = K(this.R);
                this.V = (FfmpegAudioDecoder) K;
                ((n3b) K).a(this.x);
                this.V.p(this, this.t0);
                Trace.endSection();
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                String name = this.V.getName();
                long j = elapsedRealtime2 - elapsedRealtime;
                Handler handler = (Handler) yk2Var.b;
                if (handler != null) {
                    handler.post(new g50((Object) yk2Var, (Object) name, elapsedRealtime2, j, (byte) 0));
                }
                this.Q.a++;
            } catch (OutOfMemoryError e) {
                throw e(e, this.R, false, 4001);
            } catch (vd3 e2) {
                v0e.e("DecoderAudioRenderer", "Audio codec error", e2);
                Handler handler2 = (Handler) yk2Var.b;
                if (handler2 != null) {
                    handler2.post(new c50(yk2Var, e2, b));
                }
                throw e(e2, this.R, false, 4001);
            }
        }
    }

    public final void O(bb4 bb4Var) {
        ew4 ew4Var = (ew4) bb4Var.c;
        ew4Var.getClass();
        xw3 xw3Var = (xw3) bb4Var.b;
        xv2.D(this.Z, xw3Var);
        this.Z = xw3Var;
        ew4 ew4Var2 = this.R;
        this.R = ew4Var;
        this.S = ew4Var.R;
        this.T = ew4Var.S;
        FfmpegAudioDecoder ffmpegAudioDecoder = this.V;
        yk2 yk2Var = this.N;
        if (ffmpegAudioDecoder == null) {
            N();
            ew4 ew4Var3 = this.R;
            Handler handler = (Handler) yk2Var.b;
            if (handler != null) {
                handler.post(new e47(yk2Var, ew4Var3, (Object) null, (byte) 12));
                return;
            }
            return;
        }
        be3 be3Var = xw3Var != this.Y ? new be3(ffmpegAudioDecoder.getName(), ew4Var2, ew4Var, 0, 128) : new be3(ffmpegAudioDecoder.getName(), ew4Var2, ew4Var, 0, 1);
        if (be3Var.d == 0) {
            if (this.b0) {
                this.a0 = (byte) 1;
            } else {
                P();
                N();
                this.c0 = true;
            }
        }
        ew4 ew4Var4 = this.R;
        Handler handler2 = (Handler) yk2Var.b;
        if (handler2 != null) {
            handler2.post(new e47(yk2Var, ew4Var4, be3Var, (byte) 12));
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
            yk2 yk2Var = this.N;
            Handler handler = (Handler) yk2Var.b;
            if (handler != null) {
                handler.post(new n40(yk2Var, name, (byte) 2));
            }
            this.V = null;
        }
        xv2.D(this.Y, null);
        this.Y = null;
    }

    public final void Q(long j) {
        this.h0 = j;
        if (j != -9223372036854775807L) {
            ((te3) this.O).J = j;
        }
    }

    public final void R() {
        l();
        long h = ((te3) this.O).h();
        if (h != Long.MIN_VALUE) {
            if (!this.e0) {
                h = Math.max(this.d0, h);
            }
            this.d0 = h;
            this.e0 = false;
        }
    }

    @Override // rd3
    public final void a() {
        zc4 zc4Var = this.s0;
        if (zc4Var != null) {
            zc4Var.a();
        }
    }

    @Override // xy6
    public final void b(bv8 bv8Var) {
        ((te3) this.O).C(bv8Var);
    }

    @Override // rd3
    public final void c() {
        zc4 zc4Var = this.s0;
        if (zc4Var != null) {
            zc4Var.a();
        }
    }

    @Override // qi0, zv8
    public final void d(int i, Object obj) {
        r50 r50Var = this.O;
        if (i == 2) {
            float floatValue = ((Float) obj).floatValue();
            te3 te3Var = (te3) r50Var;
            if (te3Var.K != floatValue) {
                te3Var.K = floatValue;
                if (te3Var.p()) {
                    te3Var.t.a.setVolume(te3Var.K);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            e10 e10Var = (e10) obj;
            te3 te3Var2 = (te3) r50Var;
            if (te3Var2.u.equals(e10Var)) {
                return;
            }
            te3Var2.u = e10Var;
            if (te3Var2.Y) {
                return;
            }
            te3Var2.v();
            return;
        }
        if (i == 6) {
            ((te3) r50Var).A((pc0) obj);
            return;
        }
        if (i == 19) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            te3 te3Var3 = (te3) r50Var;
            te3Var3.getClass();
            if (intValue == 0 || intValue == -1) {
                intValue = -1;
            }
            if (te3Var3.X != intValue) {
                te3Var3.X = intValue;
                te3Var3.v();
                return;
            }
            return;
        }
        if (i == 20) {
            obj.getClass();
            ((te3) r50Var).y((k20) obj);
            return;
        }
        switch (i) {
            case 9:
                te3 te3Var4 = (te3) r50Var;
                te3Var4.y = ((Boolean) obj).booleanValue();
                se3 se3Var = new se3(te3Var4.E() ? bv8.d : te3Var4.x, -9223372036854775807L, -9223372036854775807L);
                if (!te3Var4.p()) {
                    te3Var4.w = se3Var;
                    break;
                } else {
                    te3Var4.v = se3Var;
                    break;
                }
            case 10:
                ((te3) r50Var).z(((Integer) obj).intValue());
                break;
            case 11:
                this.s0 = (zc4) obj;
                break;
            case 12:
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                te3 te3Var5 = (te3) r50Var;
                te3Var5.W = audioDeviceInfo;
                e60 e60Var = te3Var5.t;
                if (e60Var != null) {
                    e60Var.a.setPreferredDevice(audioDeviceInfo);
                    break;
                }
                break;
        }
    }

    @Override // qi0
    public final long g(long j, long j2) {
        te3 te3Var = (te3) this.O;
        boolean z = te3Var.n() && this.p0 != -9223372036854775807L;
        if (this.m0) {
            long g = te3Var.g();
            if (this.l0 && z && g != -9223372036854775807L) {
                return Math.max(10000L, (long) ((Math.min(g, this.p0 - j) / (j() != null ? j().a : 1.0f)) / 2.0f));
            }
        } else if (z || this.g0) {
            return 1000000L;
        }
        return 10000L;
    }

    @Override // xy6
    public final bv8 j() {
        return ((te3) this.O).x;
    }

    @Override // qi0
    public final boolean l() {
        if (!this.g0) {
            return false;
        }
        te3 te3Var = (te3) this.O;
        if (te3Var.p()) {
            return te3Var.O && !te3Var.n();
        }
        return true;
    }

    @Override // qi0
    public final boolean m() {
        if (((te3) this.O).n()) {
            this.q0 = -9223372036854775807L;
            this.r0 = true;
            return true;
        }
        if (!this.r0 || !this.m0 || !n() || k()) {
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

    @Override // qi0
    public final void o() {
        yk2 yk2Var = this.N;
        this.R = null;
        this.c0 = true;
        Q(-9223372036854775807L);
        this.k0 = false;
        this.l0 = false;
        this.p0 = -9223372036854775807L;
        try {
            xv2.D(this.Z, null);
            this.Z = null;
            P();
            ((te3) this.O).w();
        } finally {
            yk2Var.o(this.Q);
        }
    }

    @Override // xy6
    public final long p() {
        if (this.n == 2) {
            R();
        }
        return this.d0;
    }

    @Override // qi0
    public final void q(boolean z, boolean z2) {
        ud3 ud3Var = new ud3();
        this.Q = ud3Var;
        yk2 yk2Var = this.N;
        Handler handler = (Handler) yk2Var.b;
        byte b = 1;
        if (handler != null) {
            handler.post(new d50(yk2Var, ud3Var, b));
        }
        oq9 oq9Var = this.d;
        oq9Var.getClass();
        boolean z3 = oq9Var.b;
        r50 r50Var = this.O;
        if (z3) {
            te3 te3Var = (te3) r50Var;
            nif.q(te3Var.S);
            if (!te3Var.Y) {
                te3Var.Y = true;
                te3Var.v();
            }
        } else {
            te3 te3Var2 = (te3) r50Var;
            if (te3Var2.Y) {
                te3Var2.Y = false;
                te3Var2.v();
            }
        }
        wv8 wv8Var = this.f;
        wv8Var.getClass();
        te3 te3Var3 = (te3) r50Var;
        te3Var3.m = wv8Var;
        dzb dzbVar = this.h;
        dzbVar.getClass();
        ((g60) te3Var3.r).f = dzbVar;
        te3Var3.n = new y2a((Object) this, (byte) 28);
    }

    @Override // xy6
    public final boolean r() {
        boolean z = this.k0;
        this.k0 = false;
        return z;
    }

    @Override // qi0
    public final void s(long j, boolean z, boolean z2) {
        ((te3) this.O).f();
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

    @Override // qi0
    public final void w() {
        ((te3) this.O).r();
        this.m0 = true;
    }

    @Override // qi0
    public final void x() {
        R();
        ((te3) this.O).q();
        this.m0 = false;
        this.l0 = false;
        this.q0 = -9223372036854775807L;
        this.r0 = false;
    }

    @Override // qi0
    public final void y(ew4[] ew4VarArr, long j, long j2, sb7 sb7Var) {
        this.U = false;
        if (this.h0 == -9223372036854775807L) {
            Q(j2);
            return;
        }
        int i = this.j0;
        long[] jArr = this.i0;
        if (i == jArr.length) {
            v0e.g("DecoderAudioRenderer", "Too many stream changes, so dropping offset: " + jArr[this.j0 - 1]);
        } else {
            this.j0 = i + 1;
        }
        jArr[this.j0 - 1] = j2;
    }

    @Override // qi0
    public final xy6 h() {
        return this;
    }
}
