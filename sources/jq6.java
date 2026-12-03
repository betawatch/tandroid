// default package

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import j$.util.Objects;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public class jq6 extends pq6 implements gq6 {
    public final Context a1;
    public final aj2 b1;
    public final u40 c1;
    public final gm6 d1;
    public final AtomicBoolean e1;
    public int f1;
    public boolean g1;
    public boolean h1;
    public dr4 i1;
    public dr4 j1;
    public long k1;
    public boolean l1;
    public boolean m1;
    public boolean n1;
    public boolean o1;
    public int p1;
    public boolean q1;
    public long r1;
    public long s1;
    public boolean t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jq6(Context context, hq6 hq6Var, Handler handler, o84 o84Var, u40 u40Var) {
        super(context.getApplicationContext(), 1, hq6Var);
        gm6 gm6Var = Build.VERSION.SDK_INT >= 35 ? new gm6() : null;
        this.a1 = context.getApplicationContext();
        this.c1 = u40Var;
        this.d1 = gm6Var;
        this.p1 = -1000;
        this.b1 = new aj2(handler, o84Var);
        this.e1 = new AtomicBoolean();
        this.r1 = -9223372036854775807L;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    public static te9 L0(dr4 dr4Var, boolean z, u40 u40Var) {
        if (dr4Var.t == null) {
            hs5 hs5Var = js5.b;
            return te9.e;
        }
        if (((ic3) u40Var).j(dr4Var) != 0) {
            List e = vq6.e("audio/raw", false, false);
            mq6 mq6Var = e.isEmpty() ? null : (mq6) e.get(0);
            if (mq6Var != null) {
                return js5.u(mq6Var);
            }
        }
        return vq6.g(dr4Var, z, false);
    }

    @Override // pq6
    public final boolean E0(dr4 dr4Var) {
        ag9 ag9Var = this.d;
        ag9Var.getClass();
        if (ag9Var.a != 0) {
            int J0 = J0(dr4Var);
            if ((J0 & 512) != 0) {
                ag9 ag9Var2 = this.d;
                ag9Var2.getClass();
                if (ag9Var2.a == 2 || (J0 & 1024) != 0 || (dr4Var.R == 0 && dr4Var.S == 0)) {
                    return true;
                }
            }
        }
        return ((ic3) this.c1).j(dr4Var) != 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        if ((r4.isEmpty() ? null : (mq6) r4.get(0)) != null) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0078  */
    @Override // pq6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int F0(dr4 dr4Var) {
        int i;
        boolean z;
        boolean z2 = true;
        int a = ny6.a(1, 0, 0, 0);
        if (!jk7.i(dr4Var.t)) {
            return ny6.a(0, 0, 0, 0);
        }
        int i2 = dr4Var.X;
        boolean z3 = i2 != 0;
        boolean z4 = i2 == 0 || i2 == 2;
        int i3 = 8;
        u40 u40Var = this.c1;
        if (z4) {
            if (z3) {
                List e = vq6.e("audio/raw", false, false);
            }
            i = J0(dr4Var);
            if (((ic3) u40Var).j(dr4Var) != 0) {
                return ny6.a(4, 8, 32, i);
            }
            if ("audio/raw".equals(dr4Var.t) || ((ic3) u40Var).j(dr4Var) != 0) {
                if (((ic3) u40Var).j(hic.G(2, dr4Var.N, dr4Var.P)) != 0) {
                    te9 L0 = L0(dr4Var, false, u40Var);
                    if (!L0.isEmpty()) {
                        if (!z4) {
                            return ny6.a(2, 0, 0, 0);
                        }
                        mq6 mq6Var = (mq6) L0.get(0);
                        Context context = this.a1;
                        boolean e2 = mq6Var.e(context, dr4Var);
                        if (!e2) {
                            for (int i4 = 1; i4 < L0.d; i4++) {
                                mq6 mq6Var2 = (mq6) L0.get(i4);
                                if (mq6Var2.e(context, dr4Var)) {
                                    z = false;
                                    mq6Var = mq6Var2;
                                    break;
                                }
                            }
                        }
                        z = true;
                        z2 = e2;
                        int i5 = z2 ? 4 : 3;
                        if (z2 && mq6Var.f(dr4Var)) {
                            i3 = 16;
                        }
                        return i5 | i3 | 32 | (mq6Var.g ? 64 : 0) | (z ? 128 : 0) | i;
                    }
                }
            }
            return a;
        }
        i = 0;
        if ("audio/raw".equals(dr4Var.t)) {
        }
        if (((ic3) u40Var).j(hic.G(2, dr4Var.N, dr4Var.P)) != 0) {
        }
        return a;
    }

    public final int J0(dr4 dr4Var) {
        i10 a;
        ic3 ic3Var = (ic3) this.c1;
        if (ic3Var.a0) {
            a = i10.d;
        } else {
            m10 b = ((j50) ic3Var.r).b(ic3Var.i(dr4Var));
            h10 h10Var = new h10();
            h10Var.a = b.a;
            h10Var.b = b.b;
            h10Var.c = b.c;
            a = h10Var.a();
        }
        if (!a.a) {
            return 0;
        }
        int i = a.b ? 1536 : 512;
        return a.c ? i | 2048 : i;
    }

    public final int K0(mq6 mq6Var, dr4 dr4Var) {
        if ("OMX.google.raw.decoder".equals(mq6Var.a) && Build.VERSION.SDK_INT == 23 && !hic.Q(this.a1)) {
            return -1;
        }
        return dr4Var.u;
    }

    @Override // pq6
    public vb3 M(mq6 mq6Var, dr4 dr4Var, dr4 dr4Var2, boolean z) {
        vb3 b = mq6Var.b(dr4Var, dr4Var2);
        int i = b.e;
        if (this.X == null && E0(dr4Var2)) {
            i |= 32768;
        }
        if (K0(mq6Var, dr4Var2) > this.f1) {
            i |= 64;
        }
        int i2 = i;
        return new vb3(mq6Var.a, dr4Var, dr4Var2, i2 != 0 ? (byte) 0 : b.d, i2);
    }

    public final void M0() {
        n();
        long h = ((ic3) this.c1).h();
        if (h != Long.MIN_VALUE) {
            if (!this.l1) {
                h = Math.max(this.k1, h);
            }
            this.k1 = h;
            this.l1 = false;
        }
    }

    @Override // pq6
    public final ArrayList W(dr4 dr4Var, boolean z) {
        te9 L0 = L0(dr4Var, z, this.c1);
        HashMap hashMap = vq6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new h01(new qq6(this.a1, dr4Var, (byte) 0), (byte) 6));
        return arrayList;
    }

    @Override // pq6
    public final long X(long j, long j2, boolean z) {
        ic3 ic3Var = (ic3) this.c1;
        boolean z2 = ic3Var.n() && this.r1 != -9223372036854775807L;
        if (this.q1) {
            long g = ic3Var.g();
            if (this.o1 && z2 && g != -9223372036854775807L) {
                return Math.max(10000L, (long) ((Math.min(g, this.r1 - j) / (i() != null ? i().a : 1.0f)) / 2.0f));
            }
        } else if (z2 || this.K0) {
            return 1000000L;
        }
        return 10000L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d8, code lost:
    
        if ("AXON 7 mini".equals(r7) == false) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x014d  */
    @Override // pq6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final qp Z(mq6 mq6Var, dr4 dr4Var, MediaCrypto mediaCrypto, float f) {
        boolean z;
        String str;
        int i;
        dr4[] dr4VarArr = this.s;
        dr4VarArr.getClass();
        int K0 = K0(mq6Var, dr4Var);
        String str2 = mq6Var.a;
        int i2 = 0;
        if (dr4VarArr.length != 1) {
            for (dr4 dr4Var2 : dr4VarArr) {
                if (mq6Var.b(dr4Var, dr4Var2).d != 0) {
                    K0 = Math.max(K0, K0(mq6Var, dr4Var2));
                }
            }
        }
        this.f1 = K0;
        HashSet hashSet = dx6.a;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 24 && "OMX.SEC.aac.dec".equals(str2) && "samsung".equals(Build.MANUFACTURER)) {
            String str3 = Build.DEVICE;
            if (str3.startsWith("zeroflte") || str3.startsWith("herolte") || str3.startsWith("heroqlte")) {
                z = true;
                this.g1 = z;
                this.h1 = !str2.equals("OMX.google.opus.decoder") || str2.equals("c2.android.opus.decoder") || str2.equals("OMX.google.vorbis.decoder") || str2.equals("c2.android.vorbis.decoder");
                String str4 = mq6Var.c;
                int i4 = this.f1;
                MediaFormat mediaFormat = new MediaFormat();
                mediaFormat.setString("mime", str4);
                int i5 = dr4Var.N;
                str = dr4Var.t;
                mediaFormat.setInteger("channel-count", i5);
                int i6 = dr4Var.P;
                mediaFormat.setInteger("sample-rate", i6);
                f0f.b(mediaFormat, dr4Var.w);
                f0f.a(mediaFormat, "max-input-size", i4);
                mediaFormat.setInteger("priority", 0);
                if (f != -1.0f) {
                    if (i3 == 23) {
                        String str5 = Build.MODEL;
                        if (!"ZTE B2017G".equals(str5)) {
                        }
                    }
                    mediaFormat.setFloat("operating-rate", f);
                }
                if ("audio/ac4".equals(str)) {
                    Pair b = im2.b(dr4Var);
                    if (b != null) {
                        f0f.a(mediaFormat, "profile", ((Integer) b.first).intValue());
                        f0f.a(mediaFormat, "level", ((Integer) b.second).intValue());
                    }
                    if (i3 <= 28) {
                        mediaFormat.setInteger("ac4-is-sync", 1);
                    }
                }
                u40 u40Var = this.c1;
                if (i3 >= 24) {
                    if (((ic3) u40Var).j(hic.G(4, dr4Var.N, i6)) == 2) {
                        mediaFormat.setInteger("pcm-encoding", 4);
                    }
                }
                if (i3 >= 32) {
                    mediaFormat.setInteger("max-output-channel-count", 99);
                }
                if (i3 >= 35) {
                    mediaFormat.setInteger("importance", Math.max(0, -this.p1));
                }
                if (Objects.equals(str, "audio/iamf")) {
                    q10 q10Var = ((ic3) u40Var).r;
                    q00 q00Var = q10Var instanceof j50 ? ((j50) q10Var).g : null;
                    int i7 = 12;
                    if (q00Var == null) {
                        bmd.f("MediaCodecAudioRenderer", "AudioCapabilities from the AudioSink are null, using default stereo output layout.");
                        mediaFormat.setInteger("channel-mask", 12);
                        mediaFormat.setInteger("max-output-channel-count", 2);
                    } else {
                        vs5 vs5Var = hp5.a;
                        js5 js5Var = q00Var.d;
                        int size = js5Var.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 >= size) {
                                i = 0;
                                break;
                            }
                            Object obj = js5Var.get(i8);
                            i8++;
                            Integer num = (Integer) obj;
                            i = num.intValue();
                            if (hp5.a.contains(num)) {
                                break;
                            }
                        }
                        if (i != 0) {
                            i7 = i;
                        } else {
                            js5 js5Var2 = q00Var.c;
                            int size2 = js5Var2.size();
                            int i9 = 0;
                            while (true) {
                                if (i9 >= size2) {
                                    break;
                                }
                                Object obj2 = js5Var2.get(i9);
                                i9++;
                                Integer num2 = (Integer) obj2;
                                int intValue = num2.intValue();
                                if (hp5.a.contains(num2)) {
                                    i2 = intValue;
                                    break;
                                }
                            }
                            if (i2 != 0) {
                                i7 = i2;
                            }
                        }
                        int bitCount = Integer.bitCount(i7);
                        mediaFormat.setInteger("channel-mask", i7);
                        mediaFormat.setInteger("max-output-channel-count", bitCount);
                    }
                }
                K(mediaFormat);
                this.j1 = ("audio/raw".equals(mq6Var.b) || "audio/raw".equals(str)) ? null : dr4Var;
                return new qp(mq6Var, mediaFormat, dr4Var, null, mediaCrypto, this.d1);
            }
        }
        z = false;
        this.g1 = z;
        this.h1 = !str2.equals("OMX.google.opus.decoder") || str2.equals("c2.android.opus.decoder") || str2.equals("OMX.google.vorbis.decoder") || str2.equals("c2.android.vorbis.decoder");
        String str42 = mq6Var.c;
        int i42 = this.f1;
        MediaFormat mediaFormat2 = new MediaFormat();
        mediaFormat2.setString("mime", str42);
        int i52 = dr4Var.N;
        str = dr4Var.t;
        mediaFormat2.setInteger("channel-count", i52);
        int i62 = dr4Var.P;
        mediaFormat2.setInteger("sample-rate", i62);
        f0f.b(mediaFormat2, dr4Var.w);
        f0f.a(mediaFormat2, "max-input-size", i42);
        mediaFormat2.setInteger("priority", 0);
        if (f != -1.0f) {
        }
        if ("audio/ac4".equals(str)) {
        }
        u40 u40Var2 = this.c1;
        if (i3 >= 24) {
        }
        if (i3 >= 32) {
        }
        if (i3 >= 35) {
        }
        if (Objects.equals(str, "audio/iamf")) {
        }
        K(mediaFormat2);
        this.j1 = ("audio/raw".equals(mq6Var.b) || "audio/raw".equals(str)) ? null : dr4Var;
        return new qp(mq6Var, mediaFormat2, dr4Var, null, mediaCrypto, this.d1);
    }

    @Override // pq6
    public final void a0(rb3 rb3Var) {
        dr4 dr4Var;
        dj2 dj2Var;
        if (Build.VERSION.SDK_INT < 29 || (dr4Var = rb3Var.a) == null || !Objects.equals(dr4Var.t, "audio/opus") || !this.x0) {
            return;
        }
        ByteBuffer byteBuffer = rb3Var.f;
        byteBuffer.getClass();
        dr4 dr4Var2 = rb3Var.a;
        dr4Var2.getClass();
        int i = dr4Var2.R;
        if (byteBuffer.remaining() == 8) {
            int i2 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
            ic3 ic3Var = (ic3) this.c1;
            h50 h50Var = ic3Var.t;
            if (h50Var == null || !h50Var.c() || (dj2Var = ic3Var.p) == null || !((p10) dj2Var.e).k) {
                return;
            }
            ic3Var.t.d(i, i2);
        }
    }

    @Override // gq6
    public final void c(uk8 uk8Var) {
        ((ic3) this.c1).C(uk8Var);
    }

    @Override // pq6, sh0, rl8
    public final void d(int i, Object obj) {
        gm6 gm6Var;
        u40 u40Var = this.c1;
        if (i == 2) {
            obj.getClass();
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
            n00Var.getClass();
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
            sb0 sb0Var = (sb0) obj;
            sb0Var.getClass();
            ((ic3) u40Var).A(sb0Var);
            return;
        }
        if (i == 12) {
            AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
            ic3 ic3Var3 = (ic3) u40Var;
            ic3Var3.W = audioDeviceInfo;
            h50 h50Var = ic3Var3.t;
            if (h50Var != null) {
                h50Var.a.setPreferredDevice(audioDeviceInfo);
                return;
            }
            return;
        }
        if (i == 16) {
            obj.getClass();
            this.p1 = ((Integer) obj).intValue();
            iq6 iq6Var = this.c0;
            if (iq6Var == null || Build.VERSION.SDK_INT < 35) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.p1));
            iq6Var.setParameters(bundle);
            return;
        }
        if (i == 9) {
            obj.getClass();
            ic3 ic3Var4 = (ic3) u40Var;
            ic3Var4.y = ((Boolean) obj).booleanValue();
            hc3 hc3Var = new hc3(ic3Var4.E() ? uk8.d : ic3Var4.x, -9223372036854775807L, -9223372036854775807L);
            if (ic3Var4.p()) {
                ic3Var4.v = hc3Var;
                return;
            } else {
                ic3Var4.w = hc3Var;
                return;
            }
        }
        if (i == 10) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            ((ic3) u40Var).z(intValue);
            if (Build.VERSION.SDK_INT < 35 || (gm6Var = this.d1) == null) {
                return;
            }
            gm6Var.d(intValue);
            return;
        }
        if (i != 19) {
            if (i != 20) {
                super.d(i, obj);
                return;
            } else {
                obj.getClass();
                ((ic3) u40Var).y((q10) obj);
                return;
            }
        }
        obj.getClass();
        int intValue2 = ((Integer) obj).intValue();
        ic3 ic3Var5 = (ic3) u40Var;
        if (intValue2 == 0 || intValue2 == -1) {
            intValue2 = -1;
        }
        if (ic3Var5.X != intValue2) {
            ic3Var5.X = intValue2;
            ic3Var5.v();
        }
    }

    @Override // pq6
    public final void g0(Exception exc) {
        bmd.d("MediaCodecAudioRenderer", "Audio codec error", exc);
        aj2 aj2Var = this.b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new g40(aj2Var, exc, (byte) 0));
        }
    }

    @Override // pq6
    public final void h0(long j, long j2, String str) {
        aj2 aj2Var = this.b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new k40((Object) aj2Var, (Object) str, j, j2, (byte) 0));
        }
    }

    @Override // gq6
    public final uk8 i() {
        return ((ic3) this.c1).x;
    }

    @Override // pq6
    public final void i0(gm2 gm2Var) {
        aj2 aj2Var = this.b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new w30(aj2Var, gm2Var, (byte) 2));
        }
    }

    @Override // gq6
    public final long j() {
        if (this.n == 2) {
            M0();
        }
        return this.k1;
    }

    @Override // pq6
    public final void j0(String str) {
        aj2 aj2Var = this.b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new w30(aj2Var, str, (byte) 1));
        }
    }

    @Override // gq6
    public final boolean k() {
        boolean z = this.n1;
        this.n1 = false;
        return z;
    }

    @Override // pq6
    public final vb3 k0(em4 em4Var) {
        dr4 dr4Var = (dr4) em4Var.c;
        dr4Var.getClass();
        this.i1 = dr4Var;
        vb3 k0 = super.k0(em4Var);
        aj2 aj2Var = this.b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new aw6((Object) aj2Var, (Object) dr4Var, (Object) k0, (byte) 13));
        }
        return k0;
    }

    @Override // sh0
    public final String l() {
        return "MediaCodecAudioRenderer";
    }

    @Override // pq6
    public final void l0(dr4 dr4Var, MediaFormat mediaFormat) {
        int integer;
        dr4 dr4Var2 = this.j1;
        fs5 fs5Var = null;
        if (dr4Var2 != null) {
            dr4Var = dr4Var2;
        } else if (this.c0 != null) {
            mediaFormat.getClass();
            String str = dr4Var.t;
            int i = dr4Var.N;
            int F = "audio/raw".equals(str) ? dr4Var.Q : (Build.VERSION.SDK_INT < 24 || !mediaFormat.containsKey("pcm-encoding")) ? mediaFormat.containsKey("v-bits-per-sample") ? hic.F(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN) : 2 : mediaFormat.getInteger("pcm-encoding");
            int integer2 = mediaFormat.getInteger("channel-count");
            int i2 = dr4Var.O;
            if (i2 == -1 || i != integer2) {
                i2 = -1;
            }
            if (mediaFormat.containsKey("channel-mask") && (integer = mediaFormat.getInteger("channel-mask")) != 0 && Integer.bitCount(integer) == integer2) {
                i2 = integer;
            }
            cr4 cr4Var = new cr4();
            cr4Var.s = jk7.n("audio/raw");
            cr4Var.P = F;
            cr4Var.Q = dr4Var.R;
            cr4Var.R = dr4Var.S;
            cr4Var.l = dr4Var.m;
            cr4Var.a = dr4Var.a;
            cr4Var.b = dr4Var.b;
            cr4Var.c = js5.q(dr4Var.c);
            cr4Var.d = dr4Var.d;
            cr4Var.e = dr4Var.e;
            cr4Var.f = dr4Var.f;
            cr4Var.M = integer2;
            cr4Var.N = i2;
            cr4Var.O = mediaFormat.getInteger("sample-rate");
            dr4Var = new dr4(cr4Var);
            boolean z = this.g1;
            int i3 = dr4Var.N;
            if (z && i3 == 6 && i < 6) {
                w2f.c(i, "Invalid initialCapacity: %s", i >= 0);
                int[] iArr = new int[i];
                int i4 = 0;
                int i5 = 0;
                while (i4 < i) {
                    int i6 = i5 + 1;
                    if (i6 > iArr.length) {
                        int length = iArr.length;
                        if (i6 < 0) {
                            b37.c("cannot store more than MAX_VALUE elements");
                            return;
                        }
                        int i7 = length + (length >> 1) + 1;
                        if (i7 < i6) {
                            i7 = Integer.highestOneBit(i5) << 1;
                        }
                        if (i7 < 0) {
                            i7 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                        }
                        iArr = Arrays.copyOf(iArr, i7);
                    }
                    int[] iArr2 = iArr;
                    iArr[i5] = i4;
                    i4++;
                    i5 = i6;
                    iArr = iArr2;
                }
                fs5Var = i5 == 0 ? fs5.c : new fs5(iArr, i5);
            } else if (this.h1) {
                if (i3 == 3) {
                    fs5Var = quc.a;
                } else if (i3 == 5) {
                    fs5Var = quc.b;
                } else if (i3 == 6) {
                    fs5Var = quc.c;
                } else if (i3 == 7) {
                    fs5Var = quc.d;
                } else if (i3 != 8) {
                    fs5 fs5Var2 = quc.a;
                } else {
                    fs5Var = quc.e;
                }
            }
        }
        try {
            int i8 = Build.VERSION.SDK_INT;
            u40 u40Var = this.c1;
            if (i8 >= 29) {
                if (this.x0) {
                    ag9 ag9Var = this.d;
                    ag9Var.getClass();
                    if (ag9Var.a != 0) {
                        ag9 ag9Var2 = this.d;
                        ag9Var2.getClass();
                        byte b = ag9Var2.a;
                        ic3 ic3Var = (ic3) u40Var;
                        w2f.p(i8 >= 29);
                        ic3Var.i = b;
                    }
                }
                ic3 ic3Var2 = (ic3) u40Var;
                w2f.p(i8 >= 29);
                ic3Var2.i = (byte) 0;
            }
            hea heaVar = new hea(dr4Var);
            heaVar.b = fs5Var;
            heaVar.c = this.G;
            heaVar.d = this.H;
            ((ic3) u40Var).c(heaVar.h());
            G0(this.d0);
        } catch (p40 e) {
            throw e(e, e.a, false, 5001);
        }
    }

    @Override // pq6
    public final void m0(long j) {
        ((ic3) this.c1).J = j;
    }

    @Override // sh0
    public final boolean n() {
        if (!this.K0) {
            return false;
        }
        ic3 ic3Var = (ic3) this.c1;
        if (ic3Var.p()) {
            return ic3Var.O && !ic3Var.n();
        }
        return true;
    }

    @Override // sh0
    public final boolean o() {
        if (((ic3) this.c1).n()) {
            this.s1 = -9223372036854775807L;
            this.t1 = true;
            return true;
        }
        if (!this.t1 || !this.q1 || !p() || m()) {
            return false;
        }
        this.h.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.s1;
        if (j != -9223372036854775807L) {
            return elapsedRealtime - j < 100;
        }
        this.s1 = elapsedRealtime;
        return true;
    }

    @Override // pq6
    public final void o0() {
        ((ic3) this.c1).G = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002c, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
    
        r0.t(r3.O0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
    
        throw r1;
     */
    @Override // pq6, sh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q() {
        aj2 aj2Var = this.b1;
        this.m1 = true;
        this.i1 = null;
        this.r1 = -9223372036854775807L;
        this.o1 = false;
        try {
            ((ic3) this.c1).f();
        } finally {
            super.q();
        }
    }

    @Override // sh0
    public final void r(boolean z, boolean z2) {
        ob3 ob3Var = new ob3();
        this.O0 = ob3Var;
        aj2 aj2Var = this.b1;
        Handler handler = (Handler) aj2Var.b;
        byte b = 1;
        if (handler != null) {
            handler.post(new h40(aj2Var, ob3Var, b));
        }
        ag9 ag9Var = this.d;
        ag9Var.getClass();
        boolean z3 = ag9Var.b;
        u40 u40Var = this.c1;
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
        ic3Var3.n = new gj4((Object) this, (byte) 15);
    }

    @Override // pq6
    public final boolean r0(long j, long j2, iq6 iq6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, dr4 dr4Var) {
        jq6 jq6Var;
        int i4;
        int i5;
        byteBuffer.getClass();
        this.r1 = -9223372036854775807L;
        if (this.j1 != null && (i2 & 2) != 0) {
            iq6Var.getClass();
            iq6Var.c(i);
            return true;
        }
        if (z) {
            if (iq6Var != null) {
                iq6Var.c(i);
            }
            this.O0.f += i3;
            ((ic3) this.c1).G = true;
            return true;
        }
        try {
            try {
                jq6Var = this;
                try {
                    nf nfVar = new nf(jq6Var, byteBuffer, j3, i3);
                    if (iq6Var != null) {
                        iq6Var.h(nfVar);
                    } else {
                        nfVar.run();
                    }
                    if (!jq6Var.e1.get()) {
                        jq6Var.r1 = j3;
                        return false;
                    }
                    if (iq6Var != null) {
                        iq6Var.c(i);
                    }
                    jq6Var.O0.e += i3;
                    return true;
                } catch (q40 e) {
                    e = e;
                    q40 q40Var = e;
                    dr4 dr4Var2 = jq6Var.i1;
                    if (jq6Var.x0) {
                        ag9 ag9Var = jq6Var.d;
                        ag9Var.getClass();
                        if (ag9Var.a != 0) {
                            i5 = 5004;
                            throw jq6Var.e(q40Var, dr4Var2, q40Var.a, i5);
                        }
                    }
                    i5 = 5001;
                    throw jq6Var.e(q40Var, dr4Var2, q40Var.a, i5);
                } catch (t40 e2) {
                    e = e2;
                    t40 t40Var = e;
                    if (jq6Var.x0) {
                        ag9 ag9Var2 = jq6Var.d;
                        ag9Var2.getClass();
                        if (ag9Var2.a != 0) {
                            i4 = 5003;
                            throw jq6Var.e(t40Var, dr4Var, t40Var.b, i4);
                        }
                    }
                    i4 = 5002;
                    throw jq6Var.e(t40Var, dr4Var, t40Var.b, i4);
                }
            } catch (RuntimeException e3) {
                throw e3;
            } catch (Exception e4) {
                cqa.k(e4);
                return false;
            }
        } catch (q40 e5) {
            e = e5;
            jq6Var = this;
        } catch (t40 e6) {
            e = e6;
            jq6Var = this;
        }
    }

    @Override // pq6, sh0
    public final void s(long j, boolean z, boolean z2) {
        super.s(j, z, z2);
        ((ic3) this.c1).f();
        this.k1 = j;
        this.r1 = -9223372036854775807L;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
        this.n1 = false;
        this.o1 = false;
        this.l1 = true;
    }

    @Override // sh0
    public final void t() {
        gm6 gm6Var;
        ((j50) ((ic3) this.c1).r).d();
        if (Build.VERSION.SDK_INT < 35 || (gm6Var = this.d1) == null) {
            return;
        }
        gm6Var.b();
    }

    @Override // pq6
    public final void u0() {
        try {
            ((ic3) this.c1).t();
            long j = this.P0.h;
            if (j != -9223372036854775807L) {
                this.r1 = j;
            }
        } catch (t40 e) {
            throw e(e, e.c, e.b, this.x0 ? 5003 : 5002);
        }
    }

    @Override // sh0
    public final void v() {
        u40 u40Var = this.c1;
        this.n1 = false;
        this.o1 = false;
        this.r1 = -9223372036854775807L;
        try {
            try {
                this.x0 = false;
                v0();
                t0();
            } finally {
                wt2.C(this.X, null);
                this.X = null;
            }
        } finally {
            if (this.m1) {
                this.m1 = false;
                ((ic3) u40Var).w();
            }
        }
    }

    @Override // sh0
    public final void w() {
        ((ic3) this.c1).r();
        this.q1 = true;
    }

    @Override // sh0
    public final void x() {
        M0();
        this.q1 = false;
        ((ic3) this.c1).q();
        this.o1 = false;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    @Override // sh0
    public final gq6 h() {
        return this;
    }
}
