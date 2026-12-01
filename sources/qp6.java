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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class qp6 extends wp6 implements np6 {
    public final Context a1;
    public final ni2 b1;
    public final h40 c1;
    public final ml6 d1;
    public final AtomicBoolean e1;
    public int f1;
    public boolean g1;
    public boolean h1;
    public kq4 i1;
    public kq4 j1;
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
    public qp6(Context context, op6 op6Var, Handler handler, u74 u74Var, h40 h40Var) {
        super(context.getApplicationContext(), 1, op6Var);
        ml6 ml6Var = Build.VERSION.SDK_INT >= 35 ? new ml6() : null;
        this.a1 = context.getApplicationContext();
        this.c1 = h40Var;
        this.d1 = ml6Var;
        this.p1 = -1000;
        this.b1 = new ni2(handler, u74Var);
        this.e1 = new AtomicBoolean();
        this.r1 = -9223372036854775807L;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    public static ce9 L0(kq4 kq4Var, boolean z, h40 h40Var) {
        if (kq4Var.t == null) {
            nr5 nr5Var = pr5.b;
            return ce9.e;
        }
        if (((pb3) h40Var).j(kq4Var) != 0) {
            List e = cq6.e("audio/raw", false, false);
            tp6 tp6Var = e.isEmpty() ? null : (tp6) e.get(0);
            if (tp6Var != null) {
                return pr5.u(tp6Var);
            }
        }
        return cq6.g(kq4Var, z, false);
    }

    @Override // wp6
    public final boolean E0(kq4 kq4Var) {
        jf9 jf9Var = this.d;
        jf9Var.getClass();
        if (jf9Var.a != 0) {
            int J0 = J0(kq4Var);
            if ((J0 & 512) != 0) {
                jf9 jf9Var2 = this.d;
                jf9Var2.getClass();
                if (jf9Var2.a == 2 || (J0 & 1024) != 0 || (kq4Var.R == 0 && kq4Var.S == 0)) {
                    return true;
                }
            }
        }
        return ((pb3) this.c1).j(kq4Var) != 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        if ((r4.isEmpty() ? null : (tp6) r4.get(0)) != null) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0078  */
    @Override // wp6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int F0(kq4 kq4Var) {
        int i;
        boolean z;
        boolean z2 = true;
        int a = sw6.a(1, 0, 0, 0);
        if (!pj7.i(kq4Var.t)) {
            return sw6.a(0, 0, 0, 0);
        }
        int i2 = kq4Var.X;
        boolean z3 = i2 != 0;
        boolean z4 = i2 == 0 || i2 == 2;
        int i3 = 8;
        h40 h40Var = this.c1;
        if (z4) {
            if (z3) {
                List e = cq6.e("audio/raw", false, false);
            }
            i = J0(kq4Var);
            if (((pb3) h40Var).j(kq4Var) != 0) {
                return sw6.a(4, 8, 32, i);
            }
            if ("audio/raw".equals(kq4Var.t) || ((pb3) h40Var).j(kq4Var) != 0) {
                if (((pb3) h40Var).j(jhc.G(2, kq4Var.N, kq4Var.P)) != 0) {
                    ce9 L0 = L0(kq4Var, false, h40Var);
                    if (!L0.isEmpty()) {
                        if (!z4) {
                            return sw6.a(2, 0, 0, 0);
                        }
                        tp6 tp6Var = (tp6) L0.get(0);
                        Context context = this.a1;
                        boolean e2 = tp6Var.e(context, kq4Var);
                        if (!e2) {
                            for (int i4 = 1; i4 < L0.d; i4++) {
                                tp6 tp6Var2 = (tp6) L0.get(i4);
                                if (tp6Var2.e(context, kq4Var)) {
                                    z = false;
                                    tp6Var = tp6Var2;
                                    break;
                                }
                            }
                        }
                        z = true;
                        z2 = e2;
                        int i5 = z2 ? 4 : 3;
                        if (z2 && tp6Var.f(kq4Var)) {
                            i3 = 16;
                        }
                        return i5 | i3 | 32 | (tp6Var.g ? 64 : 0) | (z ? 128 : 0) | i;
                    }
                }
            }
            return a;
        }
        i = 0;
        if ("audio/raw".equals(kq4Var.t)) {
        }
        if (((pb3) h40Var).j(jhc.G(2, kq4Var.N, kq4Var.P)) != 0) {
        }
        return a;
    }

    public final int J0(kq4 kq4Var) {
        v00 a;
        pb3 pb3Var = (pb3) this.c1;
        if (pb3Var.a0) {
            a = v00.d;
        } else {
            z00 b = ((w40) pb3Var.r).b(pb3Var.i(kq4Var));
            u00 u00Var = new u00();
            u00Var.a = b.a;
            u00Var.b = b.b;
            u00Var.c = b.c;
            a = u00Var.a();
        }
        if (!a.a) {
            return 0;
        }
        int i = a.b ? 1536 : 512;
        return a.c ? i | 2048 : i;
    }

    public final int K0(tp6 tp6Var, kq4 kq4Var) {
        if ("OMX.google.raw.decoder".equals(tp6Var.a) && Build.VERSION.SDK_INT == 23 && !jhc.Q(this.a1)) {
            return -1;
        }
        return kq4Var.u;
    }

    @Override // wp6
    public cb3 M(tp6 tp6Var, kq4 kq4Var, kq4 kq4Var2, boolean z) {
        cb3 b = tp6Var.b(kq4Var, kq4Var2);
        int i = b.e;
        if (this.X == null && E0(kq4Var2)) {
            i |= 32768;
        }
        if (K0(tp6Var, kq4Var2) > this.f1) {
            i |= 64;
        }
        int i2 = i;
        return new cb3(tp6Var.a, kq4Var, kq4Var2, i2 != 0 ? (byte) 0 : b.d, i2);
    }

    public final void M0() {
        n();
        long h = ((pb3) this.c1).h();
        if (h != Long.MIN_VALUE) {
            if (!this.l1) {
                h = Math.max(this.k1, h);
            }
            this.k1 = h;
            this.l1 = false;
        }
    }

    @Override // wp6
    public final ArrayList W(kq4 kq4Var, boolean z) {
        ce9 L0 = L0(kq4Var, z, this.c1);
        HashMap hashMap = cq6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new vz0(new xp6(this.a1, kq4Var, (byte) 0), (byte) 5));
        return arrayList;
    }

    @Override // wp6
    public final long X(long j, long j2, boolean z) {
        pb3 pb3Var = (pb3) this.c1;
        boolean z2 = pb3Var.n() && this.r1 != -9223372036854775807L;
        if (this.q1) {
            long g = pb3Var.g();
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
    @Override // wp6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final dp Z(tp6 tp6Var, kq4 kq4Var, MediaCrypto mediaCrypto, float f) {
        boolean z;
        String str;
        int i;
        kq4[] kq4VarArr = this.s;
        kq4VarArr.getClass();
        int K0 = K0(tp6Var, kq4Var);
        String str2 = tp6Var.a;
        int i2 = 0;
        if (kq4VarArr.length != 1) {
            for (kq4 kq4Var2 : kq4VarArr) {
                if (tp6Var.b(kq4Var, kq4Var2).d != 0) {
                    K0 = Math.max(K0, K0(tp6Var, kq4Var2));
                }
            }
        }
        this.f1 = K0;
        HashSet hashSet = kw6.a;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 24 && "OMX.SEC.aac.dec".equals(str2) && "samsung".equals(Build.MANUFACTURER)) {
            String str3 = Build.DEVICE;
            if (str3.startsWith("zeroflte") || str3.startsWith("herolte") || str3.startsWith("heroqlte")) {
                z = true;
                this.g1 = z;
                this.h1 = !str2.equals("OMX.google.opus.decoder") || str2.equals("c2.android.opus.decoder") || str2.equals("OMX.google.vorbis.decoder") || str2.equals("c2.android.vorbis.decoder");
                String str4 = tp6Var.c;
                int i4 = this.f1;
                MediaFormat mediaFormat = new MediaFormat();
                mediaFormat.setString("mime", str4);
                int i5 = kq4Var.N;
                str = kq4Var.t;
                mediaFormat.setInteger("channel-count", i5);
                int i6 = kq4Var.P;
                mediaFormat.setInteger("sample-rate", i6);
                gze.b(mediaFormat, kq4Var.w);
                gze.a(mediaFormat, "max-input-size", i4);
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
                    Pair b = ul2.b(kq4Var);
                    if (b != null) {
                        gze.a(mediaFormat, "profile", ((Integer) b.first).intValue());
                        gze.a(mediaFormat, "level", ((Integer) b.second).intValue());
                    }
                    if (i3 <= 28) {
                        mediaFormat.setInteger("ac4-is-sync", 1);
                    }
                }
                h40 h40Var = this.c1;
                if (i3 >= 24) {
                    if (((pb3) h40Var).j(jhc.G(4, kq4Var.N, i6)) == 2) {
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
                    d10 d10Var = ((pb3) h40Var).r;
                    d00 d00Var = d10Var instanceof w40 ? ((w40) d10Var).g : null;
                    int i7 = 12;
                    if (d00Var == null) {
                        ald.f("MediaCodecAudioRenderer", "AudioCapabilities from the AudioSink are null, using default stereo output layout.");
                        mediaFormat.setInteger("channel-mask", 12);
                        mediaFormat.setInteger("max-output-channel-count", 2);
                    } else {
                        bs5 bs5Var = no5.a;
                        pr5 pr5Var = d00Var.d;
                        int size = pr5Var.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 >= size) {
                                i = 0;
                                break;
                            }
                            Object obj = pr5Var.get(i8);
                            i8++;
                            Integer num = (Integer) obj;
                            i = num.intValue();
                            if (no5.a.contains(num)) {
                                break;
                            }
                        }
                        if (i != 0) {
                            i7 = i;
                        } else {
                            pr5 pr5Var2 = d00Var.c;
                            int size2 = pr5Var2.size();
                            int i9 = 0;
                            while (true) {
                                if (i9 >= size2) {
                                    break;
                                }
                                Object obj2 = pr5Var2.get(i9);
                                i9++;
                                Integer num2 = (Integer) obj2;
                                int intValue = num2.intValue();
                                if (no5.a.contains(num2)) {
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
                this.j1 = ("audio/raw".equals(tp6Var.b) || "audio/raw".equals(str)) ? null : kq4Var;
                return new dp(tp6Var, mediaFormat, kq4Var, null, mediaCrypto, this.d1);
            }
        }
        z = false;
        this.g1 = z;
        this.h1 = !str2.equals("OMX.google.opus.decoder") || str2.equals("c2.android.opus.decoder") || str2.equals("OMX.google.vorbis.decoder") || str2.equals("c2.android.vorbis.decoder");
        String str42 = tp6Var.c;
        int i42 = this.f1;
        MediaFormat mediaFormat2 = new MediaFormat();
        mediaFormat2.setString("mime", str42);
        int i52 = kq4Var.N;
        str = kq4Var.t;
        mediaFormat2.setInteger("channel-count", i52);
        int i62 = kq4Var.P;
        mediaFormat2.setInteger("sample-rate", i62);
        gze.b(mediaFormat2, kq4Var.w);
        gze.a(mediaFormat2, "max-input-size", i42);
        mediaFormat2.setInteger("priority", 0);
        if (f != -1.0f) {
        }
        if ("audio/ac4".equals(str)) {
        }
        h40 h40Var2 = this.c1;
        if (i3 >= 24) {
        }
        if (i3 >= 32) {
        }
        if (i3 >= 35) {
        }
        if (Objects.equals(str, "audio/iamf")) {
        }
        K(mediaFormat2);
        this.j1 = ("audio/raw".equals(tp6Var.b) || "audio/raw".equals(str)) ? null : kq4Var;
        return new dp(tp6Var, mediaFormat2, kq4Var, null, mediaCrypto, this.d1);
    }

    @Override // wp6
    public final void a0(ya3 ya3Var) {
        kq4 kq4Var;
        qi2 qi2Var;
        if (Build.VERSION.SDK_INT < 29 || (kq4Var = ya3Var.a) == null || !Objects.equals(kq4Var.t, "audio/opus") || !this.x0) {
            return;
        }
        ByteBuffer byteBuffer = ya3Var.f;
        byteBuffer.getClass();
        kq4 kq4Var2 = ya3Var.a;
        kq4Var2.getClass();
        int i = kq4Var2.R;
        if (byteBuffer.remaining() == 8) {
            int i2 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
            pb3 pb3Var = (pb3) this.c1;
            u40 u40Var = pb3Var.t;
            if (u40Var == null || !u40Var.c() || (qi2Var = pb3Var.p) == null || !((c10) qi2Var.e).k) {
                return;
            }
            pb3Var.t.d(i, i2);
        }
    }

    @Override // np6
    public final void c(ck8 ck8Var) {
        ((pb3) this.c1).C(ck8Var);
    }

    @Override // wp6, fh0, zk8
    public final void d(int i, Object obj) {
        ml6 ml6Var;
        h40 h40Var = this.c1;
        if (i == 2) {
            obj.getClass();
            float floatValue = ((Float) obj).floatValue();
            pb3 pb3Var = (pb3) h40Var;
            if (pb3Var.K != floatValue) {
                pb3Var.K = floatValue;
                if (pb3Var.p()) {
                    pb3Var.t.a.setVolume(pb3Var.K);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            a00 a00Var = (a00) obj;
            a00Var.getClass();
            pb3 pb3Var2 = (pb3) h40Var;
            if (pb3Var2.u.equals(a00Var)) {
                return;
            }
            pb3Var2.u = a00Var;
            if (pb3Var2.Y) {
                return;
            }
            pb3Var2.v();
            return;
        }
        if (i == 6) {
            fb0 fb0Var = (fb0) obj;
            fb0Var.getClass();
            ((pb3) h40Var).A(fb0Var);
            return;
        }
        if (i == 12) {
            AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
            pb3 pb3Var3 = (pb3) h40Var;
            pb3Var3.W = audioDeviceInfo;
            u40 u40Var = pb3Var3.t;
            if (u40Var != null) {
                u40Var.a.setPreferredDevice(audioDeviceInfo);
                return;
            }
            return;
        }
        if (i == 16) {
            obj.getClass();
            this.p1 = ((Integer) obj).intValue();
            pp6 pp6Var = this.c0;
            if (pp6Var == null || Build.VERSION.SDK_INT < 35) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.p1));
            pp6Var.setParameters(bundle);
            return;
        }
        if (i == 9) {
            obj.getClass();
            pb3 pb3Var4 = (pb3) h40Var;
            pb3Var4.y = ((Boolean) obj).booleanValue();
            ob3 ob3Var = new ob3(pb3Var4.E() ? ck8.d : pb3Var4.x, -9223372036854775807L, -9223372036854775807L);
            if (pb3Var4.p()) {
                pb3Var4.v = ob3Var;
                return;
            } else {
                pb3Var4.w = ob3Var;
                return;
            }
        }
        if (i == 10) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            ((pb3) h40Var).z(intValue);
            if (Build.VERSION.SDK_INT < 35 || (ml6Var = this.d1) == null) {
                return;
            }
            ml6Var.d(intValue);
            return;
        }
        if (i != 19) {
            if (i != 20) {
                super.d(i, obj);
                return;
            } else {
                obj.getClass();
                ((pb3) h40Var).y((d10) obj);
                return;
            }
        }
        obj.getClass();
        int intValue2 = ((Integer) obj).intValue();
        pb3 pb3Var5 = (pb3) h40Var;
        if (intValue2 == 0 || intValue2 == -1) {
            intValue2 = -1;
        }
        if (pb3Var5.X != intValue2) {
            pb3Var5.X = intValue2;
            pb3Var5.v();
        }
    }

    @Override // wp6
    public final void g0(Exception exc) {
        ald.d("MediaCodecAudioRenderer", "Audio codec error", exc);
        ni2 ni2Var = this.b1;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new t30(ni2Var, exc, (byte) 0));
        }
    }

    @Override // wp6
    public final void h0(long j, long j2, String str) {
        ni2 ni2Var = this.b1;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new x30((Object) ni2Var, (Object) str, j, j2, (byte) 0));
        }
    }

    @Override // np6
    public final ck8 i() {
        return ((pb3) this.c1).x;
    }

    @Override // wp6
    public final void i0(sl2 sl2Var) {
        ni2 ni2Var = this.b1;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new j30(ni2Var, sl2Var, (byte) 2));
        }
    }

    @Override // np6
    public final long j() {
        if (this.n == 2) {
            M0();
        }
        return this.k1;
    }

    @Override // wp6
    public final void j0(String str) {
        ni2 ni2Var = this.b1;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new j30(ni2Var, str, (byte) 1));
        }
    }

    @Override // np6
    public final boolean k() {
        boolean z = this.n1;
        this.n1 = false;
        return z;
    }

    @Override // wp6
    public final cb3 k0(jl4 jl4Var) {
        kq4 kq4Var = (kq4) jl4Var.c;
        kq4Var.getClass();
        this.i1 = kq4Var;
        cb3 k0 = super.k0(jl4Var);
        ni2 ni2Var = this.b1;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new hv6((Object) ni2Var, (Object) kq4Var, (Object) k0, (byte) 13));
        }
        return k0;
    }

    @Override // fh0
    public final String l() {
        return "MediaCodecAudioRenderer";
    }

    @Override // wp6
    public final void l0(kq4 kq4Var, MediaFormat mediaFormat) {
        int integer;
        kq4 kq4Var2 = this.j1;
        lr5 lr5Var = null;
        if (kq4Var2 != null) {
            kq4Var = kq4Var2;
        } else if (this.c0 != null) {
            mediaFormat.getClass();
            String str = kq4Var.t;
            int i = kq4Var.N;
            int F = "audio/raw".equals(str) ? kq4Var.Q : (Build.VERSION.SDK_INT < 24 || !mediaFormat.containsKey("pcm-encoding")) ? mediaFormat.containsKey("v-bits-per-sample") ? jhc.F(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN) : 2 : mediaFormat.getInteger("pcm-encoding");
            int integer2 = mediaFormat.getInteger("channel-count");
            int i2 = kq4Var.O;
            if (i2 == -1 || i != integer2) {
                i2 = -1;
            }
            if (mediaFormat.containsKey("channel-mask") && (integer = mediaFormat.getInteger("channel-mask")) != 0 && Integer.bitCount(integer) == integer2) {
                i2 = integer;
            }
            jq4 jq4Var = new jq4();
            jq4Var.s = pj7.n("audio/raw");
            jq4Var.P = F;
            jq4Var.Q = kq4Var.R;
            jq4Var.R = kq4Var.S;
            jq4Var.l = kq4Var.m;
            jq4Var.a = kq4Var.a;
            jq4Var.b = kq4Var.b;
            jq4Var.c = pr5.q(kq4Var.c);
            jq4Var.d = kq4Var.d;
            jq4Var.e = kq4Var.e;
            jq4Var.f = kq4Var.f;
            jq4Var.M = integer2;
            jq4Var.N = i2;
            jq4Var.O = mediaFormat.getInteger("sample-rate");
            kq4Var = new kq4(jq4Var);
            boolean z = this.g1;
            int i3 = kq4Var.N;
            if (z && i3 == 6 && i < 6) {
                x1f.c(i, "Invalid initialCapacity: %s", i >= 0);
                int[] iArr = new int[i];
                int i4 = 0;
                int i5 = 0;
                while (i4 < i) {
                    int i6 = i5 + 1;
                    if (i6 > iArr.length) {
                        int length = iArr.length;
                        if (i6 < 0) {
                            i27.c("cannot store more than MAX_VALUE elements");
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
                lr5Var = i5 == 0 ? lr5.c : new lr5(iArr, i5);
            } else if (this.h1) {
                if (i3 == 3) {
                    lr5Var = ttc.a;
                } else if (i3 == 5) {
                    lr5Var = ttc.b;
                } else if (i3 == 6) {
                    lr5Var = ttc.c;
                } else if (i3 == 7) {
                    lr5Var = ttc.d;
                } else if (i3 != 8) {
                    lr5 lr5Var2 = ttc.a;
                } else {
                    lr5Var = ttc.e;
                }
            }
        }
        try {
            int i8 = Build.VERSION.SDK_INT;
            h40 h40Var = this.c1;
            if (i8 >= 29) {
                if (this.x0) {
                    jf9 jf9Var = this.d;
                    jf9Var.getClass();
                    if (jf9Var.a != 0) {
                        jf9 jf9Var2 = this.d;
                        jf9Var2.getClass();
                        byte b = jf9Var2.a;
                        pb3 pb3Var = (pb3) h40Var;
                        x1f.p(i8 >= 29);
                        pb3Var.i = b;
                    }
                }
                pb3 pb3Var2 = (pb3) h40Var;
                x1f.p(i8 >= 29);
                pb3Var2.i = (byte) 0;
            }
            rda rdaVar = new rda(kq4Var);
            rdaVar.b = lr5Var;
            rdaVar.c = this.G;
            rdaVar.d = this.H;
            ((pb3) h40Var).c(rdaVar.g());
            G0(this.d0);
        } catch (c40 e) {
            throw e(e, e.a, false, 5001);
        }
    }

    @Override // wp6
    public final void m0(long j) {
        ((pb3) this.c1).J = j;
    }

    @Override // fh0
    public final boolean n() {
        if (!this.K0) {
            return false;
        }
        pb3 pb3Var = (pb3) this.c1;
        if (pb3Var.p()) {
            return pb3Var.O && !pb3Var.n();
        }
        return true;
    }

    @Override // fh0
    public final boolean o() {
        if (((pb3) this.c1).n()) {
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

    @Override // wp6
    public final void o0() {
        ((pb3) this.c1).G = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002c, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
    
        r0.k(r3.O0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
    
        throw r1;
     */
    @Override // wp6, fh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q() {
        ni2 ni2Var = this.b1;
        this.m1 = true;
        this.i1 = null;
        this.r1 = -9223372036854775807L;
        this.o1 = false;
        try {
            ((pb3) this.c1).f();
        } finally {
            super.q();
        }
    }

    @Override // fh0
    public final void r(boolean z, boolean z2) {
        va3 va3Var = new va3();
        this.O0 = va3Var;
        ni2 ni2Var = this.b1;
        Handler handler = (Handler) ni2Var.b;
        byte b = 1;
        if (handler != null) {
            handler.post(new u30(ni2Var, va3Var, b));
        }
        jf9 jf9Var = this.d;
        jf9Var.getClass();
        boolean z3 = jf9Var.b;
        h40 h40Var = this.c1;
        if (z3) {
            pb3 pb3Var = (pb3) h40Var;
            x1f.p(pb3Var.S);
            if (!pb3Var.Y) {
                pb3Var.Y = true;
                pb3Var.v();
            }
        } else {
            pb3 pb3Var2 = (pb3) h40Var;
            if (pb3Var2.Y) {
                pb3Var2.Y = false;
                pb3Var2.v();
            }
        }
        wk8 wk8Var = this.f;
        wk8Var.getClass();
        pb3 pb3Var3 = (pb3) h40Var;
        pb3Var3.m = wk8Var;
        xlb xlbVar = this.h;
        xlbVar.getClass();
        ((w40) pb3Var3.r).f = xlbVar;
        pb3Var3.n = new mi4((Object) this, (byte) 15);
    }

    @Override // wp6
    public final boolean r0(long j, long j2, pp6 pp6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, kq4 kq4Var) {
        qp6 qp6Var;
        int i4;
        int i5;
        byteBuffer.getClass();
        this.r1 = -9223372036854775807L;
        if (this.j1 != null && (i2 & 2) != 0) {
            pp6Var.getClass();
            pp6Var.c(i);
            return true;
        }
        if (z) {
            if (pp6Var != null) {
                pp6Var.c(i);
            }
            this.O0.f += i3;
            ((pb3) this.c1).G = true;
            return true;
        }
        try {
            try {
                qp6Var = this;
                try {
                    ef efVar = new ef(qp6Var, byteBuffer, j3, i3);
                    if (pp6Var != null) {
                        pp6Var.h(efVar);
                    } else {
                        efVar.run();
                    }
                    if (!qp6Var.e1.get()) {
                        qp6Var.r1 = j3;
                        return false;
                    }
                    if (pp6Var != null) {
                        pp6Var.c(i);
                    }
                    qp6Var.O0.e += i3;
                    return true;
                } catch (d40 e) {
                    e = e;
                    d40 d40Var = e;
                    kq4 kq4Var2 = qp6Var.i1;
                    if (qp6Var.x0) {
                        jf9 jf9Var = qp6Var.d;
                        jf9Var.getClass();
                        if (jf9Var.a != 0) {
                            i5 = 5004;
                            throw qp6Var.e(d40Var, kq4Var2, d40Var.a, i5);
                        }
                    }
                    i5 = 5001;
                    throw qp6Var.e(d40Var, kq4Var2, d40Var.a, i5);
                } catch (g40 e2) {
                    e = e2;
                    g40 g40Var = e;
                    if (qp6Var.x0) {
                        jf9 jf9Var2 = qp6Var.d;
                        jf9Var2.getClass();
                        if (jf9Var2.a != 0) {
                            i4 = 5003;
                            throw qp6Var.e(g40Var, kq4Var, g40Var.b, i4);
                        }
                    }
                    i4 = 5002;
                    throw qp6Var.e(g40Var, kq4Var, g40Var.b, i4);
                }
            } catch (RuntimeException e3) {
                throw e3;
            } catch (Exception e4) {
                vka.k(e4);
                return false;
            }
        } catch (d40 e5) {
            e = e5;
            qp6Var = this;
        } catch (g40 e6) {
            e = e6;
            qp6Var = this;
        }
    }

    @Override // wp6, fh0
    public final void s(long j, boolean z, boolean z2) {
        super.s(j, z, z2);
        ((pb3) this.c1).f();
        this.k1 = j;
        this.r1 = -9223372036854775807L;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
        this.n1 = false;
        this.o1 = false;
        this.l1 = true;
    }

    @Override // fh0
    public final void t() {
        ml6 ml6Var;
        ((w40) ((pb3) this.c1).r).d();
        if (Build.VERSION.SDK_INT < 35 || (ml6Var = this.d1) == null) {
            return;
        }
        ml6Var.b();
    }

    @Override // wp6
    public final void u0() {
        try {
            ((pb3) this.c1).t();
            long j = this.P0.h;
            if (j != -9223372036854775807L) {
                this.r1 = j;
            }
        } catch (g40 e) {
            throw e(e, e.c, e.b, this.x0 ? 5003 : 5002);
        }
    }

    @Override // fh0
    public final void v() {
        h40 h40Var = this.c1;
        this.n1 = false;
        this.o1 = false;
        this.r1 = -9223372036854775807L;
        try {
            try {
                this.x0 = false;
                v0();
                t0();
            } finally {
                et2.C(this.X, null);
                this.X = null;
            }
        } finally {
            if (this.m1) {
                this.m1 = false;
                ((pb3) h40Var).w();
            }
        }
    }

    @Override // fh0
    public final void w() {
        ((pb3) this.c1).r();
        this.q1 = true;
    }

    @Override // fh0
    public final void x() {
        M0();
        this.q1 = false;
        ((pb3) this.c1).q();
        this.o1 = false;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    @Override // fh0
    public final np6 h() {
        return this;
    }
}
