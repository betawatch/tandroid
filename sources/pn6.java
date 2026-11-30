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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class pn6 extends vn6 implements mn6 {
    public final Context a1;
    public final th2 b1;
    public final x30 c1;
    public final kj6 d1;
    public final AtomicBoolean e1;
    public int f1;
    public boolean g1;
    public boolean h1;
    public ip4 i1;
    public ip4 j1;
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
    public pn6(Context context, nn6 nn6Var, Handler handler, w64 w64Var, x30 x30Var) {
        super(context.getApplicationContext(), 1, nn6Var);
        kj6 kj6Var = Build.VERSION.SDK_INT >= 35 ? new kj6() : null;
        this.a1 = context.getApplicationContext();
        this.c1 = x30Var;
        this.d1 = kj6Var;
        this.p1 = -1000;
        this.b1 = new th2(handler, w64Var);
        this.e1 = new AtomicBoolean();
        this.r1 = -9223372036854775807L;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    public static rb9 L0(ip4 ip4Var, boolean z, x30 x30Var) {
        if (ip4Var.t == null) {
            mp5 mp5Var = op5.b;
            return rb9.e;
        }
        if (((sa3) x30Var).j(ip4Var) != 0) {
            List e = bo6.e("audio/raw", false, false);
            sn6 sn6Var = e.isEmpty() ? null : (sn6) e.get(0);
            if (sn6Var != null) {
                return op5.u(sn6Var);
            }
        }
        return bo6.g(ip4Var, z, false);
    }

    @Override // vn6
    public final boolean E0(ip4 ip4Var) {
        yc9 yc9Var = this.d;
        yc9Var.getClass();
        if (yc9Var.a != 0) {
            int J0 = J0(ip4Var);
            if ((J0 & 512) != 0) {
                yc9 yc9Var2 = this.d;
                yc9Var2.getClass();
                if (yc9Var2.a == 2 || (J0 & 1024) != 0 || (ip4Var.R == 0 && ip4Var.S == 0)) {
                    return true;
                }
            }
        }
        return ((sa3) this.c1).j(ip4Var) != 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        if ((r4.isEmpty() ? null : (sn6) r4.get(0)) != null) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0078  */
    @Override // vn6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int F0(ip4 ip4Var) {
        int i;
        boolean z;
        boolean z2 = true;
        int a = uv6.a(1, 0, 0, 0);
        if (!lh7.i(ip4Var.t)) {
            return uv6.a(0, 0, 0, 0);
        }
        int i2 = ip4Var.X;
        boolean z3 = i2 != 0;
        boolean z4 = i2 == 0 || i2 == 2;
        int i3 = 8;
        x30 x30Var = this.c1;
        if (z4) {
            if (z3) {
                List e = bo6.e("audio/raw", false, false);
            }
            i = J0(ip4Var);
            if (((sa3) x30Var).j(ip4Var) != 0) {
                return uv6.a(4, 8, 32, i);
            }
            if ("audio/raw".equals(ip4Var.t) || ((sa3) x30Var).j(ip4Var) != 0) {
                if (((sa3) x30Var).j(xec.G(2, ip4Var.N, ip4Var.P)) != 0) {
                    rb9 L0 = L0(ip4Var, false, x30Var);
                    if (!L0.isEmpty()) {
                        if (!z4) {
                            return uv6.a(2, 0, 0, 0);
                        }
                        sn6 sn6Var = (sn6) L0.get(0);
                        Context context = this.a1;
                        boolean e2 = sn6Var.e(context, ip4Var);
                        if (!e2) {
                            for (int i4 = 1; i4 < L0.d; i4++) {
                                sn6 sn6Var2 = (sn6) L0.get(i4);
                                if (sn6Var2.e(context, ip4Var)) {
                                    z = false;
                                    sn6Var = sn6Var2;
                                    break;
                                }
                            }
                        }
                        z = true;
                        z2 = e2;
                        int i5 = z2 ? 4 : 3;
                        if (z2 && sn6Var.f(ip4Var)) {
                            i3 = 16;
                        }
                        return i5 | i3 | 32 | (sn6Var.g ? 64 : 0) | (z ? 128 : 0) | i;
                    }
                }
            }
            return a;
        }
        i = 0;
        if ("audio/raw".equals(ip4Var.t)) {
        }
        if (((sa3) x30Var).j(xec.G(2, ip4Var.N, ip4Var.P)) != 0) {
        }
        return a;
    }

    public final int J0(ip4 ip4Var) {
        k00 a;
        sa3 sa3Var = (sa3) this.c1;
        if (sa3Var.a0) {
            a = k00.d;
        } else {
            o00 b = ((m40) sa3Var.r).b(sa3Var.i(ip4Var));
            j00 j00Var = new j00();
            j00Var.a = b.a;
            j00Var.b = b.b;
            j00Var.c = b.c;
            a = j00Var.a();
        }
        if (!a.a) {
            return 0;
        }
        int i = a.b ? 1536 : 512;
        return a.c ? i | 2048 : i;
    }

    public final int K0(sn6 sn6Var, ip4 ip4Var) {
        if ("OMX.google.raw.decoder".equals(sn6Var.a) && Build.VERSION.SDK_INT == 23 && !xec.Q(this.a1)) {
            return -1;
        }
        return ip4Var.u;
    }

    @Override // vn6
    public fa3 M(sn6 sn6Var, ip4 ip4Var, ip4 ip4Var2, boolean z) {
        fa3 b = sn6Var.b(ip4Var, ip4Var2);
        int i = b.e;
        if (this.X == null && E0(ip4Var2)) {
            i |= 32768;
        }
        if (K0(sn6Var, ip4Var2) > this.f1) {
            i |= 64;
        }
        int i2 = i;
        return new fa3(sn6Var.a, ip4Var, ip4Var2, i2 != 0 ? (byte) 0 : b.d, i2);
    }

    public final void M0() {
        n();
        long h = ((sa3) this.c1).h();
        if (h != Long.MIN_VALUE) {
            if (!this.l1) {
                h = Math.max(this.k1, h);
            }
            this.k1 = h;
            this.l1 = false;
        }
    }

    @Override // vn6
    public final ArrayList W(ip4 ip4Var, boolean z) {
        rb9 L0 = L0(ip4Var, z, this.c1);
        HashMap hashMap = bo6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new kz0(new wn6(this.a1, ip4Var, (byte) 0), (byte) 4));
        return arrayList;
    }

    @Override // vn6
    public final long X(long j, long j2, boolean z) {
        sa3 sa3Var = (sa3) this.c1;
        boolean z2 = sa3Var.n() && this.r1 != -9223372036854775807L;
        if (this.q1) {
            long g = sa3Var.g();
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
    @Override // vn6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ep Z(sn6 sn6Var, ip4 ip4Var, MediaCrypto mediaCrypto, float f) {
        boolean z;
        String str;
        int i;
        ip4[] ip4VarArr = this.s;
        ip4VarArr.getClass();
        int K0 = K0(sn6Var, ip4Var);
        String str2 = sn6Var.a;
        int i2 = 0;
        if (ip4VarArr.length != 1) {
            for (ip4 ip4Var2 : ip4VarArr) {
                if (sn6Var.b(ip4Var, ip4Var2).d != 0) {
                    K0 = Math.max(K0, K0(sn6Var, ip4Var2));
                }
            }
        }
        this.f1 = K0;
        HashSet hashSet = ku6.a;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 24 && "OMX.SEC.aac.dec".equals(str2) && "samsung".equals(Build.MANUFACTURER)) {
            String str3 = Build.DEVICE;
            if (str3.startsWith("zeroflte") || str3.startsWith("herolte") || str3.startsWith("heroqlte")) {
                z = true;
                this.g1 = z;
                this.h1 = !str2.equals("OMX.google.opus.decoder") || str2.equals("c2.android.opus.decoder") || str2.equals("OMX.google.vorbis.decoder") || str2.equals("c2.android.vorbis.decoder");
                String str4 = sn6Var.c;
                int i4 = this.f1;
                MediaFormat mediaFormat = new MediaFormat();
                mediaFormat.setString("mime", str4);
                int i5 = ip4Var.N;
                str = ip4Var.t;
                mediaFormat.setInteger("channel-count", i5);
                int i6 = ip4Var.P;
                mediaFormat.setInteger("sample-rate", i6);
                fwe.b(mediaFormat, ip4Var.w);
                fwe.a(mediaFormat, "max-input-size", i4);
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
                    Pair b = al2.b(ip4Var);
                    if (b != null) {
                        fwe.a(mediaFormat, "profile", ((Integer) b.first).intValue());
                        fwe.a(mediaFormat, "level", ((Integer) b.second).intValue());
                    }
                    if (i3 <= 28) {
                        mediaFormat.setInteger("ac4-is-sync", 1);
                    }
                }
                x30 x30Var = this.c1;
                if (i3 >= 24) {
                    if (((sa3) x30Var).j(xec.G(4, ip4Var.N, i6)) == 2) {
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
                    s00 s00Var = ((sa3) x30Var).r;
                    rz rzVar = s00Var instanceof m40 ? ((m40) s00Var).g : null;
                    int i7 = 12;
                    if (rzVar == null) {
                        bid.f("MediaCodecAudioRenderer", "AudioCapabilities from the AudioSink are null, using default stereo output layout.");
                        mediaFormat.setInteger("channel-mask", 12);
                        mediaFormat.setInteger("max-output-channel-count", 2);
                    } else {
                        aq5 aq5Var = lm5.a;
                        op5 op5Var = rzVar.d;
                        int size = op5Var.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 >= size) {
                                i = 0;
                                break;
                            }
                            Object obj = op5Var.get(i8);
                            i8++;
                            Integer num = (Integer) obj;
                            i = num.intValue();
                            if (lm5.a.contains(num)) {
                                break;
                            }
                        }
                        if (i != 0) {
                            i7 = i;
                        } else {
                            op5 op5Var2 = rzVar.c;
                            int size2 = op5Var2.size();
                            int i9 = 0;
                            while (true) {
                                if (i9 >= size2) {
                                    break;
                                }
                                Object obj2 = op5Var2.get(i9);
                                i9++;
                                Integer num2 = (Integer) obj2;
                                int intValue = num2.intValue();
                                if (lm5.a.contains(num2)) {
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
                this.j1 = ("audio/raw".equals(sn6Var.b) || "audio/raw".equals(str)) ? null : ip4Var;
                return new ep(sn6Var, mediaFormat, ip4Var, null, mediaCrypto, this.d1);
            }
        }
        z = false;
        this.g1 = z;
        this.h1 = !str2.equals("OMX.google.opus.decoder") || str2.equals("c2.android.opus.decoder") || str2.equals("OMX.google.vorbis.decoder") || str2.equals("c2.android.vorbis.decoder");
        String str42 = sn6Var.c;
        int i42 = this.f1;
        MediaFormat mediaFormat2 = new MediaFormat();
        mediaFormat2.setString("mime", str42);
        int i52 = ip4Var.N;
        str = ip4Var.t;
        mediaFormat2.setInteger("channel-count", i52);
        int i62 = ip4Var.P;
        mediaFormat2.setInteger("sample-rate", i62);
        fwe.b(mediaFormat2, ip4Var.w);
        fwe.a(mediaFormat2, "max-input-size", i42);
        mediaFormat2.setInteger("priority", 0);
        if (f != -1.0f) {
        }
        if ("audio/ac4".equals(str)) {
        }
        x30 x30Var2 = this.c1;
        if (i3 >= 24) {
        }
        if (i3 >= 32) {
        }
        if (i3 >= 35) {
        }
        if (Objects.equals(str, "audio/iamf")) {
        }
        K(mediaFormat2);
        this.j1 = ("audio/raw".equals(sn6Var.b) || "audio/raw".equals(str)) ? null : ip4Var;
        return new ep(sn6Var, mediaFormat2, ip4Var, null, mediaCrypto, this.d1);
    }

    @Override // vn6
    public final void a0(ba3 ba3Var) {
        ip4 ip4Var;
        wh2 wh2Var;
        if (Build.VERSION.SDK_INT < 29 || (ip4Var = ba3Var.a) == null || !Objects.equals(ip4Var.t, "audio/opus") || !this.x0) {
            return;
        }
        ByteBuffer byteBuffer = ba3Var.f;
        byteBuffer.getClass();
        ip4 ip4Var2 = ba3Var.a;
        ip4Var2.getClass();
        int i = ip4Var2.R;
        if (byteBuffer.remaining() == 8) {
            int i2 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
            sa3 sa3Var = (sa3) this.c1;
            k40 k40Var = sa3Var.t;
            if (k40Var == null || !k40Var.c() || (wh2Var = sa3Var.p) == null || !((r00) wh2Var.e).k) {
                return;
            }
            sa3Var.t.d(i, i2);
        }
    }

    @Override // mn6
    public final void c(qh8 qh8Var) {
        ((sa3) this.c1).C(qh8Var);
    }

    @Override // vn6, vg0, ni8
    public final void d(int i, Object obj) {
        kj6 kj6Var;
        x30 x30Var = this.c1;
        if (i == 2) {
            obj.getClass();
            float floatValue = ((Float) obj).floatValue();
            sa3 sa3Var = (sa3) x30Var;
            if (sa3Var.K != floatValue) {
                sa3Var.K = floatValue;
                if (sa3Var.p()) {
                    sa3Var.t.a.setVolume(sa3Var.K);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            nz nzVar = (nz) obj;
            nzVar.getClass();
            sa3 sa3Var2 = (sa3) x30Var;
            if (sa3Var2.u.equals(nzVar)) {
                return;
            }
            sa3Var2.u = nzVar;
            if (sa3Var2.Y) {
                return;
            }
            sa3Var2.v();
            return;
        }
        if (i == 6) {
            va0 va0Var = (va0) obj;
            va0Var.getClass();
            ((sa3) x30Var).A(va0Var);
            return;
        }
        if (i == 12) {
            AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
            sa3 sa3Var3 = (sa3) x30Var;
            sa3Var3.W = audioDeviceInfo;
            k40 k40Var = sa3Var3.t;
            if (k40Var != null) {
                k40Var.a.setPreferredDevice(audioDeviceInfo);
                return;
            }
            return;
        }
        if (i == 16) {
            obj.getClass();
            this.p1 = ((Integer) obj).intValue();
            on6 on6Var = this.c0;
            if (on6Var == null || Build.VERSION.SDK_INT < 35) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.p1));
            on6Var.setParameters(bundle);
            return;
        }
        if (i == 9) {
            obj.getClass();
            sa3 sa3Var4 = (sa3) x30Var;
            sa3Var4.y = ((Boolean) obj).booleanValue();
            ra3 ra3Var = new ra3(sa3Var4.E() ? qh8.d : sa3Var4.x, -9223372036854775807L, -9223372036854775807L);
            if (sa3Var4.p()) {
                sa3Var4.v = ra3Var;
                return;
            } else {
                sa3Var4.w = ra3Var;
                return;
            }
        }
        if (i == 10) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            ((sa3) x30Var).z(intValue);
            if (Build.VERSION.SDK_INT < 35 || (kj6Var = this.d1) == null) {
                return;
            }
            kj6Var.d(intValue);
            return;
        }
        if (i != 19) {
            if (i != 20) {
                super.d(i, obj);
                return;
            } else {
                obj.getClass();
                ((sa3) x30Var).y((s00) obj);
                return;
            }
        }
        obj.getClass();
        int intValue2 = ((Integer) obj).intValue();
        sa3 sa3Var5 = (sa3) x30Var;
        if (intValue2 == 0 || intValue2 == -1) {
            intValue2 = -1;
        }
        if (sa3Var5.X != intValue2) {
            sa3Var5.X = intValue2;
            sa3Var5.v();
        }
    }

    @Override // mn6
    public final qh8 f() {
        return ((sa3) this.c1).x;
    }

    @Override // mn6
    public final long g() {
        if (this.n == 2) {
            M0();
        }
        return this.k1;
    }

    @Override // vn6
    public final void g0(Exception exc) {
        bid.d("MediaCodecAudioRenderer", "Audio codec error", exc);
        th2 th2Var = this.b1;
        Handler handler = (Handler) th2Var.b;
        if (handler != null) {
            handler.post(new j30(th2Var, exc, (byte) 0));
        }
    }

    @Override // mn6
    public final boolean h() {
        boolean z = this.n1;
        this.n1 = false;
        return z;
    }

    @Override // vn6
    public final void h0(long j, long j2, String str) {
        th2 th2Var = this.b1;
        Handler handler = (Handler) th2Var.b;
        if (handler != null) {
            handler.post(new n30((Object) th2Var, (Object) str, j, j2, (byte) 0));
        }
    }

    @Override // vn6
    public final void i0(yk2 yk2Var) {
        th2 th2Var = this.b1;
        Handler handler = (Handler) th2Var.b;
        if (handler != null) {
            handler.post(new z20(th2Var, yk2Var, (byte) 2));
        }
    }

    @Override // vn6
    public final void j0(String str) {
        th2 th2Var = this.b1;
        Handler handler = (Handler) th2Var.b;
        if (handler != null) {
            handler.post(new z20(th2Var, str, (byte) 1));
        }
    }

    @Override // vn6
    public final fa3 k0(vn4 vn4Var) {
        ip4 ip4Var = (ip4) vn4Var.c;
        ip4Var.getClass();
        this.i1 = ip4Var;
        fa3 k0 = super.k0(vn4Var);
        th2 th2Var = this.b1;
        Handler handler = (Handler) th2Var.b;
        if (handler != null) {
            handler.post(new ht6(th2Var, ip4Var, k0, (byte) 13));
        }
        return k0;
    }

    @Override // vg0
    public final String l() {
        return "MediaCodecAudioRenderer";
    }

    @Override // vn6
    public final void l0(ip4 ip4Var, MediaFormat mediaFormat) {
        int integer;
        ip4 ip4Var2 = this.j1;
        kp5 kp5Var = null;
        if (ip4Var2 != null) {
            ip4Var = ip4Var2;
        } else if (this.c0 != null) {
            mediaFormat.getClass();
            String str = ip4Var.t;
            int i = ip4Var.N;
            int F = "audio/raw".equals(str) ? ip4Var.Q : (Build.VERSION.SDK_INT < 24 || !mediaFormat.containsKey("pcm-encoding")) ? mediaFormat.containsKey("v-bits-per-sample") ? xec.F(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN) : 2 : mediaFormat.getInteger("pcm-encoding");
            int integer2 = mediaFormat.getInteger("channel-count");
            int i2 = ip4Var.O;
            if (i2 == -1 || i != integer2) {
                i2 = -1;
            }
            if (mediaFormat.containsKey("channel-mask") && (integer = mediaFormat.getInteger("channel-mask")) != 0 && Integer.bitCount(integer) == integer2) {
                i2 = integer;
            }
            hp4 hp4Var = new hp4();
            hp4Var.s = lh7.n("audio/raw");
            hp4Var.P = F;
            hp4Var.Q = ip4Var.R;
            hp4Var.R = ip4Var.S;
            hp4Var.l = ip4Var.m;
            hp4Var.a = ip4Var.a;
            hp4Var.b = ip4Var.b;
            hp4Var.c = op5.q(ip4Var.c);
            hp4Var.d = ip4Var.d;
            hp4Var.e = ip4Var.e;
            hp4Var.f = ip4Var.f;
            hp4Var.M = integer2;
            hp4Var.N = i2;
            hp4Var.O = mediaFormat.getInteger("sample-rate");
            ip4Var = new ip4(hp4Var);
            boolean z = this.g1;
            int i3 = ip4Var.N;
            if (z && i3 == 6 && i < 6) {
                yye.c(i, "Invalid initialCapacity: %s", i >= 0);
                int[] iArr = new int[i];
                int i4 = 0;
                int i5 = 0;
                while (i4 < i) {
                    int i6 = i5 + 1;
                    if (i6 > iArr.length) {
                        int length = iArr.length;
                        if (i6 < 0) {
                            l07.e("cannot store more than MAX_VALUE elements");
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
                kp5Var = i5 == 0 ? kp5.c : new kp5(iArr, i5);
            } else if (this.h1) {
                if (i3 == 3) {
                    kp5Var = grc.a;
                } else if (i3 == 5) {
                    kp5Var = grc.b;
                } else if (i3 == 6) {
                    kp5Var = grc.c;
                } else if (i3 == 7) {
                    kp5Var = grc.d;
                } else if (i3 != 8) {
                    kp5 kp5Var2 = grc.a;
                } else {
                    kp5Var = grc.e;
                }
            }
        }
        try {
            int i8 = Build.VERSION.SDK_INT;
            x30 x30Var = this.c1;
            if (i8 >= 29) {
                if (this.x0) {
                    yc9 yc9Var = this.d;
                    yc9Var.getClass();
                    if (yc9Var.a != 0) {
                        yc9 yc9Var2 = this.d;
                        yc9Var2.getClass();
                        byte b = yc9Var2.a;
                        sa3 sa3Var = (sa3) x30Var;
                        yye.p(i8 >= 29);
                        sa3Var.i = b;
                    }
                }
                sa3 sa3Var2 = (sa3) x30Var;
                yye.p(i8 >= 29);
                sa3Var2.i = (byte) 0;
            }
            hba hbaVar = new hba(ip4Var);
            hbaVar.b = kp5Var;
            hbaVar.c = this.G;
            hbaVar.d = this.H;
            ((sa3) x30Var).c(hbaVar.h());
            G0(this.d0);
        } catch (s30 e) {
            throw e(e, e.a, false, 5001);
        }
    }

    @Override // vn6
    public final void m0(long j) {
        ((sa3) this.c1).J = j;
    }

    @Override // vg0
    public final boolean n() {
        if (!this.K0) {
            return false;
        }
        sa3 sa3Var = (sa3) this.c1;
        if (sa3Var.p()) {
            return sa3Var.O && !sa3Var.n();
        }
        return true;
    }

    @Override // vg0
    public final boolean o() {
        if (((sa3) this.c1).n()) {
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

    @Override // vn6
    public final void o0() {
        ((sa3) this.c1).G = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002c, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
    
        r0.l(r3.O0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
    
        throw r1;
     */
    @Override // vn6, vg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q() {
        th2 th2Var = this.b1;
        this.m1 = true;
        this.i1 = null;
        this.r1 = -9223372036854775807L;
        this.o1 = false;
        try {
            ((sa3) this.c1).f();
        } finally {
            super.q();
        }
    }

    @Override // vg0
    public final void r(boolean z, boolean z2) {
        y93 y93Var = new y93();
        this.O0 = y93Var;
        th2 th2Var = this.b1;
        Handler handler = (Handler) th2Var.b;
        byte b = 1;
        if (handler != null) {
            handler.post(new k30(th2Var, y93Var, b));
        }
        yc9 yc9Var = this.d;
        yc9Var.getClass();
        boolean z3 = yc9Var.b;
        x30 x30Var = this.c1;
        if (z3) {
            sa3 sa3Var = (sa3) x30Var;
            yye.p(sa3Var.S);
            if (!sa3Var.Y) {
                sa3Var.Y = true;
                sa3Var.v();
            }
        } else {
            sa3 sa3Var2 = (sa3) x30Var;
            if (sa3Var2.Y) {
                sa3Var2.Y = false;
                sa3Var2.v();
            }
        }
        ki8 ki8Var = this.f;
        ki8Var.getClass();
        sa3 sa3Var3 = (sa3) x30Var;
        sa3Var3.m = ki8Var;
        ljb ljbVar = this.h;
        ljbVar.getClass();
        ((m40) sa3Var3.r).f = ljbVar;
        sa3Var3.n = new ui4((Object) this, (byte) 13);
    }

    @Override // vn6
    public final boolean r0(long j, long j2, on6 on6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, ip4 ip4Var) {
        pn6 pn6Var;
        int i4;
        int i5;
        byteBuffer.getClass();
        this.r1 = -9223372036854775807L;
        if (this.j1 != null && (i2 & 2) != 0) {
            on6Var.getClass();
            on6Var.c(i);
            return true;
        }
        if (z) {
            if (on6Var != null) {
                on6Var.c(i);
            }
            this.O0.f += i3;
            ((sa3) this.c1).G = true;
            return true;
        }
        try {
            try {
                pn6Var = this;
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception e2) {
                eu9.l(e2);
                return false;
            }
        } catch (t30 e3) {
            e = e3;
            pn6Var = this;
        } catch (w30 e4) {
            e = e4;
            pn6Var = this;
        }
        try {
            ef efVar = new ef(pn6Var, byteBuffer, j3, i3);
            if (on6Var != null) {
                on6Var.i(efVar);
            } else {
                efVar.run();
            }
            if (!pn6Var.e1.get()) {
                pn6Var.r1 = j3;
                return false;
            }
            if (on6Var != null) {
                on6Var.c(i);
            }
            pn6Var.O0.e += i3;
            return true;
        } catch (t30 e5) {
            e = e5;
            t30 t30Var = e;
            ip4 ip4Var2 = pn6Var.i1;
            if (pn6Var.x0) {
                yc9 yc9Var = pn6Var.d;
                yc9Var.getClass();
                if (yc9Var.a != 0) {
                    i5 = 5004;
                    throw pn6Var.e(t30Var, ip4Var2, t30Var.a, i5);
                }
            }
            i5 = 5001;
            throw pn6Var.e(t30Var, ip4Var2, t30Var.a, i5);
        } catch (w30 e6) {
            e = e6;
            w30 w30Var = e;
            if (pn6Var.x0) {
                yc9 yc9Var2 = pn6Var.d;
                yc9Var2.getClass();
                if (yc9Var2.a != 0) {
                    i4 = 5003;
                    throw pn6Var.e(w30Var, ip4Var, w30Var.b, i4);
                }
            }
            i4 = 5002;
            throw pn6Var.e(w30Var, ip4Var, w30Var.b, i4);
        }
    }

    @Override // vn6, vg0
    public final void s(long j, boolean z, boolean z2) {
        super.s(j, z, z2);
        ((sa3) this.c1).f();
        this.k1 = j;
        this.r1 = -9223372036854775807L;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
        this.n1 = false;
        this.o1 = false;
        this.l1 = true;
    }

    @Override // vg0
    public final void t() {
        kj6 kj6Var;
        ((m40) ((sa3) this.c1).r).d();
        if (Build.VERSION.SDK_INT < 35 || (kj6Var = this.d1) == null) {
            return;
        }
        kj6Var.b();
    }

    @Override // vn6
    public final void u0() {
        try {
            ((sa3) this.c1).t();
            long j = this.P0.h;
            if (j != -9223372036854775807L) {
                this.r1 = j;
            }
        } catch (w30 e) {
            throw e(e, e.c, e.b, this.x0 ? 5003 : 5002);
        }
    }

    @Override // vg0
    public final void v() {
        x30 x30Var = this.c1;
        this.n1 = false;
        this.o1 = false;
        this.r1 = -9223372036854775807L;
        try {
            try {
                this.x0 = false;
                v0();
                t0();
            } finally {
                ks2.C(this.X, null);
                this.X = null;
            }
        } finally {
            if (this.m1) {
                this.m1 = false;
                ((sa3) x30Var).w();
            }
        }
    }

    @Override // vg0
    public final void w() {
        ((sa3) this.c1).r();
        this.q1 = true;
    }

    @Override // vg0
    public final void x() {
        M0();
        this.q1 = false;
        ((sa3) this.c1).q();
        this.o1 = false;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    @Override // vg0
    public final mn6 k() {
        return this;
    }
}
