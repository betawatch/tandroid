package androidx.media3.decoder.ffmpeg;

import android.media.AudioDeviceInfo;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class FfmpegAudioRenderer extends di0 implements ds6, vb3 {
    public final jj2 K;
    public final f50 L;
    public final bc3 M;
    public yb3 N;
    public ur4 O;
    public int P;
    public int Q;
    public boolean R;
    public FfmpegAudioDecoder S;
    public bc3 T;
    public SimpleDecoderOutputBuffer U;
    public ut3 V;
    public ut3 W;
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
    public f94 p0;
    public p50 q0;

    public FfmpegAudioRenderer(Handler handler, w40 w40Var, f50 f50Var) {
        super(1);
        this.K = new jj2(handler, w40Var);
        this.L = f50Var;
        this.M = new bc3(0, 0);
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

    @Override // di0
    public final void B(long j, long j2) {
        if (this.d0) {
            try {
                ((sc3) this.L).t();
                this.m0 = this.l0;
                return;
            } catch (e50 e) {
                throw e(e, e.c, e.b, 5002);
            }
        }
        byte b = 0;
        if (this.O == null) {
            dq4 dq4Var = this.c;
            dq4Var.b();
            this.M.clear();
            int A = A(dq4Var, this.M, 2);
            if (A != -5) {
                if (A == -4) {
                    p5f.p(this.M.isEndOfStream());
                    this.c0 = true;
                    try {
                        this.d0 = true;
                        ((sc3) this.L).t();
                        this.m0 = this.l0;
                        return;
                    } catch (e50 e2) {
                        throw e(e2, null, false, 5002);
                    }
                }
                return;
            }
            O(dq4Var);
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
            } catch (a50 e3) {
                throw e(e3, e3.a, false, 5001);
            } catch (b50 e4) {
                throw e(e4, e4.b, e4.a, 5001);
            } catch (e50 e5) {
                throw e(e5, e5.c, e5.b, 5002);
            } catch (zb3 e6) {
                ood.d("DecoderAudioRenderer", "Audio codec error", e6);
                jj2 jj2Var = this.K;
                Handler handler = (Handler) jj2Var.b;
                if (handler != null) {
                    handler.post(new r40(jj2Var, e6, b));
                }
                throw e(e6, this.O, false, 4003);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
    
        if (((sc3) r6).j(wkc.G(4, r2, r1)) != 0) goto L15;
     */
    @Override // di0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int G(ur4 ur4Var) {
        int i;
        String str = ur4Var.t;
        int i2 = ur4Var.P;
        int i3 = ur4Var.N;
        if (!gm7.i(str)) {
            return j07.a(0, 0, 0, 0);
        }
        String str2 = ur4Var.t;
        str2.getClass();
        String str3 = FfmpegLibrary.a;
        if (gm7.i(str2)) {
            if (FfmpegLibrary.d(str2)) {
                ur4 G = wkc.G(2, i3, i2);
                f50 f50Var = this.L;
                i = 4;
                if (((sc3) f50Var).j(G) == 0) {
                }
                if (ur4Var.X != 0) {
                    i = 2;
                }
            }
            i = 1;
        } else {
            i = 0;
        }
        return i <= 2 ? j07.a(i, 0, 0, 0) : i | dv7.x2;
    }

    @Override // di0
    public final int H() {
        return 8;
    }

    public final wb3 K(ur4 ur4Var) {
        Trace.beginSection("createFfmpegAudioDecoder");
        int i = ur4Var.u;
        int i2 = ur4Var.P;
        int i3 = ur4Var.N;
        if (i == -1) {
            i = 5760;
        }
        ur4 G = wkc.G(2, i3, i2);
        f50 f50Var = this.L;
        boolean z = true;
        if (((sc3) f50Var).j(G) != 0) {
            z = ((sc3) f50Var).j(wkc.G(4, i3, i2)) != 2 ? false : true ^ "audio/ac3".equals(ur4Var.t);
        }
        FfmpegAudioDecoder ffmpegAudioDecoder = new FfmpegAudioDecoder(i, ur4Var, z);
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
                ((sc3) this.L).G = true;
            }
            if (simpleDecoderOutputBuffer.isFirstSample()) {
                long[] jArr = this.f0;
                ((sc3) this.L).G = true;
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
                ((sc3) this.L).t();
                this.m0 = this.l0;
                return false;
            } catch (e50 e) {
                throw e(e, e.c, e.b, 5002);
            }
        }
        this.m0 = -9223372036854775807L;
        if (this.Z) {
            FfmpegAudioDecoder ffmpegAudioDecoder = this.S;
            ffmpegAudioDecoder.getClass();
            tr4 tr4Var = new tr4();
            tr4Var.s = gm7.n("audio/raw");
            tr4Var.M = ffmpegAudioDecoder.x;
            tr4Var.O = ffmpegAudioDecoder.y;
            tr4Var.P = ffmpegAudioDecoder.t;
            tr4 a = new ur4(tr4Var).a();
            a.Q = this.P;
            a.R = this.Q;
            ur4 ur4Var = this.O;
            a.l = ur4Var.m;
            a.a = ur4Var.a;
            a.b = ur4Var.b;
            a.c = cu5.q(ur4Var.c);
            ur4 ur4Var2 = this.O;
            a.d = ur4Var2.d;
            a.e = ur4Var2.e;
            a.f = ur4Var2.f;
            ur4 ur4Var3 = new ur4(a);
            f50 f50Var = this.L;
            uga ugaVar = new uga(ur4Var3);
            ugaVar.c = null;
            ugaVar.d = this.G;
            ugaVar.e = this.H;
            ((sc3) f50Var).c(ugaVar.g());
            this.Z = false;
        }
        f50 f50Var2 = this.L;
        SimpleDecoderOutputBuffer simpleDecoderOutputBuffer2 = this.U;
        if (!((sc3) f50Var2).m(simpleDecoderOutputBuffer2.timeUs, 1, simpleDecoderOutputBuffer2.b)) {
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
            bc3 bc3Var = this.T;
            if (bc3Var == null) {
                bc3Var = (bc3) ffmpegAudioDecoder.d();
                this.T = bc3Var;
            }
            if (this.X == 1) {
                bc3Var.setFlags(4);
                FfmpegAudioDecoder ffmpegAudioDecoder2 = this.S;
                bc3 bc3Var2 = this.T;
                ffmpegAudioDecoder2.getClass();
                ffmpegAudioDecoder2.e(bc3Var2);
                this.T = null;
                this.X = (byte) 2;
                return false;
            }
            dq4 dq4Var = this.c;
            dq4Var.b();
            int A = A(dq4Var, this.T, 0);
            if (A == -5) {
                O(dq4Var);
                return true;
            }
            if (A == -4) {
                if (this.T.isEndOfStream()) {
                    this.c0 = true;
                    this.l0 = this.k0;
                    FfmpegAudioDecoder ffmpegAudioDecoder3 = this.S;
                    bc3 bc3Var3 = this.T;
                    ffmpegAudioDecoder3.getClass();
                    ffmpegAudioDecoder3.e(bc3Var3);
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
                this.T.c();
                bc3 bc3Var4 = this.T;
                bc3Var4.a = this.O;
                FfmpegAudioDecoder ffmpegAudioDecoder4 = this.S;
                ffmpegAudioDecoder4.getClass();
                ffmpegAudioDecoder4.e(bc3Var4);
                this.Y = true;
                this.N.c++;
                this.T = null;
                return true;
            }
            if (A != -3) {
                bqb.b();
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
        jj2 jj2Var = this.K;
        if (this.S == null) {
            ut3 ut3Var = this.W;
            lu2.C(this.V, ut3Var);
            this.V = ut3Var;
            if (ut3Var != null && ut3Var.h() == null && this.V.g() == null) {
                return;
            }
            byte b = 0;
            try {
                if (this.q0 == null) {
                    this.q0 = new p50(new Handler(Looper.myLooper()), (byte) 0);
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                Trace.beginSection("createAudioDecoder");
                wb3 K = K(this.O);
                this.S = (FfmpegAudioDecoder) K;
                ((kua) K).a(this.x);
                this.S.p(this, this.q0);
                Trace.endSection();
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                String name = this.S.getName();
                long j = elapsedRealtime2 - elapsedRealtime;
                Handler handler = (Handler) jj2Var.b;
                if (handler != null) {
                    handler.post(new v40((Object) jj2Var, (Object) name, elapsedRealtime2, j, (byte) 0));
                }
                this.N.a++;
            } catch (OutOfMemoryError e) {
                throw e(e, this.O, false, 4001);
            } catch (zb3 e2) {
                ood.d("DecoderAudioRenderer", "Audio codec error", e2);
                Handler handler2 = (Handler) jj2Var.b;
                if (handler2 != null) {
                    handler2.post(new r40(jj2Var, e2, b));
                }
                throw e(e2, this.O, false, 4001);
            }
        }
    }

    public final void O(dq4 dq4Var) {
        ur4 ur4Var = (ur4) dq4Var.c;
        ur4Var.getClass();
        ut3 ut3Var = (ut3) dq4Var.b;
        lu2.C(this.W, ut3Var);
        this.W = ut3Var;
        ur4 ur4Var2 = this.O;
        this.O = ur4Var;
        this.P = ur4Var.R;
        this.Q = ur4Var.S;
        FfmpegAudioDecoder ffmpegAudioDecoder = this.S;
        byte b = 13;
        jj2 jj2Var = this.K;
        if (ffmpegAudioDecoder == null) {
            N();
            ur4 ur4Var3 = this.O;
            Handler handler = (Handler) jj2Var.b;
            if (handler != null) {
                handler.post(new wx6(jj2Var, ur4Var3, (Object) null, b));
                return;
            }
            return;
        }
        fc3 fc3Var = ut3Var != this.V ? new fc3(ffmpegAudioDecoder.getName(), ur4Var2, ur4Var, 0, 128) : new fc3(ffmpegAudioDecoder.getName(), ur4Var2, ur4Var, 0, 1);
        if (fc3Var.d == 0) {
            if (this.Y) {
                this.X = (byte) 1;
            } else {
                P();
                N();
                this.Z = true;
            }
        }
        ur4 ur4Var4 = this.O;
        Handler handler2 = (Handler) jj2Var.b;
        if (handler2 != null) {
            handler2.post(new wx6(jj2Var, ur4Var4, fc3Var, b));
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
            jj2 jj2Var = this.K;
            Handler handler = (Handler) jj2Var.b;
            if (handler != null) {
                handler.post(new f40(jj2Var, name, (byte) 2));
            }
            this.S = null;
        }
        lu2.C(this.V, null);
        this.V = null;
    }

    public final void Q(long j) {
        this.e0 = j;
        if (j != -9223372036854775807L) {
            ((sc3) this.L).J = j;
        }
    }

    public final void R() {
        n();
        long h = ((sc3) this.L).h();
        if (h != Long.MIN_VALUE) {
            if (!this.b0) {
                h = Math.max(this.a0, h);
            }
            this.a0 = h;
            this.b0 = false;
        }
    }

    @Override // vb3
    public final void a() {
        f94 f94Var = this.p0;
        if (f94Var != null) {
            f94Var.a();
        }
    }

    @Override // vb3
    public final void b() {
        f94 f94Var = this.p0;
        if (f94Var != null) {
            f94Var.a();
        }
    }

    @Override // ds6
    public final void c(pn8 pn8Var) {
        ((sc3) this.L).C(pn8Var);
    }

    @Override // di0, mo8
    public final void d(int i, Object obj) {
        f50 f50Var = this.L;
        if (i == 2) {
            float floatValue = ((Float) obj).floatValue();
            sc3 sc3Var = (sc3) f50Var;
            if (sc3Var.K != floatValue) {
                sc3Var.K = floatValue;
                if (sc3Var.p()) {
                    sc3Var.t.a.setVolume(sc3Var.K);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            y00 y00Var = (y00) obj;
            sc3 sc3Var2 = (sc3) f50Var;
            if (sc3Var2.u.equals(y00Var)) {
                return;
            }
            sc3Var2.u = y00Var;
            if (sc3Var2.Y) {
                return;
            }
            sc3Var2.v();
            return;
        }
        if (i == 6) {
            ((sc3) f50Var).A((dc0) obj);
            return;
        }
        if (i == 19) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            sc3 sc3Var3 = (sc3) f50Var;
            sc3Var3.getClass();
            if (intValue == 0 || intValue == -1) {
                intValue = -1;
            }
            if (sc3Var3.X != intValue) {
                sc3Var3.X = intValue;
                sc3Var3.v();
                return;
            }
            return;
        }
        if (i == 20) {
            obj.getClass();
            ((sc3) f50Var).y((b20) obj);
            return;
        }
        switch (i) {
            case 9:
                sc3 sc3Var4 = (sc3) f50Var;
                sc3Var4.y = ((Boolean) obj).booleanValue();
                rc3 rc3Var = new rc3(sc3Var4.E() ? pn8.d : sc3Var4.x, -9223372036854775807L, -9223372036854775807L);
                if (!sc3Var4.p()) {
                    sc3Var4.w = rc3Var;
                    break;
                } else {
                    sc3Var4.v = rc3Var;
                    break;
                }
            case 10:
                ((sc3) f50Var).z(((Integer) obj).intValue());
                break;
            case 11:
                this.p0 = (f94) obj;
                break;
            case 12:
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                sc3 sc3Var5 = (sc3) f50Var;
                sc3Var5.W = audioDeviceInfo;
                s50 s50Var = sc3Var5.t;
                if (s50Var != null) {
                    s50Var.a.setPreferredDevice(audioDeviceInfo);
                    break;
                }
                break;
        }
    }

    @Override // di0
    public final long g(long j, long j2) {
        sc3 sc3Var = (sc3) this.L;
        boolean z = sc3Var.n() && this.m0 != -9223372036854775807L;
        if (this.j0) {
            long g = sc3Var.g();
            if (this.i0 && z && g != -9223372036854775807L) {
                return Math.max(10000L, (long) ((Math.min(g, this.m0 - j) / (j() != null ? j().a : 1.0f)) / 2.0f));
            }
        } else if (z || this.d0) {
            return 1000000L;
        }
        return 10000L;
    }

    @Override // di0
    public final String i() {
        return "FfmpegAudioRenderer";
    }

    @Override // ds6
    public final pn8 j() {
        return ((sc3) this.L).x;
    }

    @Override // ds6
    public final long k() {
        if (this.n == 2) {
            R();
        }
        return this.a0;
    }

    @Override // ds6
    public final boolean l() {
        boolean z = this.h0;
        this.h0 = false;
        return z;
    }

    @Override // di0
    public final boolean n() {
        if (!this.d0) {
            return false;
        }
        sc3 sc3Var = (sc3) this.L;
        if (sc3Var.p()) {
            return sc3Var.O && !sc3Var.n();
        }
        return true;
    }

    @Override // di0
    public final boolean o() {
        if (((sc3) this.L).n()) {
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

    @Override // di0
    public final void q() {
        jj2 jj2Var = this.K;
        this.O = null;
        this.Z = true;
        Q(-9223372036854775807L);
        this.h0 = false;
        this.i0 = false;
        this.m0 = -9223372036854775807L;
        try {
            lu2.C(this.W, null);
            this.W = null;
            P();
            ((sc3) this.L).w();
        } finally {
            jj2Var.h(this.N);
        }
    }

    @Override // di0
    public final void r(boolean z, boolean z2) {
        yb3 yb3Var = new yb3();
        this.N = yb3Var;
        jj2 jj2Var = this.K;
        Handler handler = (Handler) jj2Var.b;
        byte b = 1;
        if (handler != null) {
            handler.post(new s40(jj2Var, yb3Var, b));
        }
        ti9 ti9Var = this.d;
        ti9Var.getClass();
        boolean z3 = ti9Var.b;
        f50 f50Var = this.L;
        if (z3) {
            sc3 sc3Var = (sc3) f50Var;
            p5f.p(sc3Var.S);
            if (!sc3Var.Y) {
                sc3Var.Y = true;
                sc3Var.v();
            }
        } else {
            sc3 sc3Var2 = (sc3) f50Var;
            if (sc3Var2.Y) {
                sc3Var2.Y = false;
                sc3Var2.v();
            }
        }
        jo8 jo8Var = this.f;
        jo8Var.getClass();
        sc3 sc3Var3 = (sc3) f50Var;
        sc3Var3.m = jo8Var;
        ipb ipbVar = this.h;
        ipbVar.getClass();
        ((u50) sc3Var3.r).f = ipbVar;
        sc3Var3.n = new a55(this, (byte) 22);
    }

    @Override // di0
    public final void s(long j, boolean z, boolean z2) {
        ((sc3) this.L).f();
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

    @Override // di0
    public final void w() {
        ((sc3) this.L).r();
        this.j0 = true;
    }

    @Override // di0
    public final void x() {
        R();
        ((sc3) this.L).q();
        this.j0 = false;
        this.i0 = false;
        this.n0 = -9223372036854775807L;
        this.o0 = false;
    }

    @Override // di0
    public final void y(ur4[] ur4VarArr, long j, long j2, n57 n57Var) {
        this.R = false;
        if (this.e0 == -9223372036854775807L) {
            Q(j2);
            return;
        }
        int i = this.g0;
        long[] jArr = this.f0;
        if (i == jArr.length) {
            ood.f("DecoderAudioRenderer", "Too many stream changes, so dropping offset: " + jArr[this.g0 - 1]);
        } else {
            this.g0 = i + 1;
        }
        jArr[this.g0 - 1] = j2;
    }

    @Override // di0
    public final ds6 h() {
        return this;
    }
}
