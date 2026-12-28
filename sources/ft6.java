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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class ft6 extends lt6 implements ct6 {
    public final Context d1;
    public final v37 e1;
    public final a60 f1;
    public final dp6 g1;
    public final AtomicBoolean h1;
    public int i1;
    public boolean j1;
    public boolean k1;
    public dt4 l1;
    public dt4 m1;
    public long n1;
    public boolean o1;
    public boolean p1;
    public boolean q1;
    public boolean r1;
    public int s1;
    public boolean t1;
    public long u1;
    public long v1;
    public boolean w1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ft6(Context context, dt6 dt6Var, Handler handler, y94 y94Var, a60 a60Var) {
        super(context.getApplicationContext(), 1, dt6Var);
        dp6 dp6Var = Build.VERSION.SDK_INT >= 35 ? new dp6() : null;
        this.d1 = context.getApplicationContext();
        this.f1 = a60Var;
        this.g1 = dp6Var;
        this.s1 = -1000;
        this.e1 = new v37(handler, y94Var);
        this.h1 = new AtomicBoolean();
        this.u1 = -9223372036854775807L;
        this.v1 = -9223372036854775807L;
        this.w1 = false;
    }

    public static oh9 L0(dt4 dt4Var, boolean z, a60 a60Var) {
        if (dt4Var.t == null) {
            xr4 xr4Var = dv5.b;
            return oh9.e;
        }
        if (((rc3) a60Var).j(dt4Var) != 0) {
            List e = rt6.e("audio/raw", false, false);
            it6 it6Var = e.isEmpty() ? null : (it6) e.get(0);
            if (it6Var != null) {
                return dv5.u(it6Var);
            }
        }
        return rt6.g(dt4Var, z, false);
    }

    @Override // lt6
    public final boolean E0(dt4 dt4Var) {
        vi9 vi9Var = this.d;
        vi9Var.getClass();
        if (vi9Var.a != 0) {
            int J0 = J0(dt4Var);
            if ((J0 & 512) != 0) {
                vi9 vi9Var2 = this.d;
                vi9Var2.getClass();
                if (vi9Var2.a == 2 || (J0 & 1024) != 0 || (dt4Var.R == 0 && dt4Var.S == 0)) {
                    return true;
                }
            }
        }
        return ((rc3) this.f1).j(dt4Var) != 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        if ((r4.isEmpty() ? null : (it6) r4.get(0)) != null) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0078  */
    @Override // lt6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int F0(dt4 dt4Var) {
        int i;
        boolean z;
        boolean z2 = true;
        int b = g59.b(1, 0, 0, 0);
        if (!sm7.i(dt4Var.t)) {
            return g59.b(0, 0, 0, 0);
        }
        int i2 = dt4Var.X;
        boolean z3 = i2 != 0;
        boolean z4 = i2 == 0 || i2 == 2;
        int i3 = 8;
        a60 a60Var = this.f1;
        if (z4) {
            if (z3) {
                List e = rt6.e("audio/raw", false, false);
            }
            i = J0(dt4Var);
            if (((rc3) a60Var).j(dt4Var) != 0) {
                return g59.b(4, 8, 32, i);
            }
            if ("audio/raw".equals(dt4Var.t) || ((rc3) a60Var).j(dt4Var) != 0) {
                if (((rc3) a60Var).j(t7f.I(2, dt4Var.N, dt4Var.P)) != 0) {
                    oh9 L0 = L0(dt4Var, false, a60Var);
                    if (!L0.isEmpty()) {
                        if (!z4) {
                            return g59.b(2, 0, 0, 0);
                        }
                        it6 it6Var = (it6) L0.get(0);
                        Context context = this.d1;
                        boolean e2 = it6Var.e(context, dt4Var);
                        if (!e2) {
                            for (int i4 = 1; i4 < L0.d; i4++) {
                                it6 it6Var2 = (it6) L0.get(i4);
                                if (it6Var2.e(context, dt4Var)) {
                                    z = false;
                                    it6Var = it6Var2;
                                    break;
                                }
                            }
                        }
                        z = true;
                        z2 = e2;
                        int i5 = z2 ? 4 : 3;
                        if (z2 && it6Var.f(dt4Var)) {
                            i3 = 16;
                        }
                        return i5 | i3 | 32 | (it6Var.g ? 64 : 0) | (z ? 128 : 0) | i;
                    }
                }
            }
            return b;
        }
        i = 0;
        if ("audio/raw".equals(dt4Var.t)) {
        }
        if (((rc3) a60Var).j(t7f.I(2, dt4Var.N, dt4Var.P)) != 0) {
        }
        return b;
    }

    public final int J0(dt4 dt4Var) {
        m20 a;
        rc3 rc3Var = (rc3) this.f1;
        if (rc3Var.a0) {
            a = m20.d;
        } else {
            q20 b = ((p60) rc3Var.r).b(rc3Var.i(dt4Var));
            l20 l20Var = new l20();
            l20Var.a = b.a;
            l20Var.b = b.b;
            l20Var.c = b.c;
            a = l20Var.a();
        }
        if (!a.a) {
            return 0;
        }
        int i = a.b ? 1536 : 512;
        return a.c ? i | 2048 : i;
    }

    public final int K0(it6 it6Var, dt4 dt4Var) {
        if ("OMX.google.raw.decoder".equals(it6Var.a) && Build.VERSION.SDK_INT == 23 && !t7f.T(this.d1)) {
            return -1;
        }
        return dt4Var.u;
    }

    @Override // lt6
    public ac3 M(it6 it6Var, dt4 dt4Var, dt4 dt4Var2, boolean z) {
        ac3 b = it6Var.b(dt4Var, dt4Var2);
        int i = b.e;
        if (this.a0 == null && E0(dt4Var2)) {
            i |= 32768;
        }
        if (K0(it6Var, dt4Var2) > this.i1) {
            i |= 64;
        }
        int i2 = i;
        return new ac3(it6Var.a, dt4Var, dt4Var2, i2 != 0 ? (byte) 0 : b.d, i2);
    }

    public final void M0() {
        l();
        long h = ((rc3) this.f1).h();
        if (h != Long.MIN_VALUE) {
            if (!this.o1) {
                h = Math.max(this.n1, h);
            }
            this.n1 = h;
            this.o1 = false;
        }
    }

    @Override // lt6
    public final ArrayList W(dt4 dt4Var, boolean z) {
        oh9 L0 = L0(dt4Var, z, this.f1);
        HashMap hashMap = rt6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new a11(new mt6(this.d1, dt4Var, (byte) 0), (byte) 7));
        return arrayList;
    }

    @Override // lt6
    public final long X(long j, long j2, boolean z) {
        rc3 rc3Var = (rc3) this.f1;
        boolean z2 = rc3Var.n() && this.u1 != -9223372036854775807L;
        if (this.t1) {
            long g = rc3Var.g();
            if (this.r1 && z2 && g != -9223372036854775807L) {
                return Math.max(10000L, (long) ((Math.min(g, this.u1 - j) / (j() != null ? j().a : 1.0f)) / 2.0f));
            }
        } else if (z2 || this.N0) {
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
    @Override // lt6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final qq Z(it6 it6Var, dt4 dt4Var, MediaCrypto mediaCrypto, float f) {
        boolean z;
        String str;
        int i;
        dt4[] dt4VarArr = this.s;
        dt4VarArr.getClass();
        int K0 = K0(it6Var, dt4Var);
        String str2 = it6Var.a;
        int i2 = 0;
        if (dt4VarArr.length != 1) {
            for (dt4 dt4Var2 : dt4VarArr) {
                if (it6Var.b(dt4Var, dt4Var2).d != 0) {
                    K0 = Math.max(K0, K0(it6Var, dt4Var2));
                }
            }
        }
        this.i1 = K0;
        HashSet hashSet = oz6.a;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 24 && "OMX.SEC.aac.dec".equals(str2) && "samsung".equals(Build.MANUFACTURER)) {
            String str3 = Build.DEVICE;
            if (str3.startsWith("zeroflte") || str3.startsWith("herolte") || str3.startsWith("heroqlte")) {
                z = true;
                this.j1 = z;
                this.k1 = !str2.equals("OMX.google.opus.decoder") || str2.equals("c2.android.opus.decoder") || str2.equals("OMX.google.vorbis.decoder") || str2.equals("c2.android.vorbis.decoder");
                String str4 = it6Var.c;
                int i4 = this.i1;
                MediaFormat mediaFormat = new MediaFormat();
                mediaFormat.setString("mime", str4);
                int i5 = dt4Var.N;
                str = dt4Var.t;
                mediaFormat.setInteger("channel-count", i5);
                int i6 = dt4Var.P;
                mediaFormat.setInteger("sample-rate", i6);
                pe.B(mediaFormat, dt4Var.w);
                pe.s(mediaFormat, "max-input-size", i4);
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
                    Pair c = lm2.c(dt4Var);
                    if (c != null) {
                        pe.s(mediaFormat, "profile", ((Integer) c.first).intValue());
                        pe.s(mediaFormat, "level", ((Integer) c.second).intValue());
                    }
                    if (i3 <= 28) {
                        mediaFormat.setInteger("ac4-is-sync", 1);
                    }
                }
                a60 a60Var = this.f1;
                if (i3 >= 24) {
                    if (((rc3) a60Var).j(t7f.I(4, dt4Var.N, i6)) == 2) {
                        mediaFormat.setInteger("pcm-encoding", 4);
                    }
                }
                if (i3 >= 32) {
                    mediaFormat.setInteger("max-output-channel-count", 99);
                }
                if (i3 >= 35) {
                    mediaFormat.setInteger("importance", Math.max(0, -this.s1));
                }
                if (Objects.equals(str, "audio/iamf")) {
                    u20 u20Var = ((rc3) a60Var).r;
                    q10 q10Var = u20Var instanceof p60 ? ((p60) u20Var).g : null;
                    int i7 = 12;
                    if (q10Var == null) {
                        cdg.g("MediaCodecAudioRenderer", "AudioCapabilities from the AudioSink are null, using default stereo output layout.");
                        mediaFormat.setInteger("channel-mask", 12);
                        mediaFormat.setInteger("max-output-channel-count", 2);
                    } else {
                        pv5 pv5Var = as5.a;
                        dv5 dv5Var = q10Var.d;
                        int size = dv5Var.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 >= size) {
                                i = 0;
                                break;
                            }
                            Object obj = dv5Var.get(i8);
                            i8++;
                            Integer num = (Integer) obj;
                            i = num.intValue();
                            if (as5.a.contains(num)) {
                                break;
                            }
                        }
                        if (i != 0) {
                            i7 = i;
                        } else {
                            dv5 dv5Var2 = q10Var.c;
                            int size2 = dv5Var2.size();
                            int i9 = 0;
                            while (true) {
                                if (i9 >= size2) {
                                    break;
                                }
                                Object obj2 = dv5Var2.get(i9);
                                i9++;
                                Integer num2 = (Integer) obj2;
                                int intValue = num2.intValue();
                                if (as5.a.contains(num2)) {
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
                this.m1 = ("audio/raw".equals(it6Var.b) || "audio/raw".equals(str)) ? null : dt4Var;
                return new qq(it6Var, mediaFormat, dt4Var, null, mediaCrypto, this.g1);
            }
        }
        z = false;
        this.j1 = z;
        this.k1 = !str2.equals("OMX.google.opus.decoder") || str2.equals("c2.android.opus.decoder") || str2.equals("OMX.google.vorbis.decoder") || str2.equals("c2.android.vorbis.decoder");
        String str42 = it6Var.c;
        int i42 = this.i1;
        MediaFormat mediaFormat2 = new MediaFormat();
        mediaFormat2.setString("mime", str42);
        int i52 = dt4Var.N;
        str = dt4Var.t;
        mediaFormat2.setInteger("channel-count", i52);
        int i62 = dt4Var.P;
        mediaFormat2.setInteger("sample-rate", i62);
        pe.B(mediaFormat2, dt4Var.w);
        pe.s(mediaFormat2, "max-input-size", i42);
        mediaFormat2.setInteger("priority", 0);
        if (f != -1.0f) {
        }
        if ("audio/ac4".equals(str)) {
        }
        a60 a60Var2 = this.f1;
        if (i3 >= 24) {
        }
        if (i3 >= 32) {
        }
        if (i3 >= 35) {
        }
        if (Objects.equals(str, "audio/iamf")) {
        }
        K(mediaFormat2);
        this.m1 = ("audio/raw".equals(it6Var.b) || "audio/raw".equals(str)) ? null : dt4Var;
        return new qq(it6Var, mediaFormat2, dt4Var, null, mediaCrypto, this.g1);
    }

    @Override // lt6
    public final void a0(wb3 wb3Var) {
        dt4 dt4Var;
        ij2 ij2Var;
        if (Build.VERSION.SDK_INT < 29 || (dt4Var = wb3Var.a) == null || !Objects.equals(dt4Var.t, "audio/opus") || !this.A0) {
            return;
        }
        ByteBuffer byteBuffer = wb3Var.f;
        byteBuffer.getClass();
        dt4 dt4Var2 = wb3Var.a;
        dt4Var2.getClass();
        int i = dt4Var2.R;
        if (byteBuffer.remaining() == 8) {
            int i2 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
            rc3 rc3Var = (rc3) this.f1;
            n60 n60Var = rc3Var.t;
            if (n60Var == null || !n60Var.c() || (ij2Var = rc3Var.p) == null || !((t20) ij2Var.e).k) {
                return;
            }
            rc3Var.t.d(i, i2);
        }
    }

    @Override // ct6
    public final void c(zn8 zn8Var) {
        ((rc3) this.f1).C(zn8Var);
    }

    @Override // lt6, ui0, xo8
    public final void d(int i, Object obj) {
        dp6 dp6Var;
        a60 a60Var = this.f1;
        if (i == 2) {
            obj.getClass();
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
            n10Var.getClass();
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
            xc0 xc0Var = (xc0) obj;
            xc0Var.getClass();
            ((rc3) a60Var).A(xc0Var);
            return;
        }
        if (i == 12) {
            AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
            rc3 rc3Var3 = (rc3) a60Var;
            rc3Var3.W = audioDeviceInfo;
            n60 n60Var = rc3Var3.t;
            if (n60Var != null) {
                n60Var.a.setPreferredDevice(audioDeviceInfo);
                return;
            }
            return;
        }
        if (i == 16) {
            obj.getClass();
            this.s1 = ((Integer) obj).intValue();
            et6 et6Var = this.f0;
            if (et6Var == null || Build.VERSION.SDK_INT < 35) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.s1));
            et6Var.setParameters(bundle);
            return;
        }
        if (i == 9) {
            obj.getClass();
            rc3 rc3Var4 = (rc3) a60Var;
            rc3Var4.y = ((Boolean) obj).booleanValue();
            qc3 qc3Var = new qc3(rc3Var4.E() ? zn8.d : rc3Var4.x, -9223372036854775807L, -9223372036854775807L);
            if (rc3Var4.p()) {
                rc3Var4.v = qc3Var;
                return;
            } else {
                rc3Var4.w = qc3Var;
                return;
            }
        }
        if (i == 10) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            ((rc3) a60Var).z(intValue);
            if (Build.VERSION.SDK_INT < 35 || (dp6Var = this.g1) == null) {
                return;
            }
            dp6Var.d(intValue);
            return;
        }
        if (i != 19) {
            if (i != 20) {
                super.d(i, obj);
                return;
            } else {
                obj.getClass();
                ((rc3) a60Var).y((u20) obj);
                return;
            }
        }
        obj.getClass();
        int intValue2 = ((Integer) obj).intValue();
        rc3 rc3Var5 = (rc3) a60Var;
        if (intValue2 == 0 || intValue2 == -1) {
            intValue2 = -1;
        }
        if (rc3Var5.X != intValue2) {
            rc3Var5.X = intValue2;
            rc3Var5.v();
        }
    }

    @Override // lt6
    public final void g0(Exception exc) {
        cdg.e("MediaCodecAudioRenderer", "Audio codec error", exc);
        v37 v37Var = this.e1;
        Handler handler = (Handler) v37Var.b;
        if (handler != null) {
            handler.post(new l50(v37Var, exc, (byte) 0));
        }
    }

    @Override // lt6
    public final void h0(long j, long j2, String str) {
        v37 v37Var = this.e1;
        Handler handler = (Handler) v37Var.b;
        if (handler != null) {
            handler.post(new p50((Object) v37Var, (Object) str, j, j2, (byte) 0));
        }
    }

    @Override // ui0
    public final String i() {
        return "MediaCodecAudioRenderer";
    }

    @Override // lt6
    public final void i0(jm2 jm2Var) {
        v37 v37Var = this.e1;
        Handler handler = (Handler) v37Var.b;
        if (handler != null) {
            handler.post(new j20(v37Var, jm2Var, (byte) 4));
        }
    }

    @Override // ct6
    public final zn8 j() {
        return ((rc3) this.f1).x;
    }

    @Override // lt6
    public final void j0(String str) {
        v37 v37Var = this.e1;
        Handler handler = (Handler) v37Var.b;
        if (handler != null) {
            handler.post(new j20(v37Var, str, (byte) 3));
        }
    }

    @Override // lt6
    public final ac3 k0(dy3 dy3Var) {
        dt4 dt4Var = (dt4) dy3Var.c;
        dt4Var.getClass();
        this.l1 = dt4Var;
        ac3 k0 = super.k0(dy3Var);
        v37 v37Var = this.e1;
        Handler handler = (Handler) v37Var.b;
        if (handler != null) {
            handler.post(new jy6(v37Var, dt4Var, k0, (byte) 12));
        }
        return k0;
    }

    @Override // ui0
    public final boolean l() {
        if (!this.N0) {
            return false;
        }
        rc3 rc3Var = (rc3) this.f1;
        if (rc3Var.p()) {
            return rc3Var.O && !rc3Var.n();
        }
        return true;
    }

    @Override // lt6
    public final void l0(dt4 dt4Var, MediaFormat mediaFormat) {
        int integer;
        dt4 dt4Var2 = this.m1;
        av5 av5Var = null;
        if (dt4Var2 != null) {
            dt4Var = dt4Var2;
        } else if (this.f0 != null) {
            mediaFormat.getClass();
            String str = dt4Var.t;
            int i = dt4Var.N;
            int H = "audio/raw".equals(str) ? dt4Var.Q : (Build.VERSION.SDK_INT < 24 || !mediaFormat.containsKey("pcm-encoding")) ? mediaFormat.containsKey("v-bits-per-sample") ? t7f.H(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN) : 2 : mediaFormat.getInteger("pcm-encoding");
            int integer2 = mediaFormat.getInteger("channel-count");
            int i2 = dt4Var.O;
            if (i2 == -1 || i != integer2) {
                i2 = -1;
            }
            if (mediaFormat.containsKey("channel-mask") && (integer = mediaFormat.getInteger("channel-mask")) != 0 && Integer.bitCount(integer) == integer2) {
                i2 = integer;
            }
            ct4 ct4Var = new ct4();
            ct4Var.s = sm7.n("audio/raw");
            ct4Var.P = H;
            ct4Var.Q = dt4Var.R;
            ct4Var.R = dt4Var.S;
            ct4Var.l = dt4Var.m;
            ct4Var.a = dt4Var.a;
            ct4Var.b = dt4Var.b;
            ct4Var.c = dv5.q(dt4Var.c);
            ct4Var.d = dt4Var.d;
            ct4Var.e = dt4Var.e;
            ct4Var.f = dt4Var.f;
            ct4Var.M = integer2;
            ct4Var.N = i2;
            ct4Var.O = mediaFormat.getInteger("sample-rate");
            dt4Var = new dt4(ct4Var);
            boolean z = this.j1;
            int i3 = dt4Var.N;
            if (z && i3 == 6 && i < 6) {
                evh.c(i, "Invalid initialCapacity: %s", i >= 0);
                int[] iArr = new int[i];
                int i4 = 0;
                int i5 = 0;
                while (i4 < i) {
                    int i6 = i5 + 1;
                    if (i6 > iArr.length) {
                        int length = iArr.length;
                        if (i6 < 0) {
                            yl7.j("cannot store more than MAX_VALUE elements");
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
                av5Var = i5 == 0 ? av5.c : new av5(iArr, i5);
            } else if (this.k1) {
                if (i3 == 3) {
                    av5Var = slf.a;
                } else if (i3 == 5) {
                    av5Var = slf.b;
                } else if (i3 == 6) {
                    av5Var = slf.c;
                } else if (i3 == 7) {
                    av5Var = slf.d;
                } else if (i3 != 8) {
                    av5 av5Var2 = slf.a;
                } else {
                    av5Var = slf.e;
                }
            }
        }
        try {
            int i8 = Build.VERSION.SDK_INT;
            a60 a60Var = this.f1;
            if (i8 >= 29) {
                if (this.A0) {
                    vi9 vi9Var = this.d;
                    vi9Var.getClass();
                    if (vi9Var.a != 0) {
                        vi9 vi9Var2 = this.d;
                        vi9Var2.getClass();
                        byte b = vi9Var2.a;
                        rc3 rc3Var = (rc3) a60Var;
                        evh.q(i8 >= 29);
                        rc3Var.i = b;
                    }
                }
                rc3 rc3Var2 = (rc3) a60Var;
                evh.q(i8 >= 29);
                rc3Var2.i = (byte) 0;
            }
            fha fhaVar = new fha(dt4Var);
            fhaVar.c = av5Var;
            fhaVar.d = this.J;
            fhaVar.e = this.K;
            ((rc3) a60Var).c(fhaVar.g());
            G0(this.g0);
        } catch (v50 e) {
            throw e(e, e.a, false, 5001);
        }
    }

    @Override // ui0
    public final boolean m() {
        if (((rc3) this.f1).n()) {
            this.v1 = -9223372036854775807L;
            this.w1 = true;
            return true;
        }
        if (!this.w1 || !this.t1 || !n() || k()) {
            return false;
        }
        this.h.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.v1;
        if (j != -9223372036854775807L) {
            return elapsedRealtime - j < 100;
        }
        this.v1 = elapsedRealtime;
        return true;
    }

    @Override // lt6
    public final void m0(long j) {
        ((rc3) this.f1).J = j;
    }

    @Override // ct6
    public final long o() {
        if (this.n == 2) {
            M0();
        }
        return this.n1;
    }

    @Override // lt6
    public final void o0() {
        ((rc3) this.f1).G = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002c, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
    
        r0.u(r3.R0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
    
        throw r1;
     */
    @Override // lt6, ui0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p() {
        v37 v37Var = this.e1;
        this.p1 = true;
        this.l1 = null;
        this.u1 = -9223372036854775807L;
        this.r1 = false;
        try {
            ((rc3) this.f1).f();
        } finally {
            super.p();
        }
    }

    @Override // ui0
    public final void q(boolean z, boolean z2) {
        tb3 tb3Var = new tb3();
        this.R0 = tb3Var;
        v37 v37Var = this.e1;
        Handler handler = (Handler) v37Var.b;
        byte b = 1;
        if (handler != null) {
            handler.post(new m50(v37Var, tb3Var, b));
        }
        vi9 vi9Var = this.d;
        vi9Var.getClass();
        boolean z3 = vi9Var.b;
        a60 a60Var = this.f1;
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
        rc3Var3.n = new yd3(this, (byte) 27);
    }

    @Override // lt6, ui0
    public final void r(long j, boolean z, boolean z2) {
        super.r(j, z, z2);
        ((rc3) this.f1).f();
        this.n1 = j;
        this.u1 = -9223372036854775807L;
        this.v1 = -9223372036854775807L;
        this.w1 = false;
        this.q1 = false;
        this.r1 = false;
        this.o1 = true;
    }

    @Override // lt6
    public final boolean r0(long j, long j2, et6 et6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, dt4 dt4Var) {
        ft6 ft6Var;
        int i4;
        int i5;
        byteBuffer.getClass();
        this.u1 = -9223372036854775807L;
        if (this.m1 != null && (i2 & 2) != 0) {
            et6Var.getClass();
            et6Var.f(i);
            return true;
        }
        if (z) {
            if (et6Var != null) {
                et6Var.f(i);
            }
            this.R0.f += i3;
            ((rc3) this.f1).G = true;
            return true;
        }
        try {
            try {
                ft6Var = this;
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception e2) {
                t6a.q(e2);
                return false;
            }
        } catch (w50 e3) {
            e = e3;
            ft6Var = this;
        } catch (z50 e4) {
            e = e4;
            ft6Var = this;
        }
        try {
            xg xgVar = new xg(ft6Var, byteBuffer, j3, i3);
            if (et6Var != null) {
                et6Var.l(xgVar);
            } else {
                xgVar.run();
            }
            if (!ft6Var.h1.get()) {
                ft6Var.u1 = j3;
                return false;
            }
            if (et6Var != null) {
                et6Var.f(i);
            }
            ft6Var.R0.e += i3;
            return true;
        } catch (w50 e5) {
            e = e5;
            w50 w50Var = e;
            dt4 dt4Var2 = ft6Var.l1;
            if (ft6Var.A0) {
                vi9 vi9Var = ft6Var.d;
                vi9Var.getClass();
                if (vi9Var.a != 0) {
                    i5 = 5004;
                    throw ft6Var.e(w50Var, dt4Var2, w50Var.a, i5);
                }
            }
            i5 = 5001;
            throw ft6Var.e(w50Var, dt4Var2, w50Var.a, i5);
        } catch (z50 e6) {
            e = e6;
            z50 z50Var = e;
            if (ft6Var.A0) {
                vi9 vi9Var2 = ft6Var.d;
                vi9Var2.getClass();
                if (vi9Var2.a != 0) {
                    i4 = 5003;
                    throw ft6Var.e(z50Var, dt4Var, z50Var.b, i4);
                }
            }
            i4 = 5002;
            throw ft6Var.e(z50Var, dt4Var, z50Var.b, i4);
        }
    }

    @Override // ct6
    public final boolean s() {
        boolean z = this.q1;
        this.q1 = false;
        return z;
    }

    @Override // ui0
    public final void t() {
        dp6 dp6Var;
        ((p60) ((rc3) this.f1).r).d();
        if (Build.VERSION.SDK_INT < 35 || (dp6Var = this.g1) == null) {
            return;
        }
        dp6Var.b();
    }

    @Override // lt6
    public final void u0() {
        try {
            ((rc3) this.f1).t();
            long j = this.S0.h;
            if (j != -9223372036854775807L) {
                this.u1 = j;
            }
        } catch (z50 e) {
            throw e(e, e.c, e.b, this.A0 ? 5003 : 5002);
        }
    }

    @Override // ui0
    public final void v() {
        a60 a60Var = this.f1;
        this.q1 = false;
        this.r1 = false;
        this.u1 = -9223372036854775807L;
        try {
            try {
                this.A0 = false;
                v0();
                t0();
            } finally {
                du2.D(this.a0, null);
                this.a0 = null;
            }
        } finally {
            if (this.p1) {
                this.p1 = false;
                ((rc3) a60Var).w();
            }
        }
    }

    @Override // ui0
    public final void w() {
        ((rc3) this.f1).r();
        this.t1 = true;
    }

    @Override // ui0
    public final void x() {
        M0();
        this.t1 = false;
        ((rc3) this.f1).q();
        this.r1 = false;
        this.v1 = -9223372036854775807L;
        this.w1 = false;
    }

    @Override // ui0
    public final ct6 h() {
        return this;
    }
}
