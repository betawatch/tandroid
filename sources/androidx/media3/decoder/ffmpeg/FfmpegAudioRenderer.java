package androidx.media3.decoder.ffmpeg;

import android.media.AudioDeviceInfo;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class FfmpegAudioRenderer extends th0 implements sq6, lb3 {
    public final aj2 K;
    public final v40 L;
    public final rb3 M;
    public ob3 N;
    public mr4 O;
    public int P;
    public int Q;
    public boolean R;
    public FfmpegAudioDecoder S;
    public rb3 T;
    public SimpleDecoderOutputBuffer U;
    public mt3 V;
    public mt3 W;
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
    public f50 q0;

    public FfmpegAudioRenderer(Handler handler, m40 m40Var, v40 v40Var) {
        super(1);
        this.K = new aj2(handler, m40Var);
        this.L = v40Var;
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

    @Override // th0
    public final void B(long j, long j2) {
        if (this.d0) {
            try {
                ((ic3) this.L).t();
                this.m0 = this.l0;
                return;
            } catch (u40 e) {
                throw e(e, e.c, e.b, 5002);
            }
        }
        byte b = 0;
        if (this.O == null) {
            nm4 nm4Var = this.c;
            nm4Var.i();
            this.M.clear();
            int A = A(nm4Var, this.M, 2);
            if (A != -5) {
                if (A == -4) {
                    q4f.p(this.M.isEndOfStream());
                    this.c0 = true;
                    try {
                        this.d0 = true;
                        ((ic3) this.L).t();
                        this.m0 = this.l0;
                        return;
                    } catch (u40 e2) {
                        throw e(e2, null, false, 5002);
                    }
                }
                return;
            }
            O(nm4Var);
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
            } catch (pb3 e3) {
                qnd.d("DecoderAudioRenderer", "Audio codec error", e3);
                aj2 aj2Var = this.K;
                Handler handler = (Handler) aj2Var.b;
                if (handler != null) {
                    handler.post(new h40(aj2Var, e3, b));
                }
                throw e(e3, this.O, false, 4003);
            } catch (q40 e4) {
                throw e(e4, e4.a, false, 5001);
            } catch (r40 e5) {
                throw e(e5, e5.b, e5.a, 5001);
            } catch (u40 e6) {
                throw e(e6, e6.c, e6.b, 5002);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
    
        if (((ic3) r6).j(wjc.G(4, r2, r1)) != 0) goto L15;
     */
    @Override // th0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int G(mr4 mr4Var) {
        int i;
        String str = mr4Var.t;
        int i2 = mr4Var.P;
        int i3 = mr4Var.N;
        if (!uk7.i(str)) {
            return wx6.a(0, 0, 0, 0);
        }
        String str2 = mr4Var.t;
        str2.getClass();
        String str3 = FfmpegLibrary.a;
        if (uk7.i(str2)) {
            if (FfmpegLibrary.d(str2)) {
                mr4 G = wjc.G(2, i3, i2);
                v40 v40Var = this.L;
                i = 4;
                if (((ic3) v40Var).j(G) == 0) {
                }
                if (mr4Var.X != 0) {
                    i = 2;
                }
            }
            i = 1;
        } else {
            i = 0;
        }
        return i <= 2 ? wx6.a(i, 0, 0, 0) : i | rt7.x2;
    }

    @Override // th0
    public final int H() {
        return 8;
    }

    public final mb3 K(mr4 mr4Var) {
        Trace.beginSection("createFfmpegAudioDecoder");
        int i = mr4Var.u;
        int i2 = mr4Var.P;
        int i3 = mr4Var.N;
        if (i == -1) {
            i = 5760;
        }
        mr4 G = wjc.G(2, i3, i2);
        v40 v40Var = this.L;
        boolean z = true;
        if (((ic3) v40Var).j(G) != 0) {
            z = ((ic3) v40Var).j(wjc.G(4, i3, i2)) != 2 ? false : true ^ "audio/ac3".equals(mr4Var.t);
        }
        FfmpegAudioDecoder ffmpegAudioDecoder = new FfmpegAudioDecoder(i, mr4Var, z);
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
            } catch (u40 e) {
                throw e(e, e.c, e.b, 5002);
            }
        }
        this.m0 = -9223372036854775807L;
        if (this.Z) {
            FfmpegAudioDecoder ffmpegAudioDecoder = this.S;
            ffmpegAudioDecoder.getClass();
            lr4 lr4Var = new lr4();
            lr4Var.s = uk7.n("audio/raw");
            lr4Var.M = ffmpegAudioDecoder.x;
            lr4Var.O = ffmpegAudioDecoder.y;
            lr4Var.P = ffmpegAudioDecoder.t;
            lr4 a = new mr4(lr4Var).a();
            a.Q = this.P;
            a.R = this.Q;
            mr4 mr4Var = this.O;
            a.l = mr4Var.m;
            a.a = mr4Var.a;
            a.b = mr4Var.b;
            a.c = rs5.q(mr4Var.c);
            mr4 mr4Var2 = this.O;
            a.d = mr4Var2.d;
            a.e = mr4Var2.e;
            a.f = mr4Var2.f;
            mr4 mr4Var3 = new mr4(a);
            v40 v40Var = this.L;
            ofa ofaVar = new ofa(mr4Var3);
            ofaVar.b = null;
            ofaVar.c = this.G;
            ofaVar.d = this.H;
            ((ic3) v40Var).c(ofaVar.h());
            this.Z = false;
        }
        v40 v40Var2 = this.L;
        SimpleDecoderOutputBuffer simpleDecoderOutputBuffer2 = this.U;
        if (!((ic3) v40Var2).m(simpleDecoderOutputBuffer2.timeUs, 1, simpleDecoderOutputBuffer2.b)) {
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
            nm4 nm4Var = this.c;
            nm4Var.i();
            int A = A(nm4Var, this.T, 0);
            if (A == -5) {
                O(nm4Var);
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
                this.T.c();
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
                xob.b();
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
            mt3 mt3Var = this.W;
            zt2.C(this.V, mt3Var);
            this.V = mt3Var;
            if (mt3Var != null && mt3Var.h() == null && this.V.g() == null) {
                return;
            }
            byte b = 0;
            try {
                if (this.q0 == null) {
                    this.q0 = new f50(new Handler(Looper.myLooper()), (byte) 0);
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                Trace.beginSection("createAudioDecoder");
                mb3 K = K(this.O);
                this.S = (FfmpegAudioDecoder) K;
                ((ata) K).a(this.x);
                this.S.p(this, this.q0);
                Trace.endSection();
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                String name = this.S.getName();
                long j = elapsedRealtime2 - elapsedRealtime;
                Handler handler = (Handler) aj2Var.b;
                if (handler != null) {
                    handler.post(new l40((Object) aj2Var, (Object) name, elapsedRealtime2, j, (byte) 0));
                }
                this.N.a++;
            } catch (OutOfMemoryError e) {
                throw e(e, this.O, false, 4001);
            } catch (pb3 e2) {
                qnd.d("DecoderAudioRenderer", "Audio codec error", e2);
                Handler handler2 = (Handler) aj2Var.b;
                if (handler2 != null) {
                    handler2.post(new h40(aj2Var, e2, b));
                }
                throw e(e2, this.O, false, 4001);
            }
        }
    }

    public final void O(nm4 nm4Var) {
        mr4 mr4Var = (mr4) nm4Var.c;
        mr4Var.getClass();
        mt3 mt3Var = (mt3) nm4Var.b;
        zt2.C(this.W, mt3Var);
        this.W = mt3Var;
        mr4 mr4Var2 = this.O;
        this.O = mr4Var;
        this.P = mr4Var.R;
        this.Q = mr4Var.S;
        FfmpegAudioDecoder ffmpegAudioDecoder = this.S;
        byte b = 13;
        aj2 aj2Var = this.K;
        if (ffmpegAudioDecoder == null) {
            N();
            mr4 mr4Var3 = this.O;
            Handler handler = (Handler) aj2Var.b;
            if (handler != null) {
                handler.post(new lw6(aj2Var, mr4Var3, (Object) null, b));
                return;
            }
            return;
        }
        vb3 vb3Var = mt3Var != this.V ? new vb3(ffmpegAudioDecoder.getName(), mr4Var2, mr4Var, 0, 128) : new vb3(ffmpegAudioDecoder.getName(), mr4Var2, mr4Var, 0, 1);
        if (vb3Var.d == 0) {
            if (this.Y) {
                this.X = (byte) 1;
            } else {
                P();
                N();
                this.Z = true;
            }
        }
        mr4 mr4Var4 = this.O;
        Handler handler2 = (Handler) aj2Var.b;
        if (handler2 != null) {
            handler2.post(new lw6(aj2Var, mr4Var4, vb3Var, b));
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
                handler.post(new x30(aj2Var, name, b));
            }
            this.S = null;
        }
        zt2.C(this.V, null);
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

    @Override // sq6
    public final void c(bm8 bm8Var) {
        ((ic3) this.L).C(bm8Var);
    }

    @Override // th0, ym8
    public final void d(int i, Object obj) {
        v40 v40Var = this.L;
        if (i == 2) {
            float floatValue = ((Float) obj).floatValue();
            ic3 ic3Var = (ic3) v40Var;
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
            o00 o00Var = (o00) obj;
            ic3 ic3Var2 = (ic3) v40Var;
            if (ic3Var2.u.equals(o00Var)) {
                return;
            }
            ic3Var2.u = o00Var;
            if (ic3Var2.Y) {
                return;
            }
            ic3Var2.v();
            return;
        }
        if (i == 6) {
            ((ic3) v40Var).A((tb0) obj);
            return;
        }
        if (i == 19) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            ic3 ic3Var3 = (ic3) v40Var;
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
            ((ic3) v40Var).y((r10) obj);
            return;
        }
        switch (i) {
            case 9:
                ic3 ic3Var4 = (ic3) v40Var;
                ic3Var4.y = ((Boolean) obj).booleanValue();
                hc3 hc3Var = new hc3(ic3Var4.E() ? bm8.d : ic3Var4.x, -9223372036854775807L, -9223372036854775807L);
                if (!ic3Var4.p()) {
                    ic3Var4.w = hc3Var;
                    break;
                } else {
                    ic3Var4.v = hc3Var;
                    break;
                }
            case 10:
                ((ic3) v40Var).z(((Integer) obj).intValue());
                break;
            case 11:
                this.p0 = (x84) obj;
                break;
            case 12:
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                ic3 ic3Var5 = (ic3) v40Var;
                ic3Var5.W = audioDeviceInfo;
                i50 i50Var = ic3Var5.t;
                if (i50Var != null) {
                    i50Var.a.setPreferredDevice(audioDeviceInfo);
                    break;
                }
                break;
        }
    }

    @Override // th0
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

    @Override // sq6
    public final bm8 i() {
        return ((ic3) this.L).x;
    }

    @Override // sq6
    public final long j() {
        if (this.n == 2) {
            R();
        }
        return this.a0;
    }

    @Override // sq6
    public final boolean k() {
        boolean z = this.h0;
        this.h0 = false;
        return z;
    }

    @Override // th0
    public final String l() {
        return "FfmpegAudioRenderer";
    }

    @Override // th0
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

    @Override // th0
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

    @Override // th0
    public final void q() {
        aj2 aj2Var = this.K;
        this.O = null;
        this.Z = true;
        Q(-9223372036854775807L);
        this.h0 = false;
        this.i0 = false;
        this.m0 = -9223372036854775807L;
        try {
            zt2.C(this.W, null);
            this.W = null;
            P();
            ((ic3) this.L).w();
        } finally {
            aj2Var.t(this.N);
        }
    }

    @Override // th0
    public final void r(boolean z, boolean z2) {
        ob3 ob3Var = new ob3();
        this.N = ob3Var;
        aj2 aj2Var = this.K;
        Handler handler = (Handler) aj2Var.b;
        byte b = 1;
        if (handler != null) {
            handler.post(new i40(aj2Var, ob3Var, b));
        }
        fh9 fh9Var = this.d;
        fh9Var.getClass();
        boolean z3 = fh9Var.b;
        v40 v40Var = this.L;
        if (z3) {
            ic3 ic3Var = (ic3) v40Var;
            q4f.p(ic3Var.S);
            if (!ic3Var.Y) {
                ic3Var.Y = true;
                ic3Var.v();
            }
        } else {
            ic3 ic3Var2 = (ic3) v40Var;
            if (ic3Var2.Y) {
                ic3Var2.Y = false;
                ic3Var2.v();
            }
        }
        vm8 vm8Var = this.f;
        vm8Var.getClass();
        ic3 ic3Var3 = (ic3) v40Var;
        ic3Var3.m = vm8Var;
        eob eobVar = this.h;
        eobVar.getClass();
        ((k50) ic3Var3.r).f = eobVar;
        ic3Var3.n = new ng9(this, (byte) 24);
    }

    @Override // th0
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

    @Override // th0
    public final void w() {
        ((ic3) this.L).r();
        this.j0 = true;
    }

    @Override // th0
    public final void x() {
        R();
        ((ic3) this.L).q();
        this.j0 = false;
        this.i0 = false;
        this.n0 = -9223372036854775807L;
        this.o0 = false;
    }

    @Override // th0
    public final void y(mr4[] mr4VarArr, long j, long j2, d47 d47Var) {
        this.R = false;
        if (this.e0 == -9223372036854775807L) {
            Q(j2);
            return;
        }
        int i = this.g0;
        long[] jArr = this.f0;
        if (i == jArr.length) {
            qnd.f("DecoderAudioRenderer", "Too many stream changes, so dropping offset: " + jArr[this.g0 - 1]);
        } else {
            this.g0 = i + 1;
        }
        jArr[this.g0 - 1] = j2;
    }

    @Override // th0
    public final sq6 h() {
        return this;
    }
}
