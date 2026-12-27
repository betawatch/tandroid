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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class d07 extends j07 implements a07 {
    public final Context d1;
    public final sa7 e1;
    public final p60 f1;
    public final lv6 g1;
    public final AtomicBoolean h1;
    public int i1;
    public boolean j1;
    public boolean k1;
    public cx4 l1;
    public cx4 m1;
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
    public d07(Context context, b07 b07Var, Handler handler, nd4 nd4Var, p60 p60Var) {
        super(context.getApplicationContext(), 1, b07Var);
        lv6 lv6Var = Build.VERSION.SDK_INT >= 35 ? new lv6() : null;
        this.d1 = context.getApplicationContext();
        this.f1 = p60Var;
        this.g1 = lv6Var;
        this.s1 = -1000;
        this.e1 = new sa7(handler, nd4Var);
        this.h1 = new AtomicBoolean();
        this.u1 = -9223372036854775807L;
        this.v1 = -9223372036854775807L;
        this.w1 = false;
    }

    public static tq9 L0(cx4 cx4Var, boolean z, p60 p60Var) {
        if (cx4Var.t == null) {
            vv4 vv4Var = t06.b;
            return tq9.e;
        }
        if (((of3) p60Var).j(cx4Var) != 0) {
            List e = p07.e("audio/raw", false, false);
            g07 g07Var = e.isEmpty() ? null : (g07) e.get(0);
            if (g07Var != null) {
                return t06.u(g07Var);
            }
        }
        return p07.g(cx4Var, z, false);
    }

    @Override // j07
    public final boolean E0(cx4 cx4Var) {
        as9 as9Var = this.d;
        as9Var.getClass();
        if (as9Var.a != 0) {
            int J0 = J0(cx4Var);
            if ((J0 & 512) != 0) {
                as9 as9Var2 = this.d;
                as9Var2.getClass();
                if (as9Var2.a == 2 || (J0 & 1024) != 0 || (cx4Var.R == 0 && cx4Var.S == 0)) {
                    return true;
                }
            }
        }
        return ((of3) this.f1).j(cx4Var) != 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        if ((r4.isEmpty() ? null : (g07) r4.get(0)) != null) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0078  */
    @Override // j07
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int F0(cx4 cx4Var) {
        int i;
        boolean z;
        boolean z2 = true;
        int b = de9.b(1, 0, 0, 0);
        if (!vt7.i(cx4Var.t)) {
            return de9.b(0, 0, 0, 0);
        }
        int i2 = cx4Var.X;
        boolean z3 = i2 != 0;
        boolean z4 = i2 == 0 || i2 == 2;
        int i3 = 8;
        p60 p60Var = this.f1;
        if (z4) {
            if (z3) {
                List e = p07.e("audio/raw", false, false);
            }
            i = J0(cx4Var);
            if (((of3) p60Var).j(cx4Var) != 0) {
                return de9.b(4, 8, 32, i);
            }
            if ("audio/raw".equals(cx4Var.t) || ((of3) p60Var).j(cx4Var) != 0) {
                if (((of3) p60Var).j(ghe.I(2, cx4Var.N, cx4Var.P)) != 0) {
                    tq9 L0 = L0(cx4Var, false, p60Var);
                    if (!L0.isEmpty()) {
                        if (!z4) {
                            return de9.b(2, 0, 0, 0);
                        }
                        g07 g07Var = (g07) L0.get(0);
                        Context context = this.d1;
                        boolean e2 = g07Var.e(context, cx4Var);
                        if (!e2) {
                            for (int i4 = 1; i4 < L0.d; i4++) {
                                g07 g07Var2 = (g07) L0.get(i4);
                                if (g07Var2.e(context, cx4Var)) {
                                    z = false;
                                    g07Var = g07Var2;
                                    break;
                                }
                            }
                        }
                        z = true;
                        z2 = e2;
                        int i5 = z2 ? 4 : 3;
                        if (z2 && g07Var.f(cx4Var)) {
                            i3 = 16;
                        }
                        return i5 | i3 | 32 | (g07Var.g ? 64 : 0) | (z ? 128 : 0) | i;
                    }
                }
            }
            return b;
        }
        i = 0;
        if ("audio/raw".equals(cx4Var.t)) {
        }
        if (((of3) p60Var).j(ghe.I(2, cx4Var.N, cx4Var.P)) != 0) {
        }
        return b;
    }

    public final int J0(cx4 cx4Var) {
        b30 a;
        of3 of3Var = (of3) this.f1;
        if (of3Var.a0) {
            a = b30.d;
        } else {
            f30 b = ((e70) of3Var.r).b(of3Var.i(cx4Var));
            a30 a30Var = new a30();
            a30Var.a = b.a;
            a30Var.b = b.b;
            a30Var.c = b.c;
            a = a30Var.a();
        }
        if (!a.a) {
            return 0;
        }
        int i = a.b ? 1536 : 512;
        return a.c ? i | 2048 : i;
    }

    public final int K0(g07 g07Var, cx4 cx4Var) {
        if ("OMX.google.raw.decoder".equals(g07Var.a) && Build.VERSION.SDK_INT == 23 && !ghe.T(this.d1)) {
            return -1;
        }
        return cx4Var.u;
    }

    @Override // j07
    public xe3 M(g07 g07Var, cx4 cx4Var, cx4 cx4Var2, boolean z) {
        xe3 b = g07Var.b(cx4Var, cx4Var2);
        int i = b.e;
        if (this.a0 == null && E0(cx4Var2)) {
            i |= 32768;
        }
        if (K0(g07Var, cx4Var2) > this.i1) {
            i |= 64;
        }
        int i2 = i;
        return new xe3(g07Var.a, cx4Var, cx4Var2, i2 != 0 ? (byte) 0 : b.d, i2);
    }

    public final void M0() {
        l();
        long h = ((of3) this.f1).h();
        if (h != Long.MIN_VALUE) {
            if (!this.o1) {
                h = Math.max(this.n1, h);
            }
            this.n1 = h;
            this.o1 = false;
        }
    }

    @Override // j07
    public final ArrayList W(cx4 cx4Var, boolean z) {
        tq9 L0 = L0(cx4Var, z, this.f1);
        HashMap hashMap = p07.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new c21(new k07(this.d1, cx4Var, (byte) 0), (byte) 7));
        return arrayList;
    }

    @Override // j07
    public final long X(long j, long j2, boolean z) {
        of3 of3Var = (of3) this.f1;
        boolean z2 = of3Var.n() && this.u1 != -9223372036854775807L;
        if (this.t1) {
            long g = of3Var.g();
            if (this.r1 && z2 && g != -9223372036854775807L) {
                return Math.max(10000L, (long) ((Math.min(g, this.u1 - j) / (k() != null ? k().a : 1.0f)) / 2.0f));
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
    @Override // j07
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final dr Z(g07 g07Var, cx4 cx4Var, MediaCrypto mediaCrypto, float f) {
        boolean z;
        String str;
        int i;
        cx4[] cx4VarArr = this.s;
        cx4VarArr.getClass();
        int K0 = K0(g07Var, cx4Var);
        String str2 = g07Var.a;
        int i2 = 0;
        if (cx4VarArr.length != 1) {
            for (cx4 cx4Var2 : cx4VarArr) {
                if (g07Var.b(cx4Var, cx4Var2).d != 0) {
                    K0 = Math.max(K0, K0(g07Var, cx4Var2));
                }
            }
        }
        this.i1 = K0;
        HashSet hashSet = m67.a;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 24 && "OMX.SEC.aac.dec".equals(str2) && "samsung".equals(Build.MANUFACTURER)) {
            String str3 = Build.DEVICE;
            if (str3.startsWith("zeroflte") || str3.startsWith("herolte") || str3.startsWith("heroqlte")) {
                z = true;
                this.j1 = z;
                this.k1 = !str2.equals("OMX.google.opus.decoder") || str2.equals("c2.android.opus.decoder") || str2.equals("OMX.google.vorbis.decoder") || str2.equals("c2.android.vorbis.decoder");
                String str4 = g07Var.c;
                int i4 = this.i1;
                MediaFormat mediaFormat = new MediaFormat();
                mediaFormat.setString("mime", str4);
                int i5 = cx4Var.N;
                str = cx4Var.t;
                mediaFormat.setInteger("channel-count", i5);
                int i6 = cx4Var.P;
                mediaFormat.setInteger("sample-rate", i6);
                te.B(mediaFormat, cx4Var.w);
                te.s(mediaFormat, "max-input-size", i4);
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
                    Pair c = ap2.c(cx4Var);
                    if (c != null) {
                        te.s(mediaFormat, "profile", ((Integer) c.first).intValue());
                        te.s(mediaFormat, "level", ((Integer) c.second).intValue());
                    }
                    if (i3 <= 28) {
                        mediaFormat.setInteger("ac4-is-sync", 1);
                    }
                }
                p60 p60Var = this.f1;
                if (i3 >= 24) {
                    if (((of3) p60Var).j(ghe.I(4, cx4Var.N, i6)) == 2) {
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
                    j30 j30Var = ((of3) p60Var).r;
                    f20 f20Var = j30Var instanceof e70 ? ((e70) j30Var).g : null;
                    int i7 = 12;
                    if (f20Var == null) {
                        rmf.g("MediaCodecAudioRenderer", "AudioCapabilities from the AudioSink are null, using default stereo output layout.");
                        mediaFormat.setInteger("channel-mask", 12);
                        mediaFormat.setInteger("max-output-channel-count", 2);
                    } else {
                        f16 f16Var = px5.a;
                        t06 t06Var = f20Var.d;
                        int size = t06Var.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 >= size) {
                                i = 0;
                                break;
                            }
                            Object obj = t06Var.get(i8);
                            i8++;
                            Integer num = (Integer) obj;
                            i = num.intValue();
                            if (px5.a.contains(num)) {
                                break;
                            }
                        }
                        if (i != 0) {
                            i7 = i;
                        } else {
                            t06 t06Var2 = f20Var.c;
                            int size2 = t06Var2.size();
                            int i9 = 0;
                            while (true) {
                                if (i9 >= size2) {
                                    break;
                                }
                                Object obj2 = t06Var2.get(i9);
                                i9++;
                                Integer num2 = (Integer) obj2;
                                int intValue = num2.intValue();
                                if (px5.a.contains(num2)) {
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
                this.m1 = ("audio/raw".equals(g07Var.b) || "audio/raw".equals(str)) ? null : cx4Var;
                return new dr(g07Var, mediaFormat, cx4Var, null, mediaCrypto, this.g1);
            }
        }
        z = false;
        this.j1 = z;
        this.k1 = !str2.equals("OMX.google.opus.decoder") || str2.equals("c2.android.opus.decoder") || str2.equals("OMX.google.vorbis.decoder") || str2.equals("c2.android.vorbis.decoder");
        String str42 = g07Var.c;
        int i42 = this.i1;
        MediaFormat mediaFormat2 = new MediaFormat();
        mediaFormat2.setString("mime", str42);
        int i52 = cx4Var.N;
        str = cx4Var.t;
        mediaFormat2.setInteger("channel-count", i52);
        int i62 = cx4Var.P;
        mediaFormat2.setInteger("sample-rate", i62);
        te.B(mediaFormat2, cx4Var.w);
        te.s(mediaFormat2, "max-input-size", i42);
        mediaFormat2.setInteger("priority", 0);
        if (f != -1.0f) {
        }
        if ("audio/ac4".equals(str)) {
        }
        p60 p60Var2 = this.f1;
        if (i3 >= 24) {
        }
        if (i3 >= 32) {
        }
        if (i3 >= 35) {
        }
        if (Objects.equals(str, "audio/iamf")) {
        }
        K(mediaFormat2);
        this.m1 = ("audio/raw".equals(g07Var.b) || "audio/raw".equals(str)) ? null : cx4Var;
        return new dr(g07Var, mediaFormat2, cx4Var, null, mediaCrypto, this.g1);
    }

    @Override // a07
    public final void a(jw8 jw8Var) {
        ((of3) this.f1).C(jw8Var);
    }

    @Override // j07
    public final void a0(te3 te3Var) {
        cx4 cx4Var;
        vl2 vl2Var;
        if (Build.VERSION.SDK_INT < 29 || (cx4Var = te3Var.a) == null || !Objects.equals(cx4Var.t, "audio/opus") || !this.A0) {
            return;
        }
        ByteBuffer byteBuffer = te3Var.f;
        byteBuffer.getClass();
        cx4 cx4Var2 = te3Var.a;
        cx4Var2.getClass();
        int i = cx4Var2.R;
        if (byteBuffer.remaining() == 8) {
            int i2 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
            of3 of3Var = (of3) this.f1;
            c70 c70Var = of3Var.t;
            if (c70Var == null || !c70Var.c() || (vl2Var = of3Var.p) == null || !((i30) vl2Var.e).k) {
                return;
            }
            of3Var.t.d(i, i2);
        }
    }

    @Override // j07, nj0, hx8
    public final void d(int i, Object obj) {
        lv6 lv6Var;
        p60 p60Var = this.f1;
        if (i == 2) {
            obj.getClass();
            float floatValue = ((Float) obj).floatValue();
            of3 of3Var = (of3) p60Var;
            if (of3Var.K != floatValue) {
                of3Var.K = floatValue;
                if (of3Var.p()) {
                    of3Var.t.a.setVolume(of3Var.K);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            c20 c20Var = (c20) obj;
            c20Var.getClass();
            of3 of3Var2 = (of3) p60Var;
            if (of3Var2.u.equals(c20Var)) {
                return;
            }
            of3Var2.u = c20Var;
            if (of3Var2.Y) {
                return;
            }
            of3Var2.v();
            return;
        }
        if (i == 6) {
            nd0 nd0Var = (nd0) obj;
            nd0Var.getClass();
            ((of3) p60Var).A(nd0Var);
            return;
        }
        if (i == 12) {
            AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
            of3 of3Var3 = (of3) p60Var;
            of3Var3.W = audioDeviceInfo;
            c70 c70Var = of3Var3.t;
            if (c70Var != null) {
                c70Var.a.setPreferredDevice(audioDeviceInfo);
                return;
            }
            return;
        }
        if (i == 16) {
            obj.getClass();
            this.s1 = ((Integer) obj).intValue();
            c07 c07Var = this.f0;
            if (c07Var == null || Build.VERSION.SDK_INT < 35) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.s1));
            c07Var.setParameters(bundle);
            return;
        }
        if (i == 9) {
            obj.getClass();
            of3 of3Var4 = (of3) p60Var;
            of3Var4.y = ((Boolean) obj).booleanValue();
            nf3 nf3Var = new nf3(of3Var4.E() ? jw8.d : of3Var4.x, -9223372036854775807L, -9223372036854775807L);
            if (of3Var4.p()) {
                of3Var4.v = nf3Var;
                return;
            } else {
                of3Var4.w = nf3Var;
                return;
            }
        }
        if (i == 10) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            ((of3) p60Var).z(intValue);
            if (Build.VERSION.SDK_INT < 35 || (lv6Var = this.g1) == null) {
                return;
            }
            lv6Var.d(intValue);
            return;
        }
        if (i != 19) {
            if (i != 20) {
                super.d(i, obj);
                return;
            } else {
                obj.getClass();
                ((of3) p60Var).y((j30) obj);
                return;
            }
        }
        obj.getClass();
        int intValue2 = ((Integer) obj).intValue();
        of3 of3Var5 = (of3) p60Var;
        if (intValue2 == 0 || intValue2 == -1) {
            intValue2 = -1;
        }
        if (of3Var5.X != intValue2) {
            of3Var5.X = intValue2;
            of3Var5.v();
        }
    }

    @Override // j07
    public final void g0(Exception exc) {
        rmf.e("MediaCodecAudioRenderer", "Audio codec error", exc);
        sa7 sa7Var = this.e1;
        Handler handler = (Handler) sa7Var.b;
        if (handler != null) {
            handler.post(new a60(sa7Var, exc, (byte) 0));
        }
    }

    @Override // j07
    public final void h0(long j, long j2, String str) {
        sa7 sa7Var = this.e1;
        Handler handler = (Handler) sa7Var.b;
        if (handler != null) {
            handler.post(new e60((Object) sa7Var, (Object) str, j, j2, (byte) 0));
        }
    }

    @Override // nj0
    public final String i() {
        return "MediaCodecAudioRenderer";
    }

    @Override // j07
    public final void i0(yo2 yo2Var) {
        sa7 sa7Var = this.e1;
        Handler handler = (Handler) sa7Var.b;
        if (handler != null) {
            handler.post(new y20(sa7Var, yo2Var, (byte) 4));
        }
    }

    @Override // j07
    public final void j0(String str) {
        sa7 sa7Var = this.e1;
        Handler handler = (Handler) sa7Var.b;
        if (handler != null) {
            handler.post(new y20(sa7Var, str, (byte) 3));
        }
    }

    @Override // a07
    public final jw8 k() {
        return ((of3) this.f1).x;
    }

    @Override // j07
    public final xe3 k0(ti4 ti4Var) {
        cx4 cx4Var = (cx4) ti4Var.c;
        cx4Var.getClass();
        this.l1 = cx4Var;
        xe3 k0 = super.k0(ti4Var);
        sa7 sa7Var = this.e1;
        Handler handler = (Handler) sa7Var.b;
        if (handler != null) {
            handler.post(new h57(sa7Var, cx4Var, k0, (byte) 12));
        }
        return k0;
    }

    @Override // nj0
    public final boolean l() {
        if (!this.N0) {
            return false;
        }
        of3 of3Var = (of3) this.f1;
        if (of3Var.p()) {
            return of3Var.O && !of3Var.n();
        }
        return true;
    }

    @Override // j07
    public final void l0(cx4 cx4Var, MediaFormat mediaFormat) {
        int integer;
        cx4 cx4Var2 = this.m1;
        q06 q06Var = null;
        if (cx4Var2 != null) {
            cx4Var = cx4Var2;
        } else if (this.f0 != null) {
            mediaFormat.getClass();
            String str = cx4Var.t;
            int i = cx4Var.N;
            int H = "audio/raw".equals(str) ? cx4Var.Q : (Build.VERSION.SDK_INT < 24 || !mediaFormat.containsKey("pcm-encoding")) ? mediaFormat.containsKey("v-bits-per-sample") ? ghe.H(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN) : 2 : mediaFormat.getInteger("pcm-encoding");
            int integer2 = mediaFormat.getInteger("channel-count");
            int i2 = cx4Var.O;
            if (i2 == -1 || i != integer2) {
                i2 = -1;
            }
            if (mediaFormat.containsKey("channel-mask") && (integer = mediaFormat.getInteger("channel-mask")) != 0 && Integer.bitCount(integer) == integer2) {
                i2 = integer;
            }
            bx4 bx4Var = new bx4();
            bx4Var.s = vt7.n("audio/raw");
            bx4Var.P = H;
            bx4Var.Q = cx4Var.R;
            bx4Var.R = cx4Var.S;
            bx4Var.l = cx4Var.m;
            bx4Var.a = cx4Var.a;
            bx4Var.b = cx4Var.b;
            bx4Var.c = t06.q(cx4Var.c);
            bx4Var.d = cx4Var.d;
            bx4Var.e = cx4Var.e;
            bx4Var.f = cx4Var.f;
            bx4Var.M = integer2;
            bx4Var.N = i2;
            bx4Var.O = mediaFormat.getInteger("sample-rate");
            cx4Var = new cx4(bx4Var);
            boolean z = this.j1;
            int i3 = cx4Var.N;
            if (z && i3 == 6 && i < 6) {
                i4h.c(i, "Invalid initialCapacity: %s", i >= 0);
                int[] iArr = new int[i];
                int i4 = 0;
                int i5 = 0;
                while (i4 < i) {
                    int i6 = i5 + 1;
                    if (i6 > iArr.length) {
                        int length = iArr.length;
                        if (i6 < 0) {
                            bt7.j("cannot store more than MAX_VALUE elements");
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
                q06Var = i5 == 0 ? q06.c : new q06(iArr, i5);
            } else if (this.k1) {
                if (i3 == 3) {
                    q06Var = fve.a;
                } else if (i3 == 5) {
                    q06Var = fve.b;
                } else if (i3 == 6) {
                    q06Var = fve.c;
                } else if (i3 == 7) {
                    q06Var = fve.d;
                } else if (i3 != 8) {
                    q06 q06Var2 = fve.a;
                } else {
                    q06Var = fve.e;
                }
            }
        }
        try {
            int i8 = Build.VERSION.SDK_INT;
            p60 p60Var = this.f1;
            if (i8 >= 29) {
                if (this.A0) {
                    as9 as9Var = this.d;
                    as9Var.getClass();
                    if (as9Var.a != 0) {
                        as9 as9Var2 = this.d;
                        as9Var2.getClass();
                        byte b = as9Var2.a;
                        of3 of3Var = (of3) p60Var;
                        i4h.q(i8 >= 29);
                        of3Var.i = b;
                    }
                }
                of3 of3Var2 = (of3) p60Var;
                i4h.q(i8 >= 29);
                of3Var2.i = (byte) 0;
            }
            ira iraVar = new ira(cx4Var);
            iraVar.c = q06Var;
            iraVar.d = this.J;
            iraVar.e = this.K;
            ((of3) p60Var).c(iraVar.e());
            G0(this.g0);
        } catch (k60 e) {
            throw e(e, e.a, false, 5001);
        }
    }

    @Override // nj0
    public final boolean m() {
        if (((of3) this.f1).n()) {
            this.v1 = -9223372036854775807L;
            this.w1 = true;
            return true;
        }
        if (!this.w1 || !this.t1 || !n() || j()) {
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

    @Override // j07
    public final void m0(long j) {
        ((of3) this.f1).J = j;
    }

    @Override // a07
    public final long o() {
        if (this.n == 2) {
            M0();
        }
        return this.n1;
    }

    @Override // j07
    public final void o0() {
        ((of3) this.f1).G = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002c, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
    
        r0.f(r3.R0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
    
        throw r1;
     */
    @Override // j07, nj0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p() {
        sa7 sa7Var = this.e1;
        this.p1 = true;
        this.l1 = null;
        this.u1 = -9223372036854775807L;
        this.r1 = false;
        try {
            ((of3) this.f1).f();
        } finally {
            super.p();
        }
    }

    @Override // a07
    public final boolean q() {
        boolean z = this.q1;
        this.q1 = false;
        return z;
    }

    @Override // nj0
    public final void r(boolean z, boolean z2) {
        qe3 qe3Var = new qe3();
        this.R0 = qe3Var;
        sa7 sa7Var = this.e1;
        Handler handler = (Handler) sa7Var.b;
        byte b = 1;
        if (handler != null) {
            handler.post(new b60(sa7Var, qe3Var, b));
        }
        as9 as9Var = this.d;
        as9Var.getClass();
        boolean z3 = as9Var.b;
        p60 p60Var = this.f1;
        if (z3) {
            of3 of3Var = (of3) p60Var;
            i4h.q(of3Var.S);
            if (!of3Var.Y) {
                of3Var.Y = true;
                of3Var.v();
            }
        } else {
            of3 of3Var2 = (of3) p60Var;
            if (of3Var2.Y) {
                of3Var2.Y = false;
                of3Var2.v();
            }
        }
        ex8 ex8Var = this.f;
        ex8Var.getClass();
        of3 of3Var3 = (of3) p60Var;
        of3Var3.m = ex8Var;
        y0c y0cVar = this.h;
        y0cVar.getClass();
        ((e70) of3Var3.r).f = y0cVar;
        of3Var3.n = new kc5(this, (byte) 8);
    }

    @Override // j07
    public final boolean r0(long j, long j2, c07 c07Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, cx4 cx4Var) {
        d07 d07Var;
        int i4;
        int i5;
        byteBuffer.getClass();
        this.u1 = -9223372036854775807L;
        if (this.m1 != null && (i2 & 2) != 0) {
            c07Var.getClass();
            c07Var.i(i);
            return true;
        }
        if (z) {
            if (c07Var != null) {
                c07Var.i(i);
            }
            this.R0.f += i3;
            ((of3) this.f1).G = true;
            return true;
        }
        try {
            try {
                d07Var = this;
                try {
                    ah ahVar = new ah(d07Var, byteBuffer, j3, i3);
                    if (c07Var != null) {
                        c07Var.o(ahVar);
                    } else {
                        ahVar.run();
                    }
                    if (!d07Var.h1.get()) {
                        d07Var.u1 = j3;
                        return false;
                    }
                    if (c07Var != null) {
                        c07Var.i(i);
                    }
                    d07Var.R0.e += i3;
                    return true;
                } catch (l60 e) {
                    e = e;
                    l60 l60Var = e;
                    cx4 cx4Var2 = d07Var.l1;
                    if (d07Var.A0) {
                        as9 as9Var = d07Var.d;
                        as9Var.getClass();
                        if (as9Var.a != 0) {
                            i5 = 5004;
                            throw d07Var.e(l60Var, cx4Var2, l60Var.a, i5);
                        }
                    }
                    i5 = 5001;
                    throw d07Var.e(l60Var, cx4Var2, l60Var.a, i5);
                } catch (o60 e2) {
                    e = e2;
                    o60 o60Var = e;
                    if (d07Var.A0) {
                        as9 as9Var2 = d07Var.d;
                        as9Var2.getClass();
                        if (as9Var2.a != 0) {
                            i4 = 5003;
                            throw d07Var.e(o60Var, cx4Var, o60Var.b, i4);
                        }
                    }
                    i4 = 5002;
                    throw d07Var.e(o60Var, cx4Var, o60Var.b, i4);
                }
            } catch (l60 e3) {
                e = e3;
                d07Var = this;
            } catch (o60 e4) {
                e = e4;
                d07Var = this;
            }
        } catch (RuntimeException e5) {
            throw e5;
        } catch (Exception e6) {
            oga.r(e6);
            return false;
        }
    }

    @Override // j07, nj0
    public final void s(long j, boolean z, boolean z2) {
        super.s(j, z, z2);
        ((of3) this.f1).f();
        this.n1 = j;
        this.u1 = -9223372036854775807L;
        this.v1 = -9223372036854775807L;
        this.w1 = false;
        this.q1 = false;
        this.r1 = false;
        this.o1 = true;
    }

    @Override // nj0
    public final void t() {
        lv6 lv6Var;
        ((e70) ((of3) this.f1).r).d();
        if (Build.VERSION.SDK_INT < 35 || (lv6Var = this.g1) == null) {
            return;
        }
        lv6Var.b();
    }

    @Override // j07
    public final void u0() {
        try {
            ((of3) this.f1).t();
            long j = this.S0.h;
            if (j != -9223372036854775807L) {
                this.u1 = j;
            }
        } catch (o60 e) {
            throw e(e, e.c, e.b, this.A0 ? 5003 : 5002);
        }
    }

    @Override // nj0
    public final void v() {
        p60 p60Var = this.f1;
        this.q1 = false;
        this.r1 = false;
        this.u1 = -9223372036854775807L;
        try {
            try {
                this.A0 = false;
                v0();
                t0();
            } finally {
                sw2.D(this.a0, null);
                this.a0 = null;
            }
        } finally {
            if (this.p1) {
                this.p1 = false;
                ((of3) p60Var).w();
            }
        }
    }

    @Override // nj0
    public final void w() {
        ((of3) this.f1).r();
        this.t1 = true;
    }

    @Override // nj0
    public final void x() {
        M0();
        this.t1 = false;
        ((of3) this.f1).q();
        this.r1 = false;
        this.v1 = -9223372036854775807L;
        this.w1 = false;
    }

    @Override // nj0
    public final a07 h() {
        return this;
    }
}
