package androidx.media3.decoder.ffmpeg;

import android.media.AudioDeviceInfo;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class FfmpegAudioRenderer extends ui0 implements ct6, qb3 {
    public final v37 N;
    public final a60 O;
    public final wb3 P;
    public tb3 Q;
    public dt4 R;
    public int S;
    public int T;
    public boolean U;
    public FfmpegAudioDecoder V;
    public wb3 W;
    public SimpleDecoderOutputBuffer X;
    public yu3 Y;
    public yu3 Z;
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
    public ia4 s0;
    public k60 t0;

    public FfmpegAudioRenderer(Handler handler, q50 q50Var, a60 a60Var) {
        super(1);
        this.N = new v37(handler, q50Var);
        this.O = a60Var;
        this.P = new wb3(0, 0);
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

    @Override // ui0
    public final void B(long j, long j2) {
        if (this.g0) {
            try {
                ((rc3) this.O).t();
                this.p0 = this.o0;
                return;
            } catch (z50 e) {
                throw e(e, e.c, e.b, 5002);
            }
        }
        byte b = 0;
        if (this.R == null) {
            dy3 dy3Var = this.c;
            dy3Var.b();
            this.P.clear();
            int A = A(dy3Var, this.P, 2);
            if (A != -5) {
                if (A == -4) {
                    evh.q(this.P.isEndOfStream());
                    this.f0 = true;
                    try {
                        this.g0 = true;
                        ((rc3) this.O).t();
                        this.p0 = this.o0;
                        return;
                    } catch (z50 e2) {
                        throw e(e2, null, false, 5002);
                    }
                }
                return;
            }
            O(dy3Var);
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
            } catch (ub3 e3) {
                cdg.e("DecoderAudioRenderer", "Audio codec error", e3);
                v37 v37Var = this.N;
                Handler handler = (Handler) v37Var.b;
                if (handler != null) {
                    handler.post(new l50(v37Var, e3, b));
                }
                throw e(e3, this.R, false, 4003);
            } catch (v50 e4) {
                throw e(e4, e4.a, false, 5001);
            } catch (w50 e5) {
                throw e(e5, e5.b, e5.a, 5001);
            } catch (z50 e6) {
                throw e(e6, e6.c, e6.b, 5002);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
    
        if (((rc3) r6).j(t7f.I(4, r2, r1)) != 0) goto L15;
     */
    @Override // ui0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int G(dt4 dt4Var) {
        int i;
        String str = dt4Var.t;
        int i2 = dt4Var.P;
        int i3 = dt4Var.N;
        if (!sm7.i(str)) {
            return g59.b(0, 0, 0, 0);
        }
        String str2 = dt4Var.t;
        str2.getClass();
        String str3 = FfmpegLibrary.a;
        if (sm7.i(str2)) {
            if (FfmpegLibrary.d(str2)) {
                dt4 I = t7f.I(2, i3, i2);
                a60 a60Var = this.O;
                i = 4;
                if (((rc3) a60Var).j(I) == 0) {
                }
                if (dt4Var.X != 0) {
                    i = 2;
                }
            }
            i = 1;
        } else {
            i = 0;
        }
        return i <= 2 ? g59.b(i, 0, 0, 0) : i | yv7.x2;
    }

    @Override // ui0
    public final int H() {
        return 8;
    }

    public final rb3 K(dt4 dt4Var) {
        Trace.beginSection("createFfmpegAudioDecoder");
        int i = dt4Var.u;
        int i2 = dt4Var.P;
        int i3 = dt4Var.N;
        if (i == -1) {
            i = 5760;
        }
        dt4 I = t7f.I(2, i3, i2);
        a60 a60Var = this.O;
        boolean z = true;
        if (((rc3) a60Var).j(I) != 0) {
            z = ((rc3) a60Var).j(t7f.I(4, i3, i2)) != 2 ? false : true ^ "audio/ac3".equals(dt4Var.t);
        }
        FfmpegAudioDecoder ffmpegAudioDecoder = new FfmpegAudioDecoder(i, dt4Var, z);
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
                ((rc3) this.O).G = true;
            }
            if (simpleDecoderOutputBuffer.isFirstSample()) {
                long[] jArr = this.i0;
                ((rc3) this.O).G = true;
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
                ((rc3) this.O).t();
                this.p0 = this.o0;
                return false;
            } catch (z50 e) {
                throw e(e, e.c, e.b, 5002);
            }
        }
        this.p0 = -9223372036854775807L;
        if (this.c0) {
            FfmpegAudioDecoder ffmpegAudioDecoder = this.V;
            ffmpegAudioDecoder.getClass();
            ct4 ct4Var = new ct4();
            ct4Var.s = sm7.n("audio/raw");
            ct4Var.M = ffmpegAudioDecoder.x;
            ct4Var.O = ffmpegAudioDecoder.y;
            ct4Var.P = ffmpegAudioDecoder.t;
            ct4 a = new dt4(ct4Var).a();
            a.Q = this.S;
            a.R = this.T;
            dt4 dt4Var = this.R;
            a.l = dt4Var.m;
            a.a = dt4Var.a;
            a.b = dt4Var.b;
            a.c = dv5.q(dt4Var.c);
            dt4 dt4Var2 = this.R;
            a.d = dt4Var2.d;
            a.e = dt4Var2.e;
            a.f = dt4Var2.f;
            dt4 dt4Var3 = new dt4(a);
            a60 a60Var = this.O;
            fha fhaVar = new fha(dt4Var3);
            fhaVar.c = null;
            fhaVar.d = this.J;
            fhaVar.e = this.K;
            ((rc3) a60Var).c(fhaVar.g());
            this.c0 = false;
        }
        a60 a60Var2 = this.O;
        SimpleDecoderOutputBuffer simpleDecoderOutputBuffer2 = this.X;
        if (!((rc3) a60Var2).m(simpleDecoderOutputBuffer2.timeUs, 1, simpleDecoderOutputBuffer2.b)) {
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
            wb3 wb3Var = this.W;
            if (wb3Var == null) {
                wb3Var = (wb3) ffmpegAudioDecoder.d();
                this.W = wb3Var;
            }
            if (this.a0 == 1) {
                wb3Var.setFlags(4);
                FfmpegAudioDecoder ffmpegAudioDecoder2 = this.V;
                wb3 wb3Var2 = this.W;
                ffmpegAudioDecoder2.getClass();
                ffmpegAudioDecoder2.e(wb3Var2);
                this.W = null;
                this.a0 = (byte) 2;
                return false;
            }
            dy3 dy3Var = this.c;
            dy3Var.b();
            int A = A(dy3Var, this.W, 0);
            if (A == -5) {
                O(dy3Var);
                return true;
            }
            if (A == -4) {
                if (this.W.isEndOfStream()) {
                    this.f0 = true;
                    this.o0 = this.n0;
                    FfmpegAudioDecoder ffmpegAudioDecoder3 = this.V;
                    wb3 wb3Var3 = this.W;
                    ffmpegAudioDecoder3.getClass();
                    ffmpegAudioDecoder3.e(wb3Var3);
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
                this.W.c();
                wb3 wb3Var4 = this.W;
                wb3Var4.a = this.R;
                FfmpegAudioDecoder ffmpegAudioDecoder4 = this.V;
                ffmpegAudioDecoder4.getClass();
                ffmpegAudioDecoder4.e(wb3Var4);
                this.b0 = true;
                this.Q.c++;
                this.W = null;
                return true;
            }
            if (A != -3) {
                vce.a();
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
        v37 v37Var = this.N;
        if (this.V == null) {
            yu3 yu3Var = this.Z;
            du2.D(this.Y, yu3Var);
            this.Y = yu3Var;
            if (yu3Var != null && yu3Var.h() == null && this.Y.g() == null) {
                return;
            }
            byte b = 0;
            try {
                if (this.t0 == null) {
                    this.t0 = new k60(new Handler(Looper.myLooper()), (byte) 0);
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                Trace.beginSection("createAudioDecoder");
                rb3 K = K(this.R);
                this.V = (FfmpegAudioDecoder) K;
                ((bua) K).a(this.x);
                this.V.p(this, this.t0);
                Trace.endSection();
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                String name = this.V.getName();
                long j = elapsedRealtime2 - elapsedRealtime;
                Handler handler = (Handler) v37Var.b;
                if (handler != null) {
                    handler.post(new p50((Object) v37Var, (Object) name, elapsedRealtime2, j, (byte) 0));
                }
                this.Q.a++;
            } catch (OutOfMemoryError e) {
                throw e(e, this.R, false, 4001);
            } catch (ub3 e2) {
                cdg.e("DecoderAudioRenderer", "Audio codec error", e2);
                Handler handler2 = (Handler) v37Var.b;
                if (handler2 != null) {
                    handler2.post(new l50(v37Var, e2, b));
                }
                throw e(e2, this.R, false, 4001);
            }
        }
    }

    public final void O(dy3 dy3Var) {
        dt4 dt4Var = (dt4) dy3Var.c;
        dt4Var.getClass();
        yu3 yu3Var = (yu3) dy3Var.b;
        du2.D(this.Z, yu3Var);
        this.Z = yu3Var;
        dt4 dt4Var2 = this.R;
        this.R = dt4Var;
        this.S = dt4Var.R;
        this.T = dt4Var.S;
        FfmpegAudioDecoder ffmpegAudioDecoder = this.V;
        v37 v37Var = this.N;
        if (ffmpegAudioDecoder == null) {
            N();
            dt4 dt4Var3 = this.R;
            Handler handler = (Handler) v37Var.b;
            if (handler != null) {
                handler.post(new jy6(v37Var, dt4Var3, (Object) null, (byte) 12));
                return;
            }
            return;
        }
        ac3 ac3Var = yu3Var != this.Y ? new ac3(ffmpegAudioDecoder.getName(), dt4Var2, dt4Var, 0, 128) : new ac3(ffmpegAudioDecoder.getName(), dt4Var2, dt4Var, 0, 1);
        if (ac3Var.d == 0) {
            if (this.b0) {
                this.a0 = (byte) 1;
            } else {
                P();
                N();
                this.c0 = true;
            }
        }
        dt4 dt4Var4 = this.R;
        Handler handler2 = (Handler) v37Var.b;
        if (handler2 != null) {
            handler2.post(new jy6(v37Var, dt4Var4, ac3Var, (byte) 12));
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
            v37 v37Var = this.N;
            Handler handler = (Handler) v37Var.b;
            if (handler != null) {
                handler.post(new j20(v37Var, name, (byte) 3));
            }
            this.V = null;
        }
        du2.D(this.Y, null);
        this.Y = null;
    }

    public final void Q(long j) {
        this.h0 = j;
        if (j != -9223372036854775807L) {
            ((rc3) this.O).J = j;
        }
    }

    public final void R() {
        l();
        long h = ((rc3) this.O).h();
        if (h != Long.MIN_VALUE) {
            if (!this.e0) {
                h = Math.max(this.d0, h);
            }
            this.d0 = h;
            this.e0 = false;
        }
    }

    @Override // qb3
    public final void a() {
        ia4 ia4Var = this.s0;
        if (ia4Var != null) {
            ia4Var.a();
        }
    }

    @Override // qb3
    public final void b() {
        ia4 ia4Var = this.s0;
        if (ia4Var != null) {
            ia4Var.a();
        }
    }

    @Override // ct6
    public final void c(zn8 zn8Var) {
        ((rc3) this.O).C(zn8Var);
    }

    @Override // ui0, xo8
    public final void d(int i, Object obj) {
        a60 a60Var = this.O;
        if (i == 2) {
            float floatValue = ((Float) obj).floatValue();
            rc3 rc3Var = (rc3) a60Var;
            if (rc3Var.K != floatValue) {
                rc3Var.K = floatValue;
                if (rc3Var.p()) {
                    rc3Var.t.a.setVolume(rc3Var.K);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            n10 n10Var = (n10) obj;
            rc3 rc3Var2 = (rc3) a60Var;
            if (rc3Var2.u.equals(n10Var)) {
                return;
            }
            rc3Var2.u = n10Var;
            if (rc3Var2.Y) {
                return;
            }
            rc3Var2.v();
            return;
        }
        if (i == 6) {
            ((rc3) a60Var).A((xc0) obj);
            return;
        }
        if (i == 19) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            rc3 rc3Var3 = (rc3) a60Var;
            rc3Var3.getClass();
            if (intValue == 0 || intValue == -1) {
                intValue = -1;
            }
            if (rc3Var3.X != intValue) {
                rc3Var3.X = intValue;
                rc3Var3.v();
                return;
            }
            return;
        }
        if (i == 20) {
            obj.getClass();
            ((rc3) a60Var).y((u20) obj);
            return;
        }
        switch (i) {
            case 9:
                rc3 rc3Var4 = (rc3) a60Var;
                rc3Var4.y = ((Boolean) obj).booleanValue();
                qc3 qc3Var = new qc3(rc3Var4.E() ? zn8.d : rc3Var4.x, -9223372036854775807L, -9223372036854775807L);
                if (!rc3Var4.p()) {
                    rc3Var4.w = qc3Var;
                    break;
                } else {
                    rc3Var4.v = qc3Var;
                    break;
                }
            case 10:
                ((rc3) a60Var).z(((Integer) obj).intValue());
                break;
            case 11:
                this.s0 = (ia4) obj;
                break;
            case 12:
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                rc3 rc3Var5 = (rc3) a60Var;
                rc3Var5.W = audioDeviceInfo;
                n60 n60Var = rc3Var5.t;
                if (n60Var != null) {
                    n60Var.a.setPreferredDevice(audioDeviceInfo);
                    break;
                }
                break;
        }
    }

    @Override // ui0
    public final long g(long j, long j2) {
        rc3 rc3Var = (rc3) this.O;
        boolean z = rc3Var.n() && this.p0 != -9223372036854775807L;
        if (this.m0) {
            long g = rc3Var.g();
            if (this.l0 && z && g != -9223372036854775807L) {
                return Math.max(10000L, (long) ((Math.min(g, this.p0 - j) / (j() != null ? j().a : 1.0f)) / 2.0f));
            }
        } else if (z || this.g0) {
            return 1000000L;
        }
        return 10000L;
    }

    @Override // ct6
    public final zn8 j() {
        return ((rc3) this.O).x;
    }

    @Override // ui0
    public final boolean l() {
        if (!this.g0) {
            return false;
        }
        rc3 rc3Var = (rc3) this.O;
        if (rc3Var.p()) {
            return rc3Var.O && !rc3Var.n();
        }
        return true;
    }

    @Override // ui0
    public final boolean m() {
        if (((rc3) this.O).n()) {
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

    @Override // ct6
    public final long o() {
        if (this.n == 2) {
            R();
        }
        return this.d0;
    }

    @Override // ui0
    public final void p() {
        v37 v37Var = this.N;
        this.R = null;
        this.c0 = true;
        Q(-9223372036854775807L);
        this.k0 = false;
        this.l0 = false;
        this.p0 = -9223372036854775807L;
        try {
            du2.D(this.Z, null);
            this.Z = null;
            P();
            ((rc3) this.O).w();
        } finally {
            v37Var.u(this.Q);
        }
    }

    @Override // ui0
    public final void q(boolean z, boolean z2) {
        tb3 tb3Var = new tb3();
        this.Q = tb3Var;
        v37 v37Var = this.N;
        Handler handler = (Handler) v37Var.b;
        byte b = 1;
        if (handler != null) {
            handler.post(new m50(v37Var, tb3Var, b));
        }
        vi9 vi9Var = this.d;
        vi9Var.getClass();
        boolean z3 = vi9Var.b;
        a60 a60Var = this.O;
        if (z3) {
            rc3 rc3Var = (rc3) a60Var;
            evh.q(rc3Var.S);
            if (!rc3Var.Y) {
                rc3Var.Y = true;
                rc3Var.v();
            }
        } else {
            rc3 rc3Var2 = (rc3) a60Var;
            if (rc3Var2.Y) {
                rc3Var2.Y = false;
                rc3Var2.v();
            }
        }
        uo8 uo8Var = this.f;
        uo8Var.getClass();
        rc3 rc3Var3 = (rc3) a60Var;
        rc3Var3.m = uo8Var;
        apb apbVar = this.h;
        apbVar.getClass();
        ((p60) rc3Var3.r).f = apbVar;
        rc3Var3.n = new yu9(this, (byte) 28);
    }

    @Override // ui0
    public final void r(long j, boolean z, boolean z2) {
        ((rc3) this.O).f();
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

    @Override // ct6
    public final boolean s() {
        boolean z = this.k0;
        this.k0 = false;
        return z;
    }

    @Override // ui0
    public final void w() {
        ((rc3) this.O).r();
        this.m0 = true;
    }

    @Override // ui0
    public final void x() {
        R();
        ((rc3) this.O).q();
        this.m0 = false;
        this.l0 = false;
        this.q0 = -9223372036854775807L;
        this.r0 = false;
    }

    @Override // ui0
    public final void y(dt4[] dt4VarArr, long j, long j2, a67 a67Var) {
        this.U = false;
        if (this.h0 == -9223372036854775807L) {
            Q(j2);
            return;
        }
        int i = this.j0;
        long[] jArr = this.i0;
        if (i == jArr.length) {
            cdg.g("DecoderAudioRenderer", "Too many stream changes, so dropping offset: " + jArr[this.j0 - 1]);
        } else {
            this.j0 = i + 1;
        }
        jArr[this.j0 - 1] = j2;
    }

    @Override // ui0
    public final ct6 h() {
        return this;
    }
}
