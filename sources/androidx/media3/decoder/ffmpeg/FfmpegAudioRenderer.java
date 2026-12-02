package androidx.media3.decoder.ffmpeg;

import android.media.AudioDeviceInfo;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class FfmpegAudioRenderer extends sh0 implements gq6, lb3 {
    public final aj2 K;
    public final u40 L;
    public final rb3 M;
    public ob3 N;
    public dr4 O;
    public int P;
    public int Q;
    public boolean R;
    public FfmpegAudioDecoder S;
    public rb3 T;
    public SimpleDecoderOutputBuffer U;
    public kt3 V;
    public kt3 W;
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
    public x84 p0;
    public e50 q0;

    public FfmpegAudioRenderer(Handler handler, l40 l40Var, u40 u40Var) {
        super(1);
        this.K = new aj2(handler, l40Var);
        this.L = u40Var;
        this.M = new rb3(0, 0);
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

    @Override // sh0
    public final void B(long j, long j2) {
        if (this.d0) {
            try {
                ((ic3) this.L).t();
                this.m0 = this.l0;
                return;
            } catch (t40 e) {
                throw e(e, e.c, e.b, 5002);
            }
        }
        byte b = 0;
        if (this.O == null) {
            em4 em4Var = this.c;
            em4Var.i();
            this.M.clear();
            int A = A(em4Var, this.M, 2);
            if (A != -5) {
                if (A == -4) {
                    w2f.p(this.M.isEndOfStream());
                    this.c0 = true;
                    try {
                        this.d0 = true;
                        ((ic3) this.L).t();
                        this.m0 = this.l0;
                        return;
                    } catch (t40 e2) {
                        throw e(e2, null, false, 5002);
                    }
                }
                return;
            }
            O(em4Var);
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
            } catch (p40 e3) {
                throw e(e3, e3.a, false, 5001);
            } catch (pb3 e4) {
                bmd.d("DecoderAudioRenderer", "Audio codec error", e4);
                aj2 aj2Var = this.K;
                Handler handler = (Handler) aj2Var.b;
                if (handler != null) {
                    handler.post(new g40(aj2Var, e4, b));
                }
                throw e(e4, this.O, false, 4003);
            } catch (q40 e5) {
                throw e(e5, e5.b, e5.a, 5001);
            } catch (t40 e6) {
                throw e(e6, e6.c, e6.b, 5002);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
    
        if (((ic3) r6).j(hic.G(4, r2, r1)) != 0) goto L15;
     */
    @Override // sh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int G(dr4 dr4Var) {
        int i;
        String str = dr4Var.t;
        int i2 = dr4Var.P;
        int i3 = dr4Var.N;
        if (!jk7.i(str)) {
            return ny6.a(0, 0, 0, 0);
        }
        String str2 = dr4Var.t;
        str2.getClass();
        String str3 = FfmpegLibrary.a;
        if (jk7.i(str2)) {
            if (FfmpegLibrary.d(str2)) {
                dr4 G = hic.G(2, i3, i2);
                u40 u40Var = this.L;
                i = 4;
                if (((ic3) u40Var).j(G) == 0) {
                }
                if (dr4Var.X != 0) {
                    i = 2;
                }
            }
            i = 1;
        } else {
            i = 0;
        }
        return i <= 2 ? ny6.a(i, 0, 0, 0) : i | es7.x2;
    }

    @Override // sh0
    public final int H() {
        return 8;
    }

    public final mb3 K(dr4 dr4Var) {
        Trace.beginSection("createFfmpegAudioDecoder");
        int i = dr4Var.u;
        int i2 = dr4Var.P;
        int i3 = dr4Var.N;
        if (i == -1) {
            i = 5760;
        }
        dr4 G = hic.G(2, i3, i2);
        u40 u40Var = this.L;
        boolean z = true;
        if (((ic3) u40Var).j(G) != 0) {
            z = ((ic3) u40Var).j(hic.G(4, i3, i2)) != 2 ? false : true ^ "audio/ac3".equals(dr4Var.t);
        }
        FfmpegAudioDecoder ffmpegAudioDecoder = new FfmpegAudioDecoder(i, dr4Var, z);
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
                ((ic3) this.L).G = true;
            }
            if (simpleDecoderOutputBuffer.isFirstSample()) {
                long[] jArr = this.f0;
                ((ic3) this.L).G = true;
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
                ((ic3) this.L).t();
                this.m0 = this.l0;
                return false;
            } catch (t40 e) {
                throw e(e, e.c, e.b, 5002);
            }
        }
        this.m0 = -9223372036854775807L;
        if (this.Z) {
            FfmpegAudioDecoder ffmpegAudioDecoder = this.S;
            ffmpegAudioDecoder.getClass();
            cr4 cr4Var = new cr4();
            cr4Var.s = jk7.n("audio/raw");
            cr4Var.M = ffmpegAudioDecoder.x;
            cr4Var.O = ffmpegAudioDecoder.y;
            cr4Var.P = ffmpegAudioDecoder.t;
            cr4 a = new dr4(cr4Var).a();
            a.Q = this.P;
            a.R = this.Q;
            dr4 dr4Var = this.O;
            a.l = dr4Var.m;
            a.a = dr4Var.a;
            a.b = dr4Var.b;
            a.c = js5.q(dr4Var.c);
            dr4 dr4Var2 = this.O;
            a.d = dr4Var2.d;
            a.e = dr4Var2.e;
            a.f = dr4Var2.f;
            dr4 dr4Var3 = new dr4(a);
            u40 u40Var = this.L;
            hea heaVar = new hea(dr4Var3);
            heaVar.b = null;
            heaVar.c = this.G;
            heaVar.d = this.H;
            ((ic3) u40Var).c(heaVar.h());
            this.Z = false;
        }
        u40 u40Var2 = this.L;
        SimpleDecoderOutputBuffer simpleDecoderOutputBuffer2 = this.U;
        if (!((ic3) u40Var2).m(simpleDecoderOutputBuffer2.timeUs, 1, simpleDecoderOutputBuffer2.b)) {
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
            rb3 rb3Var = this.T;
            if (rb3Var == null) {
                rb3Var = (rb3) ffmpegAudioDecoder.d();
                this.T = rb3Var;
            }
            if (this.X == 1) {
                rb3Var.setFlags(4);
                FfmpegAudioDecoder ffmpegAudioDecoder2 = this.S;
                rb3 rb3Var2 = this.T;
                ffmpegAudioDecoder2.getClass();
                ffmpegAudioDecoder2.e(rb3Var2);
                this.T = null;
                this.X = (byte) 2;
                return false;
            }
            em4 em4Var = this.c;
            em4Var.i();
            int A = A(em4Var, this.T, 0);
            if (A == -5) {
                O(em4Var);
                return true;
            }
            if (A == -4) {
                if (this.T.isEndOfStream()) {
                    this.c0 = true;
                    this.l0 = this.k0;
                    FfmpegAudioDecoder ffmpegAudioDecoder3 = this.S;
                    rb3 rb3Var3 = this.T;
                    ffmpegAudioDecoder3.getClass();
                    ffmpegAudioDecoder3.e(rb3Var3);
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
                this.T.e();
                rb3 rb3Var4 = this.T;
                rb3Var4.a = this.O;
                FfmpegAudioDecoder ffmpegAudioDecoder4 = this.S;
                ffmpegAudioDecoder4.getClass();
                ffmpegAudioDecoder4.e(rb3Var4);
                this.Y = true;
                this.N.c++;
                this.T = null;
                return true;
            }
            if (A != -3) {
                knb.c();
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
        aj2 aj2Var = this.K;
        if (this.S == null) {
            kt3 kt3Var = this.W;
            wt2.C(this.V, kt3Var);
            this.V = kt3Var;
            if (kt3Var != null && kt3Var.h() == null && this.V.g() == null) {
                return;
            }
            byte b = 0;
            try {
                if (this.q0 == null) {
                    this.q0 = new e50(new Handler(Looper.myLooper()), (byte) 0);
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                Trace.beginSection("createAudioDecoder");
                mb3 K = K(this.O);
                this.S = (FfmpegAudioDecoder) K;
                ((ora) K).a(this.x);
                this.S.p(this, this.q0);
                Trace.endSection();
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                String name = this.S.getName();
                long j = elapsedRealtime2 - elapsedRealtime;
                Handler handler = (Handler) aj2Var.b;
                if (handler != null) {
                    handler.post(new k40((Object) aj2Var, (Object) name, elapsedRealtime2, j, (byte) 0));
                }
                this.N.a++;
            } catch (OutOfMemoryError e) {
                throw e(e, this.O, false, 4001);
            } catch (pb3 e2) {
                bmd.d("DecoderAudioRenderer", "Audio codec error", e2);
                Handler handler2 = (Handler) aj2Var.b;
                if (handler2 != null) {
                    handler2.post(new g40(aj2Var, e2, b));
                }
                throw e(e2, this.O, false, 4001);
            }
        }
    }

    public final void O(em4 em4Var) {
        dr4 dr4Var = (dr4) em4Var.c;
        dr4Var.getClass();
        kt3 kt3Var = (kt3) em4Var.b;
        wt2.C(this.W, kt3Var);
        this.W = kt3Var;
        dr4 dr4Var2 = this.O;
        this.O = dr4Var;
        this.P = dr4Var.R;
        this.Q = dr4Var.S;
        FfmpegAudioDecoder ffmpegAudioDecoder = this.S;
        byte b = 13;
        aj2 aj2Var = this.K;
        if (ffmpegAudioDecoder == null) {
            N();
            dr4 dr4Var3 = this.O;
            Handler handler = (Handler) aj2Var.b;
            if (handler != null) {
                handler.post(new aw6(aj2Var, dr4Var3, (Object) null, b));
                return;
            }
            return;
        }
        vb3 vb3Var = kt3Var != this.V ? new vb3(ffmpegAudioDecoder.getName(), dr4Var2, dr4Var, 0, 128) : new vb3(ffmpegAudioDecoder.getName(), dr4Var2, dr4Var, 0, 1);
        if (vb3Var.d == 0) {
            if (this.Y) {
                this.X = (byte) 1;
            } else {
                P();
                N();
                this.Z = true;
            }
        }
        dr4 dr4Var4 = this.O;
        Handler handler2 = (Handler) aj2Var.b;
        if (handler2 != null) {
            handler2.post(new aw6(aj2Var, dr4Var4, vb3Var, b));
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
            byte b = 1;
            this.N.b++;
            ffmpegAudioDecoder.release();
            String name = this.S.getName();
            aj2 aj2Var = this.K;
            Handler handler = (Handler) aj2Var.b;
            if (handler != null) {
                handler.post(new w30(aj2Var, name, b));
            }
            this.S = null;
        }
        wt2.C(this.V, null);
        this.V = null;
    }

    public final void Q(long j) {
        this.e0 = j;
        if (j != -9223372036854775807L) {
            ((ic3) this.L).J = j;
        }
    }

    public final void R() {
        n();
        long h = ((ic3) this.L).h();
        if (h != Long.MIN_VALUE) {
            if (!this.b0) {
                h = Math.max(this.a0, h);
            }
            this.a0 = h;
            this.b0 = false;
        }
    }

    @Override // lb3
    public final void a() {
        x84 x84Var = this.p0;
        if (x84Var != null) {
            x84Var.a();
        }
    }

    @Override // lb3
    public final void b() {
        x84 x84Var = this.p0;
        if (x84Var != null) {
            x84Var.a();
        }
    }

    @Override // gq6
    public final void c(uk8 uk8Var) {
        ((ic3) this.L).C(uk8Var);
    }

    @Override // sh0, rl8
    public final void d(int i, Object obj) {
        u40 u40Var = this.L;
        if (i == 2) {
            float floatValue = ((Float) obj).floatValue();
            ic3 ic3Var = (ic3) u40Var;
            if (ic3Var.K != floatValue) {
                ic3Var.K = floatValue;
                if (ic3Var.p()) {
                    ic3Var.t.a.setVolume(ic3Var.K);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            n00 n00Var = (n00) obj;
            ic3 ic3Var2 = (ic3) u40Var;
            if (ic3Var2.u.equals(n00Var)) {
                return;
            }
            ic3Var2.u = n00Var;
            if (ic3Var2.Y) {
                return;
            }
            ic3Var2.v();
            return;
        }
        if (i == 6) {
            ((ic3) u40Var).A((sb0) obj);
            return;
        }
        if (i == 19) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            ic3 ic3Var3 = (ic3) u40Var;
            ic3Var3.getClass();
            if (intValue == 0 || intValue == -1) {
                intValue = -1;
            }
            if (ic3Var3.X != intValue) {
                ic3Var3.X = intValue;
                ic3Var3.v();
                return;
            }
            return;
        }
        if (i == 20) {
            obj.getClass();
            ((ic3) u40Var).y((q10) obj);
            return;
        }
        switch (i) {
            case 9:
                ic3 ic3Var4 = (ic3) u40Var;
                ic3Var4.y = ((Boolean) obj).booleanValue();
                hc3 hc3Var = new hc3(ic3Var4.E() ? uk8.d : ic3Var4.x, -9223372036854775807L, -9223372036854775807L);
                if (!ic3Var4.p()) {
                    ic3Var4.w = hc3Var;
                    break;
                } else {
                    ic3Var4.v = hc3Var;
                    break;
                }
            case 10:
                ((ic3) u40Var).z(((Integer) obj).intValue());
                break;
            case 11:
                this.p0 = (x84) obj;
                break;
            case 12:
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                ic3 ic3Var5 = (ic3) u40Var;
                ic3Var5.W = audioDeviceInfo;
                h50 h50Var = ic3Var5.t;
                if (h50Var != null) {
                    h50Var.a.setPreferredDevice(audioDeviceInfo);
                    break;
                }
                break;
        }
    }

    @Override // sh0
    public final long g(long j, long j2) {
        ic3 ic3Var = (ic3) this.L;
        boolean z = ic3Var.n() && this.m0 != -9223372036854775807L;
        if (this.j0) {
            long g = ic3Var.g();
            if (this.i0 && z && g != -9223372036854775807L) {
                return Math.max(10000L, (long) ((Math.min(g, this.m0 - j) / (i() != null ? i().a : 1.0f)) / 2.0f));
            }
        } else if (z || this.d0) {
            return 1000000L;
        }
        return 10000L;
    }

    @Override // gq6
    public final uk8 i() {
        return ((ic3) this.L).x;
    }

    @Override // gq6
    public final long j() {
        if (this.n == 2) {
            R();
        }
        return this.a0;
    }

    @Override // gq6
    public final boolean k() {
        boolean z = this.h0;
        this.h0 = false;
        return z;
    }

    @Override // sh0
    public final String l() {
        return "FfmpegAudioRenderer";
    }

    @Override // sh0
    public final boolean n() {
        if (!this.d0) {
            return false;
        }
        ic3 ic3Var = (ic3) this.L;
        if (ic3Var.p()) {
            return ic3Var.O && !ic3Var.n();
        }
        return true;
    }

    @Override // sh0
    public final boolean o() {
        if (((ic3) this.L).n()) {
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

    @Override // sh0
    public final void q() {
        aj2 aj2Var = this.K;
        this.O = null;
        this.Z = true;
        Q(-9223372036854775807L);
        this.h0 = false;
        this.i0 = false;
        this.m0 = -9223372036854775807L;
        try {
            wt2.C(this.W, null);
            this.W = null;
            P();
            ((ic3) this.L).w();
        } finally {
            aj2Var.t(this.N);
        }
    }

    @Override // sh0
    public final void r(boolean z, boolean z2) {
        ob3 ob3Var = new ob3();
        this.N = ob3Var;
        aj2 aj2Var = this.K;
        Handler handler = (Handler) aj2Var.b;
        byte b = 1;
        if (handler != null) {
            handler.post(new h40(aj2Var, ob3Var, b));
        }
        ag9 ag9Var = this.d;
        ag9Var.getClass();
        boolean z3 = ag9Var.b;
        u40 u40Var = this.L;
        if (z3) {
            ic3 ic3Var = (ic3) u40Var;
            w2f.p(ic3Var.S);
            if (!ic3Var.Y) {
                ic3Var.Y = true;
                ic3Var.v();
            }
        } else {
            ic3 ic3Var2 = (ic3) u40Var;
            if (ic3Var2.Y) {
                ic3Var2.Y = false;
                ic3Var2.v();
            }
        }
        ol8 ol8Var = this.f;
        ol8Var.getClass();
        ic3 ic3Var3 = (ic3) u40Var;
        ic3Var3.m = ol8Var;
        rmb rmbVar = this.h;
        rmbVar.getClass();
        ((j50) ic3Var3.r).f = rmbVar;
        ic3Var3.n = new if9(this, (byte) 24);
    }

    @Override // sh0
    public final void s(long j, boolean z, boolean z2) {
        ((ic3) this.L).f();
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

    @Override // sh0
    public final void w() {
        ((ic3) this.L).r();
        this.j0 = true;
    }

    @Override // sh0
    public final void x() {
        R();
        ((ic3) this.L).q();
        this.j0 = false;
        this.i0 = false;
        this.n0 = -9223372036854775807L;
        this.o0 = false;
    }

    @Override // sh0
    public final void y(dr4[] dr4VarArr, long j, long j2, s37 s37Var) {
        this.R = false;
        if (this.e0 == -9223372036854775807L) {
            Q(j2);
            return;
        }
        int i = this.g0;
        long[] jArr = this.f0;
        if (i == jArr.length) {
            bmd.f("DecoderAudioRenderer", "Too many stream changes, so dropping offset: " + jArr[this.g0 - 1]);
        } else {
            this.g0 = i + 1;
        }
        jArr[this.g0 - 1] = j2;
    }

    @Override // sh0
    public final gq6 h() {
        return this;
    }
}
