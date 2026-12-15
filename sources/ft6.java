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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class ft6 extends mt6 implements ct6 {
    public final Context a1;
    public final vj2 b1;
    public final g50 c1;
    public final cp6 d1;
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
    public ft6(Context context, dt6 dt6Var, Handler handler, m94 m94Var, g50 g50Var) {
        super(context.getApplicationContext(), 1, dt6Var);
        cp6 cp6Var = Build.VERSION.SDK_INT >= 35 ? new cp6() : null;
        this.a1 = context.getApplicationContext();
        this.c1 = g50Var;
        this.d1 = cp6Var;
        this.p1 = -1000;
        this.b1 = new vj2(handler, m94Var);
        this.e1 = new AtomicBoolean();
        this.r1 = -9223372036854775807L;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    public static li9 L0(is4 is4Var, boolean z, g50 g50Var) {
        if (is4Var.t == null) {
            zu5 zu5Var = bv5.b;
            return li9.e;
        }
        if (((ed3) g50Var).j(is4Var) != 0) {
            List e = rt6.e("audio/raw", false, false);
            it6 it6Var = e.isEmpty() ? null : (it6) e.get(0);
            if (it6Var != null) {
                return bv5.u(it6Var);
            }
        }
        return rt6.g(is4Var, z, false);
    }

    @Override // mt6
    public final boolean E0(is4 is4Var) {
        sj9 sj9Var = this.d;
        sj9Var.getClass();
        if (sj9Var.a != 0) {
            int J0 = J0(is4Var);
            if ((J0 & 512) != 0) {
                sj9 sj9Var2 = this.d;
                sj9Var2.getClass();
                if (sj9Var2.a == 2 || (J0 & 1024) != 0 || (is4Var.R == 0 && is4Var.S == 0)) {
                    return true;
                }
            }
        }
        return ((ed3) this.c1).j(is4Var) != 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        if ((r4.isEmpty() ? null : (it6) r4.get(0)) != null) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0078  */
    @Override // mt6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int F0(is4 is4Var) {
        int i;
        boolean z;
        boolean z2 = true;
        int a = g37.a(1, 0, 0, 0);
        if (!wm7.i(is4Var.t)) {
            return g37.a(0, 0, 0, 0);
        }
        int i2 = is4Var.X;
        boolean z3 = i2 != 0;
        boolean z4 = i2 == 0 || i2 == 2;
        int i3 = 8;
        g50 g50Var = this.c1;
        if (z4) {
            if (z3) {
                List e = rt6.e("audio/raw", false, false);
            }
            i = J0(is4Var);
            if (((ed3) g50Var).j(is4Var) != 0) {
                return g37.a(4, 8, 32, i);
            }
            if ("audio/raw".equals(is4Var.t) || ((ed3) g50Var).j(is4Var) != 0) {
                if (((ed3) g50Var).j(smc.G(2, is4Var.N, is4Var.P)) != 0) {
                    li9 L0 = L0(is4Var, false, g50Var);
                    if (!L0.isEmpty()) {
                        if (!z4) {
                            return g37.a(2, 0, 0, 0);
                        }
                        it6 it6Var = (it6) L0.get(0);
                        Context context = this.a1;
                        boolean e2 = it6Var.e(context, is4Var);
                        if (!e2) {
                            for (int i4 = 1; i4 < L0.d; i4++) {
                                it6 it6Var2 = (it6) L0.get(i4);
                                if (it6Var2.e(context, is4Var)) {
                                    z = false;
                                    it6Var = it6Var2;
                                    break;
                                }
                            }
                        }
                        z = true;
                        z2 = e2;
                        int i5 = z2 ? 4 : 3;
                        if (z2 && it6Var.f(is4Var)) {
                            i3 = 16;
                        }
                        return i5 | i3 | 32 | (it6Var.g ? 64 : 0) | (z ? 128 : 0) | i;
                    }
                }
            }
            return a;
        }
        i = 0;
        if ("audio/raw".equals(is4Var.t)) {
        }
        if (((ed3) g50Var).j(smc.G(2, is4Var.N, is4Var.P)) != 0) {
        }
        return a;
    }

    public final int J0(is4 is4Var) {
        s10 a;
        ed3 ed3Var = (ed3) this.c1;
        if (ed3Var.a0) {
            a = s10.d;
        } else {
            w10 b = ((v50) ed3Var.r).b(ed3Var.i(is4Var));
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

    public final int K0(it6 it6Var, is4 is4Var) {
        if ("OMX.google.raw.decoder".equals(it6Var.a) && Build.VERSION.SDK_INT == 23 && !smc.Q(this.a1)) {
            return -1;
        }
        return is4Var.u;
    }

    @Override // mt6
    public rc3 M(it6 it6Var, is4 is4Var, is4 is4Var2, boolean z) {
        rc3 b = it6Var.b(is4Var, is4Var2);
        int i = b.e;
        if (this.X == null && E0(is4Var2)) {
            i |= 32768;
        }
        if (K0(it6Var, is4Var2) > this.f1) {
            i |= 64;
        }
        int i2 = i;
        return new rc3(it6Var.a, is4Var, is4Var2, i2 != 0 ? (byte) 0 : b.d, i2);
    }

    public final void M0() {
        n();
        long h = ((ed3) this.c1).h();
        if (h != Long.MIN_VALUE) {
            if (!this.l1) {
                h = Math.max(this.k1, h);
            }
            this.k1 = h;
            this.l1 = false;
        }
    }

    @Override // mt6
    public final ArrayList W(is4 is4Var, boolean z) {
        li9 L0 = L0(is4Var, z, this.c1);
        HashMap hashMap = rt6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new s01(new jt6(this.a1, is4Var, (byte) 1), (byte) 6));
        return arrayList;
    }

    @Override // mt6
    public final long X(long j, long j2, boolean z) {
        ed3 ed3Var = (ed3) this.c1;
        boolean z2 = ed3Var.n() && this.r1 != -9223372036854775807L;
        if (this.q1) {
            long g = ed3Var.g();
            if (this.o1 && z2 && g != -9223372036854775807L) {
                return Math.max(10000L, (long) ((Math.min(g, this.r1 - j) / (e() != null ? e().a : 1.0f)) / 2.0f));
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
    @Override // mt6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final eq Z(it6 it6Var, is4 is4Var, MediaCrypto mediaCrypto, float f) {
        boolean z;
        String str;
        int i;
        is4[] is4VarArr = this.s;
        is4VarArr.getClass();
        int K0 = K0(it6Var, is4Var);
        String str2 = it6Var.a;
        int i2 = 0;
        if (is4VarArr.length != 1) {
            for (is4 is4Var2 : is4VarArr) {
                if (it6Var.b(is4Var, is4Var2).d != 0) {
                    K0 = Math.max(K0, K0(it6Var, is4Var2));
                }
            }
        }
        this.f1 = K0;
        HashSet hashSet = oz6.a;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 24 && "OMX.SEC.aac.dec".equals(str2) && "samsung".equals(Build.MANUFACTURER)) {
            String str3 = Build.DEVICE;
            if (str3.startsWith("zeroflte") || str3.startsWith("herolte") || str3.startsWith("heroqlte")) {
                z = true;
                this.g1 = z;
                this.h1 = !str2.equals("OMX.google.opus.decoder") || str2.equals("c2.android.opus.decoder") || str2.equals("OMX.google.vorbis.decoder") || str2.equals("c2.android.vorbis.decoder");
                String str4 = it6Var.c;
                int i4 = this.f1;
                MediaFormat mediaFormat = new MediaFormat();
                mediaFormat.setString("mime", str4);
                int i5 = is4Var.N;
                str = is4Var.t;
                mediaFormat.setInteger("channel-count", i5);
                int i6 = is4Var.P;
                mediaFormat.setInteger("sample-rate", i6);
                v4f.b(mediaFormat, is4Var.w);
                v4f.a(mediaFormat, "max-input-size", i4);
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
                    Pair b = dn2.b(is4Var);
                    if (b != null) {
                        v4f.a(mediaFormat, "profile", ((Integer) b.first).intValue());
                        v4f.a(mediaFormat, "level", ((Integer) b.second).intValue());
                    }
                    if (i3 <= 28) {
                        mediaFormat.setInteger("ac4-is-sync", 1);
                    }
                }
                g50 g50Var = this.c1;
                if (i3 >= 24) {
                    if (((ed3) g50Var).j(smc.G(4, is4Var.N, i6)) == 2) {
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
                    a20 a20Var = ((ed3) g50Var).r;
                    b10 b10Var = a20Var instanceof v50 ? ((v50) a20Var).g : null;
                    int i7 = 12;
                    if (b10Var == null) {
                        nqd.f("MediaCodecAudioRenderer", "AudioCapabilities from the AudioSink are null, using default stereo output layout.");
                        mediaFormat.setInteger("channel-mask", 12);
                        mediaFormat.setInteger("max-output-channel-count", 2);
                    } else {
                        nv5 nv5Var = zr5.a;
                        bv5 bv5Var = b10Var.d;
                        int size = bv5Var.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 >= size) {
                                i = 0;
                                break;
                            }
                            Object obj = bv5Var.get(i8);
                            i8++;
                            Integer num = (Integer) obj;
                            i = num.intValue();
                            if (zr5.a.contains(num)) {
                                break;
                            }
                        }
                        if (i != 0) {
                            i7 = i;
                        } else {
                            bv5 bv5Var2 = b10Var.c;
                            int size2 = bv5Var2.size();
                            int i9 = 0;
                            while (true) {
                                if (i9 >= size2) {
                                    break;
                                }
                                Object obj2 = bv5Var2.get(i9);
                                i9++;
                                Integer num2 = (Integer) obj2;
                                int intValue = num2.intValue();
                                if (zr5.a.contains(num2)) {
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
                this.j1 = ("audio/raw".equals(it6Var.b) || "audio/raw".equals(str)) ? null : is4Var;
                return new eq(it6Var, mediaFormat, is4Var, null, mediaCrypto, this.d1);
            }
        }
        z = false;
        this.g1 = z;
        this.h1 = !str2.equals("OMX.google.opus.decoder") || str2.equals("c2.android.opus.decoder") || str2.equals("OMX.google.vorbis.decoder") || str2.equals("c2.android.vorbis.decoder");
        String str42 = it6Var.c;
        int i42 = this.f1;
        MediaFormat mediaFormat2 = new MediaFormat();
        mediaFormat2.setString("mime", str42);
        int i52 = is4Var.N;
        str = is4Var.t;
        mediaFormat2.setInteger("channel-count", i52);
        int i62 = is4Var.P;
        mediaFormat2.setInteger("sample-rate", i62);
        v4f.b(mediaFormat2, is4Var.w);
        v4f.a(mediaFormat2, "max-input-size", i42);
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
        this.j1 = ("audio/raw".equals(it6Var.b) || "audio/raw".equals(str)) ? null : is4Var;
        return new eq(it6Var, mediaFormat2, is4Var, null, mediaCrypto, this.d1);
    }

    @Override // mt6
    public final void a0(nc3 nc3Var) {
        is4 is4Var;
        yj2 yj2Var;
        if (Build.VERSION.SDK_INT < 29 || (is4Var = nc3Var.a) == null || !Objects.equals(is4Var.t, "audio/opus") || !this.x0) {
            return;
        }
        ByteBuffer byteBuffer = nc3Var.f;
        byteBuffer.getClass();
        is4 is4Var2 = nc3Var.a;
        is4Var2.getClass();
        int i = is4Var2.R;
        if (byteBuffer.remaining() == 8) {
            int i2 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
            ed3 ed3Var = (ed3) this.c1;
            t50 t50Var = ed3Var.t;
            if (t50Var == null || !t50Var.c() || (yj2Var = ed3Var.p) == null || !((z10) yj2Var.e).k) {
                return;
            }
            ed3Var.t.d(i, i2);
        }
    }

    @Override // ct6
    public final void b(lo8 lo8Var) {
        ((ed3) this.c1).C(lo8Var);
    }

    @Override // mt6, ei0, ip8
    public final void d(int i, Object obj) {
        cp6 cp6Var;
        g50 g50Var = this.c1;
        if (i == 2) {
            obj.getClass();
            float floatValue = ((Float) obj).floatValue();
            ed3 ed3Var = (ed3) g50Var;
            if (ed3Var.K != floatValue) {
                ed3Var.K = floatValue;
                if (ed3Var.p()) {
                    ed3Var.t.a.setVolume(ed3Var.K);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            y00 y00Var = (y00) obj;
            y00Var.getClass();
            ed3 ed3Var2 = (ed3) g50Var;
            if (ed3Var2.u.equals(y00Var)) {
                return;
            }
            ed3Var2.u = y00Var;
            if (ed3Var2.Y) {
                return;
            }
            ed3Var2.v();
            return;
        }
        if (i == 6) {
            ec0 ec0Var = (ec0) obj;
            ec0Var.getClass();
            ((ed3) g50Var).A(ec0Var);
            return;
        }
        if (i == 12) {
            AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
            ed3 ed3Var3 = (ed3) g50Var;
            ed3Var3.W = audioDeviceInfo;
            t50 t50Var = ed3Var3.t;
            if (t50Var != null) {
                t50Var.a.setPreferredDevice(audioDeviceInfo);
                return;
            }
            return;
        }
        if (i == 16) {
            obj.getClass();
            this.p1 = ((Integer) obj).intValue();
            et6 et6Var = this.c0;
            if (et6Var == null || Build.VERSION.SDK_INT < 35) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.p1));
            et6Var.setParameters(bundle);
            return;
        }
        if (i == 9) {
            obj.getClass();
            ed3 ed3Var4 = (ed3) g50Var;
            ed3Var4.y = ((Boolean) obj).booleanValue();
            dd3 dd3Var = new dd3(ed3Var4.E() ? lo8.d : ed3Var4.x, -9223372036854775807L, -9223372036854775807L);
            if (ed3Var4.p()) {
                ed3Var4.v = dd3Var;
                return;
            } else {
                ed3Var4.w = dd3Var;
                return;
            }
        }
        if (i == 10) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            ((ed3) g50Var).z(intValue);
            if (Build.VERSION.SDK_INT < 35 || (cp6Var = this.d1) == null) {
                return;
            }
            cp6Var.d(intValue);
            return;
        }
        if (i != 19) {
            if (i != 20) {
                super.d(i, obj);
                return;
            } else {
                obj.getClass();
                ((ed3) g50Var).y((a20) obj);
                return;
            }
        }
        obj.getClass();
        int intValue2 = ((Integer) obj).intValue();
        ed3 ed3Var5 = (ed3) g50Var;
        if (intValue2 == 0 || intValue2 == -1) {
            intValue2 = -1;
        }
        if (ed3Var5.X != intValue2) {
            ed3Var5.X = intValue2;
            ed3Var5.v();
        }
    }

    @Override // ct6
    public final lo8 e() {
        return ((ed3) this.c1).x;
    }

    @Override // ct6
    public final long f() {
        if (this.n == 2) {
            M0();
        }
        return this.k1;
    }

    @Override // ct6
    public final boolean g() {
        boolean z = this.n1;
        this.n1 = false;
        return z;
    }

    @Override // mt6
    public final void g0(Exception exc) {
        nqd.d("MediaCodecAudioRenderer", "Audio codec error", exc);
        vj2 vj2Var = this.b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new s40(vj2Var, exc, (byte) 0));
        }
    }

    @Override // mt6
    public final void h0(long j, long j2, String str) {
        vj2 vj2Var = this.b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new w40((Object) vj2Var, (Object) str, j, j2, (byte) 0));
        }
    }

    @Override // mt6
    public final void i0(bn2 bn2Var) {
        vj2 vj2Var = this.b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new d40(vj2Var, bn2Var, (byte) 3));
        }
    }

    @Override // mt6
    public final void j0(String str) {
        vj2 vj2Var = this.b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new d40(vj2Var, str, (byte) 2));
        }
    }

    @Override // mt6
    public final rc3 k0(rq4 rq4Var) {
        is4 is4Var = (is4) rq4Var.c;
        is4Var.getClass();
        this.i1 = is4Var;
        rc3 k0 = super.k0(rq4Var);
        vj2 vj2Var = this.b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new ly6(vj2Var, is4Var, k0, (byte) 12));
        }
        return k0;
    }

    @Override // ei0
    public final String l() {
        return "MediaCodecAudioRenderer";
    }

    @Override // mt6
    public final void l0(is4 is4Var, MediaFormat mediaFormat) {
        int integer;
        is4 is4Var2 = this.j1;
        xu5 xu5Var = null;
        if (is4Var2 != null) {
            is4Var = is4Var2;
        } else if (this.c0 != null) {
            mediaFormat.getClass();
            String str = is4Var.t;
            int i = is4Var.N;
            int F = "audio/raw".equals(str) ? is4Var.Q : (Build.VERSION.SDK_INT < 24 || !mediaFormat.containsKey("pcm-encoding")) ? mediaFormat.containsKey("v-bits-per-sample") ? smc.F(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN) : 2 : mediaFormat.getInteger("pcm-encoding");
            int integer2 = mediaFormat.getInteger("channel-count");
            int i2 = is4Var.O;
            if (i2 == -1 || i != integer2) {
                i2 = -1;
            }
            if (mediaFormat.containsKey("channel-mask") && (integer = mediaFormat.getInteger("channel-mask")) != 0 && Integer.bitCount(integer) == integer2) {
                i2 = integer;
            }
            hs4 hs4Var = new hs4();
            hs4Var.s = wm7.n("audio/raw");
            hs4Var.P = F;
            hs4Var.Q = is4Var.R;
            hs4Var.R = is4Var.S;
            hs4Var.l = is4Var.m;
            hs4Var.a = is4Var.a;
            hs4Var.b = is4Var.b;
            hs4Var.c = bv5.q(is4Var.c);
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
                o7f.c(i, "Invalid initialCapacity: %s", i >= 0);
                int[] iArr = new int[i];
                int i4 = 0;
                int i5 = 0;
                while (i4 < i) {
                    int i6 = i5 + 1;
                    if (i6 > iArr.length) {
                        int length = iArr.length;
                        if (i6 < 0) {
                            l57.a("cannot store more than MAX_VALUE elements");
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
                xu5Var = i5 == 0 ? xu5.c : new xu5(iArr, i5);
            } else if (this.h1) {
                if (i3 == 3) {
                    xu5Var = dzc.a;
                } else if (i3 == 5) {
                    xu5Var = dzc.b;
                } else if (i3 == 6) {
                    xu5Var = dzc.c;
                } else if (i3 == 7) {
                    xu5Var = dzc.d;
                } else if (i3 != 8) {
                    xu5 xu5Var2 = dzc.a;
                } else {
                    xu5Var = dzc.e;
                }
            }
        }
        try {
            int i8 = Build.VERSION.SDK_INT;
            g50 g50Var = this.c1;
            if (i8 >= 29) {
                if (this.x0) {
                    sj9 sj9Var = this.d;
                    sj9Var.getClass();
                    if (sj9Var.a != 0) {
                        sj9 sj9Var2 = this.d;
                        sj9Var2.getClass();
                        byte b = sj9Var2.a;
                        ed3 ed3Var = (ed3) g50Var;
                        o7f.p(i8 >= 29);
                        ed3Var.i = b;
                    }
                }
                ed3 ed3Var2 = (ed3) g50Var;
                o7f.p(i8 >= 29);
                ed3Var2.i = (byte) 0;
            }
            cia ciaVar = new cia(is4Var);
            ciaVar.c = xu5Var;
            ciaVar.d = this.G;
            ciaVar.e = this.H;
            ((ed3) g50Var).c(ciaVar.f());
            G0(this.d0);
        } catch (b50 e) {
            throw h(e, e.a, false, 5001);
        }
    }

    @Override // mt6
    public final void m0(long j) {
        ((ed3) this.c1).J = j;
    }

    @Override // ei0
    public final boolean n() {
        if (!this.K0) {
            return false;
        }
        ed3 ed3Var = (ed3) this.c1;
        if (ed3Var.p()) {
            return ed3Var.O && !ed3Var.n();
        }
        return true;
    }

    @Override // ei0
    public final boolean o() {
        if (((ed3) this.c1).n()) {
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

    @Override // mt6
    public final void o0() {
        ((ed3) this.c1).G = true;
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
    @Override // mt6, ei0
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
            ((ed3) this.c1).f();
        } finally {
            super.q();
        }
    }

    @Override // ei0
    public final void r(boolean z, boolean z2) {
        kc3 kc3Var = new kc3();
        this.O0 = kc3Var;
        vj2 vj2Var = this.b1;
        Handler handler = (Handler) vj2Var.b;
        byte b = 1;
        if (handler != null) {
            handler.post(new t40(vj2Var, kc3Var, b));
        }
        sj9 sj9Var = this.d;
        sj9Var.getClass();
        boolean z3 = sj9Var.b;
        g50 g50Var = this.c1;
        if (z3) {
            ed3 ed3Var = (ed3) g50Var;
            o7f.p(ed3Var.S);
            if (!ed3Var.Y) {
                ed3Var.Y = true;
                ed3Var.v();
            }
        } else {
            ed3 ed3Var2 = (ed3) g50Var;
            if (ed3Var2.Y) {
                ed3Var2.Y = false;
                ed3Var2.v();
            }
        }
        fp8 fp8Var = this.f;
        fp8Var.getClass();
        ed3 ed3Var3 = (ed3) g50Var;
        ed3Var3.m = fp8Var;
        crb crbVar = this.h;
        crbVar.getClass();
        ((v50) ed3Var3.r).f = crbVar;
        ed3Var3.n = new yl4((Object) this, (byte) 16);
    }

    @Override // mt6
    public final boolean r0(long j, long j2, et6 et6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, is4 is4Var) {
        ft6 ft6Var;
        int i4;
        int i5;
        byteBuffer.getClass();
        this.r1 = -9223372036854775807L;
        if (this.j1 != null && (i2 & 2) != 0) {
            et6Var.getClass();
            et6Var.k(i);
            return true;
        }
        if (z) {
            if (et6Var != null) {
                et6Var.k(i);
            }
            this.O0.f += i3;
            ((ed3) this.c1).G = true;
            return true;
        }
        try {
            try {
                ft6Var = this;
                try {
                    ag agVar = new ag(ft6Var, byteBuffer, j3, i3);
                    if (et6Var != null) {
                        et6Var.q(agVar);
                    } else {
                        agVar.run();
                    }
                    if (!ft6Var.e1.get()) {
                        ft6Var.r1 = j3;
                        return false;
                    }
                    if (et6Var != null) {
                        et6Var.k(i);
                    }
                    ft6Var.O0.e += i3;
                    return true;
                } catch (c50 e) {
                    e = e;
                    c50 c50Var = e;
                    is4 is4Var2 = ft6Var.i1;
                    if (ft6Var.x0) {
                        sj9 sj9Var = ft6Var.d;
                        sj9Var.getClass();
                        if (sj9Var.a != 0) {
                            i5 = 5004;
                            throw ft6Var.h(c50Var, is4Var2, c50Var.a, i5);
                        }
                    }
                    i5 = 5001;
                    throw ft6Var.h(c50Var, is4Var2, c50Var.a, i5);
                } catch (f50 e2) {
                    e = e2;
                    f50 f50Var = e;
                    if (ft6Var.x0) {
                        sj9 sj9Var2 = ft6Var.d;
                        sj9Var2.getClass();
                        if (sj9Var2.a != 0) {
                            i4 = 5003;
                            throw ft6Var.h(f50Var, is4Var, f50Var.b, i4);
                        }
                    }
                    i4 = 5002;
                    throw ft6Var.h(f50Var, is4Var, f50Var.b, i4);
                }
            } catch (RuntimeException e3) {
                throw e3;
            } catch (Exception e4) {
                mja.l(e4);
                return false;
            }
        } catch (c50 e5) {
            e = e5;
            ft6Var = this;
        } catch (f50 e6) {
            e = e6;
            ft6Var = this;
        }
    }

    @Override // mt6, ei0
    public final void s(long j, boolean z, boolean z2) {
        super.s(j, z, z2);
        ((ed3) this.c1).f();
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
        cp6 cp6Var;
        ((v50) ((ed3) this.c1).r).d();
        if (Build.VERSION.SDK_INT < 35 || (cp6Var = this.d1) == null) {
            return;
        }
        cp6Var.b();
    }

    @Override // mt6
    public final void u0() {
        try {
            ((ed3) this.c1).t();
            long j = this.P0.h;
            if (j != -9223372036854775807L) {
                this.r1 = j;
            }
        } catch (f50 e) {
            throw h(e, e.c, e.b, this.x0 ? 5003 : 5002);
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
                zu2.C(this.X, null);
                this.X = null;
            }
        } finally {
            if (this.m1) {
                this.m1 = false;
                ((ed3) g50Var).w();
            }
        }
    }

    @Override // ei0
    public final void w() {
        ((ed3) this.c1).r();
        this.q1 = true;
    }

    @Override // ei0
    public final void x() {
        M0();
        this.q1 = false;
        ((ed3) this.c1).q();
        this.o1 = false;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    @Override // ei0
    public final ct6 k() {
        return this;
    }
}
