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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class br6 extends hr6 implements yq6 {
    public final Context a1;
    public final fj2 b1;
    public final a50 c1;
    public final wm6 d1;
    public final AtomicBoolean e1;
    public int f1;
    public boolean g1;
    public boolean h1;
    public or4 i1;
    public or4 j1;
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
    public br6(Context context, zq6 zq6Var, Handler handler, s84 s84Var, a50 a50Var) {
        super(context.getApplicationContext(), 1, zq6Var);
        wm6 wm6Var = Build.VERSION.SDK_INT >= 35 ? new wm6() : null;
        this.a1 = context.getApplicationContext();
        this.c1 = a50Var;
        this.d1 = wm6Var;
        this.p1 = -1000;
        this.b1 = new fj2(handler, s84Var);
        this.e1 = new AtomicBoolean();
        this.r1 = -9223372036854775807L;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    public static ig9 L0(or4 or4Var, boolean z, a50 a50Var) {
        if (or4Var.t == null) {
            ws5 ws5Var = ys5.b;
            return ig9.e;
        }
        if (((nc3) a50Var).j(or4Var) != 0) {
            List e = nr6.e("audio/raw", false, false);
            er6 er6Var = e.isEmpty() ? null : (er6) e.get(0);
            if (er6Var != null) {
                return ys5.u(er6Var);
            }
        }
        return nr6.g(or4Var, z, false);
    }

    @Override // hr6
    public final boolean E0(or4 or4Var) {
        qh9 qh9Var = this.d;
        qh9Var.getClass();
        if (qh9Var.a != 0) {
            int J0 = J0(or4Var);
            if ((J0 & 512) != 0) {
                qh9 qh9Var2 = this.d;
                qh9Var2.getClass();
                if (qh9Var2.a == 2 || (J0 & 1024) != 0 || (or4Var.R == 0 && or4Var.S == 0)) {
                    return true;
                }
            }
        }
        return ((nc3) this.c1).j(or4Var) != 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        if ((r4.isEmpty() ? null : (er6) r4.get(0)) != null) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0078  */
    @Override // hr6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int F0(or4 or4Var) {
        int i;
        boolean z;
        boolean z2 = true;
        int a = ez6.a(1, 0, 0, 0);
        if (!al7.i(or4Var.t)) {
            return ez6.a(0, 0, 0, 0);
        }
        int i2 = or4Var.X;
        boolean z3 = i2 != 0;
        boolean z4 = i2 == 0 || i2 == 2;
        int i3 = 8;
        a50 a50Var = this.c1;
        if (z4) {
            if (z3) {
                List e = nr6.e("audio/raw", false, false);
            }
            i = J0(or4Var);
            if (((nc3) a50Var).j(or4Var) != 0) {
                return ez6.a(4, 8, 32, i);
            }
            if ("audio/raw".equals(or4Var.t) || ((nc3) a50Var).j(or4Var) != 0) {
                if (((nc3) a50Var).j(dkc.G(2, or4Var.N, or4Var.P)) != 0) {
                    ig9 L0 = L0(or4Var, false, a50Var);
                    if (!L0.isEmpty()) {
                        if (!z4) {
                            return ez6.a(2, 0, 0, 0);
                        }
                        er6 er6Var = (er6) L0.get(0);
                        Context context = this.a1;
                        boolean e2 = er6Var.e(context, or4Var);
                        if (!e2) {
                            for (int i4 = 1; i4 < L0.d; i4++) {
                                er6 er6Var2 = (er6) L0.get(i4);
                                if (er6Var2.e(context, or4Var)) {
                                    z = false;
                                    er6Var = er6Var2;
                                    break;
                                }
                            }
                        }
                        z = true;
                        z2 = e2;
                        int i5 = z2 ? 4 : 3;
                        if (z2 && er6Var.f(or4Var)) {
                            i3 = 16;
                        }
                        return i5 | i3 | 32 | (er6Var.g ? 64 : 0) | (z ? 128 : 0) | i;
                    }
                }
            }
            return a;
        }
        i = 0;
        if ("audio/raw".equals(or4Var.t)) {
        }
        if (((nc3) a50Var).j(dkc.G(2, or4Var.N, or4Var.P)) != 0) {
        }
        return a;
    }

    public final int J0(or4 or4Var) {
        o10 a;
        nc3 nc3Var = (nc3) this.c1;
        if (nc3Var.a0) {
            a = o10.d;
        } else {
            s10 b = ((p50) nc3Var.r).b(nc3Var.i(or4Var));
            n10 n10Var = new n10();
            n10Var.a = b.a;
            n10Var.b = b.b;
            n10Var.c = b.c;
            a = n10Var.a();
        }
        if (!a.a) {
            return 0;
        }
        int i = a.b ? 1536 : 512;
        return a.c ? i | 2048 : i;
    }

    public final int K0(er6 er6Var, or4 or4Var) {
        if ("OMX.google.raw.decoder".equals(er6Var.a) && Build.VERSION.SDK_INT == 23 && !dkc.Q(this.a1)) {
            return -1;
        }
        return or4Var.u;
    }

    @Override // hr6
    public ac3 M(er6 er6Var, or4 or4Var, or4 or4Var2, boolean z) {
        ac3 b = er6Var.b(or4Var, or4Var2);
        int i = b.e;
        if (this.X == null && E0(or4Var2)) {
            i |= 32768;
        }
        if (K0(er6Var, or4Var2) > this.f1) {
            i |= 64;
        }
        int i2 = i;
        return new ac3(er6Var.a, or4Var, or4Var2, i2 != 0 ? (byte) 0 : b.d, i2);
    }

    public final void M0() {
        n();
        long h = ((nc3) this.c1).h();
        if (h != Long.MIN_VALUE) {
            if (!this.l1) {
                h = Math.max(this.k1, h);
            }
            this.k1 = h;
            this.l1 = false;
        }
    }

    @Override // hr6
    public final ArrayList W(or4 or4Var, boolean z) {
        ig9 L0 = L0(or4Var, z, this.c1);
        HashMap hashMap = nr6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new n01(new ir6(this.a1, or4Var, (byte) 0), (byte) 6));
        return arrayList;
    }

    @Override // hr6
    public final long X(long j, long j2, boolean z) {
        nc3 nc3Var = (nc3) this.c1;
        boolean z2 = nc3Var.n() && this.r1 != -9223372036854775807L;
        if (this.q1) {
            long g = nc3Var.g();
            if (this.o1 && z2 && g != -9223372036854775807L) {
                return Math.max(10000L, (long) ((Math.min(g, this.r1 - j) / (j() != null ? j().a : 1.0f)) / 2.0f));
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
    @Override // hr6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final wp Z(er6 er6Var, or4 or4Var, MediaCrypto mediaCrypto, float f) {
        boolean z;
        String str;
        int i;
        or4[] or4VarArr = this.s;
        or4VarArr.getClass();
        int K0 = K0(er6Var, or4Var);
        String str2 = er6Var.a;
        int i2 = 0;
        if (or4VarArr.length != 1) {
            for (or4 or4Var2 : or4VarArr) {
                if (er6Var.b(or4Var, or4Var2).d != 0) {
                    K0 = Math.max(K0, K0(er6Var, or4Var2));
                }
            }
        }
        this.f1 = K0;
        HashSet hashSet = ux6.a;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 24 && "OMX.SEC.aac.dec".equals(str2) && "samsung".equals(Build.MANUFACTURER)) {
            String str3 = Build.DEVICE;
            if (str3.startsWith("zeroflte") || str3.startsWith("herolte") || str3.startsWith("heroqlte")) {
                z = true;
                this.g1 = z;
                this.h1 = !str2.equals("OMX.google.opus.decoder") || str2.equals("c2.android.opus.decoder") || str2.equals("OMX.google.vorbis.decoder") || str2.equals("c2.android.vorbis.decoder");
                String str4 = er6Var.c;
                int i4 = this.f1;
                MediaFormat mediaFormat = new MediaFormat();
                mediaFormat.setString("mime", str4);
                int i5 = or4Var.N;
                str = or4Var.t;
                mediaFormat.setInteger("channel-count", i5);
                int i6 = or4Var.P;
                mediaFormat.setInteger("sample-rate", i6);
                z1f.b(mediaFormat, or4Var.w);
                z1f.a(mediaFormat, "max-input-size", i4);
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
                    Pair b = mm2.b(or4Var);
                    if (b != null) {
                        z1f.a(mediaFormat, "profile", ((Integer) b.first).intValue());
                        z1f.a(mediaFormat, "level", ((Integer) b.second).intValue());
                    }
                    if (i3 <= 28) {
                        mediaFormat.setInteger("ac4-is-sync", 1);
                    }
                }
                a50 a50Var = this.c1;
                if (i3 >= 24) {
                    if (((nc3) a50Var).j(dkc.G(4, or4Var.N, i6)) == 2) {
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
                    w10 w10Var = ((nc3) a50Var).r;
                    w00 w00Var = w10Var instanceof p50 ? ((p50) w10Var).g : null;
                    int i7 = 12;
                    if (w00Var == null) {
                        vnd.f("MediaCodecAudioRenderer", "AudioCapabilities from the AudioSink are null, using default stereo output layout.");
                        mediaFormat.setInteger("channel-mask", 12);
                        mediaFormat.setInteger("max-output-channel-count", 2);
                    } else {
                        kt5 kt5Var = wp5.a;
                        ys5 ys5Var = w00Var.d;
                        int size = ys5Var.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 >= size) {
                                i = 0;
                                break;
                            }
                            Object obj = ys5Var.get(i8);
                            i8++;
                            Integer num = (Integer) obj;
                            i = num.intValue();
                            if (wp5.a.contains(num)) {
                                break;
                            }
                        }
                        if (i != 0) {
                            i7 = i;
                        } else {
                            ys5 ys5Var2 = w00Var.c;
                            int size2 = ys5Var2.size();
                            int i9 = 0;
                            while (true) {
                                if (i9 >= size2) {
                                    break;
                                }
                                Object obj2 = ys5Var2.get(i9);
                                i9++;
                                Integer num2 = (Integer) obj2;
                                int intValue = num2.intValue();
                                if (wp5.a.contains(num2)) {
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
                this.j1 = ("audio/raw".equals(er6Var.b) || "audio/raw".equals(str)) ? null : or4Var;
                return new wp(er6Var, mediaFormat, or4Var, null, mediaCrypto, this.d1);
            }
        }
        z = false;
        this.g1 = z;
        this.h1 = !str2.equals("OMX.google.opus.decoder") || str2.equals("c2.android.opus.decoder") || str2.equals("OMX.google.vorbis.decoder") || str2.equals("c2.android.vorbis.decoder");
        String str42 = er6Var.c;
        int i42 = this.f1;
        MediaFormat mediaFormat2 = new MediaFormat();
        mediaFormat2.setString("mime", str42);
        int i52 = or4Var.N;
        str = or4Var.t;
        mediaFormat2.setInteger("channel-count", i52);
        int i62 = or4Var.P;
        mediaFormat2.setInteger("sample-rate", i62);
        z1f.b(mediaFormat2, or4Var.w);
        z1f.a(mediaFormat2, "max-input-size", i42);
        mediaFormat2.setInteger("priority", 0);
        if (f != -1.0f) {
        }
        if ("audio/ac4".equals(str)) {
        }
        a50 a50Var2 = this.c1;
        if (i3 >= 24) {
        }
        if (i3 >= 32) {
        }
        if (i3 >= 35) {
        }
        if (Objects.equals(str, "audio/iamf")) {
        }
        K(mediaFormat2);
        this.j1 = ("audio/raw".equals(er6Var.b) || "audio/raw".equals(str)) ? null : or4Var;
        return new wp(er6Var, mediaFormat2, or4Var, null, mediaCrypto, this.d1);
    }

    @Override // hr6
    public final void a0(wb3 wb3Var) {
        or4 or4Var;
        ij2 ij2Var;
        if (Build.VERSION.SDK_INT < 29 || (or4Var = wb3Var.a) == null || !Objects.equals(or4Var.t, "audio/opus") || !this.x0) {
            return;
        }
        ByteBuffer byteBuffer = wb3Var.f;
        byteBuffer.getClass();
        or4 or4Var2 = wb3Var.a;
        or4Var2.getClass();
        int i = or4Var2.R;
        if (byteBuffer.remaining() == 8) {
            int i2 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
            nc3 nc3Var = (nc3) this.c1;
            n50 n50Var = nc3Var.t;
            if (n50Var == null || !n50Var.c() || (ij2Var = nc3Var.p) == null || !((v10) ij2Var.e).k) {
                return;
            }
            nc3Var.t.d(i, i2);
        }
    }

    @Override // yq6
    public final void c(im8 im8Var) {
        ((nc3) this.c1).C(im8Var);
    }

    @Override // hr6, yh0, fn8
    public final void d(int i, Object obj) {
        wm6 wm6Var;
        a50 a50Var = this.c1;
        if (i == 2) {
            obj.getClass();
            float floatValue = ((Float) obj).floatValue();
            nc3 nc3Var = (nc3) a50Var;
            if (nc3Var.K != floatValue) {
                nc3Var.K = floatValue;
                if (nc3Var.p()) {
                    nc3Var.t.a.setVolume(nc3Var.K);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            t00 t00Var = (t00) obj;
            t00Var.getClass();
            nc3 nc3Var2 = (nc3) a50Var;
            if (nc3Var2.u.equals(t00Var)) {
                return;
            }
            nc3Var2.u = t00Var;
            if (nc3Var2.Y) {
                return;
            }
            nc3Var2.v();
            return;
        }
        if (i == 6) {
            yb0 yb0Var = (yb0) obj;
            yb0Var.getClass();
            ((nc3) a50Var).A(yb0Var);
            return;
        }
        if (i == 12) {
            AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
            nc3 nc3Var3 = (nc3) a50Var;
            nc3Var3.W = audioDeviceInfo;
            n50 n50Var = nc3Var3.t;
            if (n50Var != null) {
                n50Var.a.setPreferredDevice(audioDeviceInfo);
                return;
            }
            return;
        }
        if (i == 16) {
            obj.getClass();
            this.p1 = ((Integer) obj).intValue();
            ar6 ar6Var = this.c0;
            if (ar6Var == null || Build.VERSION.SDK_INT < 35) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.p1));
            ar6Var.setParameters(bundle);
            return;
        }
        if (i == 9) {
            obj.getClass();
            nc3 nc3Var4 = (nc3) a50Var;
            nc3Var4.y = ((Boolean) obj).booleanValue();
            mc3 mc3Var = new mc3(nc3Var4.E() ? im8.d : nc3Var4.x, -9223372036854775807L, -9223372036854775807L);
            if (nc3Var4.p()) {
                nc3Var4.v = mc3Var;
                return;
            } else {
                nc3Var4.w = mc3Var;
                return;
            }
        }
        if (i == 10) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            ((nc3) a50Var).z(intValue);
            if (Build.VERSION.SDK_INT < 35 || (wm6Var = this.d1) == null) {
                return;
            }
            wm6Var.d(intValue);
            return;
        }
        if (i != 19) {
            if (i != 20) {
                super.d(i, obj);
                return;
            } else {
                obj.getClass();
                ((nc3) a50Var).y((w10) obj);
                return;
            }
        }
        obj.getClass();
        int intValue2 = ((Integer) obj).intValue();
        nc3 nc3Var5 = (nc3) a50Var;
        if (intValue2 == 0 || intValue2 == -1) {
            intValue2 = -1;
        }
        if (nc3Var5.X != intValue2) {
            nc3Var5.X = intValue2;
            nc3Var5.v();
        }
    }

    @Override // hr6
    public final void g0(Exception exc) {
        vnd.d("MediaCodecAudioRenderer", "Audio codec error", exc);
        fj2 fj2Var = this.b1;
        Handler handler = (Handler) fj2Var.b;
        if (handler != null) {
            handler.post(new m40(fj2Var, exc, (byte) 0));
        }
    }

    @Override // hr6
    public final void h0(long j, long j2, String str) {
        fj2 fj2Var = this.b1;
        Handler handler = (Handler) fj2Var.b;
        if (handler != null) {
            handler.post(new q40((Object) fj2Var, (Object) str, j, j2, (byte) 0));
        }
    }

    @Override // yh0
    public final String i() {
        return "MediaCodecAudioRenderer";
    }

    @Override // hr6
    public final void i0(km2 km2Var) {
        fj2 fj2Var = this.b1;
        Handler handler = (Handler) fj2Var.b;
        if (handler != null) {
            handler.post(new c40(fj2Var, km2Var, (byte) 2));
        }
    }

    @Override // yq6
    public final im8 j() {
        return ((nc3) this.c1).x;
    }

    @Override // hr6
    public final void j0(String str) {
        fj2 fj2Var = this.b1;
        Handler handler = (Handler) fj2Var.b;
        if (handler != null) {
            handler.post(new c40(fj2Var, str, (byte) 1));
        }
    }

    @Override // yq6
    public final long k() {
        if (this.n == 2) {
            M0();
        }
        return this.k1;
    }

    @Override // hr6
    public final ac3 k0(xp4 xp4Var) {
        or4 or4Var = (or4) xp4Var.c;
        or4Var.getClass();
        this.i1 = or4Var;
        ac3 k0 = super.k0(xp4Var);
        fj2 fj2Var = this.b1;
        Handler handler = (Handler) fj2Var.b;
        if (handler != null) {
            handler.post(new rw6((Object) fj2Var, (Object) or4Var, (Object) k0, (byte) 13));
        }
        return k0;
    }

    @Override // yq6
    public final boolean l() {
        boolean z = this.n1;
        this.n1 = false;
        return z;
    }

    @Override // hr6
    public final void l0(or4 or4Var, MediaFormat mediaFormat) {
        int integer;
        or4 or4Var2 = this.j1;
        us5 us5Var = null;
        if (or4Var2 != null) {
            or4Var = or4Var2;
        } else if (this.c0 != null) {
            mediaFormat.getClass();
            String str = or4Var.t;
            int i = or4Var.N;
            int F = "audio/raw".equals(str) ? or4Var.Q : (Build.VERSION.SDK_INT < 24 || !mediaFormat.containsKey("pcm-encoding")) ? mediaFormat.containsKey("v-bits-per-sample") ? dkc.F(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN) : 2 : mediaFormat.getInteger("pcm-encoding");
            int integer2 = mediaFormat.getInteger("channel-count");
            int i2 = or4Var.O;
            if (i2 == -1 || i != integer2) {
                i2 = -1;
            }
            if (mediaFormat.containsKey("channel-mask") && (integer = mediaFormat.getInteger("channel-mask")) != 0 && Integer.bitCount(integer) == integer2) {
                i2 = integer;
            }
            nr4 nr4Var = new nr4();
            nr4Var.s = al7.n("audio/raw");
            nr4Var.P = F;
            nr4Var.Q = or4Var.R;
            nr4Var.R = or4Var.S;
            nr4Var.l = or4Var.m;
            nr4Var.a = or4Var.a;
            nr4Var.b = or4Var.b;
            nr4Var.c = ys5.q(or4Var.c);
            nr4Var.d = or4Var.d;
            nr4Var.e = or4Var.e;
            nr4Var.f = or4Var.f;
            nr4Var.M = integer2;
            nr4Var.N = i2;
            nr4Var.O = mediaFormat.getInteger("sample-rate");
            or4Var = new or4(nr4Var);
            boolean z = this.g1;
            int i3 = or4Var.N;
            if (z && i3 == 6 && i < 6) {
                u4f.c(i, "Invalid initialCapacity: %s", i >= 0);
                int[] iArr = new int[i];
                int i4 = 0;
                int i5 = 0;
                while (i4 < i) {
                    int i6 = i5 + 1;
                    if (i6 > iArr.length) {
                        int length = iArr.length;
                        if (i6 < 0) {
                            s37.b("cannot store more than MAX_VALUE elements");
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
                us5Var = i5 == 0 ? us5.c : new us5(iArr, i5);
            } else if (this.h1) {
                if (i3 == 3) {
                    us5Var = mwc.a;
                } else if (i3 == 5) {
                    us5Var = mwc.b;
                } else if (i3 == 6) {
                    us5Var = mwc.c;
                } else if (i3 == 7) {
                    us5Var = mwc.d;
                } else if (i3 != 8) {
                    us5 us5Var2 = mwc.a;
                } else {
                    us5Var = mwc.e;
                }
            }
        }
        try {
            int i8 = Build.VERSION.SDK_INT;
            a50 a50Var = this.c1;
            if (i8 >= 29) {
                if (this.x0) {
                    qh9 qh9Var = this.d;
                    qh9Var.getClass();
                    if (qh9Var.a != 0) {
                        qh9 qh9Var2 = this.d;
                        qh9Var2.getClass();
                        byte b = qh9Var2.a;
                        nc3 nc3Var = (nc3) a50Var;
                        u4f.p(i8 >= 29);
                        nc3Var.i = b;
                    }
                }
                nc3 nc3Var2 = (nc3) a50Var;
                u4f.p(i8 >= 29);
                nc3Var2.i = (byte) 0;
            }
            zfa zfaVar = new zfa(or4Var);
            zfaVar.b = us5Var;
            zfaVar.c = this.G;
            zfaVar.d = this.H;
            ((nc3) a50Var).c(zfaVar.h());
            G0(this.d0);
        } catch (v40 e) {
            throw e(e, e.a, false, 5001);
        }
    }

    @Override // hr6
    public final void m0(long j) {
        ((nc3) this.c1).J = j;
    }

    @Override // yh0
    public final boolean n() {
        if (!this.K0) {
            return false;
        }
        nc3 nc3Var = (nc3) this.c1;
        if (nc3Var.p()) {
            return nc3Var.O && !nc3Var.n();
        }
        return true;
    }

    @Override // yh0
    public final boolean o() {
        if (((nc3) this.c1).n()) {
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

    @Override // hr6
    public final void o0() {
        ((nc3) this.c1).G = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002c, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
    
        r0.s(r3.O0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
    
        throw r1;
     */
    @Override // hr6, yh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q() {
        fj2 fj2Var = this.b1;
        this.m1 = true;
        this.i1 = null;
        this.r1 = -9223372036854775807L;
        this.o1 = false;
        try {
            ((nc3) this.c1).f();
        } finally {
            super.q();
        }
    }

    @Override // yh0
    public final void r(boolean z, boolean z2) {
        tb3 tb3Var = new tb3();
        this.O0 = tb3Var;
        fj2 fj2Var = this.b1;
        Handler handler = (Handler) fj2Var.b;
        byte b = 1;
        if (handler != null) {
            handler.post(new n40(fj2Var, tb3Var, b));
        }
        qh9 qh9Var = this.d;
        qh9Var.getClass();
        boolean z3 = qh9Var.b;
        a50 a50Var = this.c1;
        if (z3) {
            nc3 nc3Var = (nc3) a50Var;
            u4f.p(nc3Var.S);
            if (!nc3Var.Y) {
                nc3Var.Y = true;
                nc3Var.v();
            }
        } else {
            nc3 nc3Var2 = (nc3) a50Var;
            if (nc3Var2.Y) {
                nc3Var2.Y = false;
                nc3Var2.v();
            }
        }
        cn8 cn8Var = this.f;
        cn8Var.getClass();
        nc3 nc3Var3 = (nc3) a50Var;
        nc3Var3.m = cn8Var;
        mob mobVar = this.h;
        mobVar.getClass();
        ((p50) nc3Var3.r).f = mobVar;
        nc3Var3.n = new xu4((Object) this, (byte) 12);
    }

    @Override // hr6
    public final boolean r0(long j, long j2, ar6 ar6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, or4 or4Var) {
        br6 br6Var;
        int i4;
        int i5;
        byteBuffer.getClass();
        this.r1 = -9223372036854775807L;
        if (this.j1 != null && (i2 & 2) != 0) {
            ar6Var.getClass();
            ar6Var.c(i);
            return true;
        }
        if (z) {
            if (ar6Var != null) {
                ar6Var.c(i);
            }
            this.O0.f += i3;
            ((nc3) this.c1).G = true;
            return true;
        }
        try {
            try {
                br6Var = this;
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception e2) {
                dma.k(e2);
                return false;
            }
        } catch (w40 e3) {
            e = e3;
            br6Var = this;
        } catch (z40 e4) {
            e = e4;
            br6Var = this;
        }
        try {
            uf ufVar = new uf(br6Var, byteBuffer, j3, i3);
            if (ar6Var != null) {
                ar6Var.i(ufVar);
            } else {
                ufVar.run();
            }
            if (!br6Var.e1.get()) {
                br6Var.r1 = j3;
                return false;
            }
            if (ar6Var != null) {
                ar6Var.c(i);
            }
            br6Var.O0.e += i3;
            return true;
        } catch (w40 e5) {
            e = e5;
            w40 w40Var = e;
            or4 or4Var2 = br6Var.i1;
            if (br6Var.x0) {
                qh9 qh9Var = br6Var.d;
                qh9Var.getClass();
                if (qh9Var.a != 0) {
                    i5 = 5004;
                    throw br6Var.e(w40Var, or4Var2, w40Var.a, i5);
                }
            }
            i5 = 5001;
            throw br6Var.e(w40Var, or4Var2, w40Var.a, i5);
        } catch (z40 e6) {
            e = e6;
            z40 z40Var = e;
            if (br6Var.x0) {
                qh9 qh9Var2 = br6Var.d;
                qh9Var2.getClass();
                if (qh9Var2.a != 0) {
                    i4 = 5003;
                    throw br6Var.e(z40Var, or4Var, z40Var.b, i4);
                }
            }
            i4 = 5002;
            throw br6Var.e(z40Var, or4Var, z40Var.b, i4);
        }
    }

    @Override // hr6, yh0
    public final void s(long j, boolean z, boolean z2) {
        super.s(j, z, z2);
        ((nc3) this.c1).f();
        this.k1 = j;
        this.r1 = -9223372036854775807L;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
        this.n1 = false;
        this.o1 = false;
        this.l1 = true;
    }

    @Override // yh0
    public final void t() {
        wm6 wm6Var;
        ((p50) ((nc3) this.c1).r).d();
        if (Build.VERSION.SDK_INT < 35 || (wm6Var = this.d1) == null) {
            return;
        }
        wm6Var.b();
    }

    @Override // hr6
    public final void u0() {
        try {
            ((nc3) this.c1).t();
            long j = this.P0.h;
            if (j != -9223372036854775807L) {
                this.r1 = j;
            }
        } catch (z40 e) {
            throw e(e, e.c, e.b, this.x0 ? 5003 : 5002);
        }
    }

    @Override // yh0
    public final void v() {
        a50 a50Var = this.c1;
        this.n1 = false;
        this.o1 = false;
        this.r1 = -9223372036854775807L;
        try {
            try {
                this.x0 = false;
                v0();
                t0();
            } finally {
                gu2.C(this.X, null);
                this.X = null;
            }
        } finally {
            if (this.m1) {
                this.m1 = false;
                ((nc3) a50Var).w();
            }
        }
    }

    @Override // yh0
    public final void w() {
        ((nc3) this.c1).r();
        this.q1 = true;
    }

    @Override // yh0
    public final void x() {
        M0();
        this.q1 = false;
        ((nc3) this.c1).q();
        this.o1 = false;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    @Override // yh0
    public final yq6 h() {
        return this;
    }
}
