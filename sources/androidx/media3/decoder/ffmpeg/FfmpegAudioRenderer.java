package androidx.media3.decoder.ffmpeg;

import android.media.AudioDeviceInfo;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class FfmpegAudioRenderer extends oi0 implements mq6, ca3 {
    public final e17 N;
    public final v50 O;
    public final ia3 P;
    public fa3 Q;
    public qq4 R;
    public int S;
    public int T;
    public boolean U;
    public FfmpegAudioDecoder V;
    public ia3 W;
    public SimpleDecoderOutputBuffer X;
    public jt3 Y;
    public jt3 Z;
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
    public i84 s0;
    public f60 t0;

    public FfmpegAudioRenderer(Handler handler, l50 l50Var, v50 v50Var) {
        super(1);
        this.N = new e17(handler, l50Var);
        this.O = v50Var;
        this.P = new ia3(0, 0);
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

    @Override // oi0
    public final void B(long j, long j2) {
        if (this.g0) {
            try {
                ((db3) this.O).t();
                this.p0 = this.o0;
                return;
            } catch (u50 e) {
                throw e(e, e.c, e.b, 5002);
            }
        }
        byte b = 0;
        if (this.R == null) {
            oj3 oj3Var = this.c;
            oj3Var.j();
            this.P.clear();
            int A = A(oj3Var, this.P, 2);
            if (A != -5) {
                if (A == -4) {
                    a7i.q(this.P.isEndOfStream());
                    this.f0 = true;
                    try {
                        this.g0 = true;
                        ((db3) this.O).t();
                        this.p0 = this.o0;
                        return;
                    } catch (u50 e2) {
                        throw e(e2, null, false, 5002);
                    }
                }
                return;
            }
            O(oj3Var);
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
            } catch (ga3 e3) {
                log.e("DecoderAudioRenderer", "Audio codec error", e3);
                e17 e17Var = this.N;
                Handler handler = (Handler) e17Var.b;
                if (handler != null) {
                    handler.post(new g50(e17Var, e3, b));
                }
                throw e(e3, this.R, false, 4003);
            } catch (q50 e4) {
                throw e(e4, e4.a, false, 5001);
            } catch (r50 e5) {
                throw e(e5, e5.b, e5.a, 5001);
            } catch (u50 e6) {
                throw e(e6, e6.c, e6.b, 5002);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
    
        if (((db3) r6).j(pjf.I(4, r2, r1)) != 0) goto L15;
     */
    @Override // oi0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int G(qq4 qq4Var) {
        int i;
        String str = qq4Var.t;
        int i2 = qq4Var.P;
        int i3 = qq4Var.N;
        if (!rj7.i(str)) {
            return dd8.b(0, 0, 0, 0);
        }
        String str2 = qq4Var.t;
        str2.getClass();
        String str3 = FfmpegLibrary.a;
        if (rj7.i(str2)) {
            if (FfmpegLibrary.d(str2)) {
                qq4 I = pjf.I(2, i3, i2);
                v50 v50Var = this.O;
                i = 4;
                if (((db3) v50Var).j(I) == 0) {
                }
                if (qq4Var.X != 0) {
                    i = 2;
                }
            }
            i = 1;
        } else {
            i = 0;
        }
        return i <= 2 ? dd8.b(i, 0, 0, 0) : i | ws7.x2;
    }

    @Override // oi0
    public final int H() {
        return 8;
    }

    public final da3 K(qq4 qq4Var) {
        Trace.beginSection("createFfmpegAudioDecoder");
        int i = qq4Var.u;
        int i2 = qq4Var.P;
        int i3 = qq4Var.N;
        if (i == -1) {
            i = 5760;
        }
        qq4 I = pjf.I(2, i3, i2);
        v50 v50Var = this.O;
        boolean z = true;
        if (((db3) v50Var).j(I) != 0) {
            z = ((db3) v50Var).j(pjf.I(4, i3, i2)) != 2 ? false : true ^ "audio/ac3".equals(qq4Var.t);
        }
        FfmpegAudioDecoder ffmpegAudioDecoder = new FfmpegAudioDecoder(i, qq4Var, z);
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
                ((db3) this.O).G = true;
            }
            if (simpleDecoderOutputBuffer.isFirstSample()) {
                long[] jArr = this.i0;
                ((db3) this.O).G = true;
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
                ((db3) this.O).t();
                this.p0 = this.o0;
                return false;
            } catch (u50 e) {
                throw e(e, e.c, e.b, 5002);
            }
        }
        this.p0 = -9223372036854775807L;
        if (this.c0) {
            FfmpegAudioDecoder ffmpegAudioDecoder = this.V;
            ffmpegAudioDecoder.getClass();
            pq4 pq4Var = new pq4();
            pq4Var.s = rj7.n("audio/raw");
            pq4Var.M = ffmpegAudioDecoder.x;
            pq4Var.O = ffmpegAudioDecoder.y;
            pq4Var.P = ffmpegAudioDecoder.t;
            pq4 a = new qq4(pq4Var).a();
            a.Q = this.S;
            a.R = this.T;
            qq4 qq4Var = this.R;
            a.l = qq4Var.m;
            a.a = qq4Var.a;
            a.b = qq4Var.b;
            a.c = vr5.q(qq4Var.c);
            qq4 qq4Var2 = this.R;
            a.d = qq4Var2.d;
            a.e = qq4Var2.e;
            a.f = qq4Var2.f;
            qq4 qq4Var3 = new qq4(a);
            v50 v50Var = this.O;
            sca scaVar = new sca(qq4Var3);
            scaVar.c = null;
            scaVar.d = this.J;
            scaVar.e = this.K;
            ((db3) v50Var).c(scaVar.e());
            this.c0 = false;
        }
        v50 v50Var2 = this.O;
        SimpleDecoderOutputBuffer simpleDecoderOutputBuffer2 = this.X;
        if (!((db3) v50Var2).m(simpleDecoderOutputBuffer2.timeUs, 1, simpleDecoderOutputBuffer2.b)) {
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
            ia3 ia3Var = this.W;
            if (ia3Var == null) {
                ia3Var = (ia3) ffmpegAudioDecoder.d();
                this.W = ia3Var;
            }
            if (this.a0 == 1) {
                ia3Var.setFlags(4);
                FfmpegAudioDecoder ffmpegAudioDecoder2 = this.V;
                ia3 ia3Var2 = this.W;
                ffmpegAudioDecoder2.getClass();
                ffmpegAudioDecoder2.e(ia3Var2);
                this.W = null;
                this.a0 = (byte) 2;
                return false;
            }
            oj3 oj3Var = this.c;
            oj3Var.j();
            int A = A(oj3Var, this.W, 0);
            if (A == -5) {
                O(oj3Var);
                return true;
            }
            if (A == -4) {
                if (this.W.isEndOfStream()) {
                    this.f0 = true;
                    this.o0 = this.n0;
                    FfmpegAudioDecoder ffmpegAudioDecoder3 = this.V;
                    ia3 ia3Var3 = this.W;
                    ffmpegAudioDecoder3.getClass();
                    ffmpegAudioDecoder3.e(ia3Var3);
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
                ia3 ia3Var4 = this.W;
                ia3Var4.a = this.R;
                FfmpegAudioDecoder ffmpegAudioDecoder4 = this.V;
                ffmpegAudioDecoder4.getClass();
                ffmpegAudioDecoder4.e(ia3Var4);
                this.b0 = true;
                this.Q.c++;
                this.W = null;
                return true;
            }
            if (A != -3) {
                une.a();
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
        e17 e17Var = this.N;
        if (this.V == null) {
            jt3 jt3Var = this.Z;
            os2.D(this.Y, jt3Var);
            this.Y = jt3Var;
            if (jt3Var != null && jt3Var.h() == null && this.Y.g() == null) {
                return;
            }
            byte b = 0;
            try {
                if (this.t0 == null) {
                    this.t0 = new f60(new Handler(Looper.myLooper()), (byte) 0);
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                Trace.beginSection("createAudioDecoder");
                da3 K = K(this.R);
                this.V = (FfmpegAudioDecoder) K;
                ((epa) K).a(this.x);
                this.V.p(this, this.t0);
                Trace.endSection();
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                String name = this.V.getName();
                long j = elapsedRealtime2 - elapsedRealtime;
                Handler handler = (Handler) e17Var.b;
                if (handler != null) {
                    handler.post(new k50((Object) e17Var, (Object) name, elapsedRealtime2, j, (byte) 0));
                }
                this.Q.a++;
            } catch (ga3 e) {
                log.e("DecoderAudioRenderer", "Audio codec error", e);
                Handler handler2 = (Handler) e17Var.b;
                if (handler2 != null) {
                    handler2.post(new g50(e17Var, e, b));
                }
                throw e(e, this.R, false, 4001);
            } catch (OutOfMemoryError e2) {
                throw e(e2, this.R, false, 4001);
            }
        }
    }

    public final void O(oj3 oj3Var) {
        qq4 qq4Var = (qq4) oj3Var.c;
        qq4Var.getClass();
        jt3 jt3Var = (jt3) oj3Var.b;
        os2.D(this.Z, jt3Var);
        this.Z = jt3Var;
        qq4 qq4Var2 = this.R;
        this.R = qq4Var;
        this.S = qq4Var.R;
        this.T = qq4Var.S;
        FfmpegAudioDecoder ffmpegAudioDecoder = this.V;
        e17 e17Var = this.N;
        if (ffmpegAudioDecoder == null) {
            N();
            qq4 qq4Var3 = this.R;
            Handler handler = (Handler) e17Var.b;
            if (handler != null) {
                handler.post(new ft6(e17Var, qq4Var3, (Object) null, (byte) 13));
                return;
            }
            return;
        }
        ma3 ma3Var = jt3Var != this.Y ? new ma3(ffmpegAudioDecoder.getName(), qq4Var2, qq4Var, 0, 128) : new ma3(ffmpegAudioDecoder.getName(), qq4Var2, qq4Var, 0, 1);
        if (ma3Var.d == 0) {
            if (this.b0) {
                this.a0 = (byte) 1;
            } else {
                P();
                N();
                this.c0 = true;
            }
        }
        qq4 qq4Var4 = this.R;
        Handler handler2 = (Handler) e17Var.b;
        if (handler2 != null) {
            handler2.post(new ft6(e17Var, qq4Var4, ma3Var, (byte) 13));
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
            e17 e17Var = this.N;
            Handler handler = (Handler) e17Var.b;
            if (handler != null) {
                handler.post(new e20(e17Var, name, (byte) 3));
            }
            this.V = null;
        }
        os2.D(this.Y, null);
        this.Y = null;
    }

    public final void Q(long j) {
        this.h0 = j;
        if (j != -9223372036854775807L) {
            ((db3) this.O).J = j;
        }
    }

    public final void R() {
        l();
        long h = ((db3) this.O).h();
        if (h != Long.MIN_VALUE) {
            if (!this.e0) {
                h = Math.max(this.d0, h);
            }
            this.d0 = h;
            this.e0 = false;
        }
    }

    @Override // ca3
    public final void a() {
        i84 i84Var = this.s0;
        if (i84Var != null) {
            i84Var.a();
        }
    }

    @Override // mq6
    public final void b(xk8 xk8Var) {
        ((db3) this.O).C(xk8Var);
    }

    @Override // ca3
    public final void c() {
        i84 i84Var = this.s0;
        if (i84Var != null) {
            i84Var.a();
        }
    }

    @Override // oi0, vl8
    public final void d(int i, Object obj) {
        v50 v50Var = this.O;
        if (i == 2) {
            float floatValue = ((Float) obj).floatValue();
            db3 db3Var = (db3) v50Var;
            if (db3Var.K != floatValue) {
                db3Var.K = floatValue;
                if (db3Var.p()) {
                    db3Var.t.a.setVolume(db3Var.K);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            i10 i10Var = (i10) obj;
            db3 db3Var2 = (db3) v50Var;
            if (db3Var2.u.equals(i10Var)) {
                return;
            }
            db3Var2.u = i10Var;
            if (db3Var2.Y) {
                return;
            }
            db3Var2.v();
            return;
        }
        if (i == 6) {
            ((db3) v50Var).A((sc0) obj);
            return;
        }
        if (i == 19) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            db3 db3Var3 = (db3) v50Var;
            db3Var3.getClass();
            if (intValue == 0 || intValue == -1) {
                intValue = -1;
            }
            if (db3Var3.X != intValue) {
                db3Var3.X = intValue;
                db3Var3.v();
                return;
            }
            return;
        }
        if (i == 20) {
            obj.getClass();
            ((db3) v50Var).y((p20) obj);
            return;
        }
        switch (i) {
            case 9:
                db3 db3Var4 = (db3) v50Var;
                db3Var4.y = ((Boolean) obj).booleanValue();
                cb3 cb3Var = new cb3(db3Var4.E() ? xk8.d : db3Var4.x, -9223372036854775807L, -9223372036854775807L);
                if (!db3Var4.p()) {
                    db3Var4.w = cb3Var;
                    break;
                } else {
                    db3Var4.v = cb3Var;
                    break;
                }
            case 10:
                ((db3) v50Var).z(((Integer) obj).intValue());
                break;
            case 11:
                this.s0 = (i84) obj;
                break;
            case 12:
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                db3 db3Var5 = (db3) v50Var;
                db3Var5.W = audioDeviceInfo;
                i60 i60Var = db3Var5.t;
                if (i60Var != null) {
                    i60Var.a.setPreferredDevice(audioDeviceInfo);
                    break;
                }
                break;
        }
    }

    @Override // oi0
    public final long g(long j, long j2) {
        db3 db3Var = (db3) this.O;
        boolean z = db3Var.n() && this.p0 != -9223372036854775807L;
        if (this.m0) {
            long g = db3Var.g();
            if (this.l0 && z && g != -9223372036854775807L) {
                return Math.max(10000L, (long) ((Math.min(g, this.p0 - j) / (j() != null ? j().a : 1.0f)) / 2.0f));
            }
        } else if (z || this.g0) {
            return 1000000L;
        }
        return 10000L;
    }

    @Override // mq6
    public final xk8 j() {
        return ((db3) this.O).x;
    }

    @Override // oi0
    public final boolean l() {
        if (!this.g0) {
            return false;
        }
        db3 db3Var = (db3) this.O;
        if (db3Var.p()) {
            return db3Var.O && !db3Var.n();
        }
        return true;
    }

    @Override // oi0
    public final boolean m() {
        if (((db3) this.O).n()) {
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

    @Override // oi0
    public final void o() {
        e17 e17Var = this.N;
        this.R = null;
        this.c0 = true;
        Q(-9223372036854775807L);
        this.k0 = false;
        this.l0 = false;
        this.p0 = -9223372036854775807L;
        try {
            os2.D(this.Z, null);
            this.Z = null;
            P();
            ((db3) this.O).w();
        } finally {
            e17Var.e(this.Q);
        }
    }

    @Override // oi0
    public final void p(boolean z, boolean z2) {
        fa3 fa3Var = new fa3();
        this.Q = fa3Var;
        e17 e17Var = this.N;
        Handler handler = (Handler) e17Var.b;
        byte b = 1;
        if (handler != null) {
            handler.post(new h50(e17Var, fa3Var, b));
        }
        df9 df9Var = this.d;
        df9Var.getClass();
        boolean z3 = df9Var.b;
        v50 v50Var = this.O;
        if (z3) {
            db3 db3Var = (db3) v50Var;
            a7i.q(db3Var.S);
            if (!db3Var.Y) {
                db3Var.Y = true;
                db3Var.v();
            }
        } else {
            db3 db3Var2 = (db3) v50Var;
            if (db3Var2.Y) {
                db3Var2.Y = false;
                db3Var2.v();
            }
        }
        sl8 sl8Var = this.f;
        sl8Var.getClass();
        db3 db3Var3 = (db3) v50Var;
        db3Var3.m = sl8Var;
        xjb xjbVar = this.h;
        xjbVar.getClass();
        ((k60) db3Var3.r).f = xjbVar;
        db3Var3.n = new dig(this);
    }

    @Override // mq6
    public final long q() {
        if (this.n == 2) {
            R();
        }
        return this.d0;
    }

    @Override // oi0
    public final void r(long j, boolean z, boolean z2) {
        ((db3) this.O).f();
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

    @Override // mq6
    public final boolean s() {
        boolean z = this.k0;
        this.k0 = false;
        return z;
    }

    @Override // oi0
    public final void w() {
        ((db3) this.O).r();
        this.m0 = true;
    }

    @Override // oi0
    public final void x() {
        R();
        ((db3) this.O).q();
        this.m0 = false;
        this.l0 = false;
        this.q0 = -9223372036854775807L;
        this.r0 = false;
    }

    @Override // oi0
    public final void y(qq4[] qq4VarArr, long j, long j2, k37 k37Var) {
        this.U = false;
        if (this.h0 == -9223372036854775807L) {
            Q(j2);
            return;
        }
        int i = this.j0;
        long[] jArr = this.i0;
        if (i == jArr.length) {
            log.g("DecoderAudioRenderer", "Too many stream changes, so dropping offset: " + jArr[this.j0 - 1]);
        } else {
            this.j0 = i + 1;
        }
        jArr[this.j0 - 1] = j2;
    }

    @Override // oi0
    public final mq6 h() {
        return this;
    }
}
