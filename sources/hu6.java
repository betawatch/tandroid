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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class hu6 extends nu6 implements eu6 {
    public final Context a1;
    public final vj2 b1;
    public final g50 c1;
    public final qp6 d1;
    public final AtomicBoolean e1;
    public int f1;
    public boolean g1;
    public boolean h1;
    public is4 i1;
    public is4 j1;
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
    public hu6(Context context, fu6 fu6Var, Handler handler, j94 j94Var, g50 g50Var) {
        super(context.getApplicationContext(), 1, fu6Var);
        qp6 qp6Var = Build.VERSION.SDK_INT >= 35 ? new qp6() : null;
        this.a1 = context.getApplicationContext();
        this.c1 = g50Var;
        this.d1 = qp6Var;
        this.p1 = -1000;
        this.b1 = new vj2(handler, j94Var);
        this.e1 = new AtomicBoolean();
        this.r1 = -9223372036854775807L;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    public static gk9 L0(is4 is4Var, boolean z, g50 g50Var) {
        if (is4Var.t == null) {
            jv5 jv5Var = lv5.b;
            return gk9.e;
        }
        if (((zc3) g50Var).j(is4Var) != 0) {
            List e = su6.e("audio/raw", false, false);
            ku6 ku6Var = e.isEmpty() ? null : (ku6) e.get(0);
            if (ku6Var != null) {
                return lv5.u(ku6Var);
            }
        }
        return su6.g(is4Var, z, false);
    }

    @Override // nu6
    public final boolean E0(is4 is4Var) {
        nl9 nl9Var = this.d;
        nl9Var.getClass();
        if (nl9Var.a != 0) {
            int J0 = J0(is4Var);
            if ((J0 & 512) != 0) {
                nl9 nl9Var2 = this.d;
                nl9Var2.getClass();
                if (nl9Var2.a == 2 || (J0 & 1024) != 0 || (is4Var.R == 0 && is4Var.S == 0)) {
                    return true;
                }
            }
        }
        return ((zc3) this.c1).j(is4Var) != 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        if ((r4.isEmpty() ? null : (ku6) r4.get(0)) != null) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0078  */
    @Override // nu6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int F0(is4 is4Var) {
        int i;
        boolean z;
        boolean z2 = true;
        int a = j47.a(1, 0, 0, 0);
        if (!yn7.i(is4Var.t)) {
            return j47.a(0, 0, 0, 0);
        }
        int i2 = is4Var.X;
        boolean z3 = i2 != 0;
        boolean z4 = i2 == 0 || i2 == 2;
        int i3 = 8;
        g50 g50Var = this.c1;
        if (z4) {
            if (z3) {
                List e = su6.e("audio/raw", false, false);
            }
            i = J0(is4Var);
            if (((zc3) g50Var).j(is4Var) != 0) {
                return j47.a(4, 8, 32, i);
            }
            if ("audio/raw".equals(is4Var.t) || ((zc3) g50Var).j(is4Var) != 0) {
                if (((zc3) g50Var).j(spc.G(2, is4Var.N, is4Var.P)) != 0) {
                    gk9 L0 = L0(is4Var, false, g50Var);
                    if (!L0.isEmpty()) {
                        if (!z4) {
                            return j47.a(2, 0, 0, 0);
                        }
                        ku6 ku6Var = (ku6) L0.get(0);
                        Context context = this.a1;
                        boolean e2 = ku6Var.e(context, is4Var);
                        if (!e2) {
                            for (int i4 = 1; i4 < L0.d; i4++) {
                                ku6 ku6Var2 = (ku6) L0.get(i4);
                                if (ku6Var2.e(context, is4Var)) {
                                    z = false;
                                    ku6Var = ku6Var2;
                                    break;
                                }
                            }
                        }
                        z = true;
                        z2 = e2;
                        int i5 = z2 ? 4 : 3;
                        if (z2 && ku6Var.f(is4Var)) {
                            i3 = 16;
                        }
                        return i5 | i3 | 32 | (ku6Var.g ? 64 : 0) | (z ? 128 : 0) | i;
                    }
                }
            }
            return a;
        }
        i = 0;
        if ("audio/raw".equals(is4Var.t)) {
        }
        if (((zc3) g50Var).j(spc.G(2, is4Var.N, is4Var.P)) != 0) {
        }
        return a;
    }

    public final int J0(is4 is4Var) {
        s10 a;
        zc3 zc3Var = (zc3) this.c1;
        if (zc3Var.a0) {
            a = s10.d;
        } else {
            w10 b = ((v50) zc3Var.r).b(zc3Var.i(is4Var));
            r10 r10Var = new r10();
            r10Var.a = b.a;
            r10Var.b = b.b;
            r10Var.c = b.c;
            a = r10Var.a();
        }
        if (!a.a) {
            return 0;
        }
        int i = a.b ? 1536 : 512;
        return a.c ? i | 2048 : i;
    }

    public final int K0(ku6 ku6Var, is4 is4Var) {
        if ("OMX.google.raw.decoder".equals(ku6Var.a) && Build.VERSION.SDK_INT == 23 && !spc.Q(this.a1)) {
            return -1;
        }
        return is4Var.u;
    }

    @Override // nu6
    public mc3 M(ku6 ku6Var, is4 is4Var, is4 is4Var2, boolean z) {
        mc3 b = ku6Var.b(is4Var, is4Var2);
        int i = b.e;
        if (this.X == null && E0(is4Var2)) {
            i |= 32768;
        }
        if (K0(ku6Var, is4Var2) > this.f1) {
            i |= 64;
        }
        int i2 = i;
        return new mc3(ku6Var.a, is4Var, is4Var2, i2 != 0 ? (byte) 0 : b.d, i2);
    }

    public final void M0() {
        n();
        long h = ((zc3) this.c1).h();
        if (h != Long.MIN_VALUE) {
            if (!this.l1) {
                h = Math.max(this.k1, h);
            }
            this.k1 = h;
            this.l1 = false;
        }
    }

    @Override // nu6
    public final ArrayList W(is4 is4Var, boolean z) {
        gk9 L0 = L0(is4Var, z, this.c1);
        HashMap hashMap = su6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new p01(new yo6(this.a1, is4Var, (byte) 2), (byte) 6));
        return arrayList;
    }

    @Override // nu6
    public final long X(long j, long j2, boolean z) {
        zc3 zc3Var = (zc3) this.c1;
        boolean z2 = zc3Var.n() && this.r1 != -9223372036854775807L;
        if (this.q1) {
            long g = zc3Var.g();
            if (this.o1 && z2 && g != -9223372036854775807L) {
                return Math.max(10000L, (long) ((Math.min(g, this.r1 - j) / (f() != null ? f().a : 1.0f)) / 2.0f));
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
    @Override // nu6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final eq Z(ku6 ku6Var, is4 is4Var, MediaCrypto mediaCrypto, float f) {
        boolean z;
        String str;
        int i;
        is4[] is4VarArr = this.s;
        is4VarArr.getClass();
        int K0 = K0(ku6Var, is4Var);
        String str2 = ku6Var.a;
        int i2 = 0;
        if (is4VarArr.length != 1) {
            for (is4 is4Var2 : is4VarArr) {
                if (ku6Var.b(is4Var, is4Var2).d != 0) {
                    K0 = Math.max(K0, K0(ku6Var, is4Var2));
                }
            }
        }
        this.f1 = K0;
        HashSet hashSet = q07.a;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 24 && "OMX.SEC.aac.dec".equals(str2) && "samsung".equals(Build.MANUFACTURER)) {
            String str3 = Build.DEVICE;
            if (str3.startsWith("zeroflte") || str3.startsWith("herolte") || str3.startsWith("heroqlte")) {
                z = true;
                this.g1 = z;
                this.h1 = !str2.equals("OMX.google.opus.decoder") || str2.equals("c2.android.opus.decoder") || str2.equals("OMX.google.vorbis.decoder") || str2.equals("c2.android.vorbis.decoder");
                String str4 = ku6Var.c;
                int i4 = this.f1;
                MediaFormat mediaFormat = new MediaFormat();
                mediaFormat.setString("mime", str4);
                int i5 = is4Var.N;
                str = is4Var.t;
                mediaFormat.setInteger("channel-count", i5);
                int i6 = is4Var.P;
                mediaFormat.setInteger("sample-rate", i6);
                a8f.b(mediaFormat, is4Var.w);
                a8f.a(mediaFormat, "max-input-size", i4);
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
                    Pair b = bn2.b(is4Var);
                    if (b != null) {
                        a8f.a(mediaFormat, "profile", ((Integer) b.first).intValue());
                        a8f.a(mediaFormat, "level", ((Integer) b.second).intValue());
                    }
                    if (i3 <= 28) {
                        mediaFormat.setInteger("ac4-is-sync", 1);
                    }
                }
                g50 g50Var = this.c1;
                if (i3 >= 24) {
                    if (((zc3) g50Var).j(spc.G(4, is4Var.N, i6)) == 2) {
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
                    a20 a20Var = ((zc3) g50Var).r;
                    c10 c10Var = a20Var instanceof v50 ? ((v50) a20Var).g : null;
                    int i7 = 12;
                    if (c10Var == null) {
                        rtd.f("MediaCodecAudioRenderer", "AudioCapabilities from the AudioSink are null, using default stereo output layout.");
                        mediaFormat.setInteger("channel-mask", 12);
                        mediaFormat.setInteger("max-output-channel-count", 2);
                    } else {
                        xv5 xv5Var = ks5.a;
                        lv5 lv5Var = c10Var.d;
                        int size = lv5Var.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 >= size) {
                                i = 0;
                                break;
                            }
                            Object obj = lv5Var.get(i8);
                            i8++;
                            Integer num = (Integer) obj;
                            i = num.intValue();
                            if (ks5.a.contains(num)) {
                                break;
                            }
                        }
                        if (i != 0) {
                            i7 = i;
                        } else {
                            lv5 lv5Var2 = c10Var.c;
                            int size2 = lv5Var2.size();
                            int i9 = 0;
                            while (true) {
                                if (i9 >= size2) {
                                    break;
                                }
                                Object obj2 = lv5Var2.get(i9);
                                i9++;
                                Integer num2 = (Integer) obj2;
                                int intValue = num2.intValue();
                                if (ks5.a.contains(num2)) {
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
                this.j1 = ("audio/raw".equals(ku6Var.b) || "audio/raw".equals(str)) ? null : is4Var;
                return new eq(ku6Var, mediaFormat, is4Var, null, mediaCrypto, this.d1);
            }
        }
        z = false;
        this.g1 = z;
        this.h1 = !str2.equals("OMX.google.opus.decoder") || str2.equals("c2.android.opus.decoder") || str2.equals("OMX.google.vorbis.decoder") || str2.equals("c2.android.vorbis.decoder");
        String str42 = ku6Var.c;
        int i42 = this.f1;
        MediaFormat mediaFormat2 = new MediaFormat();
        mediaFormat2.setString("mime", str42);
        int i52 = is4Var.N;
        str = is4Var.t;
        mediaFormat2.setInteger("channel-count", i52);
        int i62 = is4Var.P;
        mediaFormat2.setInteger("sample-rate", i62);
        a8f.b(mediaFormat2, is4Var.w);
        a8f.a(mediaFormat2, "max-input-size", i42);
        mediaFormat2.setInteger("priority", 0);
        if (f != -1.0f) {
        }
        if ("audio/ac4".equals(str)) {
        }
        g50 g50Var2 = this.c1;
        if (i3 >= 24) {
        }
        if (i3 >= 32) {
        }
        if (i3 >= 35) {
        }
        if (Objects.equals(str, "audio/iamf")) {
        }
        K(mediaFormat2);
        this.j1 = ("audio/raw".equals(ku6Var.b) || "audio/raw".equals(str)) ? null : is4Var;
        return new eq(ku6Var, mediaFormat2, is4Var, null, mediaCrypto, this.d1);
    }

    @Override // nu6
    public final void a0(ic3 ic3Var) {
        is4 is4Var;
        yj2 yj2Var;
        if (Build.VERSION.SDK_INT < 29 || (is4Var = ic3Var.a) == null || !Objects.equals(is4Var.t, "audio/opus") || !this.x0) {
            return;
        }
        ByteBuffer byteBuffer = ic3Var.f;
        byteBuffer.getClass();
        is4 is4Var2 = ic3Var.a;
        is4Var2.getClass();
        int i = is4Var2.R;
        if (byteBuffer.remaining() == 8) {
            int i2 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
            zc3 zc3Var = (zc3) this.c1;
            t50 t50Var = zc3Var.t;
            if (t50Var == null || !t50Var.c() || (yj2Var = zc3Var.p) == null || !((z10) yj2Var.e).k) {
                return;
            }
            zc3Var.t.d(i, i2);
        }
    }

    @Override // eu6
    public final void b(bq8 bq8Var) {
        ((zc3) this.c1).C(bq8Var);
    }

    @Override // nu6, ei0, yq8
    public final void d(int i, Object obj) {
        qp6 qp6Var;
        g50 g50Var = this.c1;
        if (i == 2) {
            obj.getClass();
            float floatValue = ((Float) obj).floatValue();
            zc3 zc3Var = (zc3) g50Var;
            if (zc3Var.K != floatValue) {
                zc3Var.K = floatValue;
                if (zc3Var.p()) {
                    zc3Var.t.a.setVolume(zc3Var.K);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            z00 z00Var = (z00) obj;
            z00Var.getClass();
            zc3 zc3Var2 = (zc3) g50Var;
            if (zc3Var2.u.equals(z00Var)) {
                return;
            }
            zc3Var2.u = z00Var;
            if (zc3Var2.Y) {
                return;
            }
            zc3Var2.v();
            return;
        }
        if (i == 6) {
            ec0 ec0Var = (ec0) obj;
            ec0Var.getClass();
            ((zc3) g50Var).A(ec0Var);
            return;
        }
        if (i == 12) {
            AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
            zc3 zc3Var3 = (zc3) g50Var;
            zc3Var3.W = audioDeviceInfo;
            t50 t50Var = zc3Var3.t;
            if (t50Var != null) {
                t50Var.a.setPreferredDevice(audioDeviceInfo);
                return;
            }
            return;
        }
        if (i == 16) {
            obj.getClass();
            this.p1 = ((Integer) obj).intValue();
            gu6 gu6Var = this.c0;
            if (gu6Var == null || Build.VERSION.SDK_INT < 35) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.p1));
            gu6Var.setParameters(bundle);
            return;
        }
        if (i == 9) {
            obj.getClass();
            zc3 zc3Var4 = (zc3) g50Var;
            zc3Var4.y = ((Boolean) obj).booleanValue();
            yc3 yc3Var = new yc3(zc3Var4.E() ? bq8.d : zc3Var4.x, -9223372036854775807L, -9223372036854775807L);
            if (zc3Var4.p()) {
                zc3Var4.v = yc3Var;
                return;
            } else {
                zc3Var4.w = yc3Var;
                return;
            }
        }
        if (i == 10) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            ((zc3) g50Var).z(intValue);
            if (Build.VERSION.SDK_INT < 35 || (qp6Var = this.d1) == null) {
                return;
            }
            qp6Var.d(intValue);
            return;
        }
        if (i != 19) {
            if (i != 20) {
                super.d(i, obj);
                return;
            } else {
                obj.getClass();
                ((zc3) g50Var).y((a20) obj);
                return;
            }
        }
        obj.getClass();
        int intValue2 = ((Integer) obj).intValue();
        zc3 zc3Var5 = (zc3) g50Var;
        if (intValue2 == 0 || intValue2 == -1) {
            intValue2 = -1;
        }
        if (zc3Var5.X != intValue2) {
            zc3Var5.X = intValue2;
            zc3Var5.v();
        }
    }

    @Override // eu6
    public final bq8 f() {
        return ((zc3) this.c1).x;
    }

    @Override // eu6
    public final long g() {
        if (this.n == 2) {
            M0();
        }
        return this.k1;
    }

    @Override // nu6
    public final void g0(Exception exc) {
        rtd.d("MediaCodecAudioRenderer", "Audio codec error", exc);
        vj2 vj2Var = this.b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new s40(vj2Var, exc, (byte) 0));
        }
    }

    @Override // eu6
    public final boolean h() {
        boolean z = this.n1;
        this.n1 = false;
        return z;
    }

    @Override // nu6
    public final void h0(long j, long j2, String str) {
        vj2 vj2Var = this.b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new w40((Object) vj2Var, (Object) str, j, j2, (byte) 0));
        }
    }

    @Override // nu6
    public final void i0(zm2 zm2Var) {
        vj2 vj2Var = this.b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new d40(vj2Var, zm2Var, (byte) 3));
        }
    }

    @Override // nu6
    public final void j0(String str) {
        vj2 vj2Var = this.b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new d40(vj2Var, str, (byte) 2));
        }
    }

    @Override // nu6
    public final mc3 k0(fn4 fn4Var) {
        is4 is4Var = (is4) fn4Var.c;
        is4Var.getClass();
        this.i1 = is4Var;
        mc3 k0 = super.k0(fn4Var);
        vj2 vj2Var = this.b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new lz6(vj2Var, is4Var, k0, (byte) 12));
        }
        return k0;
    }

    @Override // ei0
    public final String l() {
        return "MediaCodecAudioRenderer";
    }

    @Override // nu6
    public final void l0(is4 is4Var, MediaFormat mediaFormat) {
        int integer;
        is4 is4Var2 = this.j1;
        hv5 hv5Var = null;
        if (is4Var2 != null) {
            is4Var = is4Var2;
        } else if (this.c0 != null) {
            mediaFormat.getClass();
            String str = is4Var.t;
            int i = is4Var.N;
            int F = "audio/raw".equals(str) ? is4Var.Q : (Build.VERSION.SDK_INT < 24 || !mediaFormat.containsKey("pcm-encoding")) ? mediaFormat.containsKey("v-bits-per-sample") ? spc.F(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN) : 2 : mediaFormat.getInteger("pcm-encoding");
            int integer2 = mediaFormat.getInteger("channel-count");
            int i2 = is4Var.O;
            if (i2 == -1 || i != integer2) {
                i2 = -1;
            }
            if (mediaFormat.containsKey("channel-mask") && (integer = mediaFormat.getInteger("channel-mask")) != 0 && Integer.bitCount(integer) == integer2) {
                i2 = integer;
            }
            hs4 hs4Var = new hs4();
            hs4Var.s = yn7.n("audio/raw");
            hs4Var.P = F;
            hs4Var.Q = is4Var.R;
            hs4Var.R = is4Var.S;
            hs4Var.l = is4Var.m;
            hs4Var.a = is4Var.a;
            hs4Var.b = is4Var.b;
            hs4Var.c = lv5.q(is4Var.c);
            hs4Var.d = is4Var.d;
            hs4Var.e = is4Var.e;
            hs4Var.f = is4Var.f;
            hs4Var.M = integer2;
            hs4Var.N = i2;
            hs4Var.O = mediaFormat.getInteger("sample-rate");
            is4Var = new is4(hs4Var);
            boolean z = this.g1;
            int i3 = is4Var.N;
            if (z && i3 == 6 && i < 6) {
                vaf.c(i, "Invalid initialCapacity: %s", i >= 0);
                int[] iArr = new int[i];
                int i4 = 0;
                int i5 = 0;
                while (i4 < i) {
                    int i6 = i5 + 1;
                    if (i6 > iArr.length) {
                        int length = iArr.length;
                        if (i6 < 0) {
                            o67.b("cannot store more than MAX_VALUE elements");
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
                hv5Var = i5 == 0 ? hv5.c : new hv5(iArr, i5);
            } else if (this.h1) {
                if (i3 == 3) {
                    hv5Var = k2d.a;
                } else if (i3 == 5) {
                    hv5Var = k2d.b;
                } else if (i3 == 6) {
                    hv5Var = k2d.c;
                } else if (i3 == 7) {
                    hv5Var = k2d.d;
                } else if (i3 != 8) {
                    hv5 hv5Var2 = k2d.a;
                } else {
                    hv5Var = k2d.e;
                }
            }
        }
        try {
            int i8 = Build.VERSION.SDK_INT;
            g50 g50Var = this.c1;
            if (i8 >= 29) {
                if (this.x0) {
                    nl9 nl9Var = this.d;
                    nl9Var.getClass();
                    if (nl9Var.a != 0) {
                        nl9 nl9Var2 = this.d;
                        nl9Var2.getClass();
                        byte b = nl9Var2.a;
                        zc3 zc3Var = (zc3) g50Var;
                        vaf.p(i8 >= 29);
                        zc3Var.i = b;
                    }
                }
                zc3 zc3Var2 = (zc3) g50Var;
                vaf.p(i8 >= 29);
                zc3Var2.i = (byte) 0;
            }
            yja yjaVar = new yja(is4Var);
            yjaVar.c = hv5Var;
            yjaVar.d = this.G;
            yjaVar.e = this.H;
            ((zc3) g50Var).c(yjaVar.i());
            G0(this.d0);
        } catch (b50 e) {
            throw e(e, e.a, false, 5001);
        }
    }

    @Override // nu6
    public final void m0(long j) {
        ((zc3) this.c1).J = j;
    }

    @Override // ei0
    public final boolean n() {
        if (!this.K0) {
            return false;
        }
        zc3 zc3Var = (zc3) this.c1;
        if (zc3Var.p()) {
            return zc3Var.O && !zc3Var.n();
        }
        return true;
    }

    @Override // ei0
    public final boolean o() {
        if (((zc3) this.c1).n()) {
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

    @Override // nu6
    public final void o0() {
        ((zc3) this.c1).G = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002c, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
    
        r0.A(r3.O0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
    
        throw r1;
     */
    @Override // nu6, ei0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q() {
        vj2 vj2Var = this.b1;
        this.m1 = true;
        this.i1 = null;
        this.r1 = -9223372036854775807L;
        this.o1 = false;
        try {
            ((zc3) this.c1).f();
        } finally {
            super.q();
        }
    }

    @Override // ei0
    public final void r(boolean z, boolean z2) {
        fc3 fc3Var = new fc3();
        this.O0 = fc3Var;
        vj2 vj2Var = this.b1;
        Handler handler = (Handler) vj2Var.b;
        byte b = 1;
        if (handler != null) {
            handler.post(new t40(vj2Var, fc3Var, b));
        }
        nl9 nl9Var = this.d;
        nl9Var.getClass();
        boolean z3 = nl9Var.b;
        g50 g50Var = this.c1;
        if (z3) {
            zc3 zc3Var = (zc3) g50Var;
            vaf.p(zc3Var.S);
            if (!zc3Var.Y) {
                zc3Var.Y = true;
                zc3Var.v();
            }
        } else {
            zc3 zc3Var2 = (zc3) g50Var;
            if (zc3Var2.Y) {
                zc3Var2.Y = false;
                zc3Var2.v();
            }
        }
        vq8 vq8Var = this.f;
        vq8Var.getClass();
        zc3 zc3Var3 = (zc3) g50Var;
        zc3Var3.m = vq8Var;
        itb itbVar = this.h;
        itbVar.getClass();
        ((v50) zc3Var3.r).f = itbVar;
        zc3Var3.n = new gm3(this, (byte) 19);
    }

    @Override // nu6
    public final boolean r0(long j, long j2, gu6 gu6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, is4 is4Var) {
        hu6 hu6Var;
        int i4;
        int i5;
        byteBuffer.getClass();
        this.r1 = -9223372036854775807L;
        if (this.j1 != null && (i2 & 2) != 0) {
            gu6Var.getClass();
            gu6Var.g(i);
            return true;
        }
        if (z) {
            if (gu6Var != null) {
                gu6Var.g(i);
            }
            this.O0.f += i3;
            ((zc3) this.c1).G = true;
            return true;
        }
        try {
            try {
                hu6Var = this;
                try {
                    ag agVar = new ag(hu6Var, byteBuffer, j3, i3);
                    if (gu6Var != null) {
                        gu6Var.m(agVar);
                    } else {
                        agVar.run();
                    }
                    if (!hu6Var.e1.get()) {
                        hu6Var.r1 = j3;
                        return false;
                    }
                    if (gu6Var != null) {
                        gu6Var.g(i);
                    }
                    hu6Var.O0.e += i3;
                    return true;
                } catch (c50 e) {
                    e = e;
                    c50 c50Var = e;
                    is4 is4Var2 = hu6Var.i1;
                    if (hu6Var.x0) {
                        nl9 nl9Var = hu6Var.d;
                        nl9Var.getClass();
                        if (nl9Var.a != 0) {
                            i5 = 5004;
                            throw hu6Var.e(c50Var, is4Var2, c50Var.a, i5);
                        }
                    }
                    i5 = 5001;
                    throw hu6Var.e(c50Var, is4Var2, c50Var.a, i5);
                } catch (f50 e2) {
                    e = e2;
                    f50 f50Var = e;
                    if (hu6Var.x0) {
                        nl9 nl9Var2 = hu6Var.d;
                        nl9Var2.getClass();
                        if (nl9Var2.a != 0) {
                            i4 = 5003;
                            throw hu6Var.e(f50Var, is4Var, f50Var.b, i4);
                        }
                    }
                    i4 = 5002;
                    throw hu6Var.e(f50Var, is4Var, f50Var.b, i4);
                }
            } catch (RuntimeException e3) {
                throw e3;
            } catch (Exception e4) {
                ila.m(e4);
                return false;
            }
        } catch (c50 e5) {
            e = e5;
            hu6Var = this;
        } catch (f50 e6) {
            e = e6;
            hu6Var = this;
        }
    }

    @Override // nu6, ei0
    public final void s(long j, boolean z, boolean z2) {
        super.s(j, z, z2);
        ((zc3) this.c1).f();
        this.k1 = j;
        this.r1 = -9223372036854775807L;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
        this.n1 = false;
        this.o1 = false;
        this.l1 = true;
    }

    @Override // ei0
    public final void t() {
        qp6 qp6Var;
        ((v50) ((zc3) this.c1).r).d();
        if (Build.VERSION.SDK_INT < 35 || (qp6Var = this.d1) == null) {
            return;
        }
        qp6Var.b();
    }

    @Override // nu6
    public final void u0() {
        try {
            ((zc3) this.c1).t();
            long j = this.P0.h;
            if (j != -9223372036854775807L) {
                this.r1 = j;
            }
        } catch (f50 e) {
            throw e(e, e.c, e.b, this.x0 ? 5003 : 5002);
        }
    }

    @Override // ei0
    public final void v() {
        g50 g50Var = this.c1;
        this.n1 = false;
        this.o1 = false;
        this.r1 = -9223372036854775807L;
        try {
            try {
                this.x0 = false;
                v0();
                t0();
            } finally {
                xu2.C(this.X, null);
                this.X = null;
            }
        } finally {
            if (this.m1) {
                this.m1 = false;
                ((zc3) g50Var).w();
            }
        }
    }

    @Override // ei0
    public final void w() {
        ((zc3) this.c1).r();
        this.q1 = true;
    }

    @Override // ei0
    public final void x() {
        M0();
        this.q1 = false;
        ((zc3) this.c1).q();
        this.o1 = false;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    @Override // ei0
    public final eu6 k() {
        return this;
    }
}
