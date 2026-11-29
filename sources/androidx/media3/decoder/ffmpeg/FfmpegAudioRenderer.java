package androidx.media3.decoder.ffmpeg;

import android.media.AudioDeviceInfo;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class FfmpegAudioRenderer extends vh0 implements fo6, ua3 {
    public final nz6 K;
    public final x40 L;
    public final ab3 M;
    public xa3 N;
    public np4 O;
    public int P;
    public int Q;
    public boolean R;
    public FfmpegAudioDecoder S;
    public ab3 T;
    public SimpleDecoderOutputBuffer U;
    public rs3 V;
    public rs3 W;
    public byte X;
    public boolean Y;
    public boolean Z;
    public long a0;
    public boolean b0;
    public boolean c0;
    public boolean d0;
    public long e0;
    public final long[] f0;
    public int g0;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public long k0;
    public long l0;
    public long m0;
    public long n0;
    public boolean o0;
    public z74 p0;
    public h50 q0;

    public FfmpegAudioRenderer(Handler handler, o40 o40Var, x40 x40Var) {
        super(1);
        this.K = new nz6(handler, o40Var);
        this.L = x40Var;
        this.M = new ab3(0, 0);
        this.X = (byte) 0;
        this.Z = true;
        Q(-9223372036854775807L);
        this.f0 = new long[10];
        this.k0 = -9223372036854775807L;
        this.l0 = -9223372036854775807L;
        this.m0 = -9223372036854775807L;
        this.n0 = -9223372036854775807L;
        this.o0 = false;
    }

    @Override // vh0
    public final void B(long j, long j2) {
        if (this.d0) {
            try {
                ((rb3) this.L).t();
                this.m0 = this.l0;
                return;
            } catch (w40 e) {
                throw e(e, e.c, e.b, 5002);
            }
        }
        byte b = 0;
        if (this.O == null) {
            pk4 pk4Var = this.c;
            pk4Var.h();
            this.M.clear();
            int A = A(pk4Var, this.M, 2);
            if (A != -5) {
                if (A == -4) {
                    kze.p(this.M.isEndOfStream());
                    this.c0 = true;
                    try {
                        this.d0 = true;
                        ((rb3) this.L).t();
                        this.m0 = this.l0;
                        return;
                    } catch (w40 e2) {
                        throw e(e2, null, false, 5002);
                    }
                }
                return;
            }
            O(pk4Var);
        }
        N();
        if (this.S != null) {
            try {
                Trace.beginSection("drainAndFeed");
                while (L()) {
                }
                while (M()) {
                }
                Trace.endSection();
                synchronized (this.N) {
                }
            } catch (s40 e3) {
                throw e(e3, e3.a, false, 5001);
            } catch (t40 e4) {
                throw e(e4, e4.b, e4.a, 5001);
            } catch (w40 e5) {
                throw e(e5, e5.c, e5.b, 5002);
            } catch (ya3 e6) {
                rid.d("DecoderAudioRenderer", "Audio codec error", e6);
                nz6 nz6Var = this.K;
                Handler handler = (Handler) nz6Var.b;
                if (handler != null) {
                    handler.post(new j40(nz6Var, e6, b));
                }
                throw e(e6, this.O, false, 4003);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
    
        if (((rb3) r6).j(ifc.G(4, r2, r1)) != 0) goto L15;
     */
    @Override // vh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int G(np4 np4Var) {
        int i;
        String str = np4Var.t;
        int i2 = np4Var.P;
        int i3 = np4Var.N;
        if (!hi7.i(str)) {
            return ow6.a(0, 0, 0, 0);
        }
        String str2 = np4Var.t;
        str2.getClass();
        String str3 = FfmpegLibrary.a;
        if (hi7.i(str2)) {
            if (FfmpegLibrary.d(str2)) {
                np4 G = ifc.G(2, i3, i2);
                x40 x40Var = this.L;
                i = 4;
                if (((rb3) x40Var).j(G) == 0) {
                }
                if (np4Var.X != 0) {
                    i = 2;
                }
            }
            i = 1;
        } else {
            i = 0;
        }
        return i <= 2 ? ow6.a(i, 0, 0, 0) : i | op7.x2;
    }

    @Override // vh0
    public final int H() {
        return 8;
    }

    public final va3 K(np4 np4Var) {
        Trace.beginSection("createFfmpegAudioDecoder");
        int i = np4Var.u;
        int i2 = np4Var.P;
        int i3 = np4Var.N;
        if (i == -1) {
            i = 5760;
        }
        np4 G = ifc.G(2, i3, i2);
        x40 x40Var = this.L;
        boolean z = true;
        if (((rb3) x40Var).j(G) != 0) {
            z = ((rb3) x40Var).j(ifc.G(4, i3, i2)) != 2 ? false : true ^ "audio/ac3".equals(np4Var.t);
        }
        FfmpegAudioDecoder ffmpegAudioDecoder = new FfmpegAudioDecoder(i, np4Var, z);
        Trace.endSection();
        return ffmpegAudioDecoder;
    }

    public final boolean L() {
        if (this.U == null) {
            SimpleDecoderOutputBuffer simpleDecoderOutputBuffer = (SimpleDecoderOutputBuffer) this.S.c();
            this.U = simpleDecoderOutputBuffer;
            if (simpleDecoderOutputBuffer == null) {
                return false;
            }
            int i = simpleDecoderOutputBuffer.skippedOutputBufferCount;
            if (i > 0) {
                this.N.f += i;
                ((rb3) this.L).G = true;
            }
            if (simpleDecoderOutputBuffer.isFirstSample()) {
                long[] jArr = this.f0;
                ((rb3) this.L).G = true;
                if (this.g0 != 0) {
                    Q(jArr[0]);
                    int i2 = this.g0 - 1;
                    this.g0 = i2;
                    System.arraycopy(jArr, 1, jArr, 0, i2);
                }
            }
        }
        if (this.U.isEndOfStream()) {
            if (this.X == 2) {
                P();
                N();
                this.Z = true;
                return false;
            }
            this.U.release();
            this.U = null;
            try {
                this.d0 = true;
                ((rb3) this.L).t();
                this.m0 = this.l0;
                return false;
            } catch (w40 e) {
                throw e(e, e.c, e.b, 5002);
            }
        }
        this.m0 = -9223372036854775807L;
        if (this.Z) {
            FfmpegAudioDecoder ffmpegAudioDecoder = this.S;
            ffmpegAudioDecoder.getClass();
            mp4 mp4Var = new mp4();
            mp4Var.s = hi7.n("audio/raw");
            mp4Var.M = ffmpegAudioDecoder.x;
            mp4Var.O = ffmpegAudioDecoder.y;
            mp4Var.P = ffmpegAudioDecoder.t;
            mp4 a = new np4(mp4Var).a();
            a.Q = this.P;
            a.R = this.Q;
            np4 np4Var = this.O;
            a.l = np4Var.m;
            a.a = np4Var.a;
            a.b = np4Var.b;
            a.c = kq5.q(np4Var.c);
            np4 np4Var2 = this.O;
            a.d = np4Var2.d;
            a.e = np4Var2.e;
            a.f = np4Var2.f;
            np4 np4Var3 = new np4(a);
            x40 x40Var = this.L;
            nba nbaVar = new nba(np4Var3);
            nbaVar.b = null;
            nbaVar.c = this.G;
            nbaVar.d = this.H;
            ((rb3) x40Var).c(nbaVar.h());
            this.Z = false;
        }
        x40 x40Var2 = this.L;
        SimpleDecoderOutputBuffer simpleDecoderOutputBuffer2 = this.U;
        if (!((rb3) x40Var2).m(simpleDecoderOutputBuffer2.timeUs, 1, simpleDecoderOutputBuffer2.b)) {
            this.m0 = this.U.timeUs;
            return false;
        }
        this.N.e++;
        this.U.release();
        this.U = null;
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if (r2 != null) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean M() {
        FfmpegAudioDecoder ffmpegAudioDecoder = this.S;
        if (ffmpegAudioDecoder != null && this.X != 2 && !this.c0) {
            ab3 ab3Var = this.T;
            if (ab3Var == null) {
                ab3Var = (ab3) ffmpegAudioDecoder.d();
                this.T = ab3Var;
            }
            if (this.X == 1) {
                ab3Var.setFlags(4);
                FfmpegAudioDecoder ffmpegAudioDecoder2 = this.S;
                ab3 ab3Var2 = this.T;
                ffmpegAudioDecoder2.getClass();
                ffmpegAudioDecoder2.e(ab3Var2);
                this.T = null;
                this.X = (byte) 2;
                return false;
            }
            pk4 pk4Var = this.c;
            pk4Var.h();
            int A = A(pk4Var, this.T, 0);
            if (A == -5) {
                O(pk4Var);
                return true;
            }
            if (A == -4) {
                if (this.T.isEndOfStream()) {
                    this.c0 = true;
                    this.l0 = this.k0;
                    FfmpegAudioDecoder ffmpegAudioDecoder3 = this.S;
                    ab3 ab3Var3 = this.T;
                    ffmpegAudioDecoder3.getClass();
                    ffmpegAudioDecoder3.e(ab3Var3);
                    this.T = null;
                    return false;
                }
                if (!this.R) {
                    this.R = true;
                    this.T.addFlag(TLObject.FLAG_27);
                }
                this.k0 = this.T.e;
                if (m() || this.T.isLastSample()) {
                    this.l0 = this.k0;
                }
                this.T.d();
                ab3 ab3Var4 = this.T;
                ab3Var4.a = this.O;
                FfmpegAudioDecoder ffmpegAudioDecoder4 = this.S;
                ffmpegAudioDecoder4.getClass();
                ffmpegAudioDecoder4.e(ab3Var4);
                this.Y = true;
                this.N.c++;
                this.T = null;
                return true;
            }
            if (A != -3) {
                okb.c();
                return false;
            }
            if (m()) {
                this.l0 = this.k0;
                return false;
            }
        }
        return false;
    }

    public final void N() {
        nz6 nz6Var = this.K;
        if (this.S == null) {
            rs3 rs3Var = this.W;
            ht2.C(this.V, rs3Var);
            this.V = rs3Var;
            if (rs3Var != null && rs3Var.h() == null && this.V.g() == null) {
                return;
            }
            byte b = 0;
            try {
                if (this.q0 == null) {
                    this.q0 = new h50(new Handler(Looper.myLooper()), (byte) 0);
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                Trace.beginSection("createAudioDecoder");
                va3 K = K(this.O);
                this.S = (FfmpegAudioDecoder) K;
                ((soa) K).a(this.x);
                this.S.p(this, this.q0);
                Trace.endSection();
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                String name = this.S.getName();
                long j = elapsedRealtime2 - elapsedRealtime;
                Handler handler = (Handler) nz6Var.b;
                if (handler != null) {
                    handler.post(new n40((Object) nz6Var, (Object) name, elapsedRealtime2, j, (byte) 0));
                }
                this.N.a++;
            } catch (OutOfMemoryError e) {
                throw e(e, this.O, false, 4001);
            } catch (ya3 e2) {
                rid.d("DecoderAudioRenderer", "Audio codec error", e2);
                Handler handler2 = (Handler) nz6Var.b;
                if (handler2 != null) {
                    handler2.post(new j40(nz6Var, e2, b));
                }
                throw e(e2, this.O, false, 4001);
            }
        }
    }

    public final void O(pk4 pk4Var) {
        np4 np4Var = (np4) pk4Var.c;
        np4Var.getClass();
        rs3 rs3Var = (rs3) pk4Var.b;
        ht2.C(this.W, rs3Var);
        this.W = rs3Var;
        np4 np4Var2 = this.O;
        this.O = np4Var;
        this.P = np4Var.R;
        this.Q = np4Var.S;
        FfmpegAudioDecoder ffmpegAudioDecoder = this.S;
        nz6 nz6Var = this.K;
        if (ffmpegAudioDecoder == null) {
            N();
            np4 np4Var3 = this.O;
            Handler handler = (Handler) nz6Var.b;
            if (handler != null) {
                handler.post(new bu6(nz6Var, np4Var3, (Object) null, (byte) 13));
                return;
            }
            return;
        }
        eb3 eb3Var = rs3Var != this.V ? new eb3(ffmpegAudioDecoder.getName(), np4Var2, np4Var, 0, 128) : new eb3(ffmpegAudioDecoder.getName(), np4Var2, np4Var, 0, 1);
        if (eb3Var.d == 0) {
            if (this.Y) {
                this.X = (byte) 1;
            } else {
                P();
                N();
                this.Z = true;
            }
        }
        np4 np4Var4 = this.O;
        Handler handler2 = (Handler) nz6Var.b;
        if (handler2 != null) {
            handler2.post(new bu6(nz6Var, np4Var4, eb3Var, (byte) 13));
        }
    }

    public final void P() {
        this.T = null;
        this.U = null;
        this.X = (byte) 0;
        this.Y = false;
        this.k0 = -9223372036854775807L;
        this.l0 = -9223372036854775807L;
        FfmpegAudioDecoder ffmpegAudioDecoder = this.S;
        if (ffmpegAudioDecoder != null) {
            this.N.b++;
            ffmpegAudioDecoder.release();
            String name = this.S.getName();
            nz6 nz6Var = this.K;
            Handler handler = (Handler) nz6Var.b;
            if (handler != null) {
                handler.post(new x30(nz6Var, name, (byte) 2));
            }
            this.S = null;
        }
        ht2.C(this.V, null);
        this.V = null;
    }

    public final void Q(long j) {
        this.e0 = j;
        if (j != -9223372036854775807L) {
            ((rb3) this.L).J = j;
        }
    }

    public final void R() {
        n();
        long h = ((rb3) this.L).h();
        if (h != Long.MIN_VALUE) {
            if (!this.b0) {
                h = Math.max(this.a0, h);
            }
            this.a0 = h;
            this.b0 = false;
        }
    }

    @Override // ua3
    public final void a() {
        z74 z74Var = this.p0;
        if (z74Var != null) {
            z74Var.a();
        }
    }

    @Override // ua3
    public final void b() {
        z74 z74Var = this.p0;
        if (z74Var != null) {
            z74Var.a();
        }
    }

    @Override // fo6
    public final void c(zh8 zh8Var) {
        ((rb3) this.L).C(zh8Var);
    }

    @Override // vh0, wi8
    public final void d(int i, Object obj) {
        x40 x40Var = this.L;
        if (i == 2) {
            float floatValue = ((Float) obj).floatValue();
            rb3 rb3Var = (rb3) x40Var;
            if (rb3Var.K != floatValue) {
                rb3Var.K = floatValue;
                if (rb3Var.p()) {
                    rb3Var.t.a.setVolume(rb3Var.K);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            o00 o00Var = (o00) obj;
            rb3 rb3Var2 = (rb3) x40Var;
            if (rb3Var2.u.equals(o00Var)) {
                return;
            }
            rb3Var2.u = o00Var;
            if (rb3Var2.Y) {
                return;
            }
            rb3Var2.v();
            return;
        }
        if (i == 6) {
            ((rb3) x40Var).A((vb0) obj);
            return;
        }
        if (i == 19) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            rb3 rb3Var3 = (rb3) x40Var;
            rb3Var3.getClass();
            if (intValue == 0 || intValue == -1) {
                intValue = -1;
            }
            if (rb3Var3.X != intValue) {
                rb3Var3.X = intValue;
                rb3Var3.v();
                return;
            }
            return;
        }
        if (i == 20) {
            obj.getClass();
            ((rb3) x40Var).y((s10) obj);
            return;
        }
        switch (i) {
            case 9:
                rb3 rb3Var4 = (rb3) x40Var;
                rb3Var4.y = ((Boolean) obj).booleanValue();
                qb3 qb3Var = new qb3(rb3Var4.E() ? zh8.d : rb3Var4.x, -9223372036854775807L, -9223372036854775807L);
                if (!rb3Var4.p()) {
                    rb3Var4.w = qb3Var;
                    break;
                } else {
                    rb3Var4.v = qb3Var;
                    break;
                }
            case 10:
                ((rb3) x40Var).z(((Integer) obj).intValue());
                break;
            case 11:
                this.p0 = (z74) obj;
                break;
            case 12:
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                rb3 rb3Var5 = (rb3) x40Var;
                rb3Var5.W = audioDeviceInfo;
                k50 k50Var = rb3Var5.t;
                if (k50Var != null) {
                    k50Var.a.setPreferredDevice(audioDeviceInfo);
                    break;
                }
                break;
        }
    }

    @Override // fo6
    public final zh8 f() {
        return ((rb3) this.L).x;
    }

    @Override // fo6
    public final long g() {
        if (this.n == 2) {
            R();
        }
        return this.a0;
    }

    @Override // fo6
    public final boolean h() {
        boolean z = this.h0;
        this.h0 = false;
        return z;
    }

    @Override // vh0
    public final long j(long j, long j2) {
        rb3 rb3Var = (rb3) this.L;
        boolean z = rb3Var.n() && this.m0 != -9223372036854775807L;
        if (this.j0) {
            long g = rb3Var.g();
            if (this.i0 && z && g != -9223372036854775807L) {
                return Math.max(10000L, (long) ((Math.min(g, this.m0 - j) / (f() != null ? f().a : 1.0f)) / 2.0f));
            }
        } else if (z || this.d0) {
            return 1000000L;
        }
        return 10000L;
    }

    @Override // vh0
    public final String l() {
        return "FfmpegAudioRenderer";
    }

    @Override // vh0
    public final boolean n() {
        if (!this.d0) {
            return false;
        }
        rb3 rb3Var = (rb3) this.L;
        if (rb3Var.p()) {
            return rb3Var.O && !rb3Var.n();
        }
        return true;
    }

    @Override // vh0
    public final boolean o() {
        if (((rb3) this.L).n()) {
            this.n0 = -9223372036854775807L;
            this.o0 = true;
            return true;
        }
        if (!this.o0 || !this.j0 || !p() || m()) {
            return false;
        }
        this.h.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.n0;
        if (j != -9223372036854775807L) {
            return elapsedRealtime - j < 100;
        }
        this.n0 = elapsedRealtime;
        return true;
    }

    @Override // vh0
    public final void q() {
        nz6 nz6Var = this.K;
        this.O = null;
        this.Z = true;
        Q(-9223372036854775807L);
        this.h0 = false;
        this.i0 = false;
        this.m0 = -9223372036854775807L;
        try {
            ht2.C(this.W, null);
            this.W = null;
            P();
            ((rb3) this.L).w();
        } finally {
            nz6Var.n(this.N);
        }
    }

    @Override // vh0
    public final void r(boolean z, boolean z2) {
        xa3 xa3Var = new xa3();
        this.N = xa3Var;
        nz6 nz6Var = this.K;
        Handler handler = (Handler) nz6Var.b;
        byte b = 1;
        if (handler != null) {
            handler.post(new k40(nz6Var, xa3Var, b));
        }
        id9 id9Var = this.d;
        id9Var.getClass();
        boolean z3 = id9Var.b;
        x40 x40Var = this.L;
        if (z3) {
            rb3 rb3Var = (rb3) x40Var;
            kze.p(rb3Var.S);
            if (!rb3Var.Y) {
                rb3Var.Y = true;
                rb3Var.v();
            }
        } else {
            rb3 rb3Var2 = (rb3) x40Var;
            if (rb3Var2.Y) {
                rb3Var2.Y = false;
                rb3Var2.v();
            }
        }
        ti8 ti8Var = this.f;
        ti8Var.getClass();
        rb3 rb3Var3 = (rb3) x40Var;
        rb3Var3.m = ti8Var;
        vjb vjbVar = this.h;
        vjbVar.getClass();
        ((m50) rb3Var3.r).f = vjbVar;
        rb3Var3.n = new tp9(this, (byte) 25);
    }

    @Override // vh0
    public final void s(long j, boolean z, boolean z2) {
        ((rb3) this.L).f();
        this.a0 = j;
        this.m0 = -9223372036854775807L;
        this.n0 = -9223372036854775807L;
        this.o0 = false;
        this.h0 = false;
        this.i0 = false;
        this.b0 = true;
        this.c0 = false;
        this.d0 = false;
        if (this.S != null) {
            if (this.X != 0) {
                P();
                N();
                return;
            }
            this.T = null;
            SimpleDecoderOutputBuffer simpleDecoderOutputBuffer = this.U;
            if (simpleDecoderOutputBuffer != null) {
                simpleDecoderOutputBuffer.release();
                this.U = null;
            }
            FfmpegAudioDecoder ffmpegAudioDecoder = this.S;
            ffmpegAudioDecoder.getClass();
            ffmpegAudioDecoder.flush();
            ffmpegAudioDecoder.a(this.x);
            this.Y = false;
        }
    }

    @Override // vh0
    public final void w() {
        ((rb3) this.L).r();
        this.j0 = true;
    }

    @Override // vh0
    public final void x() {
        R();
        ((rb3) this.L).q();
        this.j0 = false;
        this.i0 = false;
        this.n0 = -9223372036854775807L;
        this.o0 = false;
    }

    @Override // vh0
    public final void y(np4[] np4VarArr, long j, long j2, s17 s17Var) {
        this.R = false;
        if (this.e0 == -9223372036854775807L) {
            Q(j2);
            return;
        }
        int i = this.g0;
        long[] jArr = this.f0;
        if (i == jArr.length) {
            rid.f("DecoderAudioRenderer", "Too many stream changes, so dropping offset: " + jArr[this.g0 - 1]);
        } else {
            this.g0 = i + 1;
        }
        jArr[this.g0 - 1] = j2;
    }

    @Override // vh0
    public final fo6 k() {
        return this;
    }
}
