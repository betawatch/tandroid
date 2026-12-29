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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class mu6 extends su6 implements ju6 {
    public final Context d1;
    public final c57 e1;
    public final a60 f1;
    public final yp6 g1;
    public final AtomicBoolean h1;
    public int i1;
    public boolean j1;
    public boolean k1;
    public et4 l1;
    public et4 m1;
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
    public mu6(Context context, ku6 ku6Var, Handler handler, z94 z94Var, a60 a60Var) {
        super(context.getApplicationContext(), 1, ku6Var);
        yp6 yp6Var = Build.VERSION.SDK_INT >= 35 ? new yp6() : null;
        this.d1 = context.getApplicationContext();
        this.f1 = a60Var;
        this.g1 = yp6Var;
        this.s1 = -1000;
        this.e1 = new c57(handler, z94Var);
        this.h1 = new AtomicBoolean();
        this.u1 = -9223372036854775807L;
        this.v1 = -9223372036854775807L;
        this.w1 = false;
    }

    public static gj9 L0(et4 et4Var, boolean z, a60 a60Var) {
        if (et4Var.t == null) {
            yr4 yr4Var = fv5.b;
            return gj9.e;
        }
        if (((sc3) a60Var).j(et4Var) != 0) {
            List e = yu6.e("audio/raw", false, false);
            pu6 pu6Var = e.isEmpty() ? null : (pu6) e.get(0);
            if (pu6Var != null) {
                return fv5.u(pu6Var);
            }
        }
        return yu6.g(et4Var, z, false);
    }

    @Override // su6
    public final boolean E0(et4 et4Var) {
        nk9 nk9Var = this.d;
        nk9Var.getClass();
        if (nk9Var.a != 0) {
            int J0 = J0(et4Var);
            if ((J0 & 512) != 0) {
                nk9 nk9Var2 = this.d;
                nk9Var2.getClass();
                if (nk9Var2.a == 2 || (J0 & 1024) != 0 || (et4Var.R == 0 && et4Var.S == 0)) {
                    return true;
                }
            }
        }
        return ((sc3) this.f1).j(et4Var) != 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        if ((r4.isEmpty() ? null : (pu6) r4.get(0)) != null) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0078  */
    @Override // su6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int F0(et4 et4Var) {
        int i;
        boolean z;
        boolean z2 = true;
        int b = y69.b(1, 0, 0, 0);
        if (!xn7.i(et4Var.t)) {
            return y69.b(0, 0, 0, 0);
        }
        int i2 = et4Var.X;
        boolean z3 = i2 != 0;
        boolean z4 = i2 == 0 || i2 == 2;
        int i3 = 8;
        a60 a60Var = this.f1;
        if (z4) {
            if (z3) {
                List e = yu6.e("audio/raw", false, false);
            }
            i = J0(et4Var);
            if (((sc3) a60Var).j(et4Var) != 0) {
                return y69.b(4, 8, 32, i);
            }
            if ("audio/raw".equals(et4Var.t) || ((sc3) a60Var).j(et4Var) != 0) {
                if (((sc3) a60Var).j(lbf.I(2, et4Var.N, et4Var.P)) != 0) {
                    gj9 L0 = L0(et4Var, false, a60Var);
                    if (!L0.isEmpty()) {
                        if (!z4) {
                            return y69.b(2, 0, 0, 0);
                        }
                        pu6 pu6Var = (pu6) L0.get(0);
                        Context context = this.d1;
                        boolean e2 = pu6Var.e(context, et4Var);
                        if (!e2) {
                            for (int i4 = 1; i4 < L0.d; i4++) {
                                pu6 pu6Var2 = (pu6) L0.get(i4);
                                if (pu6Var2.e(context, et4Var)) {
                                    z = false;
                                    pu6Var = pu6Var2;
                                    break;
                                }
                            }
                        }
                        z = true;
                        z2 = e2;
                        int i5 = z2 ? 4 : 3;
                        if (z2 && pu6Var.f(et4Var)) {
                            i3 = 16;
                        }
                        return i5 | i3 | 32 | (pu6Var.g ? 64 : 0) | (z ? 128 : 0) | i;
                    }
                }
            }
            return b;
        }
        i = 0;
        if ("audio/raw".equals(et4Var.t)) {
        }
        if (((sc3) a60Var).j(lbf.I(2, et4Var.N, et4Var.P)) != 0) {
        }
        return b;
    }

    public final int J0(et4 et4Var) {
        m20 a;
        sc3 sc3Var = (sc3) this.f1;
        if (sc3Var.a0) {
            a = m20.d;
        } else {
            q20 b = ((p60) sc3Var.r).b(sc3Var.i(et4Var));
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

    public final int K0(pu6 pu6Var, et4 et4Var) {
        if ("OMX.google.raw.decoder".equals(pu6Var.a) && Build.VERSION.SDK_INT == 23 && !lbf.T(this.d1)) {
            return -1;
        }
        return et4Var.u;
    }

    @Override // su6
    public bc3 M(pu6 pu6Var, et4 et4Var, et4 et4Var2, boolean z) {
        bc3 b = pu6Var.b(et4Var, et4Var2);
        int i = b.e;
        if (this.a0 == null && E0(et4Var2)) {
            i |= 32768;
        }
        if (K0(pu6Var, et4Var2) > this.i1) {
            i |= 64;
        }
        int i2 = i;
        return new bc3(pu6Var.a, et4Var, et4Var2, i2 != 0 ? (byte) 0 : b.d, i2);
    }

    public final void M0() {
        l();
        long h = ((sc3) this.f1).h();
        if (h != Long.MIN_VALUE) {
            if (!this.o1) {
                h = Math.max(this.n1, h);
            }
            this.n1 = h;
            this.o1 = false;
        }
    }

    @Override // su6
    public final ArrayList W(et4 et4Var, boolean z) {
        gj9 L0 = L0(et4Var, z, this.f1);
        HashMap hashMap = yu6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new b11(new tu6(this.d1, et4Var, (byte) 0), (byte) 7));
        return arrayList;
    }

    @Override // su6
    public final long X(long j, long j2, boolean z) {
        sc3 sc3Var = (sc3) this.f1;
        boolean z2 = sc3Var.n() && this.u1 != -9223372036854775807L;
        if (this.t1) {
            long g = sc3Var.g();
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
    @Override // su6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final qq Z(pu6 pu6Var, et4 et4Var, MediaCrypto mediaCrypto, float f) {
        boolean z;
        String str;
        int i;
        et4[] et4VarArr = this.s;
        et4VarArr.getClass();
        int K0 = K0(pu6Var, et4Var);
        String str2 = pu6Var.a;
        int i2 = 0;
        if (et4VarArr.length != 1) {
            for (et4 et4Var2 : et4VarArr) {
                if (pu6Var.b(et4Var, et4Var2).d != 0) {
                    K0 = Math.max(K0, K0(pu6Var, et4Var2));
                }
            }
        }
        this.i1 = K0;
        HashSet hashSet = v07.a;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 24 && "OMX.SEC.aac.dec".equals(str2) && "samsung".equals(Build.MANUFACTURER)) {
            String str3 = Build.DEVICE;
            if (str3.startsWith("zeroflte") || str3.startsWith("herolte") || str3.startsWith("heroqlte")) {
                z = true;
                this.j1 = z;
                this.k1 = !str2.equals("OMX.google.opus.decoder") || str2.equals("c2.android.opus.decoder") || str2.equals("OMX.google.vorbis.decoder") || str2.equals("c2.android.vorbis.decoder");
                String str4 = pu6Var.c;
                int i4 = this.i1;
                MediaFormat mediaFormat = new MediaFormat();
                mediaFormat.setString("mime", str4);
                int i5 = et4Var.N;
                str = et4Var.t;
                mediaFormat.setInteger("channel-count", i5);
                int i6 = et4Var.P;
                mediaFormat.setInteger("sample-rate", i6);
                pe.B(mediaFormat, et4Var.w);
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
                    Pair c = mm2.c(et4Var);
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
                    if (((sc3) a60Var).j(lbf.I(4, et4Var.N, i6)) == 2) {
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
                    u20 u20Var = ((sc3) a60Var).r;
                    q10 q10Var = u20Var instanceof p60 ? ((p60) u20Var).g : null;
                    int i7 = 12;
                    if (q10Var == null) {
                        tgg.g("MediaCodecAudioRenderer", "AudioCapabilities from the AudioSink are null, using default stereo output layout.");
                        mediaFormat.setInteger("channel-mask", 12);
                        mediaFormat.setInteger("max-output-channel-count", 2);
                    } else {
                        rv5 rv5Var = cs5.a;
                        fv5 fv5Var = q10Var.d;
                        int size = fv5Var.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 >= size) {
                                i = 0;
                                break;
                            }
                            Object obj = fv5Var.get(i8);
                            i8++;
                            Integer num = (Integer) obj;
                            i = num.intValue();
                            if (cs5.a.contains(num)) {
                                break;
                            }
                        }
                        if (i != 0) {
                            i7 = i;
                        } else {
                            fv5 fv5Var2 = q10Var.c;
                            int size2 = fv5Var2.size();
                            int i9 = 0;
                            while (true) {
                                if (i9 >= size2) {
                                    break;
                                }
                                Object obj2 = fv5Var2.get(i9);
                                i9++;
                                Integer num2 = (Integer) obj2;
                                int intValue = num2.intValue();
                                if (cs5.a.contains(num2)) {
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
                this.m1 = ("audio/raw".equals(pu6Var.b) || "audio/raw".equals(str)) ? null : et4Var;
                return new qq(pu6Var, mediaFormat, et4Var, null, mediaCrypto, this.g1);
            }
        }
        z = false;
        this.j1 = z;
        this.k1 = !str2.equals("OMX.google.opus.decoder") || str2.equals("c2.android.opus.decoder") || str2.equals("OMX.google.vorbis.decoder") || str2.equals("c2.android.vorbis.decoder");
        String str42 = pu6Var.c;
        int i42 = this.i1;
        MediaFormat mediaFormat2 = new MediaFormat();
        mediaFormat2.setString("mime", str42);
        int i52 = et4Var.N;
        str = et4Var.t;
        mediaFormat2.setInteger("channel-count", i52);
        int i62 = et4Var.P;
        mediaFormat2.setInteger("sample-rate", i62);
        pe.B(mediaFormat2, et4Var.w);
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
        this.m1 = ("audio/raw".equals(pu6Var.b) || "audio/raw".equals(str)) ? null : et4Var;
        return new qq(pu6Var, mediaFormat2, et4Var, null, mediaCrypto, this.g1);
    }

    @Override // su6
    public final void a0(xb3 xb3Var) {
        et4 et4Var;
        jj2 jj2Var;
        if (Build.VERSION.SDK_INT < 29 || (et4Var = xb3Var.a) == null || !Objects.equals(et4Var.t, "audio/opus") || !this.A0) {
            return;
        }
        ByteBuffer byteBuffer = xb3Var.f;
        byteBuffer.getClass();
        et4 et4Var2 = xb3Var.a;
        et4Var2.getClass();
        int i = et4Var2.R;
        if (byteBuffer.remaining() == 8) {
            int i2 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
            sc3 sc3Var = (sc3) this.f1;
            n60 n60Var = sc3Var.t;
            if (n60Var == null || !n60Var.c() || (jj2Var = sc3Var.p) == null || !((t20) jj2Var.e).k) {
                return;
            }
            sc3Var.t.d(i, i2);
        }
    }

    @Override // ju6
    public final void c(rp8 rp8Var) {
        ((sc3) this.f1).C(rp8Var);
    }

    @Override // su6, ui0, pq8
    public final void d(int i, Object obj) {
        yp6 yp6Var;
        a60 a60Var = this.f1;
        if (i == 2) {
            obj.getClass();
            float floatValue = ((Float) obj).floatValue();
            sc3 sc3Var = (sc3) a60Var;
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
            n10 n10Var = (n10) obj;
            n10Var.getClass();
            sc3 sc3Var2 = (sc3) a60Var;
            if (sc3Var2.u.equals(n10Var)) {
                return;
            }
            sc3Var2.u = n10Var;
            if (sc3Var2.Y) {
                return;
            }
            sc3Var2.v();
            return;
        }
        if (i == 6) {
            xc0 xc0Var = (xc0) obj;
            xc0Var.getClass();
            ((sc3) a60Var).A(xc0Var);
            return;
        }
        if (i == 12) {
            AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
            sc3 sc3Var3 = (sc3) a60Var;
            sc3Var3.W = audioDeviceInfo;
            n60 n60Var = sc3Var3.t;
            if (n60Var != null) {
                n60Var.a.setPreferredDevice(audioDeviceInfo);
                return;
            }
            return;
        }
        if (i == 16) {
            obj.getClass();
            this.s1 = ((Integer) obj).intValue();
            lu6 lu6Var = this.f0;
            if (lu6Var == null || Build.VERSION.SDK_INT < 35) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.s1));
            lu6Var.setParameters(bundle);
            return;
        }
        if (i == 9) {
            obj.getClass();
            sc3 sc3Var4 = (sc3) a60Var;
            sc3Var4.y = ((Boolean) obj).booleanValue();
            rc3 rc3Var = new rc3(sc3Var4.E() ? rp8.d : sc3Var4.x, -9223372036854775807L, -9223372036854775807L);
            if (sc3Var4.p()) {
                sc3Var4.v = rc3Var;
                return;
            } else {
                sc3Var4.w = rc3Var;
                return;
            }
        }
        if (i == 10) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            ((sc3) a60Var).z(intValue);
            if (Build.VERSION.SDK_INT < 35 || (yp6Var = this.g1) == null) {
                return;
            }
            yp6Var.d(intValue);
            return;
        }
        if (i != 19) {
            if (i != 20) {
                super.d(i, obj);
                return;
            } else {
                obj.getClass();
                ((sc3) a60Var).y((u20) obj);
                return;
            }
        }
        obj.getClass();
        int intValue2 = ((Integer) obj).intValue();
        sc3 sc3Var5 = (sc3) a60Var;
        if (intValue2 == 0 || intValue2 == -1) {
            intValue2 = -1;
        }
        if (sc3Var5.X != intValue2) {
            sc3Var5.X = intValue2;
            sc3Var5.v();
        }
    }

    @Override // su6
    public final void g0(Exception exc) {
        tgg.e("MediaCodecAudioRenderer", "Audio codec error", exc);
        c57 c57Var = this.e1;
        Handler handler = (Handler) c57Var.b;
        if (handler != null) {
            handler.post(new l50(c57Var, exc, (byte) 0));
        }
    }

    @Override // su6
    public final void h0(long j, long j2, String str) {
        c57 c57Var = this.e1;
        Handler handler = (Handler) c57Var.b;
        if (handler != null) {
            handler.post(new p50((Object) c57Var, (Object) str, j, j2, (byte) 0));
        }
    }

    @Override // ui0
    public final String i() {
        return "MediaCodecAudioRenderer";
    }

    @Override // su6
    public final void i0(km2 km2Var) {
        c57 c57Var = this.e1;
        Handler handler = (Handler) c57Var.b;
        if (handler != null) {
            handler.post(new j20(c57Var, km2Var, (byte) 4));
        }
    }

    @Override // ju6
    public final rp8 j() {
        return ((sc3) this.f1).x;
    }

    @Override // su6
    public final void j0(String str) {
        c57 c57Var = this.e1;
        Handler handler = (Handler) c57Var.b;
        if (handler != null) {
            handler.post(new j20(c57Var, str, (byte) 3));
        }
    }

    @Override // su6
    public final bc3 k0(ey3 ey3Var) {
        et4 et4Var = (et4) ey3Var.c;
        et4Var.getClass();
        this.l1 = et4Var;
        bc3 k0 = super.k0(ey3Var);
        c57 c57Var = this.e1;
        Handler handler = (Handler) c57Var.b;
        if (handler != null) {
            handler.post(new qz6(c57Var, et4Var, k0, (byte) 13));
        }
        return k0;
    }

    @Override // ui0
    public final boolean l() {
        if (!this.N0) {
            return false;
        }
        sc3 sc3Var = (sc3) this.f1;
        if (sc3Var.p()) {
            return sc3Var.O && !sc3Var.n();
        }
        return true;
    }

    @Override // su6
    public final void l0(et4 et4Var, MediaFormat mediaFormat) {
        int integer;
        et4 et4Var2 = this.m1;
        cv5 cv5Var = null;
        if (et4Var2 != null) {
            et4Var = et4Var2;
        } else if (this.f0 != null) {
            mediaFormat.getClass();
            String str = et4Var.t;
            int i = et4Var.N;
            int H = "audio/raw".equals(str) ? et4Var.Q : (Build.VERSION.SDK_INT < 24 || !mediaFormat.containsKey("pcm-encoding")) ? mediaFormat.containsKey("v-bits-per-sample") ? lbf.H(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN) : 2 : mediaFormat.getInteger("pcm-encoding");
            int integer2 = mediaFormat.getInteger("channel-count");
            int i2 = et4Var.O;
            if (i2 == -1 || i != integer2) {
                i2 = -1;
            }
            if (mediaFormat.containsKey("channel-mask") && (integer = mediaFormat.getInteger("channel-mask")) != 0 && Integer.bitCount(integer) == integer2) {
                i2 = integer;
            }
            dt4 dt4Var = new dt4();
            dt4Var.s = xn7.n("audio/raw");
            dt4Var.P = H;
            dt4Var.Q = et4Var.R;
            dt4Var.R = et4Var.S;
            dt4Var.l = et4Var.m;
            dt4Var.a = et4Var.a;
            dt4Var.b = et4Var.b;
            dt4Var.c = fv5.q(et4Var.c);
            dt4Var.d = et4Var.d;
            dt4Var.e = et4Var.e;
            dt4Var.f = et4Var.f;
            dt4Var.M = integer2;
            dt4Var.N = i2;
            dt4Var.O = mediaFormat.getInteger("sample-rate");
            et4Var = new et4(dt4Var);
            boolean z = this.j1;
            int i3 = et4Var.N;
            if (z && i3 == 6 && i < 6) {
                wyh.c(i, "Invalid initialCapacity: %s", i >= 0);
                int[] iArr = new int[i];
                int i4 = 0;
                int i5 = 0;
                while (i4 < i) {
                    int i6 = i5 + 1;
                    if (i6 > iArr.length) {
                        int length = iArr.length;
                        if (i6 < 0) {
                            dn7.j("cannot store more than MAX_VALUE elements");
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
                cv5Var = i5 == 0 ? cv5.c : new cv5(iArr, i5);
            } else if (this.k1) {
                if (i3 == 3) {
                    cv5Var = mpf.a;
                } else if (i3 == 5) {
                    cv5Var = mpf.b;
                } else if (i3 == 6) {
                    cv5Var = mpf.c;
                } else if (i3 == 7) {
                    cv5Var = mpf.d;
                } else if (i3 != 8) {
                    cv5 cv5Var2 = mpf.a;
                } else {
                    cv5Var = mpf.e;
                }
            }
        }
        try {
            int i8 = Build.VERSION.SDK_INT;
            a60 a60Var = this.f1;
            if (i8 >= 29) {
                if (this.A0) {
                    nk9 nk9Var = this.d;
                    nk9Var.getClass();
                    if (nk9Var.a != 0) {
                        nk9 nk9Var2 = this.d;
                        nk9Var2.getClass();
                        byte b = nk9Var2.a;
                        sc3 sc3Var = (sc3) a60Var;
                        wyh.q(i8 >= 29);
                        sc3Var.i = b;
                    }
                }
                sc3 sc3Var2 = (sc3) a60Var;
                wyh.q(i8 >= 29);
                sc3Var2.i = (byte) 0;
            }
            zia ziaVar = new zia(et4Var);
            ziaVar.c = cv5Var;
            ziaVar.d = this.J;
            ziaVar.e = this.K;
            ((sc3) a60Var).c(ziaVar.g());
            G0(this.g0);
        } catch (v50 e) {
            throw e(e, e.a, false, 5001);
        }
    }

    @Override // ui0
    public final boolean m() {
        if (((sc3) this.f1).n()) {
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

    @Override // su6
    public final void m0(long j) {
        ((sc3) this.f1).J = j;
    }

    @Override // ju6
    public final long o() {
        if (this.n == 2) {
            M0();
        }
        return this.n1;
    }

    @Override // su6
    public final void o0() {
        ((sc3) this.f1).G = true;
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
    @Override // su6, ui0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p() {
        c57 c57Var = this.e1;
        this.p1 = true;
        this.l1 = null;
        this.u1 = -9223372036854775807L;
        this.r1 = false;
        try {
            ((sc3) this.f1).f();
        } finally {
            super.p();
        }
    }

    @Override // ui0
    public final void q(boolean z, boolean z2) {
        ub3 ub3Var = new ub3();
        this.R0 = ub3Var;
        c57 c57Var = this.e1;
        Handler handler = (Handler) c57Var.b;
        byte b = 1;
        if (handler != null) {
            handler.post(new m50(c57Var, ub3Var, b));
        }
        nk9 nk9Var = this.d;
        nk9Var.getClass();
        boolean z3 = nk9Var.b;
        a60 a60Var = this.f1;
        if (z3) {
            sc3 sc3Var = (sc3) a60Var;
            wyh.q(sc3Var.S);
            if (!sc3Var.Y) {
                sc3Var.Y = true;
                sc3Var.v();
            }
        } else {
            sc3 sc3Var2 = (sc3) a60Var;
            if (sc3Var2.Y) {
                sc3Var2.Y = false;
                sc3Var2.v();
            }
        }
        mq8 mq8Var = this.f;
        mq8Var.getClass();
        sc3 sc3Var3 = (sc3) a60Var;
        sc3Var3.m = mq8Var;
        irb irbVar = this.h;
        irbVar.getClass();
        ((p60) sc3Var3.r).f = irbVar;
        sc3Var3.n = new zd3(this, (byte) 27);
    }

    @Override // su6, ui0
    public final void r(long j, boolean z, boolean z2) {
        super.r(j, z, z2);
        ((sc3) this.f1).f();
        this.n1 = j;
        this.u1 = -9223372036854775807L;
        this.v1 = -9223372036854775807L;
        this.w1 = false;
        this.q1 = false;
        this.r1 = false;
        this.o1 = true;
    }

    @Override // su6
    public final boolean r0(long j, long j2, lu6 lu6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, et4 et4Var) {
        mu6 mu6Var;
        int i4;
        int i5;
        byteBuffer.getClass();
        this.u1 = -9223372036854775807L;
        if (this.m1 != null && (i2 & 2) != 0) {
            lu6Var.getClass();
            lu6Var.f(i);
            return true;
        }
        if (z) {
            if (lu6Var != null) {
                lu6Var.f(i);
            }
            this.R0.f += i3;
            ((sc3) this.f1).G = true;
            return true;
        }
        try {
            try {
                mu6Var = this;
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception e2) {
                xha.p(e2);
                return false;
            }
        } catch (w50 e3) {
            e = e3;
            mu6Var = this;
        } catch (z50 e4) {
            e = e4;
            mu6Var = this;
        }
        try {
            xg xgVar = new xg(mu6Var, byteBuffer, j3, i3);
            if (lu6Var != null) {
                lu6Var.l(xgVar);
            } else {
                xgVar.run();
            }
            if (!mu6Var.h1.get()) {
                mu6Var.u1 = j3;
                return false;
            }
            if (lu6Var != null) {
                lu6Var.f(i);
            }
            mu6Var.R0.e += i3;
            return true;
        } catch (w50 e5) {
            e = e5;
            w50 w50Var = e;
            et4 et4Var2 = mu6Var.l1;
            if (mu6Var.A0) {
                nk9 nk9Var = mu6Var.d;
                nk9Var.getClass();
                if (nk9Var.a != 0) {
                    i5 = 5004;
                    throw mu6Var.e(w50Var, et4Var2, w50Var.a, i5);
                }
            }
            i5 = 5001;
            throw mu6Var.e(w50Var, et4Var2, w50Var.a, i5);
        } catch (z50 e6) {
            e = e6;
            z50 z50Var = e;
            if (mu6Var.A0) {
                nk9 nk9Var2 = mu6Var.d;
                nk9Var2.getClass();
                if (nk9Var2.a != 0) {
                    i4 = 5003;
                    throw mu6Var.e(z50Var, et4Var, z50Var.b, i4);
                }
            }
            i4 = 5002;
            throw mu6Var.e(z50Var, et4Var, z50Var.b, i4);
        }
    }

    @Override // ju6
    public final boolean s() {
        boolean z = this.q1;
        this.q1 = false;
        return z;
    }

    @Override // ui0
    public final void t() {
        yp6 yp6Var;
        ((p60) ((sc3) this.f1).r).d();
        if (Build.VERSION.SDK_INT < 35 || (yp6Var = this.g1) == null) {
            return;
        }
        yp6Var.b();
    }

    @Override // su6
    public final void u0() {
        try {
            ((sc3) this.f1).t();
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
                eu2.D(this.a0, null);
                this.a0 = null;
            }
        } finally {
            if (this.p1) {
                this.p1 = false;
                ((sc3) a60Var).w();
            }
        }
    }

    @Override // ui0
    public final void w() {
        ((sc3) this.f1).r();
        this.t1 = true;
    }

    @Override // ui0
    public final void x() {
        M0();
        this.t1 = false;
        ((sc3) this.f1).q();
        this.r1 = false;
        this.v1 = -9223372036854775807L;
        this.w1 = false;
    }

    @Override // ui0
    public final ju6 h() {
        return this;
    }
}
