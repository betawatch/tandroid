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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class ro6 extends xo6 implements oo6 {
    public final Context a1;
    public final uh2 b1;
    public final x30 c1;
    public final ok6 d1;
    public final AtomicBoolean e1;
    public int f1;
    public boolean g1;
    public boolean h1;
    public np4 i1;
    public np4 j1;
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
    public ro6(Context context, po6 po6Var, Handler handler, y64 y64Var, x30 x30Var) {
        super(context.getApplicationContext(), 1, po6Var);
        ok6 ok6Var = Build.VERSION.SDK_INT >= 35 ? new ok6() : null;
        this.a1 = context.getApplicationContext();
        this.c1 = x30Var;
        this.d1 = ok6Var;
        this.p1 = -1000;
        this.b1 = new uh2(handler, y64Var);
        this.e1 = new AtomicBoolean();
        this.r1 = -9223372036854775807L;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    public static yc9 L0(np4 np4Var, boolean z, x30 x30Var) {
        if (np4Var.t == null) {
            qq5 qq5Var = sq5.b;
            return yc9.e;
        }
        if (((va3) x30Var).j(np4Var) != 0) {
            List e = dp6.e("audio/raw", false, false);
            uo6 uo6Var = e.isEmpty() ? null : (uo6) e.get(0);
            if (uo6Var != null) {
                return sq5.u(uo6Var);
            }
        }
        return dp6.g(np4Var, z, false);
    }

    @Override // xo6
    public final boolean E0(np4 np4Var) {
        fe9 fe9Var = this.d;
        fe9Var.getClass();
        if (fe9Var.a != 0) {
            int J0 = J0(np4Var);
            if ((J0 & 512) != 0) {
                fe9 fe9Var2 = this.d;
                fe9Var2.getClass();
                if (fe9Var2.a == 2 || (J0 & 1024) != 0 || (np4Var.R == 0 && np4Var.S == 0)) {
                    return true;
                }
            }
        }
        return ((va3) this.c1).j(np4Var) != 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        if ((r4.isEmpty() ? null : (uo6) r4.get(0)) != null) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0078  */
    @Override // xo6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int F0(np4 np4Var) {
        int i;
        boolean z;
        boolean z2 = true;
        int a = uv6.a(1, 0, 0, 0);
        if (!oi7.i(np4Var.t)) {
            return uv6.a(0, 0, 0, 0);
        }
        int i2 = np4Var.X;
        boolean z3 = i2 != 0;
        boolean z4 = i2 == 0 || i2 == 2;
        int i3 = 8;
        x30 x30Var = this.c1;
        if (z4) {
            if (z3) {
                List e = dp6.e("audio/raw", false, false);
            }
            i = J0(np4Var);
            if (((va3) x30Var).j(np4Var) != 0) {
                return uv6.a(4, 8, 32, i);
            }
            if ("audio/raw".equals(np4Var.t) || ((va3) x30Var).j(np4Var) != 0) {
                if (((va3) x30Var).j(egc.G(2, np4Var.N, np4Var.P)) != 0) {
                    yc9 L0 = L0(np4Var, false, x30Var);
                    if (!L0.isEmpty()) {
                        if (!z4) {
                            return uv6.a(2, 0, 0, 0);
                        }
                        uo6 uo6Var = (uo6) L0.get(0);
                        Context context = this.a1;
                        boolean e2 = uo6Var.e(context, np4Var);
                        if (!e2) {
                            for (int i4 = 1; i4 < L0.d; i4++) {
                                uo6 uo6Var2 = (uo6) L0.get(i4);
                                if (uo6Var2.e(context, np4Var)) {
                                    z = false;
                                    uo6Var = uo6Var2;
                                    break;
                                }
                            }
                        }
                        z = true;
                        z2 = e2;
                        int i5 = z2 ? 4 : 3;
                        if (z2 && uo6Var.f(np4Var)) {
                            i3 = 16;
                        }
                        return i5 | i3 | 32 | (uo6Var.g ? 64 : 0) | (z ? 128 : 0) | i;
                    }
                }
            }
            return a;
        }
        i = 0;
        if ("audio/raw".equals(np4Var.t)) {
        }
        if (((va3) x30Var).j(egc.G(2, np4Var.N, np4Var.P)) != 0) {
        }
        return a;
    }

    public final int J0(np4 np4Var) {
        k00 a;
        va3 va3Var = (va3) this.c1;
        if (va3Var.a0) {
            a = k00.d;
        } else {
            o00 b = ((m40) va3Var.r).b(va3Var.i(np4Var));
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

    public final int K0(uo6 uo6Var, np4 np4Var) {
        if ("OMX.google.raw.decoder".equals(uo6Var.a) && Build.VERSION.SDK_INT == 23 && !egc.Q(this.a1)) {
            return -1;
        }
        return np4Var.u;
    }

    @Override // xo6
    public ia3 M(uo6 uo6Var, np4 np4Var, np4 np4Var2, boolean z) {
        ia3 b = uo6Var.b(np4Var, np4Var2);
        int i = b.e;
        if (this.X == null && E0(np4Var2)) {
            i |= 32768;
        }
        if (K0(uo6Var, np4Var2) > this.f1) {
            i |= 64;
        }
        int i2 = i;
        return new ia3(uo6Var.a, np4Var, np4Var2, i2 != 0 ? (byte) 0 : b.d, i2);
    }

    public final void M0() {
        n();
        long h = ((va3) this.c1).h();
        if (h != Long.MIN_VALUE) {
            if (!this.l1) {
                h = Math.max(this.k1, h);
            }
            this.k1 = h;
            this.l1 = false;
        }
    }

    @Override // xo6
    public final ArrayList W(np4 np4Var, boolean z) {
        yc9 L0 = L0(np4Var, z, this.c1);
        HashMap hashMap = dp6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new kz0(new yo6(this.a1, np4Var, (byte) 0), (byte) 5));
        return arrayList;
    }

    @Override // xo6
    public final long X(long j, long j2, boolean z) {
        va3 va3Var = (va3) this.c1;
        boolean z2 = va3Var.n() && this.r1 != -9223372036854775807L;
        if (this.q1) {
            long g = va3Var.g();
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
    @Override // xo6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ep Z(uo6 uo6Var, np4 np4Var, MediaCrypto mediaCrypto, float f) {
        boolean z;
        String str;
        int i;
        np4[] np4VarArr = this.s;
        np4VarArr.getClass();
        int K0 = K0(uo6Var, np4Var);
        String str2 = uo6Var.a;
        int i2 = 0;
        if (np4VarArr.length != 1) {
            for (np4 np4Var2 : np4VarArr) {
                if (uo6Var.b(np4Var, np4Var2).d != 0) {
                    K0 = Math.max(K0, K0(uo6Var, np4Var2));
                }
            }
        }
        this.f1 = K0;
        HashSet hashSet = mv6.a;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 24 && "OMX.SEC.aac.dec".equals(str2) && "samsung".equals(Build.MANUFACTURER)) {
            String str3 = Build.DEVICE;
            if (str3.startsWith("zeroflte") || str3.startsWith("herolte") || str3.startsWith("heroqlte")) {
                z = true;
                this.g1 = z;
                this.h1 = !str2.equals("OMX.google.opus.decoder") || str2.equals("c2.android.opus.decoder") || str2.equals("OMX.google.vorbis.decoder") || str2.equals("c2.android.vorbis.decoder");
                String str4 = uo6Var.c;
                int i4 = this.f1;
                MediaFormat mediaFormat = new MediaFormat();
                mediaFormat.setString("mime", str4);
                int i5 = np4Var.N;
                str = np4Var.t;
                mediaFormat.setInteger("channel-count", i5);
                int i6 = np4Var.P;
                mediaFormat.setInteger("sample-rate", i6);
                dye.b(mediaFormat, np4Var.w);
                dye.a(mediaFormat, "max-input-size", i4);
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
                    Pair b = bl2.b(np4Var);
                    if (b != null) {
                        dye.a(mediaFormat, "profile", ((Integer) b.first).intValue());
                        dye.a(mediaFormat, "level", ((Integer) b.second).intValue());
                    }
                    if (i3 <= 28) {
                        mediaFormat.setInteger("ac4-is-sync", 1);
                    }
                }
                x30 x30Var = this.c1;
                if (i3 >= 24) {
                    if (((va3) x30Var).j(egc.G(4, np4Var.N, i6)) == 2) {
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
                    s00 s00Var = ((va3) x30Var).r;
                    rz rzVar = s00Var instanceof m40 ? ((m40) s00Var).g : null;
                    int i7 = 12;
                    if (rzVar == null) {
                        xjd.f("MediaCodecAudioRenderer", "AudioCapabilities from the AudioSink are null, using default stereo output layout.");
                        mediaFormat.setInteger("channel-mask", 12);
                        mediaFormat.setInteger("max-output-channel-count", 2);
                    } else {
                        er5 er5Var = pn5.a;
                        sq5 sq5Var = rzVar.d;
                        int size = sq5Var.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 >= size) {
                                i = 0;
                                break;
                            }
                            Object obj = sq5Var.get(i8);
                            i8++;
                            Integer num = (Integer) obj;
                            i = num.intValue();
                            if (pn5.a.contains(num)) {
                                break;
                            }
                        }
                        if (i != 0) {
                            i7 = i;
                        } else {
                            sq5 sq5Var2 = rzVar.c;
                            int size2 = sq5Var2.size();
                            int i9 = 0;
                            while (true) {
                                if (i9 >= size2) {
                                    break;
                                }
                                Object obj2 = sq5Var2.get(i9);
                                i9++;
                                Integer num2 = (Integer) obj2;
                                int intValue = num2.intValue();
                                if (pn5.a.contains(num2)) {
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
                this.j1 = ("audio/raw".equals(uo6Var.b) || "audio/raw".equals(str)) ? null : np4Var;
                return new ep(uo6Var, mediaFormat, np4Var, null, mediaCrypto, this.d1);
            }
        }
        z = false;
        this.g1 = z;
        this.h1 = !str2.equals("OMX.google.opus.decoder") || str2.equals("c2.android.opus.decoder") || str2.equals("OMX.google.vorbis.decoder") || str2.equals("c2.android.vorbis.decoder");
        String str42 = uo6Var.c;
        int i42 = this.f1;
        MediaFormat mediaFormat2 = new MediaFormat();
        mediaFormat2.setString("mime", str42);
        int i52 = np4Var.N;
        str = np4Var.t;
        mediaFormat2.setInteger("channel-count", i52);
        int i62 = np4Var.P;
        mediaFormat2.setInteger("sample-rate", i62);
        dye.b(mediaFormat2, np4Var.w);
        dye.a(mediaFormat2, "max-input-size", i42);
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
        this.j1 = ("audio/raw".equals(uo6Var.b) || "audio/raw".equals(str)) ? null : np4Var;
        return new ep(uo6Var, mediaFormat2, np4Var, null, mediaCrypto, this.d1);
    }

    @Override // xo6
    public final void a0(ea3 ea3Var) {
        np4 np4Var;
        xh2 xh2Var;
        if (Build.VERSION.SDK_INT < 29 || (np4Var = ea3Var.a) == null || !Objects.equals(np4Var.t, "audio/opus") || !this.x0) {
            return;
        }
        ByteBuffer byteBuffer = ea3Var.f;
        byteBuffer.getClass();
        np4 np4Var2 = ea3Var.a;
        np4Var2.getClass();
        int i = np4Var2.R;
        if (byteBuffer.remaining() == 8) {
            int i2 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
            va3 va3Var = (va3) this.c1;
            k40 k40Var = va3Var.t;
            if (k40Var == null || !k40Var.c() || (xh2Var = va3Var.p) == null || !((r00) xh2Var.e).k) {
                return;
            }
            va3Var.t.d(i, i2);
        }
    }

    @Override // oo6
    public final void c(yi8 yi8Var) {
        ((va3) this.c1).C(yi8Var);
    }

    @Override // xo6, vg0, vj8
    public final void d(int i, Object obj) {
        ok6 ok6Var;
        x30 x30Var = this.c1;
        if (i == 2) {
            obj.getClass();
            float floatValue = ((Float) obj).floatValue();
            va3 va3Var = (va3) x30Var;
            if (va3Var.K != floatValue) {
                va3Var.K = floatValue;
                if (va3Var.p()) {
                    va3Var.t.a.setVolume(va3Var.K);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            nz nzVar = (nz) obj;
            nzVar.getClass();
            va3 va3Var2 = (va3) x30Var;
            if (va3Var2.u.equals(nzVar)) {
                return;
            }
            va3Var2.u = nzVar;
            if (va3Var2.Y) {
                return;
            }
            va3Var2.v();
            return;
        }
        if (i == 6) {
            va0 va0Var = (va0) obj;
            va0Var.getClass();
            ((va3) x30Var).A(va0Var);
            return;
        }
        if (i == 12) {
            AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
            va3 va3Var3 = (va3) x30Var;
            va3Var3.W = audioDeviceInfo;
            k40 k40Var = va3Var3.t;
            if (k40Var != null) {
                k40Var.a.setPreferredDevice(audioDeviceInfo);
                return;
            }
            return;
        }
        if (i == 16) {
            obj.getClass();
            this.p1 = ((Integer) obj).intValue();
            qo6 qo6Var = this.c0;
            if (qo6Var == null || Build.VERSION.SDK_INT < 35) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.p1));
            qo6Var.setParameters(bundle);
            return;
        }
        if (i == 9) {
            obj.getClass();
            va3 va3Var4 = (va3) x30Var;
            va3Var4.y = ((Boolean) obj).booleanValue();
            ua3 ua3Var = new ua3(va3Var4.E() ? yi8.d : va3Var4.x, -9223372036854775807L, -9223372036854775807L);
            if (va3Var4.p()) {
                va3Var4.v = ua3Var;
                return;
            } else {
                va3Var4.w = ua3Var;
                return;
            }
        }
        if (i == 10) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            ((va3) x30Var).z(intValue);
            if (Build.VERSION.SDK_INT < 35 || (ok6Var = this.d1) == null) {
                return;
            }
            ok6Var.d(intValue);
            return;
        }
        if (i != 19) {
            if (i != 20) {
                super.d(i, obj);
                return;
            } else {
                obj.getClass();
                ((va3) x30Var).y((s00) obj);
                return;
            }
        }
        obj.getClass();
        int intValue2 = ((Integer) obj).intValue();
        va3 va3Var5 = (va3) x30Var;
        if (intValue2 == 0 || intValue2 == -1) {
            intValue2 = -1;
        }
        if (va3Var5.X != intValue2) {
            va3Var5.X = intValue2;
            va3Var5.v();
        }
    }

    @Override // oo6
    public final yi8 f() {
        return ((va3) this.c1).x;
    }

    @Override // oo6
    public final long g() {
        if (this.n == 2) {
            M0();
        }
        return this.k1;
    }

    @Override // xo6
    public final void g0(Exception exc) {
        xjd.d("MediaCodecAudioRenderer", "Audio codec error", exc);
        uh2 uh2Var = this.b1;
        Handler handler = (Handler) uh2Var.b;
        if (handler != null) {
            handler.post(new j30(uh2Var, exc, (byte) 0));
        }
    }

    @Override // oo6
    public final boolean h() {
        boolean z = this.n1;
        this.n1 = false;
        return z;
    }

    @Override // xo6
    public final void h0(long j, long j2, String str) {
        uh2 uh2Var = this.b1;
        Handler handler = (Handler) uh2Var.b;
        if (handler != null) {
            handler.post(new n30((Object) uh2Var, (Object) str, j, j2, (byte) 0));
        }
    }

    @Override // xo6
    public final void i0(zk2 zk2Var) {
        uh2 uh2Var = this.b1;
        Handler handler = (Handler) uh2Var.b;
        if (handler != null) {
            handler.post(new z20(uh2Var, zk2Var, (byte) 2));
        }
    }

    @Override // xo6
    public final void j0(String str) {
        uh2 uh2Var = this.b1;
        Handler handler = (Handler) uh2Var.b;
        if (handler != null) {
            handler.post(new z20(uh2Var, str, (byte) 1));
        }
    }

    @Override // xo6
    public final ia3 k0(ao4 ao4Var) {
        np4 np4Var = (np4) ao4Var.c;
        np4Var.getClass();
        this.i1 = np4Var;
        ia3 k0 = super.k0(ao4Var);
        uh2 uh2Var = this.b1;
        Handler handler = (Handler) uh2Var.b;
        if (handler != null) {
            handler.post(new ju6((Object) uh2Var, (Object) np4Var, (Object) k0, (byte) 13));
        }
        return k0;
    }

    @Override // vg0
    public final String l() {
        return "MediaCodecAudioRenderer";
    }

    @Override // xo6
    public final void l0(np4 np4Var, MediaFormat mediaFormat) {
        int integer;
        np4 np4Var2 = this.j1;
        oq5 oq5Var = null;
        if (np4Var2 != null) {
            np4Var = np4Var2;
        } else if (this.c0 != null) {
            mediaFormat.getClass();
            String str = np4Var.t;
            int i = np4Var.N;
            int F = "audio/raw".equals(str) ? np4Var.Q : (Build.VERSION.SDK_INT < 24 || !mediaFormat.containsKey("pcm-encoding")) ? mediaFormat.containsKey("v-bits-per-sample") ? egc.F(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN) : 2 : mediaFormat.getInteger("pcm-encoding");
            int integer2 = mediaFormat.getInteger("channel-count");
            int i2 = np4Var.O;
            if (i2 == -1 || i != integer2) {
                i2 = -1;
            }
            if (mediaFormat.containsKey("channel-mask") && (integer = mediaFormat.getInteger("channel-mask")) != 0 && Integer.bitCount(integer) == integer2) {
                i2 = integer;
            }
            mp4 mp4Var = new mp4();
            mp4Var.s = oi7.n("audio/raw");
            mp4Var.P = F;
            mp4Var.Q = np4Var.R;
            mp4Var.R = np4Var.S;
            mp4Var.l = np4Var.m;
            mp4Var.a = np4Var.a;
            mp4Var.b = np4Var.b;
            mp4Var.c = sq5.q(np4Var.c);
            mp4Var.d = np4Var.d;
            mp4Var.e = np4Var.e;
            mp4Var.f = np4Var.f;
            mp4Var.M = integer2;
            mp4Var.N = i2;
            mp4Var.O = mediaFormat.getInteger("sample-rate");
            np4Var = new np4(mp4Var);
            boolean z = this.g1;
            int i3 = np4Var.N;
            if (z && i3 == 6 && i < 6) {
                u0f.c(i, "Invalid initialCapacity: %s", i >= 0);
                int[] iArr = new int[i];
                int i4 = 0;
                int i5 = 0;
                while (i4 < i) {
                    int i6 = i5 + 1;
                    if (i6 > iArr.length) {
                        int length = iArr.length;
                        if (i6 < 0) {
                            j17.c("cannot store more than MAX_VALUE elements");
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
                oq5Var = i5 == 0 ? oq5.c : new oq5(iArr, i5);
            } else if (this.h1) {
                if (i3 == 3) {
                    oq5Var = qsc.a;
                } else if (i3 == 5) {
                    oq5Var = qsc.b;
                } else if (i3 == 6) {
                    oq5Var = qsc.c;
                } else if (i3 == 7) {
                    oq5Var = qsc.d;
                } else if (i3 != 8) {
                    oq5 oq5Var2 = qsc.a;
                } else {
                    oq5Var = qsc.e;
                }
            }
        }
        try {
            int i8 = Build.VERSION.SDK_INT;
            x30 x30Var = this.c1;
            if (i8 >= 29) {
                if (this.x0) {
                    fe9 fe9Var = this.d;
                    fe9Var.getClass();
                    if (fe9Var.a != 0) {
                        fe9 fe9Var2 = this.d;
                        fe9Var2.getClass();
                        byte b = fe9Var2.a;
                        va3 va3Var = (va3) x30Var;
                        u0f.p(i8 >= 29);
                        va3Var.i = b;
                    }
                }
                va3 va3Var2 = (va3) x30Var;
                u0f.p(i8 >= 29);
                va3Var2.i = (byte) 0;
            }
            nca ncaVar = new nca(np4Var);
            ncaVar.b = oq5Var;
            ncaVar.c = this.G;
            ncaVar.d = this.H;
            ((va3) x30Var).c(ncaVar.k());
            G0(this.d0);
        } catch (s30 e) {
            throw e(e, e.a, false, 5001);
        }
    }

    @Override // xo6
    public final void m0(long j) {
        ((va3) this.c1).J = j;
    }

    @Override // vg0
    public final boolean n() {
        if (!this.K0) {
            return false;
        }
        va3 va3Var = (va3) this.c1;
        if (va3Var.p()) {
            return va3Var.O && !va3Var.n();
        }
        return true;
    }

    @Override // vg0
    public final boolean o() {
        if (((va3) this.c1).n()) {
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

    @Override // xo6
    public final void o0() {
        ((va3) this.c1).G = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002c, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
    
        r0.y(r3.O0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
    
        throw r1;
     */
    @Override // xo6, vg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q() {
        uh2 uh2Var = this.b1;
        this.m1 = true;
        this.i1 = null;
        this.r1 = -9223372036854775807L;
        this.o1 = false;
        try {
            ((va3) this.c1).f();
        } finally {
            super.q();
        }
    }

    @Override // vg0
    public final void r(boolean z, boolean z2) {
        ba3 ba3Var = new ba3();
        this.O0 = ba3Var;
        uh2 uh2Var = this.b1;
        Handler handler = (Handler) uh2Var.b;
        byte b = 1;
        if (handler != null) {
            handler.post(new k30(uh2Var, ba3Var, b));
        }
        fe9 fe9Var = this.d;
        fe9Var.getClass();
        boolean z3 = fe9Var.b;
        x30 x30Var = this.c1;
        if (z3) {
            va3 va3Var = (va3) x30Var;
            u0f.p(va3Var.S);
            if (!va3Var.Y) {
                va3Var.Y = true;
                va3Var.v();
            }
        } else {
            va3 va3Var2 = (va3) x30Var;
            if (va3Var2.Y) {
                va3Var2.Y = false;
                va3Var2.v();
            }
        }
        sj8 sj8Var = this.f;
        sj8Var.getClass();
        va3 va3Var3 = (va3) x30Var;
        va3Var3.m = sj8Var;
        skb skbVar = this.h;
        skbVar.getClass();
        ((m40) va3Var3.r).f = skbVar;
        va3Var3.n = new yj3(this, (byte) 18);
    }

    @Override // xo6
    public final boolean r0(long j, long j2, qo6 qo6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, np4 np4Var) {
        ro6 ro6Var;
        int i4;
        int i5;
        byteBuffer.getClass();
        this.r1 = -9223372036854775807L;
        if (this.j1 != null && (i2 & 2) != 0) {
            qo6Var.getClass();
            qo6Var.c(i);
            return true;
        }
        if (z) {
            if (qo6Var != null) {
                qo6Var.c(i);
            }
            this.O0.f += i3;
            ((va3) this.c1).G = true;
            return true;
        }
        try {
            try {
                ro6Var = this;
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception e2) {
                qja.k(e2);
                return false;
            }
        } catch (t30 e3) {
            e = e3;
            ro6Var = this;
        } catch (w30 e4) {
            e = e4;
            ro6Var = this;
        }
        try {
            ff ffVar = new ff(ro6Var, byteBuffer, j3, i3);
            if (qo6Var != null) {
                qo6Var.i(ffVar);
            } else {
                ffVar.run();
            }
            if (!ro6Var.e1.get()) {
                ro6Var.r1 = j3;
                return false;
            }
            if (qo6Var != null) {
                qo6Var.c(i);
            }
            ro6Var.O0.e += i3;
            return true;
        } catch (t30 e5) {
            e = e5;
            t30 t30Var = e;
            np4 np4Var2 = ro6Var.i1;
            if (ro6Var.x0) {
                fe9 fe9Var = ro6Var.d;
                fe9Var.getClass();
                if (fe9Var.a != 0) {
                    i5 = 5004;
                    throw ro6Var.e(t30Var, np4Var2, t30Var.a, i5);
                }
            }
            i5 = 5001;
            throw ro6Var.e(t30Var, np4Var2, t30Var.a, i5);
        } catch (w30 e6) {
            e = e6;
            w30 w30Var = e;
            if (ro6Var.x0) {
                fe9 fe9Var2 = ro6Var.d;
                fe9Var2.getClass();
                if (fe9Var2.a != 0) {
                    i4 = 5003;
                    throw ro6Var.e(w30Var, np4Var, w30Var.b, i4);
                }
            }
            i4 = 5002;
            throw ro6Var.e(w30Var, np4Var, w30Var.b, i4);
        }
    }

    @Override // xo6, vg0
    public final void s(long j, boolean z, boolean z2) {
        super.s(j, z, z2);
        ((va3) this.c1).f();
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
        ok6 ok6Var;
        ((m40) ((va3) this.c1).r).d();
        if (Build.VERSION.SDK_INT < 35 || (ok6Var = this.d1) == null) {
            return;
        }
        ok6Var.b();
    }

    @Override // xo6
    public final void u0() {
        try {
            ((va3) this.c1).t();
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
                ls2.C(this.X, null);
                this.X = null;
            }
        } finally {
            if (this.m1) {
                this.m1 = false;
                ((va3) x30Var).w();
            }
        }
    }

    @Override // vg0
    public final void w() {
        ((va3) this.c1).r();
        this.q1 = true;
    }

    @Override // vg0
    public final void x() {
        M0();
        this.q1 = false;
        ((va3) this.c1).q();
        this.o1 = false;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    @Override // vg0
    public final oo6 k() {
        return this;
    }
}
