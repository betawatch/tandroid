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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class jo6 extends po6 implements go6 {
    public final Context d1;
    public final xy6 e1;
    public final u50 f1;
    public final dk6 g1;
    public final AtomicBoolean h1;
    public int i1;
    public boolean j1;
    public boolean k1;
    public wo4 l1;
    public wo4 m1;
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
    public jo6(Context context, ho6 ho6Var, Handler handler, g64 g64Var, u50 u50Var) {
        super(context.getApplicationContext(), 1, ho6Var);
        dk6 dk6Var = Build.VERSION.SDK_INT >= 35 ? new dk6() : null;
        this.d1 = context.getApplicationContext();
        this.f1 = u50Var;
        this.g1 = dk6Var;
        this.s1 = -1000;
        this.e1 = new xy6(handler, g64Var);
        this.h1 = new AtomicBoolean();
        this.u1 = -9223372036854775807L;
        this.v1 = -9223372036854775807L;
        this.w1 = false;
    }

    public static da9 L0(wo4 wo4Var, boolean z, u50 u50Var) {
        if (wo4Var.t == null) {
            sn4 sn4Var = xp5.b;
            return da9.e;
        }
        if (((y93) u50Var).j(wo4Var) != 0) {
            List e = vo6.e("audio/raw", false, false);
            mo6 mo6Var = e.isEmpty() ? null : (mo6) e.get(0);
            if (mo6Var != null) {
                return xp5.u(mo6Var);
            }
        }
        return vo6.g(wo4Var, z, false);
    }

    @Override // po6
    public final boolean E0(wo4 wo4Var) {
        kb9 kb9Var = this.d;
        kb9Var.getClass();
        if (kb9Var.a != 0) {
            int J0 = J0(wo4Var);
            if ((J0 & 512) != 0) {
                kb9 kb9Var2 = this.d;
                kb9Var2.getClass();
                if (kb9Var2.a == 2 || (J0 & 1024) != 0 || (wo4Var.R == 0 && wo4Var.S == 0)) {
                    return true;
                }
            }
        }
        return ((y93) this.f1).j(wo4Var) != 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        if ((r4.isEmpty() ? null : (mo6) r4.get(0)) != null) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0078  */
    @Override // po6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int F0(wo4 wo4Var) {
        int i;
        boolean z;
        boolean z2 = true;
        int b = s98.b(1, 0, 0, 0);
        if (!ch7.i(wo4Var.t)) {
            return s98.b(0, 0, 0, 0);
        }
        int i2 = wo4Var.X;
        boolean z3 = i2 != 0;
        boolean z4 = i2 == 0 || i2 == 2;
        int i3 = 8;
        u50 u50Var = this.f1;
        if (z4) {
            if (z3) {
                List e = vo6.e("audio/raw", false, false);
            }
            i = J0(wo4Var);
            if (((y93) u50Var).j(wo4Var) != 0) {
                return s98.b(4, 8, 32, i);
            }
            if ("audio/raw".equals(wo4Var.t) || ((y93) u50Var).j(wo4Var) != 0) {
                if (((y93) u50Var).j(ojf.I(2, wo4Var.N, wo4Var.P)) != 0) {
                    da9 L0 = L0(wo4Var, false, u50Var);
                    if (!L0.isEmpty()) {
                        if (!z4) {
                            return s98.b(2, 0, 0, 0);
                        }
                        mo6 mo6Var = (mo6) L0.get(0);
                        Context context = this.d1;
                        boolean e2 = mo6Var.e(context, wo4Var);
                        if (!e2) {
                            for (int i4 = 1; i4 < L0.d; i4++) {
                                mo6 mo6Var2 = (mo6) L0.get(i4);
                                if (mo6Var2.e(context, wo4Var)) {
                                    z = false;
                                    mo6Var = mo6Var2;
                                    break;
                                }
                            }
                        }
                        z = true;
                        z2 = e2;
                        int i5 = z2 ? 4 : 3;
                        if (z2 && mo6Var.f(wo4Var)) {
                            i3 = 16;
                        }
                        return i5 | i3 | 32 | (mo6Var.g ? 64 : 0) | (z ? 128 : 0) | i;
                    }
                }
            }
            return b;
        }
        i = 0;
        if ("audio/raw".equals(wo4Var.t)) {
        }
        if (((y93) u50Var).j(ojf.I(2, wo4Var.N, wo4Var.P)) != 0) {
        }
        return b;
    }

    public final int J0(wo4 wo4Var) {
        g20 a;
        y93 y93Var = (y93) this.f1;
        if (y93Var.a0) {
            a = g20.d;
        } else {
            k20 b = ((j60) y93Var.r).b(y93Var.i(wo4Var));
            f20 f20Var = new f20();
            f20Var.a = b.a;
            f20Var.b = b.b;
            f20Var.c = b.c;
            a = f20Var.a();
        }
        if (!a.a) {
            return 0;
        }
        int i = a.b ? 1536 : 512;
        return a.c ? i | 2048 : i;
    }

    public final int K0(mo6 mo6Var, wo4 wo4Var) {
        if ("OMX.google.raw.decoder".equals(mo6Var.a) && Build.VERSION.SDK_INT == 23 && !ojf.T(this.d1)) {
            return -1;
        }
        return wo4Var.u;
    }

    @Override // po6
    public h93 M(mo6 mo6Var, wo4 wo4Var, wo4 wo4Var2, boolean z) {
        h93 b = mo6Var.b(wo4Var, wo4Var2);
        int i = b.e;
        if (this.a0 == null && E0(wo4Var2)) {
            i |= 32768;
        }
        if (K0(mo6Var, wo4Var2) > this.i1) {
            i |= 64;
        }
        int i2 = i;
        return new h93(mo6Var.a, wo4Var, wo4Var2, i2 != 0 ? (byte) 0 : b.d, i2);
    }

    public final void M0() {
        l();
        long h = ((y93) this.f1).h();
        if (h != Long.MIN_VALUE) {
            if (!this.o1) {
                h = Math.max(this.n1, h);
            }
            this.n1 = h;
            this.o1 = false;
        }
    }

    @Override // po6
    public final ArrayList W(wo4 wo4Var, boolean z) {
        da9 L0 = L0(wo4Var, z, this.f1);
        HashMap hashMap = vo6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new l01(new qo6(this.d1, wo4Var, (byte) 0), (byte) 7));
        return arrayList;
    }

    @Override // po6
    public final long X(long j, long j2, boolean z) {
        y93 y93Var = (y93) this.f1;
        boolean z2 = y93Var.n() && this.u1 != -9223372036854775807L;
        if (this.t1) {
            long g = y93Var.g();
            if (this.r1 && z2 && g != -9223372036854775807L) {
                return Math.max(10000L, (long) ((Math.min(g, this.u1 - j) / (g() != null ? g().a : 1.0f)) / 2.0f));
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
    @Override // po6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final sq Z(mo6 mo6Var, wo4 wo4Var, MediaCrypto mediaCrypto, float f) {
        boolean z;
        String str;
        int i;
        wo4[] wo4VarArr = this.s;
        wo4VarArr.getClass();
        int K0 = K0(mo6Var, wo4Var);
        String str2 = mo6Var.a;
        int i2 = 0;
        if (wo4VarArr.length != 1) {
            for (wo4 wo4Var2 : wo4VarArr) {
                if (mo6Var.b(wo4Var, wo4Var2).d != 0) {
                    K0 = Math.max(K0, K0(mo6Var, wo4Var2));
                }
            }
        }
        this.i1 = K0;
        HashSet hashSet = qu6.a;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 24 && "OMX.SEC.aac.dec".equals(str2) && "samsung".equals(Build.MANUFACTURER)) {
            String str3 = Build.DEVICE;
            if (str3.startsWith("zeroflte") || str3.startsWith("herolte") || str3.startsWith("heroqlte")) {
                z = true;
                this.j1 = z;
                this.k1 = !str2.equals("OMX.google.opus.decoder") || str2.equals("c2.android.opus.decoder") || str2.equals("OMX.google.vorbis.decoder") || str2.equals("c2.android.vorbis.decoder");
                String str4 = mo6Var.c;
                int i4 = this.i1;
                MediaFormat mediaFormat = new MediaFormat();
                mediaFormat.setString("mime", str4);
                int i5 = wo4Var.N;
                str = wo4Var.t;
                mediaFormat.setInteger("channel-count", i5);
                int i6 = wo4Var.P;
                mediaFormat.setInteger("sample-rate", i6);
                re.B(mediaFormat, wo4Var.w);
                re.s(mediaFormat, "max-input-size", i4);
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
                    Pair c = dk2.c(wo4Var);
                    if (c != null) {
                        re.s(mediaFormat, "profile", ((Integer) c.first).intValue());
                        re.s(mediaFormat, "level", ((Integer) c.second).intValue());
                    }
                    if (i3 <= 28) {
                        mediaFormat.setInteger("ac4-is-sync", 1);
                    }
                }
                u50 u50Var = this.f1;
                if (i3 >= 24) {
                    if (((y93) u50Var).j(ojf.I(4, wo4Var.N, i6)) == 2) {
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
                    o20 o20Var = ((y93) u50Var).r;
                    k10 k10Var = o20Var instanceof j60 ? ((j60) o20Var).g : null;
                    int i7 = 12;
                    if (k10Var == null) {
                        dog.g("MediaCodecAudioRenderer", "AudioCapabilities from the AudioSink are null, using default stereo output layout.");
                        mediaFormat.setInteger("channel-mask", 12);
                        mediaFormat.setInteger("max-output-channel-count", 2);
                    } else {
                        jq5 jq5Var = xm5.a;
                        xp5 xp5Var = k10Var.d;
                        int size = xp5Var.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 >= size) {
                                i = 0;
                                break;
                            }
                            Object obj = xp5Var.get(i8);
                            i8++;
                            Integer num = (Integer) obj;
                            i = num.intValue();
                            if (xm5.a.contains(num)) {
                                break;
                            }
                        }
                        if (i != 0) {
                            i7 = i;
                        } else {
                            xp5 xp5Var2 = k10Var.c;
                            int size2 = xp5Var2.size();
                            int i9 = 0;
                            while (true) {
                                if (i9 >= size2) {
                                    break;
                                }
                                Object obj2 = xp5Var2.get(i9);
                                i9++;
                                Integer num2 = (Integer) obj2;
                                int intValue = num2.intValue();
                                if (xm5.a.contains(num2)) {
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
                this.m1 = ("audio/raw".equals(mo6Var.b) || "audio/raw".equals(str)) ? null : wo4Var;
                return new sq(mo6Var, mediaFormat, wo4Var, null, mediaCrypto, this.g1);
            }
        }
        z = false;
        this.j1 = z;
        this.k1 = !str2.equals("OMX.google.opus.decoder") || str2.equals("c2.android.opus.decoder") || str2.equals("OMX.google.vorbis.decoder") || str2.equals("c2.android.vorbis.decoder");
        String str42 = mo6Var.c;
        int i42 = this.i1;
        MediaFormat mediaFormat2 = new MediaFormat();
        mediaFormat2.setString("mime", str42);
        int i52 = wo4Var.N;
        str = wo4Var.t;
        mediaFormat2.setInteger("channel-count", i52);
        int i62 = wo4Var.P;
        mediaFormat2.setInteger("sample-rate", i62);
        re.B(mediaFormat2, wo4Var.w);
        re.s(mediaFormat2, "max-input-size", i42);
        mediaFormat2.setInteger("priority", 0);
        if (f != -1.0f) {
        }
        if ("audio/ac4".equals(str)) {
        }
        u50 u50Var2 = this.f1;
        if (i3 >= 24) {
        }
        if (i3 >= 32) {
        }
        if (i3 >= 35) {
        }
        if (Objects.equals(str, "audio/iamf")) {
        }
        K(mediaFormat2);
        this.m1 = ("audio/raw".equals(mo6Var.b) || "audio/raw".equals(str)) ? null : wo4Var;
        return new sq(mo6Var, mediaFormat2, wo4Var, null, mediaCrypto, this.g1);
    }

    @Override // po6
    public final void a0(d93 d93Var) {
        wo4 wo4Var;
        bh2 bh2Var;
        if (Build.VERSION.SDK_INT < 29 || (wo4Var = d93Var.a) == null || !Objects.equals(wo4Var.t, "audio/opus") || !this.A0) {
            return;
        }
        ByteBuffer byteBuffer = d93Var.f;
        byteBuffer.getClass();
        wo4 wo4Var2 = d93Var.a;
        wo4Var2.getClass();
        int i = wo4Var2.R;
        if (byteBuffer.remaining() == 8) {
            int i2 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
            y93 y93Var = (y93) this.f1;
            h60 h60Var = y93Var.t;
            if (h60Var == null || !h60Var.c() || (bh2Var = y93Var.p) == null || !((n20) bh2Var.e).k) {
                return;
            }
            y93Var.t.d(i, i2);
        }
    }

    @Override // po6, ni0, bj8
    public final void c(int i, Object obj) {
        dk6 dk6Var;
        u50 u50Var = this.f1;
        if (i == 2) {
            obj.getClass();
            float floatValue = ((Float) obj).floatValue();
            y93 y93Var = (y93) u50Var;
            if (y93Var.K != floatValue) {
                y93Var.K = floatValue;
                if (y93Var.p()) {
                    y93Var.t.a.setVolume(y93Var.K);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            h10 h10Var = (h10) obj;
            h10Var.getClass();
            y93 y93Var2 = (y93) u50Var;
            if (y93Var2.u.equals(h10Var)) {
                return;
            }
            y93Var2.u = h10Var;
            if (y93Var2.Y) {
                return;
            }
            y93Var2.v();
            return;
        }
        if (i == 6) {
            rc0 rc0Var = (rc0) obj;
            rc0Var.getClass();
            ((y93) u50Var).A(rc0Var);
            return;
        }
        if (i == 12) {
            AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
            y93 y93Var3 = (y93) u50Var;
            y93Var3.W = audioDeviceInfo;
            h60 h60Var = y93Var3.t;
            if (h60Var != null) {
                h60Var.a.setPreferredDevice(audioDeviceInfo);
                return;
            }
            return;
        }
        if (i == 16) {
            obj.getClass();
            this.s1 = ((Integer) obj).intValue();
            io6 io6Var = this.f0;
            if (io6Var == null || Build.VERSION.SDK_INT < 35) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.s1));
            io6Var.setParameters(bundle);
            return;
        }
        if (i == 9) {
            obj.getClass();
            y93 y93Var4 = (y93) u50Var;
            y93Var4.y = ((Boolean) obj).booleanValue();
            x93 x93Var = new x93(y93Var4.E() ? di8.d : y93Var4.x, -9223372036854775807L, -9223372036854775807L);
            if (y93Var4.p()) {
                y93Var4.v = x93Var;
                return;
            } else {
                y93Var4.w = x93Var;
                return;
            }
        }
        if (i == 10) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            ((y93) u50Var).z(intValue);
            if (Build.VERSION.SDK_INT < 35 || (dk6Var = this.g1) == null) {
                return;
            }
            dk6Var.d(intValue);
            return;
        }
        if (i != 19) {
            if (i != 20) {
                super.c(i, obj);
                return;
            } else {
                obj.getClass();
                ((y93) u50Var).y((o20) obj);
                return;
            }
        }
        obj.getClass();
        int intValue2 = ((Integer) obj).intValue();
        y93 y93Var5 = (y93) u50Var;
        if (intValue2 == 0 || intValue2 == -1) {
            intValue2 = -1;
        }
        if (y93Var5.X != intValue2) {
            y93Var5.X = intValue2;
            y93Var5.v();
        }
    }

    @Override // go6
    public final void e(di8 di8Var) {
        ((y93) this.f1).C(di8Var);
    }

    @Override // go6
    public final di8 g() {
        return ((y93) this.f1).x;
    }

    @Override // po6
    public final void g0(Exception exc) {
        dog.e("MediaCodecAudioRenderer", "Audio codec error", exc);
        xy6 xy6Var = this.e1;
        Handler handler = (Handler) xy6Var.b;
        if (handler != null) {
            handler.post(new f50(xy6Var, exc, (byte) 0));
        }
    }

    @Override // po6
    public final void h0(long j, long j2, String str) {
        xy6 xy6Var = this.e1;
        Handler handler = (Handler) xy6Var.b;
        if (handler != null) {
            handler.post(new j50((Object) xy6Var, (Object) str, j, j2, (byte) 0));
        }
    }

    @Override // po6
    public final void i0(bk2 bk2Var) {
        xy6 xy6Var = this.e1;
        Handler handler = (Handler) xy6Var.b;
        if (handler != null) {
            handler.post(new d20(xy6Var, bk2Var, (byte) 4));
        }
    }

    @Override // ni0
    public final String j() {
        return "MediaCodecAudioRenderer";
    }

    @Override // po6
    public final void j0(String str) {
        xy6 xy6Var = this.e1;
        Handler handler = (Handler) xy6Var.b;
        if (handler != null) {
            handler.post(new d20(xy6Var, str, (byte) 3));
        }
    }

    @Override // po6
    public final h93 k0(nf3 nf3Var) {
        wo4 wo4Var = (wo4) nf3Var.c;
        wo4Var.getClass();
        this.l1 = wo4Var;
        h93 k0 = super.k0(nf3Var);
        xy6 xy6Var = this.e1;
        Handler handler = (Handler) xy6Var.b;
        if (handler != null) {
            handler.post(new ar6((Object) xy6Var, (Object) wo4Var, (Object) k0, (byte) 13));
        }
        return k0;
    }

    @Override // ni0
    public final boolean l() {
        if (!this.N0) {
            return false;
        }
        y93 y93Var = (y93) this.f1;
        if (y93Var.p()) {
            return y93Var.O && !y93Var.n();
        }
        return true;
    }

    @Override // po6
    public final void l0(wo4 wo4Var, MediaFormat mediaFormat) {
        int integer;
        wo4 wo4Var2 = this.m1;
        up5 up5Var = null;
        if (wo4Var2 != null) {
            wo4Var = wo4Var2;
        } else if (this.f0 != null) {
            mediaFormat.getClass();
            String str = wo4Var.t;
            int i = wo4Var.N;
            int H = "audio/raw".equals(str) ? wo4Var.Q : (Build.VERSION.SDK_INT < 24 || !mediaFormat.containsKey("pcm-encoding")) ? mediaFormat.containsKey("v-bits-per-sample") ? ojf.H(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN) : 2 : mediaFormat.getInteger("pcm-encoding");
            int integer2 = mediaFormat.getInteger("channel-count");
            int i2 = wo4Var.O;
            if (i2 == -1 || i != integer2) {
                i2 = -1;
            }
            if (mediaFormat.containsKey("channel-mask") && (integer = mediaFormat.getInteger("channel-mask")) != 0 && Integer.bitCount(integer) == integer2) {
                i2 = integer;
            }
            vo4 vo4Var = new vo4();
            vo4Var.s = ch7.n("audio/raw");
            vo4Var.P = H;
            vo4Var.Q = wo4Var.R;
            vo4Var.R = wo4Var.S;
            vo4Var.l = wo4Var.m;
            vo4Var.a = wo4Var.a;
            vo4Var.b = wo4Var.b;
            vo4Var.c = xp5.q(wo4Var.c);
            vo4Var.d = wo4Var.d;
            vo4Var.e = wo4Var.e;
            vo4Var.f = wo4Var.f;
            vo4Var.M = integer2;
            vo4Var.N = i2;
            vo4Var.O = mediaFormat.getInteger("sample-rate");
            wo4Var = new wo4(vo4Var);
            boolean z = this.j1;
            int i3 = wo4Var.N;
            if (z && i3 == 6 && i < 6) {
                d7i.c(i, "Invalid initialCapacity: %s", i >= 0);
                int[] iArr = new int[i];
                int i4 = 0;
                int i5 = 0;
                while (i4 < i) {
                    int i6 = i5 + 1;
                    if (i6 > iArr.length) {
                        int length = iArr.length;
                        if (i6 < 0) {
                            ig7.j("cannot store more than MAX_VALUE elements");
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
                up5Var = i5 == 0 ? up5.c : new up5(iArr, i5);
            } else if (this.k1) {
                if (i3 == 3) {
                    up5Var = nxf.a;
                } else if (i3 == 5) {
                    up5Var = nxf.b;
                } else if (i3 == 6) {
                    up5Var = nxf.c;
                } else if (i3 == 7) {
                    up5Var = nxf.d;
                } else if (i3 != 8) {
                    up5 up5Var2 = nxf.a;
                } else {
                    up5Var = nxf.e;
                }
            }
        }
        try {
            int i8 = Build.VERSION.SDK_INT;
            u50 u50Var = this.f1;
            if (i8 >= 29) {
                if (this.A0) {
                    kb9 kb9Var = this.d;
                    kb9Var.getClass();
                    if (kb9Var.a != 0) {
                        kb9 kb9Var2 = this.d;
                        kb9Var2.getClass();
                        byte b = kb9Var2.a;
                        y93 y93Var = (y93) u50Var;
                        d7i.q(i8 >= 29);
                        y93Var.i = b;
                    }
                }
                y93 y93Var2 = (y93) u50Var;
                d7i.q(i8 >= 29);
                y93Var2.i = (byte) 0;
            }
            f8a f8aVar = new f8a(wo4Var);
            f8aVar.b = up5Var;
            f8aVar.c = this.J;
            f8aVar.d = this.K;
            ((y93) u50Var).c(f8aVar.k());
            G0(this.g0);
        } catch (p50 e) {
            throw d(e, e.a, false, 5001);
        }
    }

    @Override // ni0
    public final boolean m() {
        if (((y93) this.f1).n()) {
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

    @Override // po6
    public final void m0(long j) {
        ((y93) this.f1).J = j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002c, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
    
        r0.w(r3.R0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
    
        throw r1;
     */
    @Override // po6, ni0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o() {
        xy6 xy6Var = this.e1;
        this.p1 = true;
        this.l1 = null;
        this.u1 = -9223372036854775807L;
        this.r1 = false;
        try {
            ((y93) this.f1).f();
        } finally {
            super.o();
        }
    }

    @Override // po6
    public final void o0() {
        ((y93) this.f1).G = true;
    }

    @Override // ni0
    public final void p(boolean z, boolean z2) {
        a93 a93Var = new a93();
        this.R0 = a93Var;
        xy6 xy6Var = this.e1;
        Handler handler = (Handler) xy6Var.b;
        byte b = 1;
        if (handler != null) {
            handler.post(new g50(xy6Var, a93Var, b));
        }
        kb9 kb9Var = this.d;
        kb9Var.getClass();
        boolean z3 = kb9Var.b;
        u50 u50Var = this.f1;
        if (z3) {
            y93 y93Var = (y93) u50Var;
            d7i.q(y93Var.S);
            if (!y93Var.Y) {
                y93Var.Y = true;
                y93Var.v();
            }
        } else {
            y93 y93Var2 = (y93) u50Var;
            if (y93Var2.Y) {
                y93Var2.Y = false;
                y93Var2.v();
            }
        }
        yi8 yi8Var = this.f;
        yi8Var.getClass();
        y93 y93Var3 = (y93) u50Var;
        y93Var3.m = yi8Var;
        peb pebVar = this.h;
        pebVar.getClass();
        ((j60) y93Var3.r).f = pebVar;
        y93Var3.n = new o53((Object) this, (byte) 29);
    }

    @Override // po6, ni0
    public final void q(long j, boolean z, boolean z2) {
        super.q(j, z, z2);
        ((y93) this.f1).f();
        this.n1 = j;
        this.u1 = -9223372036854775807L;
        this.v1 = -9223372036854775807L;
        this.w1 = false;
        this.q1 = false;
        this.r1 = false;
        this.o1 = true;
    }

    @Override // go6
    public final long r() {
        if (this.n == 2) {
            M0();
        }
        return this.n1;
    }

    @Override // po6
    public final boolean r0(long j, long j2, io6 io6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, wo4 wo4Var) {
        jo6 jo6Var;
        int i4;
        int i5;
        byteBuffer.getClass();
        this.u1 = -9223372036854775807L;
        if (this.m1 != null && (i2 & 2) != 0) {
            io6Var.getClass();
            io6Var.e(i);
            return true;
        }
        if (z) {
            if (io6Var != null) {
                io6Var.e(i);
            }
            this.R0.f += i3;
            ((y93) this.f1).G = true;
            return true;
        }
        try {
            try {
                jo6Var = this;
                try {
                    bh bhVar = new bh(jo6Var, byteBuffer, j3, i3);
                    if (io6Var != null) {
                        io6Var.k(bhVar);
                    } else {
                        bhVar.run();
                    }
                    if (!jo6Var.h1.get()) {
                        jo6Var.u1 = j3;
                        return false;
                    }
                    if (io6Var != null) {
                        io6Var.e(i);
                    }
                    jo6Var.R0.e += i3;
                    return true;
                } catch (q50 e) {
                    e = e;
                    q50 q50Var = e;
                    wo4 wo4Var2 = jo6Var.l1;
                    if (jo6Var.A0) {
                        kb9 kb9Var = jo6Var.d;
                        kb9Var.getClass();
                        if (kb9Var.a != 0) {
                            i5 = 5004;
                            throw jo6Var.d(q50Var, wo4Var2, q50Var.a, i5);
                        }
                    }
                    i5 = 5001;
                    throw jo6Var.d(q50Var, wo4Var2, q50Var.a, i5);
                } catch (t50 e2) {
                    e = e2;
                    t50 t50Var = e;
                    if (jo6Var.A0) {
                        kb9 kb9Var2 = jo6Var.d;
                        kb9Var2.getClass();
                        if (kb9Var2.a != 0) {
                            i4 = 5003;
                            throw jo6Var.d(t50Var, wo4Var, t50Var.b, i4);
                        }
                    }
                    i4 = 5002;
                    throw jo6Var.d(t50Var, wo4Var, t50Var.b, i4);
                }
            } catch (RuntimeException e3) {
                throw e3;
            } catch (Exception e4) {
                d7a.q(e4);
                return false;
            }
        } catch (q50 e5) {
            e = e5;
            jo6Var = this;
        } catch (t50 e6) {
            e = e6;
            jo6Var = this;
        }
    }

    @Override // ni0
    public final void s() {
        dk6 dk6Var;
        ((j60) ((y93) this.f1).r).d();
        if (Build.VERSION.SDK_INT < 35 || (dk6Var = this.g1) == null) {
            return;
        }
        dk6Var.b();
    }

    @Override // go6
    public final boolean t() {
        boolean z = this.q1;
        this.q1 = false;
        return z;
    }

    @Override // po6
    public final void u0() {
        try {
            ((y93) this.f1).t();
            long j = this.S0.h;
            if (j != -9223372036854775807L) {
                this.u1 = j;
            }
        } catch (t50 e) {
            throw d(e, e.c, e.b, this.A0 ? 5003 : 5002);
        }
    }

    @Override // ni0
    public final void v() {
        u50 u50Var = this.f1;
        this.q1 = false;
        this.r1 = false;
        this.u1 = -9223372036854775807L;
        try {
            try {
                this.A0 = false;
                v0();
                t0();
            } finally {
                sr2.D(this.a0, null);
                this.a0 = null;
            }
        } finally {
            if (this.p1) {
                this.p1 = false;
                ((y93) u50Var).w();
            }
        }
    }

    @Override // ni0
    public final void w() {
        ((y93) this.f1).r();
        this.t1 = true;
    }

    @Override // ni0
    public final void x() {
        M0();
        this.t1 = false;
        ((y93) this.f1).q();
        this.r1 = false;
        this.v1 = -9223372036854775807L;
        this.w1 = false;
    }

    @Override // ni0
    public final go6 i() {
        return this;
    }
}
