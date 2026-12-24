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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class l07 extends r07 implements i07 {
    public final Context d1;
    public final ab7 e1;
    public final r60 f1;
    public final sv6 g1;
    public final AtomicBoolean h1;
    public int i1;
    public boolean j1;
    public boolean k1;
    public ix4 l1;
    public ix4 m1;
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
    public l07(Context context, j07 j07Var, Handler handler, ud4 ud4Var, r60 r60Var) {
        super(context.getApplicationContext(), 1, j07Var);
        sv6 sv6Var = Build.VERSION.SDK_INT >= 35 ? new sv6() : null;
        this.d1 = context.getApplicationContext();
        this.f1 = r60Var;
        this.g1 = sv6Var;
        this.s1 = -1000;
        this.e1 = new ab7(handler, ud4Var);
        this.h1 = new AtomicBoolean();
        this.u1 = -9223372036854775807L;
        this.v1 = -9223372036854775807L;
        this.w1 = false;
    }

    public static zq9 L0(ix4 ix4Var, boolean z, r60 r60Var) {
        if (ix4Var.t == null) {
            bw4 bw4Var = b16.b;
            return zq9.e;
        }
        if (((wf3) r60Var).j(ix4Var) != 0) {
            List e = x07.e("audio/raw", false, false);
            o07 o07Var = e.isEmpty() ? null : (o07) e.get(0);
            if (o07Var != null) {
                return b16.u(o07Var);
            }
        }
        return x07.g(ix4Var, z, false);
    }

    @Override // r07
    public final boolean E0(ix4 ix4Var) {
        gs9 gs9Var = this.d;
        gs9Var.getClass();
        if (gs9Var.a != 0) {
            int J0 = J0(ix4Var);
            if ((J0 & 512) != 0) {
                gs9 gs9Var2 = this.d;
                gs9Var2.getClass();
                if (gs9Var2.a == 2 || (J0 & 1024) != 0 || (ix4Var.R == 0 && ix4Var.S == 0)) {
                    return true;
                }
            }
        }
        return ((wf3) this.f1).j(ix4Var) != 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        if ((r4.isEmpty() ? null : (o07) r4.get(0)) != null) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0078  */
    @Override // r07
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int F0(ix4 ix4Var) {
        int i;
        boolean z;
        boolean z2 = true;
        int b = dg9.b(1, 0, 0, 0);
        if (!zt7.i(ix4Var.t)) {
            return dg9.b(0, 0, 0, 0);
        }
        int i2 = ix4Var.X;
        boolean z3 = i2 != 0;
        boolean z4 = i2 == 0 || i2 == 2;
        int i3 = 8;
        r60 r60Var = this.f1;
        if (z4) {
            if (z3) {
                List e = x07.e("audio/raw", false, false);
            }
            i = J0(ix4Var);
            if (((wf3) r60Var).j(ix4Var) != 0) {
                return dg9.b(4, 8, 32, i);
            }
            if ("audio/raw".equals(ix4Var.t) || ((wf3) r60Var).j(ix4Var) != 0) {
                if (((wf3) r60Var).j(ayc.I(2, ix4Var.N, ix4Var.P)) != 0) {
                    zq9 L0 = L0(ix4Var, false, r60Var);
                    if (!L0.isEmpty()) {
                        if (!z4) {
                            return dg9.b(2, 0, 0, 0);
                        }
                        o07 o07Var = (o07) L0.get(0);
                        Context context = this.d1;
                        boolean e2 = o07Var.e(context, ix4Var);
                        if (!e2) {
                            for (int i4 = 1; i4 < L0.d; i4++) {
                                o07 o07Var2 = (o07) L0.get(i4);
                                if (o07Var2.e(context, ix4Var)) {
                                    z = false;
                                    o07Var = o07Var2;
                                    break;
                                }
                            }
                        }
                        z = true;
                        z2 = e2;
                        int i5 = z2 ? 4 : 3;
                        if (z2 && o07Var.f(ix4Var)) {
                            i3 = 16;
                        }
                        return i5 | i3 | 32 | (o07Var.g ? 64 : 0) | (z ? 128 : 0) | i;
                    }
                }
            }
            return b;
        }
        i = 0;
        if ("audio/raw".equals(ix4Var.t)) {
        }
        if (((wf3) r60Var).j(ayc.I(2, ix4Var.N, ix4Var.P)) != 0) {
        }
        return b;
    }

    public final int J0(ix4 ix4Var) {
        d30 a;
        wf3 wf3Var = (wf3) this.f1;
        if (wf3Var.a0) {
            a = d30.d;
        } else {
            h30 b = ((g70) wf3Var.r).b(wf3Var.i(ix4Var));
            c30 c30Var = new c30();
            c30Var.a = b.a;
            c30Var.b = b.b;
            c30Var.c = b.c;
            a = c30Var.a();
        }
        if (!a.a) {
            return 0;
        }
        int i = a.b ? 1536 : 512;
        return a.c ? i | 2048 : i;
    }

    public final int K0(o07 o07Var, ix4 ix4Var) {
        if ("OMX.google.raw.decoder".equals(o07Var.a) && Build.VERSION.SDK_INT == 23 && !ayc.T(this.d1)) {
            return -1;
        }
        return ix4Var.u;
    }

    @Override // r07
    public ff3 M(o07 o07Var, ix4 ix4Var, ix4 ix4Var2, boolean z) {
        ff3 b = o07Var.b(ix4Var, ix4Var2);
        int i = b.e;
        if (this.a0 == null && E0(ix4Var2)) {
            i |= 32768;
        }
        if (K0(o07Var, ix4Var2) > this.i1) {
            i |= 64;
        }
        int i2 = i;
        return new ff3(o07Var.a, ix4Var, ix4Var2, i2 != 0 ? (byte) 0 : b.d, i2);
    }

    public final void M0() {
        l();
        long h = ((wf3) this.f1).h();
        if (h != Long.MIN_VALUE) {
            if (!this.o1) {
                h = Math.max(this.n1, h);
            }
            this.n1 = h;
            this.o1 = false;
        }
    }

    @Override // r07
    public final ArrayList W(ix4 ix4Var, boolean z) {
        zq9 L0 = L0(ix4Var, z, this.f1);
        HashMap hashMap = x07.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new i21(new s07(this.d1, ix4Var, (byte) 0), (byte) 6));
        return arrayList;
    }

    @Override // r07
    public final long X(long j, long j2, boolean z) {
        wf3 wf3Var = (wf3) this.f1;
        boolean z2 = wf3Var.n() && this.u1 != -9223372036854775807L;
        if (this.t1) {
            long g = wf3Var.g();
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
    @Override // r07
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fr Z(o07 o07Var, ix4 ix4Var, MediaCrypto mediaCrypto, float f) {
        boolean z;
        String str;
        int i;
        ix4[] ix4VarArr = this.s;
        ix4VarArr.getClass();
        int K0 = K0(o07Var, ix4Var);
        String str2 = o07Var.a;
        int i2 = 0;
        if (ix4VarArr.length != 1) {
            for (ix4 ix4Var2 : ix4VarArr) {
                if (o07Var.b(ix4Var, ix4Var2).d != 0) {
                    K0 = Math.max(K0, K0(o07Var, ix4Var2));
                }
            }
        }
        this.i1 = K0;
        HashSet hashSet = t67.a;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 24 && "OMX.SEC.aac.dec".equals(str2) && "samsung".equals(Build.MANUFACTURER)) {
            String str3 = Build.DEVICE;
            if (str3.startsWith("zeroflte") || str3.startsWith("herolte") || str3.startsWith("heroqlte")) {
                z = true;
                this.j1 = z;
                this.k1 = !str2.equals("OMX.google.opus.decoder") || str2.equals("c2.android.opus.decoder") || str2.equals("OMX.google.vorbis.decoder") || str2.equals("c2.android.vorbis.decoder");
                String str4 = o07Var.c;
                int i4 = this.i1;
                MediaFormat mediaFormat = new MediaFormat();
                mediaFormat.setString("mime", str4);
                int i5 = ix4Var.N;
                str = ix4Var.t;
                mediaFormat.setInteger("channel-count", i5);
                int i6 = ix4Var.P;
                mediaFormat.setInteger("sample-rate", i6);
                ue.B(mediaFormat, ix4Var.w);
                ue.s(mediaFormat, "max-input-size", i4);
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
                    Pair c = ip2.c(ix4Var);
                    if (c != null) {
                        ue.s(mediaFormat, "profile", ((Integer) c.first).intValue());
                        ue.s(mediaFormat, "level", ((Integer) c.second).intValue());
                    }
                    if (i3 <= 28) {
                        mediaFormat.setInteger("ac4-is-sync", 1);
                    }
                }
                r60 r60Var = this.f1;
                if (i3 >= 24) {
                    if (((wf3) r60Var).j(ayc.I(4, ix4Var.N, i6)) == 2) {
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
                    l30 l30Var = ((wf3) r60Var).r;
                    h20 h20Var = l30Var instanceof g70 ? ((g70) l30Var).g : null;
                    int i7 = 12;
                    if (h20Var == null) {
                        j3e.g("MediaCodecAudioRenderer", "AudioCapabilities from the AudioSink are null, using default stereo output layout.");
                        mediaFormat.setInteger("channel-mask", 12);
                        mediaFormat.setInteger("max-output-channel-count", 2);
                    } else {
                        n16 n16Var = yx5.a;
                        b16 b16Var = h20Var.d;
                        int size = b16Var.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 >= size) {
                                i = 0;
                                break;
                            }
                            Object obj = b16Var.get(i8);
                            i8++;
                            Integer num = (Integer) obj;
                            i = num.intValue();
                            if (yx5.a.contains(num)) {
                                break;
                            }
                        }
                        if (i != 0) {
                            i7 = i;
                        } else {
                            b16 b16Var2 = h20Var.c;
                            int size2 = b16Var2.size();
                            int i9 = 0;
                            while (true) {
                                if (i9 >= size2) {
                                    break;
                                }
                                Object obj2 = b16Var2.get(i9);
                                i9++;
                                Integer num2 = (Integer) obj2;
                                int intValue = num2.intValue();
                                if (yx5.a.contains(num2)) {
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
                this.m1 = ("audio/raw".equals(o07Var.b) || "audio/raw".equals(str)) ? null : ix4Var;
                return new fr(o07Var, mediaFormat, ix4Var, null, mediaCrypto, this.g1);
            }
        }
        z = false;
        this.j1 = z;
        this.k1 = !str2.equals("OMX.google.opus.decoder") || str2.equals("c2.android.opus.decoder") || str2.equals("OMX.google.vorbis.decoder") || str2.equals("c2.android.vorbis.decoder");
        String str42 = o07Var.c;
        int i42 = this.i1;
        MediaFormat mediaFormat2 = new MediaFormat();
        mediaFormat2.setString("mime", str42);
        int i52 = ix4Var.N;
        str = ix4Var.t;
        mediaFormat2.setInteger("channel-count", i52);
        int i62 = ix4Var.P;
        mediaFormat2.setInteger("sample-rate", i62);
        ue.B(mediaFormat2, ix4Var.w);
        ue.s(mediaFormat2, "max-input-size", i42);
        mediaFormat2.setInteger("priority", 0);
        if (f != -1.0f) {
        }
        if ("audio/ac4".equals(str)) {
        }
        r60 r60Var2 = this.f1;
        if (i3 >= 24) {
        }
        if (i3 >= 32) {
        }
        if (i3 >= 35) {
        }
        if (Objects.equals(str, "audio/iamf")) {
        }
        K(mediaFormat2);
        this.m1 = ("audio/raw".equals(o07Var.b) || "audio/raw".equals(str)) ? null : ix4Var;
        return new fr(o07Var, mediaFormat2, ix4Var, null, mediaCrypto, this.g1);
    }

    @Override // r07
    public final void a0(bf3 bf3Var) {
        ix4 ix4Var;
        em2 em2Var;
        if (Build.VERSION.SDK_INT < 29 || (ix4Var = bf3Var.a) == null || !Objects.equals(ix4Var.t, "audio/opus") || !this.A0) {
            return;
        }
        ByteBuffer byteBuffer = bf3Var.f;
        byteBuffer.getClass();
        ix4 ix4Var2 = bf3Var.a;
        ix4Var2.getClass();
        int i = ix4Var2.R;
        if (byteBuffer.remaining() == 8) {
            int i2 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
            wf3 wf3Var = (wf3) this.f1;
            e70 e70Var = wf3Var.t;
            if (e70Var == null || !e70Var.c() || (em2Var = wf3Var.p) == null || !((k30) em2Var.e).k) {
                return;
            }
            wf3Var.t.d(i, i2);
        }
    }

    @Override // i07
    public final void b(ow8 ow8Var) {
        ((wf3) this.f1).C(ow8Var);
    }

    @Override // r07, qj0, mx8
    public final void d(int i, Object obj) {
        sv6 sv6Var;
        r60 r60Var = this.f1;
        if (i == 2) {
            obj.getClass();
            float floatValue = ((Float) obj).floatValue();
            wf3 wf3Var = (wf3) r60Var;
            if (wf3Var.K != floatValue) {
                wf3Var.K = floatValue;
                if (wf3Var.p()) {
                    wf3Var.t.a.setVolume(wf3Var.K);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            e20 e20Var = (e20) obj;
            e20Var.getClass();
            wf3 wf3Var2 = (wf3) r60Var;
            if (wf3Var2.u.equals(e20Var)) {
                return;
            }
            wf3Var2.u = e20Var;
            if (wf3Var2.Y) {
                return;
            }
            wf3Var2.v();
            return;
        }
        if (i == 6) {
            pd0 pd0Var = (pd0) obj;
            pd0Var.getClass();
            ((wf3) r60Var).A(pd0Var);
            return;
        }
        if (i == 12) {
            AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
            wf3 wf3Var3 = (wf3) r60Var;
            wf3Var3.W = audioDeviceInfo;
            e70 e70Var = wf3Var3.t;
            if (e70Var != null) {
                e70Var.a.setPreferredDevice(audioDeviceInfo);
                return;
            }
            return;
        }
        if (i == 16) {
            obj.getClass();
            this.s1 = ((Integer) obj).intValue();
            k07 k07Var = this.f0;
            if (k07Var == null || Build.VERSION.SDK_INT < 35) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.s1));
            k07Var.setParameters(bundle);
            return;
        }
        if (i == 9) {
            obj.getClass();
            wf3 wf3Var4 = (wf3) r60Var;
            wf3Var4.y = ((Boolean) obj).booleanValue();
            vf3 vf3Var = new vf3(wf3Var4.E() ? ow8.d : wf3Var4.x, -9223372036854775807L, -9223372036854775807L);
            if (wf3Var4.p()) {
                wf3Var4.v = vf3Var;
                return;
            } else {
                wf3Var4.w = vf3Var;
                return;
            }
        }
        if (i == 10) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            ((wf3) r60Var).z(intValue);
            if (Build.VERSION.SDK_INT < 35 || (sv6Var = this.g1) == null) {
                return;
            }
            sv6Var.d(intValue);
            return;
        }
        if (i != 19) {
            if (i != 20) {
                super.d(i, obj);
                return;
            } else {
                obj.getClass();
                ((wf3) r60Var).y((l30) obj);
                return;
            }
        }
        obj.getClass();
        int intValue2 = ((Integer) obj).intValue();
        wf3 wf3Var5 = (wf3) r60Var;
        if (intValue2 == 0 || intValue2 == -1) {
            intValue2 = -1;
        }
        if (wf3Var5.X != intValue2) {
            wf3Var5.X = intValue2;
            wf3Var5.v();
        }
    }

    @Override // r07
    public final void g0(Exception exc) {
        j3e.e("MediaCodecAudioRenderer", "Audio codec error", exc);
        ab7 ab7Var = this.e1;
        Handler handler = (Handler) ab7Var.b;
        if (handler != null) {
            handler.post(new c60(ab7Var, exc, (byte) 0));
        }
    }

    @Override // r07
    public final void h0(long j, long j2, String str) {
        ab7 ab7Var = this.e1;
        Handler handler = (Handler) ab7Var.b;
        if (handler != null) {
            handler.post(new g60((Object) ab7Var, (Object) str, j, j2, (byte) 0));
        }
    }

    @Override // qj0
    public final String i() {
        return "MediaCodecAudioRenderer";
    }

    @Override // r07
    public final void i0(gp2 gp2Var) {
        ab7 ab7Var = this.e1;
        Handler handler = (Handler) ab7Var.b;
        if (handler != null) {
            handler.post(new a30(ab7Var, gp2Var, (byte) 4));
        }
    }

    @Override // i07
    public final ow8 j() {
        return ((wf3) this.f1).x;
    }

    @Override // r07
    public final void j0(String str) {
        ab7 ab7Var = this.e1;
        Handler handler = (Handler) ab7Var.b;
        if (handler != null) {
            handler.post(new a30(ab7Var, str, (byte) 3));
        }
    }

    @Override // r07
    public final ff3 k0(aj4 aj4Var) {
        ix4 ix4Var = (ix4) aj4Var.c;
        ix4Var.getClass();
        this.l1 = ix4Var;
        ff3 k0 = super.k0(aj4Var);
        ab7 ab7Var = this.e1;
        Handler handler = (Handler) ab7Var.b;
        if (handler != null) {
            handler.post(new o57(ab7Var, ix4Var, k0, (byte) 12));
        }
        return k0;
    }

    @Override // qj0
    public final boolean l() {
        if (!this.N0) {
            return false;
        }
        wf3 wf3Var = (wf3) this.f1;
        if (wf3Var.p()) {
            return wf3Var.O && !wf3Var.n();
        }
        return true;
    }

    @Override // r07
    public final void l0(ix4 ix4Var, MediaFormat mediaFormat) {
        int integer;
        ix4 ix4Var2 = this.m1;
        y06 y06Var = null;
        if (ix4Var2 != null) {
            ix4Var = ix4Var2;
        } else if (this.f0 != null) {
            mediaFormat.getClass();
            String str = ix4Var.t;
            int i = ix4Var.N;
            int H = "audio/raw".equals(str) ? ix4Var.Q : (Build.VERSION.SDK_INT < 24 || !mediaFormat.containsKey("pcm-encoding")) ? mediaFormat.containsKey("v-bits-per-sample") ? ayc.H(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN) : 2 : mediaFormat.getInteger("pcm-encoding");
            int integer2 = mediaFormat.getInteger("channel-count");
            int i2 = ix4Var.O;
            if (i2 == -1 || i != integer2) {
                i2 = -1;
            }
            if (mediaFormat.containsKey("channel-mask") && (integer = mediaFormat.getInteger("channel-mask")) != 0 && Integer.bitCount(integer) == integer2) {
                i2 = integer;
            }
            hx4 hx4Var = new hx4();
            hx4Var.s = zt7.n("audio/raw");
            hx4Var.P = H;
            hx4Var.Q = ix4Var.R;
            hx4Var.R = ix4Var.S;
            hx4Var.l = ix4Var.m;
            hx4Var.a = ix4Var.a;
            hx4Var.b = ix4Var.b;
            hx4Var.c = b16.q(ix4Var.c);
            hx4Var.d = ix4Var.d;
            hx4Var.e = ix4Var.e;
            hx4Var.f = ix4Var.f;
            hx4Var.M = integer2;
            hx4Var.N = i2;
            hx4Var.O = mediaFormat.getInteger("sample-rate");
            ix4Var = new ix4(hx4Var);
            boolean z = this.j1;
            int i3 = ix4Var.N;
            if (z && i3 == 6 && i < 6) {
                alf.c(i, "Invalid initialCapacity: %s", i >= 0);
                int[] iArr = new int[i];
                int i4 = 0;
                int i5 = 0;
                while (i4 < i) {
                    int i6 = i5 + 1;
                    if (i6 > iArr.length) {
                        int length = iArr.length;
                        if (i6 < 0) {
                            ft7.h("cannot store more than MAX_VALUE elements");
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
                y06Var = i5 == 0 ? y06.c : new y06(iArr, i5);
            } else if (this.k1) {
                if (i3 == 3) {
                    y06Var = ybd.a;
                } else if (i3 == 5) {
                    y06Var = ybd.b;
                } else if (i3 == 6) {
                    y06Var = ybd.c;
                } else if (i3 == 7) {
                    y06Var = ybd.d;
                } else if (i3 != 8) {
                    y06 y06Var2 = ybd.a;
                } else {
                    y06Var = ybd.e;
                }
            }
        }
        try {
            int i8 = Build.VERSION.SDK_INT;
            r60 r60Var = this.f1;
            if (i8 >= 29) {
                if (this.A0) {
                    gs9 gs9Var = this.d;
                    gs9Var.getClass();
                    if (gs9Var.a != 0) {
                        gs9 gs9Var2 = this.d;
                        gs9Var2.getClass();
                        byte b = gs9Var2.a;
                        wf3 wf3Var = (wf3) r60Var;
                        alf.q(i8 >= 29);
                        wf3Var.i = b;
                    }
                }
                wf3 wf3Var2 = (wf3) r60Var;
                alf.q(i8 >= 29);
                wf3Var2.i = (byte) 0;
            }
            qra qraVar = new qra(ix4Var);
            qraVar.c = y06Var;
            qraVar.d = this.J;
            qraVar.e = this.K;
            ((wf3) r60Var).c(qraVar.i());
            G0(this.g0);
        } catch (m60 e) {
            throw e(e, e.a, false, 5001);
        }
    }

    @Override // qj0
    public final boolean m() {
        if (((wf3) this.f1).n()) {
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

    @Override // r07
    public final void m0(long j) {
        ((wf3) this.f1).J = j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002c, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
    
        r0.l(r3.R0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
    
        throw r1;
     */
    @Override // r07, qj0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o() {
        ab7 ab7Var = this.e1;
        this.p1 = true;
        this.l1 = null;
        this.u1 = -9223372036854775807L;
        this.r1 = false;
        try {
            ((wf3) this.f1).f();
        } finally {
            super.o();
        }
    }

    @Override // r07
    public final void o0() {
        ((wf3) this.f1).G = true;
    }

    @Override // i07
    public final long p() {
        if (this.n == 2) {
            M0();
        }
        return this.n1;
    }

    @Override // qj0
    public final void q(boolean z, boolean z2) {
        ye3 ye3Var = new ye3();
        this.R0 = ye3Var;
        ab7 ab7Var = this.e1;
        Handler handler = (Handler) ab7Var.b;
        byte b = 1;
        if (handler != null) {
            handler.post(new d60(ab7Var, ye3Var, b));
        }
        gs9 gs9Var = this.d;
        gs9Var.getClass();
        boolean z3 = gs9Var.b;
        r60 r60Var = this.f1;
        if (z3) {
            wf3 wf3Var = (wf3) r60Var;
            alf.q(wf3Var.S);
            if (!wf3Var.Y) {
                wf3Var.Y = true;
                wf3Var.v();
            }
        } else {
            wf3 wf3Var2 = (wf3) r60Var;
            if (wf3Var2.Y) {
                wf3Var2.Y = false;
                wf3Var2.v();
            }
        }
        jx8 jx8Var = this.f;
        jx8Var.getClass();
        wf3 wf3Var3 = (wf3) r60Var;
        wf3Var3.m = jx8Var;
        f1c f1cVar = this.h;
        f1cVar.getClass();
        ((g70) wf3Var3.r).f = f1cVar;
        wf3Var3.n = new lo4(this, (byte) 17);
    }

    @Override // r07, qj0
    public final void r(long j, boolean z, boolean z2) {
        super.r(j, z, z2);
        ((wf3) this.f1).f();
        this.n1 = j;
        this.u1 = -9223372036854775807L;
        this.v1 = -9223372036854775807L;
        this.w1 = false;
        this.q1 = false;
        this.r1 = false;
        this.o1 = true;
    }

    @Override // r07
    public final boolean r0(long j, long j2, k07 k07Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, ix4 ix4Var) {
        l07 l07Var;
        int i4;
        int i5;
        byteBuffer.getClass();
        this.u1 = -9223372036854775807L;
        if (this.m1 != null && (i2 & 2) != 0) {
            k07Var.getClass();
            k07Var.f(i);
            return true;
        }
        if (z) {
            if (k07Var != null) {
                k07Var.f(i);
            }
            this.R0.f += i3;
            ((wf3) this.f1).G = true;
            return true;
        }
        try {
            try {
                l07Var = this;
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception e2) {
                vga.q(e2);
                return false;
            }
        } catch (n60 e3) {
            e = e3;
            l07Var = this;
        } catch (q60 e4) {
            e = e4;
            l07Var = this;
        }
        try {
            bh bhVar = new bh(l07Var, byteBuffer, j3, i3);
            if (k07Var != null) {
                k07Var.l(bhVar);
            } else {
                bhVar.run();
            }
            if (!l07Var.h1.get()) {
                l07Var.u1 = j3;
                return false;
            }
            if (k07Var != null) {
                k07Var.f(i);
            }
            l07Var.R0.e += i3;
            return true;
        } catch (n60 e5) {
            e = e5;
            n60 n60Var = e;
            ix4 ix4Var2 = l07Var.l1;
            if (l07Var.A0) {
                gs9 gs9Var = l07Var.d;
                gs9Var.getClass();
                if (gs9Var.a != 0) {
                    i5 = 5004;
                    throw l07Var.e(n60Var, ix4Var2, n60Var.a, i5);
                }
            }
            i5 = 5001;
            throw l07Var.e(n60Var, ix4Var2, n60Var.a, i5);
        } catch (q60 e6) {
            e = e6;
            q60 q60Var = e;
            if (l07Var.A0) {
                gs9 gs9Var2 = l07Var.d;
                gs9Var2.getClass();
                if (gs9Var2.a != 0) {
                    i4 = 5003;
                    throw l07Var.e(q60Var, ix4Var, q60Var.b, i4);
                }
            }
            i4 = 5002;
            throw l07Var.e(q60Var, ix4Var, q60Var.b, i4);
        }
    }

    @Override // i07
    public final boolean s() {
        boolean z = this.q1;
        this.q1 = false;
        return z;
    }

    @Override // qj0
    public final void t() {
        sv6 sv6Var;
        ((g70) ((wf3) this.f1).r).d();
        if (Build.VERSION.SDK_INT < 35 || (sv6Var = this.g1) == null) {
            return;
        }
        sv6Var.b();
    }

    @Override // r07
    public final void u0() {
        try {
            ((wf3) this.f1).t();
            long j = this.S0.h;
            if (j != -9223372036854775807L) {
                this.u1 = j;
            }
        } catch (q60 e) {
            throw e(e, e.c, e.b, this.A0 ? 5003 : 5002);
        }
    }

    @Override // qj0
    public final void v() {
        r60 r60Var = this.f1;
        this.q1 = false;
        this.r1 = false;
        this.u1 = -9223372036854775807L;
        try {
            try {
                this.A0 = false;
                v0();
                t0();
            } finally {
                ax2.D(this.a0, null);
                this.a0 = null;
            }
        } finally {
            if (this.p1) {
                this.p1 = false;
                ((wf3) r60Var).w();
            }
        }
    }

    @Override // qj0
    public final void w() {
        ((wf3) this.f1).r();
        this.t1 = true;
    }

    @Override // qj0
    public final void x() {
        M0();
        this.t1 = false;
        ((wf3) this.f1).q();
        this.r1 = false;
        this.v1 = -9223372036854775807L;
        this.w1 = false;
    }

    @Override // qj0
    public final i07 h() {
        return this;
    }
}
