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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class io6 extends po6 implements fo6 {
    public final Context a1;
    public final nz6 b1;
    public final x40 c1;
    public final fk6 d1;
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
    public io6(Context context, go6 go6Var, Handler handler, q74 q74Var, x40 x40Var) {
        super(context.getApplicationContext(), 1, go6Var);
        fk6 fk6Var = Build.VERSION.SDK_INT >= 35 ? new fk6() : null;
        this.a1 = context.getApplicationContext();
        this.c1 = x40Var;
        this.d1 = fk6Var;
        this.p1 = -1000;
        this.b1 = new nz6(handler, q74Var);
        this.e1 = new AtomicBoolean();
        this.r1 = -9223372036854775807L;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    public static bc9 L0(np4 np4Var, boolean z, x40 x40Var) {
        if (np4Var.t == null) {
            iq5 iq5Var = kq5.b;
            return bc9.e;
        }
        if (((rb3) x40Var).j(np4Var) != 0) {
            List e = vo6.e("audio/raw", false, false);
            lo6 lo6Var = e.isEmpty() ? null : (lo6) e.get(0);
            if (lo6Var != null) {
                return kq5.u(lo6Var);
            }
        }
        return vo6.g(np4Var, z, false);
    }

    @Override // po6
    public final boolean E0(np4 np4Var) {
        id9 id9Var = this.d;
        id9Var.getClass();
        if (id9Var.a != 0) {
            int J0 = J0(np4Var);
            if ((J0 & 512) != 0) {
                id9 id9Var2 = this.d;
                id9Var2.getClass();
                if (id9Var2.a == 2 || (J0 & 1024) != 0 || (np4Var.R == 0 && np4Var.S == 0)) {
                    return true;
                }
            }
        }
        return ((rb3) this.c1).j(np4Var) != 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        if ((r4.isEmpty() ? null : (lo6) r4.get(0)) != null) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0078  */
    @Override // po6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int F0(np4 np4Var) {
        int i;
        boolean z;
        boolean z2 = true;
        int a = ow6.a(1, 0, 0, 0);
        if (!hi7.i(np4Var.t)) {
            return ow6.a(0, 0, 0, 0);
        }
        int i2 = np4Var.X;
        boolean z3 = i2 != 0;
        boolean z4 = i2 == 0 || i2 == 2;
        int i3 = 8;
        x40 x40Var = this.c1;
        if (z4) {
            if (z3) {
                List e = vo6.e("audio/raw", false, false);
            }
            i = J0(np4Var);
            if (((rb3) x40Var).j(np4Var) != 0) {
                return ow6.a(4, 8, 32, i);
            }
            if ("audio/raw".equals(np4Var.t) || ((rb3) x40Var).j(np4Var) != 0) {
                if (((rb3) x40Var).j(ifc.G(2, np4Var.N, np4Var.P)) != 0) {
                    bc9 L0 = L0(np4Var, false, x40Var);
                    if (!L0.isEmpty()) {
                        if (!z4) {
                            return ow6.a(2, 0, 0, 0);
                        }
                        lo6 lo6Var = (lo6) L0.get(0);
                        Context context = this.a1;
                        boolean e2 = lo6Var.e(context, np4Var);
                        if (!e2) {
                            for (int i4 = 1; i4 < L0.d; i4++) {
                                lo6 lo6Var2 = (lo6) L0.get(i4);
                                if (lo6Var2.e(context, np4Var)) {
                                    z = false;
                                    lo6Var = lo6Var2;
                                    break;
                                }
                            }
                        }
                        z = true;
                        z2 = e2;
                        int i5 = z2 ? 4 : 3;
                        if (z2 && lo6Var.f(np4Var)) {
                            i3 = 16;
                        }
                        return i5 | i3 | 32 | (lo6Var.g ? 64 : 0) | (z ? 128 : 0) | i;
                    }
                }
            }
            return a;
        }
        i = 0;
        if ("audio/raw".equals(np4Var.t)) {
        }
        if (((rb3) x40Var).j(ifc.G(2, np4Var.N, np4Var.P)) != 0) {
        }
        return a;
    }

    public final int J0(np4 np4Var) {
        k10 a;
        rb3 rb3Var = (rb3) this.c1;
        if (rb3Var.a0) {
            a = k10.d;
        } else {
            o10 b = ((m50) rb3Var.r).b(rb3Var.i(np4Var));
            j10 j10Var = new j10();
            j10Var.a = b.a;
            j10Var.b = b.b;
            j10Var.c = b.c;
            a = j10Var.a();
        }
        if (!a.a) {
            return 0;
        }
        int i = a.b ? 1536 : 512;
        return a.c ? i | 2048 : i;
    }

    public final int K0(lo6 lo6Var, np4 np4Var) {
        if ("OMX.google.raw.decoder".equals(lo6Var.a) && Build.VERSION.SDK_INT == 23 && !ifc.Q(this.a1)) {
            return -1;
        }
        return np4Var.u;
    }

    @Override // po6
    public eb3 M(lo6 lo6Var, np4 np4Var, np4 np4Var2, boolean z) {
        eb3 b = lo6Var.b(np4Var, np4Var2);
        int i = b.e;
        if (this.X == null && E0(np4Var2)) {
            i |= 32768;
        }
        if (K0(lo6Var, np4Var2) > this.f1) {
            i |= 64;
        }
        int i2 = i;
        return new eb3(lo6Var.a, np4Var, np4Var2, i2 != 0 ? (byte) 0 : b.d, i2);
    }

    public final void M0() {
        n();
        long h = ((rb3) this.c1).h();
        if (h != Long.MIN_VALUE) {
            if (!this.l1) {
                h = Math.max(this.k1, h);
            }
            this.k1 = h;
            this.l1 = false;
        }
    }

    @Override // po6
    public final ArrayList W(np4 np4Var, boolean z) {
        bc9 L0 = L0(np4Var, z, this.c1);
        HashMap hashMap = vo6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new j01(new qo6(this.a1, np4Var, (byte) 0), (byte) 5));
        return arrayList;
    }

    @Override // po6
    public final long X(long j, long j2, boolean z) {
        rb3 rb3Var = (rb3) this.c1;
        boolean z2 = rb3Var.n() && this.r1 != -9223372036854775807L;
        if (this.q1) {
            long g = rb3Var.g();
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
    @Override // po6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final eq Z(lo6 lo6Var, np4 np4Var, MediaCrypto mediaCrypto, float f) {
        boolean z;
        String str;
        int i;
        np4[] np4VarArr = this.s;
        np4VarArr.getClass();
        int K0 = K0(lo6Var, np4Var);
        String str2 = lo6Var.a;
        int i2 = 0;
        if (np4VarArr.length != 1) {
            for (np4 np4Var2 : np4VarArr) {
                if (lo6Var.b(np4Var, np4Var2).d != 0) {
                    K0 = Math.max(K0, K0(lo6Var, np4Var2));
                }
            }
        }
        this.f1 = K0;
        HashSet hashSet = ev6.a;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 24 && "OMX.SEC.aac.dec".equals(str2) && "samsung".equals(Build.MANUFACTURER)) {
            String str3 = Build.DEVICE;
            if (str3.startsWith("zeroflte") || str3.startsWith("herolte") || str3.startsWith("heroqlte")) {
                z = true;
                this.g1 = z;
                this.h1 = !str2.equals("OMX.google.opus.decoder") || str2.equals("c2.android.opus.decoder") || str2.equals("OMX.google.vorbis.decoder") || str2.equals("c2.android.vorbis.decoder");
                String str4 = lo6Var.c;
                int i4 = this.f1;
                MediaFormat mediaFormat = new MediaFormat();
                mediaFormat.setString("mime", str4);
                int i5 = np4Var.N;
                str = np4Var.t;
                mediaFormat.setInteger("channel-count", i5);
                int i6 = np4Var.P;
                mediaFormat.setInteger("sample-rate", i6);
                vwe.b(mediaFormat, np4Var.w);
                vwe.a(mediaFormat, "max-input-size", i4);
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
                    Pair b = yl2.b(np4Var);
                    if (b != null) {
                        vwe.a(mediaFormat, "profile", ((Integer) b.first).intValue());
                        vwe.a(mediaFormat, "level", ((Integer) b.second).intValue());
                    }
                    if (i3 <= 28) {
                        mediaFormat.setInteger("ac4-is-sync", 1);
                    }
                }
                x40 x40Var = this.c1;
                if (i3 >= 24) {
                    if (((rb3) x40Var).j(ifc.G(4, np4Var.N, i6)) == 2) {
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
                    s10 s10Var = ((rb3) x40Var).r;
                    r00 r00Var = s10Var instanceof m50 ? ((m50) s10Var).g : null;
                    int i7 = 12;
                    if (r00Var == null) {
                        rid.f("MediaCodecAudioRenderer", "AudioCapabilities from the AudioSink are null, using default stereo output layout.");
                        mediaFormat.setInteger("channel-mask", 12);
                        mediaFormat.setInteger("max-output-channel-count", 2);
                    } else {
                        wq5 wq5Var = gn5.a;
                        kq5 kq5Var = r00Var.d;
                        int size = kq5Var.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 >= size) {
                                i = 0;
                                break;
                            }
                            Object obj = kq5Var.get(i8);
                            i8++;
                            Integer num = (Integer) obj;
                            i = num.intValue();
                            if (gn5.a.contains(num)) {
                                break;
                            }
                        }
                        if (i != 0) {
                            i7 = i;
                        } else {
                            kq5 kq5Var2 = r00Var.c;
                            int size2 = kq5Var2.size();
                            int i9 = 0;
                            while (true) {
                                if (i9 >= size2) {
                                    break;
                                }
                                Object obj2 = kq5Var2.get(i9);
                                i9++;
                                Integer num2 = (Integer) obj2;
                                int intValue = num2.intValue();
                                if (gn5.a.contains(num2)) {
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
                this.j1 = ("audio/raw".equals(lo6Var.b) || "audio/raw".equals(str)) ? null : np4Var;
                return new eq(lo6Var, mediaFormat, np4Var, null, mediaCrypto, this.d1);
            }
        }
        z = false;
        this.g1 = z;
        this.h1 = !str2.equals("OMX.google.opus.decoder") || str2.equals("c2.android.opus.decoder") || str2.equals("OMX.google.vorbis.decoder") || str2.equals("c2.android.vorbis.decoder");
        String str42 = lo6Var.c;
        int i42 = this.f1;
        MediaFormat mediaFormat2 = new MediaFormat();
        mediaFormat2.setString("mime", str42);
        int i52 = np4Var.N;
        str = np4Var.t;
        mediaFormat2.setInteger("channel-count", i52);
        int i62 = np4Var.P;
        mediaFormat2.setInteger("sample-rate", i62);
        vwe.b(mediaFormat2, np4Var.w);
        vwe.a(mediaFormat2, "max-input-size", i42);
        mediaFormat2.setInteger("priority", 0);
        if (f != -1.0f) {
        }
        if ("audio/ac4".equals(str)) {
        }
        x40 x40Var2 = this.c1;
        if (i3 >= 24) {
        }
        if (i3 >= 32) {
        }
        if (i3 >= 35) {
        }
        if (Objects.equals(str, "audio/iamf")) {
        }
        K(mediaFormat2);
        this.j1 = ("audio/raw".equals(lo6Var.b) || "audio/raw".equals(str)) ? null : np4Var;
        return new eq(lo6Var, mediaFormat2, np4Var, null, mediaCrypto, this.d1);
    }

    @Override // po6
    public final void a0(ab3 ab3Var) {
        np4 np4Var;
        vi2 vi2Var;
        if (Build.VERSION.SDK_INT < 29 || (np4Var = ab3Var.a) == null || !Objects.equals(np4Var.t, "audio/opus") || !this.x0) {
            return;
        }
        ByteBuffer byteBuffer = ab3Var.f;
        byteBuffer.getClass();
        np4 np4Var2 = ab3Var.a;
        np4Var2.getClass();
        int i = np4Var2.R;
        if (byteBuffer.remaining() == 8) {
            int i2 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
            rb3 rb3Var = (rb3) this.c1;
            k50 k50Var = rb3Var.t;
            if (k50Var == null || !k50Var.c() || (vi2Var = rb3Var.p) == null || !((r10) vi2Var.e).k) {
                return;
            }
            rb3Var.t.d(i, i2);
        }
    }

    @Override // fo6
    public final void c(zh8 zh8Var) {
        ((rb3) this.c1).C(zh8Var);
    }

    @Override // po6, vh0, wi8
    public final void d(int i, Object obj) {
        fk6 fk6Var;
        x40 x40Var = this.c1;
        if (i == 2) {
            obj.getClass();
            float floatValue = ((Float) obj).floatValue();
            rb3 rb3Var = (rb3) x40Var;
            if (rb3Var.K != floatValue) {
                rb3Var.K = floatValue;
                if (rb3Var.p()) {
                    rb3Var.t.a.setVolume(rb3Var.K);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            o00 o00Var = (o00) obj;
            o00Var.getClass();
            rb3 rb3Var2 = (rb3) x40Var;
            if (rb3Var2.u.equals(o00Var)) {
                return;
            }
            rb3Var2.u = o00Var;
            if (rb3Var2.Y) {
                return;
            }
            rb3Var2.v();
            return;
        }
        if (i == 6) {
            vb0 vb0Var = (vb0) obj;
            vb0Var.getClass();
            ((rb3) x40Var).A(vb0Var);
            return;
        }
        if (i == 12) {
            AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
            rb3 rb3Var3 = (rb3) x40Var;
            rb3Var3.W = audioDeviceInfo;
            k50 k50Var = rb3Var3.t;
            if (k50Var != null) {
                k50Var.a.setPreferredDevice(audioDeviceInfo);
                return;
            }
            return;
        }
        if (i == 16) {
            obj.getClass();
            this.p1 = ((Integer) obj).intValue();
            ho6 ho6Var = this.c0;
            if (ho6Var == null || Build.VERSION.SDK_INT < 35) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.p1));
            ho6Var.setParameters(bundle);
            return;
        }
        if (i == 9) {
            obj.getClass();
            rb3 rb3Var4 = (rb3) x40Var;
            rb3Var4.y = ((Boolean) obj).booleanValue();
            qb3 qb3Var = new qb3(rb3Var4.E() ? zh8.d : rb3Var4.x, -9223372036854775807L, -9223372036854775807L);
            if (rb3Var4.p()) {
                rb3Var4.v = qb3Var;
                return;
            } else {
                rb3Var4.w = qb3Var;
                return;
            }
        }
        if (i == 10) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            ((rb3) x40Var).z(intValue);
            if (Build.VERSION.SDK_INT < 35 || (fk6Var = this.d1) == null) {
                return;
            }
            fk6Var.d(intValue);
            return;
        }
        if (i != 19) {
            if (i != 20) {
                super.d(i, obj);
                return;
            } else {
                obj.getClass();
                ((rb3) x40Var).y((s10) obj);
                return;
            }
        }
        obj.getClass();
        int intValue2 = ((Integer) obj).intValue();
        rb3 rb3Var5 = (rb3) x40Var;
        if (intValue2 == 0 || intValue2 == -1) {
            intValue2 = -1;
        }
        if (rb3Var5.X != intValue2) {
            rb3Var5.X = intValue2;
            rb3Var5.v();
        }
    }

    @Override // fo6
    public final zh8 f() {
        return ((rb3) this.c1).x;
    }

    @Override // fo6
    public final long g() {
        if (this.n == 2) {
            M0();
        }
        return this.k1;
    }

    @Override // po6
    public final void g0(Exception exc) {
        rid.d("MediaCodecAudioRenderer", "Audio codec error", exc);
        nz6 nz6Var = this.b1;
        Handler handler = (Handler) nz6Var.b;
        if (handler != null) {
            handler.post(new j40(nz6Var, exc, (byte) 0));
        }
    }

    @Override // fo6
    public final boolean h() {
        boolean z = this.n1;
        this.n1 = false;
        return z;
    }

    @Override // po6
    public final void h0(long j, long j2, String str) {
        nz6 nz6Var = this.b1;
        Handler handler = (Handler) nz6Var.b;
        if (handler != null) {
            handler.post(new n40((Object) nz6Var, (Object) str, j, j2, (byte) 0));
        }
    }

    @Override // po6
    public final void i0(wl2 wl2Var) {
        nz6 nz6Var = this.b1;
        Handler handler = (Handler) nz6Var.b;
        if (handler != null) {
            handler.post(new x30(nz6Var, wl2Var, (byte) 3));
        }
    }

    @Override // po6
    public final void j0(String str) {
        nz6 nz6Var = this.b1;
        Handler handler = (Handler) nz6Var.b;
        if (handler != null) {
            handler.post(new x30(nz6Var, str, (byte) 2));
        }
    }

    @Override // po6
    public final eb3 k0(pk4 pk4Var) {
        np4 np4Var = (np4) pk4Var.c;
        np4Var.getClass();
        this.i1 = np4Var;
        eb3 k0 = super.k0(pk4Var);
        nz6 nz6Var = this.b1;
        Handler handler = (Handler) nz6Var.b;
        if (handler != null) {
            handler.post(new bu6(nz6Var, np4Var, k0, (byte) 13));
        }
        return k0;
    }

    @Override // vh0
    public final String l() {
        return "MediaCodecAudioRenderer";
    }

    @Override // po6
    public final void l0(np4 np4Var, MediaFormat mediaFormat) {
        int integer;
        np4 np4Var2 = this.j1;
        gq5 gq5Var = null;
        if (np4Var2 != null) {
            np4Var = np4Var2;
        } else if (this.c0 != null) {
            mediaFormat.getClass();
            String str = np4Var.t;
            int i = np4Var.N;
            int F = "audio/raw".equals(str) ? np4Var.Q : (Build.VERSION.SDK_INT < 24 || !mediaFormat.containsKey("pcm-encoding")) ? mediaFormat.containsKey("v-bits-per-sample") ? ifc.F(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN) : 2 : mediaFormat.getInteger("pcm-encoding");
            int integer2 = mediaFormat.getInteger("channel-count");
            int i2 = np4Var.O;
            if (i2 == -1 || i != integer2) {
                i2 = -1;
            }
            if (mediaFormat.containsKey("channel-mask") && (integer = mediaFormat.getInteger("channel-mask")) != 0 && Integer.bitCount(integer) == integer2) {
                i2 = integer;
            }
            mp4 mp4Var = new mp4();
            mp4Var.s = hi7.n("audio/raw");
            mp4Var.P = F;
            mp4Var.Q = np4Var.R;
            mp4Var.R = np4Var.S;
            mp4Var.l = np4Var.m;
            mp4Var.a = np4Var.a;
            mp4Var.b = np4Var.b;
            mp4Var.c = kq5.q(np4Var.c);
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
                kze.c(i, "Invalid initialCapacity: %s", i >= 0);
                int[] iArr = new int[i];
                int i4 = 0;
                int i5 = 0;
                while (i4 < i) {
                    int i6 = i5 + 1;
                    if (i6 > iArr.length) {
                        int length = iArr.length;
                        if (i6 < 0) {
                            c17.c("cannot store more than MAX_VALUE elements");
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
                gq5Var = i5 == 0 ? gq5.c : new gq5(iArr, i5);
            } else if (this.h1) {
                if (i3 == 3) {
                    gq5Var = qrc.a;
                } else if (i3 == 5) {
                    gq5Var = qrc.b;
                } else if (i3 == 6) {
                    gq5Var = qrc.c;
                } else if (i3 == 7) {
                    gq5Var = qrc.d;
                } else if (i3 != 8) {
                    gq5 gq5Var2 = qrc.a;
                } else {
                    gq5Var = qrc.e;
                }
            }
        }
        try {
            int i8 = Build.VERSION.SDK_INT;
            x40 x40Var = this.c1;
            if (i8 >= 29) {
                if (this.x0) {
                    id9 id9Var = this.d;
                    id9Var.getClass();
                    if (id9Var.a != 0) {
                        id9 id9Var2 = this.d;
                        id9Var2.getClass();
                        byte b = id9Var2.a;
                        rb3 rb3Var = (rb3) x40Var;
                        kze.p(i8 >= 29);
                        rb3Var.i = b;
                    }
                }
                rb3 rb3Var2 = (rb3) x40Var;
                kze.p(i8 >= 29);
                rb3Var2.i = (byte) 0;
            }
            nba nbaVar = new nba(np4Var);
            nbaVar.b = gq5Var;
            nbaVar.c = this.G;
            nbaVar.d = this.H;
            ((rb3) x40Var).c(nbaVar.h());
            G0(this.d0);
        } catch (s40 e) {
            throw e(e, e.a, false, 5001);
        }
    }

    @Override // po6
    public final void m0(long j) {
        ((rb3) this.c1).J = j;
    }

    @Override // vh0
    public final boolean n() {
        if (!this.K0) {
            return false;
        }
        rb3 rb3Var = (rb3) this.c1;
        if (rb3Var.p()) {
            return rb3Var.O && !rb3Var.n();
        }
        return true;
    }

    @Override // vh0
    public final boolean o() {
        if (((rb3) this.c1).n()) {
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

    @Override // po6
    public final void o0() {
        ((rb3) this.c1).G = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002c, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
    
        r0.n(r3.O0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
    
        throw r1;
     */
    @Override // po6, vh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q() {
        nz6 nz6Var = this.b1;
        this.m1 = true;
        this.i1 = null;
        this.r1 = -9223372036854775807L;
        this.o1 = false;
        try {
            ((rb3) this.c1).f();
        } finally {
            super.q();
        }
    }

    @Override // vh0
    public final void r(boolean z, boolean z2) {
        xa3 xa3Var = new xa3();
        this.O0 = xa3Var;
        nz6 nz6Var = this.b1;
        Handler handler = (Handler) nz6Var.b;
        byte b = 1;
        if (handler != null) {
            handler.post(new k40(nz6Var, xa3Var, b));
        }
        id9 id9Var = this.d;
        id9Var.getClass();
        boolean z3 = id9Var.b;
        x40 x40Var = this.c1;
        if (z3) {
            rb3 rb3Var = (rb3) x40Var;
            kze.p(rb3Var.S);
            if (!rb3Var.Y) {
                rb3Var.Y = true;
                rb3Var.v();
            }
        } else {
            rb3 rb3Var2 = (rb3) x40Var;
            if (rb3Var2.Y) {
                rb3Var2.Y = false;
                rb3Var2.v();
            }
        }
        ti8 ti8Var = this.f;
        ti8Var.getClass();
        rb3 rb3Var3 = (rb3) x40Var;
        rb3Var3.m = ti8Var;
        vjb vjbVar = this.h;
        vjbVar.getClass();
        ((m50) rb3Var3.r).f = vjbVar;
        rb3Var3.n = new tk3(this, (byte) 18);
    }

    @Override // po6
    public final boolean r0(long j, long j2, ho6 ho6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, np4 np4Var) {
        io6 io6Var;
        int i4;
        int i5;
        byteBuffer.getClass();
        this.r1 = -9223372036854775807L;
        if (this.j1 != null && (i2 & 2) != 0) {
            ho6Var.getClass();
            ho6Var.c(i);
            return true;
        }
        if (z) {
            if (ho6Var != null) {
                ho6Var.c(i);
            }
            this.O0.f += i3;
            ((rb3) this.c1).G = true;
            return true;
        }
        try {
            try {
                io6Var = this;
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception e2) {
                ou9.i(e2);
                return false;
            }
        } catch (t40 e3) {
            e = e3;
            io6Var = this;
        } catch (w40 e4) {
            e = e4;
            io6Var = this;
        }
        try {
            gg ggVar = new gg(io6Var, byteBuffer, j3, i3);
            if (ho6Var != null) {
                ho6Var.i(ggVar);
            } else {
                ggVar.run();
            }
            if (!io6Var.e1.get()) {
                io6Var.r1 = j3;
                return false;
            }
            if (ho6Var != null) {
                ho6Var.c(i);
            }
            io6Var.O0.e += i3;
            return true;
        } catch (t40 e5) {
            e = e5;
            t40 t40Var = e;
            np4 np4Var2 = io6Var.i1;
            if (io6Var.x0) {
                id9 id9Var = io6Var.d;
                id9Var.getClass();
                if (id9Var.a != 0) {
                    i5 = 5004;
                    throw io6Var.e(t40Var, np4Var2, t40Var.a, i5);
                }
            }
            i5 = 5001;
            throw io6Var.e(t40Var, np4Var2, t40Var.a, i5);
        } catch (w40 e6) {
            e = e6;
            w40 w40Var = e;
            if (io6Var.x0) {
                id9 id9Var2 = io6Var.d;
                id9Var2.getClass();
                if (id9Var2.a != 0) {
                    i4 = 5003;
                    throw io6Var.e(w40Var, np4Var, w40Var.b, i4);
                }
            }
            i4 = 5002;
            throw io6Var.e(w40Var, np4Var, w40Var.b, i4);
        }
    }

    @Override // po6, vh0
    public final void s(long j, boolean z, boolean z2) {
        super.s(j, z, z2);
        ((rb3) this.c1).f();
        this.k1 = j;
        this.r1 = -9223372036854775807L;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
        this.n1 = false;
        this.o1 = false;
        this.l1 = true;
    }

    @Override // vh0
    public final void t() {
        fk6 fk6Var;
        ((m50) ((rb3) this.c1).r).d();
        if (Build.VERSION.SDK_INT < 35 || (fk6Var = this.d1) == null) {
            return;
        }
        fk6Var.b();
    }

    @Override // po6
    public final void u0() {
        try {
            ((rb3) this.c1).t();
            long j = this.P0.h;
            if (j != -9223372036854775807L) {
                this.r1 = j;
            }
        } catch (w40 e) {
            throw e(e, e.c, e.b, this.x0 ? 5003 : 5002);
        }
    }

    @Override // vh0
    public final void v() {
        x40 x40Var = this.c1;
        this.n1 = false;
        this.o1 = false;
        this.r1 = -9223372036854775807L;
        try {
            try {
                this.x0 = false;
                v0();
                t0();
            } finally {
                ht2.C(this.X, null);
                this.X = null;
            }
        } finally {
            if (this.m1) {
                this.m1 = false;
                ((rb3) x40Var).w();
            }
        }
    }

    @Override // vh0
    public final void w() {
        ((rb3) this.c1).r();
        this.q1 = true;
    }

    @Override // vh0
    public final void x() {
        M0();
        this.q1 = false;
        ((rb3) this.c1).q();
        this.o1 = false;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    @Override // vh0
    public final fo6 k() {
        return this;
    }
}
