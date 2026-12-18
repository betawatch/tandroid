// default package

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import j$.util.Objects;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class dz6 {
    public static final sxb m = rlf.a(new f60(4));
    public final String a;
    public final String b;
    public final String c;
    public final MediaCodecInfo.CodecCapabilities d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public int j;
    public int k;
    public float l;

    public dz6(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = codecCapabilities;
        this.g = z;
        this.e = z4;
        this.f = z5;
        this.h = z6;
        this.i = ns7.m(str2);
        this.l = -3.4028235E38f;
        this.j = -1;
        this.k = -1;
    }

    public static boolean a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        Range<Double> achievableFrameRatesFor;
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        Point point = new Point(ovc.g(i, widthAlignment) * widthAlignment, ovc.g(i2, heightAlignment) * heightAlignment);
        int i3 = point.x;
        int i4 = point.y;
        if (d == -1.0d || d < 1.0d) {
            return videoCapabilities.isSizeSupported(i3, i4);
        }
        double floor = Math.floor(d);
        if (videoCapabilities.areSizeAndRateSupported(i3, i4, floor)) {
            return Build.VERSION.SDK_INT < 24 || (achievableFrameRatesFor = videoCapabilities.getAchievableFrameRatesFor(i3, i4)) == null || floor <= achievableFrameRatesFor.getUpper().doubleValue();
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x007a, code lost:
    
        if (r3.equals("Fairphone") == false) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static dz6 i(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        String str4;
        String str5;
        MediaCodecInfo.CodecCapabilities codecCapabilities2;
        boolean z6;
        boolean z7;
        boolean z8;
        String str6;
        boolean z9 = codecCapabilities != null && codecCapabilities.isFeatureSupported("adaptive-playback");
        if (codecCapabilities != null) {
            codecCapabilities.isFeatureSupported("tunneled-playback");
        }
        boolean z10 = z4 || (codecCapabilities != null && codecCapabilities.isFeatureSupported("secure-playback"));
        if (Build.VERSION.SDK_INT >= 35 && codecCapabilities != null && codecCapabilities.isFeatureSupported("detached-surface")) {
            Integer num = (Integer) m.get();
            if (num != null && num.intValue() <= 202604) {
                String str7 = Build.MANUFACTURER;
                if (!str7.equals("Xiaomi")) {
                    if (!str7.equals("OPPO")) {
                        if (!str7.equals("realme")) {
                            if (!str7.equals("motorola")) {
                                if (!str7.equals("LENOVO")) {
                                }
                            }
                        }
                    }
                }
            }
            z5 = true;
            str6 = str;
            str5 = str3;
            codecCapabilities2 = codecCapabilities;
            z6 = z;
            z7 = z2;
            z8 = z3;
            str4 = str2;
            return new dz6(str6, str4, str5, codecCapabilities2, z6, z7, z8, z9, z10, z5);
        }
        z5 = false;
        str4 = str2;
        str5 = str3;
        codecCapabilities2 = codecCapabilities;
        z6 = z;
        z7 = z2;
        z8 = z3;
        str6 = str;
        return new dz6(str6, str4, str5, codecCapabilities2, z6, z7, z8, z9, z10, z5);
    }

    public final be3 b(ew4 ew4Var, ew4 ew4Var2) {
        ew4 ew4Var3;
        ew4 ew4Var4;
        int i;
        String str = ew4Var.t;
        rp2 rp2Var = ew4Var.L;
        String str2 = ew4Var2.t;
        rp2 rp2Var2 = ew4Var2.L;
        int i2 = !Objects.equals(str, str2) ? 8 : 0;
        if (this.i) {
            if (ew4Var.G != ew4Var2.G) {
                i2 |= 1024;
            }
            boolean z = (ew4Var.A == ew4Var2.A && ew4Var.B == ew4Var2.B) ? false : true;
            if (!this.e && z) {
                i2 |= 512;
            }
            if ((!rp2.g(rp2Var) || !rp2.g(rp2Var2)) && !Objects.equals(rp2Var, rp2Var2)) {
                i2 |= 2048;
            }
            HashSet hashSet = h57.a;
            if (Build.MODEL.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(this.a) && !ew4Var.c(ew4Var2)) {
                i2 |= 2;
            }
            int i3 = ew4Var.D;
            if (i3 != -1 && (i = ew4Var.E) != -1 && i3 == ew4Var2.D && i == ew4Var2.E && z) {
                i2 |= 2;
            }
            if (i2 == 0 && Objects.equals(ew4Var2.t, "video/dolby-vision")) {
                Pair c = go2.c(ew4Var);
                Pair c2 = go2.c(ew4Var2);
                if (c == null || c2 == null || !((Integer) c.first).equals(c2.first)) {
                    i2 |= 2;
                }
            }
            if (i2 == 0) {
                return new be3(this.a, ew4Var, ew4Var2, ew4Var.c(ew4Var2) ? 3 : 2, 0);
            }
            ew4Var3 = ew4Var;
            ew4Var4 = ew4Var2;
        } else {
            ew4Var3 = ew4Var;
            ew4Var4 = ew4Var2;
            if (ew4Var3.N != ew4Var4.N) {
                i2 |= TLObject.FLAG_12;
            }
            if (ew4Var3.P != ew4Var4.P) {
                i2 |= TLObject.FLAG_13;
            }
            if (ew4Var3.Q != ew4Var4.Q) {
                i2 |= TLObject.FLAG_14;
            }
            String str3 = this.b;
            if (i2 == 0 && (str3.equals("audio/mp4a-latm") || str3.equals("audio/ac4"))) {
                Pair c3 = go2.c(ew4Var3);
                Pair c4 = go2.c(ew4Var4);
                if (c3 != null && c4 != null) {
                    int intValue = ((Integer) c3.first).intValue();
                    int intValue2 = ((Integer) c4.first).intValue();
                    if (intValue == 42 && intValue2 == 42) {
                        return new be3(this.a, ew4Var3, ew4Var4, 3, 0);
                    }
                    if (str3.equals("audio/ac4") && c3.equals(c4)) {
                        return new be3(this.a, ew4Var3, ew4Var4, 3, 0);
                    }
                }
            }
            if (i2 == 0 && (str3.equals("audio/eac3-joc") || str3.equals("audio/eac3"))) {
                return new be3(this.a, ew4Var3, ew4Var4, 3, 0);
            }
            if (!ew4Var3.c(ew4Var4)) {
                i2 |= 32;
            }
            if ("audio/opus".equals(str3)) {
                i2 |= 2;
            }
            if (i2 == 0) {
                return new be3(this.a, ew4Var3, ew4Var4, 1, 0);
            }
        }
        return new be3(this.a, ew4Var3, ew4Var4, 0, i2);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:160:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(Context context, ew4 ew4Var, boolean z) {
        char c;
        boolean z2;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        int i;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo.AudioCapabilities audioCapabilities;
        fo2 fo2Var;
        boolean z3;
        String str;
        fo2 e = go2.e(ew4Var);
        String str2 = ew4Var.t;
        int i2 = 3;
        String str3 = this.c;
        if (str2 != null && str2.equals("video/mv-hevc")) {
            String n = ns7.n(str3);
            if (n.equals("video/mv-hevc")) {
                return true;
            }
            if (n.equals("video/hevc")) {
                HashMap hashMap = mz6.a;
                List list = ew4Var.w;
                int i3 = 0;
                loop0: while (true) {
                    if (i3 >= list.size()) {
                        fo2Var = null;
                        z3 = false;
                        str = null;
                        break;
                    }
                    byte[] bArr = (byte[]) list.get(i3);
                    int length = bArr.length;
                    if (length > i2) {
                        boolean[] zArr = new boolean[i2];
                        z3 = false;
                        sz5 p = uz5.p();
                        int i4 = 0;
                        while (i4 < bArr.length) {
                            int b = h1e.b(bArr, i4, bArr.length, zArr);
                            if (b != bArr.length) {
                                p.c(Integer.valueOf(b));
                            }
                            i4 = b + 3;
                        }
                        hp9 g = p.g();
                        int i5 = 0;
                        while (i5 < g.d) {
                            if (((Integer) g.get(i5)).intValue() + i2 < length) {
                                o15 o15Var = new o15(bArr, ((Integer) g.get(i5)).intValue() + i2, length);
                                le0 f = h1e.f(o15Var);
                                if (f.a == 33 && f.b == 0) {
                                    o15Var.n(4);
                                    int h = o15Var.h(3);
                                    o15Var.m();
                                    fo2Var = null;
                                    tw7 g2 = h1e.g(o15Var, true, h, null);
                                    str = go2.a(g2.a, g2.c, g2.d, g2.f, g2.b, g2.e);
                                    break loop0;
                                }
                            }
                            i5++;
                            i2 = 3;
                        }
                    }
                    i3++;
                    i2 = 3;
                }
                if (str == null) {
                    e = fo2Var;
                    c = 65535;
                    z2 = z3;
                } else {
                    String trim = str.trim();
                    String str4 = ovc.a;
                    c = 65535;
                    e = go2.d(str, trim.split("\\.", -1), ew4Var.L);
                    z2 = z3;
                }
                if (e != null) {
                    return true;
                }
                boolean z4 = e.c;
                if (!z4) {
                    return z2;
                }
                nif.q(z4);
                int i6 = e.a;
                nif.q(z4);
                int i7 = e.b;
                boolean equals = "video/dolby-vision".equals(str2);
                String str5 = this.b;
                if (equals) {
                    str5.getClass();
                    switch (str5.hashCode()) {
                        case -1662735862:
                            if (str5.equals("video/av01")) {
                                c = z2;
                                break;
                            }
                            break;
                        case -1662541442:
                            if (str5.equals("video/hevc")) {
                                c = 1;
                                break;
                            }
                            break;
                        case 1331836730:
                            if (str5.equals("video/avc")) {
                                c = 2;
                                break;
                            }
                            break;
                    }
                    switch (c) {
                        case 0:
                        case 1:
                            i6 = 2;
                            i7 = z2;
                            break;
                        case 2:
                            i7 = z2;
                            i6 = 8;
                            break;
                    }
                }
                if (!this.i && !str5.equals("audio/ac4") && i6 != 42) {
                    return true;
                }
                MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
                if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                    codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[z2];
                }
                if (str5.equals("audio/ac4") && codecProfileLevelArr.length == 0) {
                    int i8 = ((codecCapabilities == null || (audioCapabilities = codecCapabilities.getAudioCapabilities()) == null) ? 2 : audioCapabilities.getMaxInputChannelCount()) > 18 ? 16 : 8;
                    if (context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                        i = 4;
                        codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[]{mz6.b(1026, i8)};
                    } else {
                        i = 4;
                        codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[]{mz6.b(v18.f4, i8), mz6.b(513, i8), mz6.b(514, i8), mz6.b(1026, i8), mz6.b(1028, i8)};
                    }
                } else {
                    i = 4;
                }
                if (Build.VERSION.SDK_INT == 23 && "video/x-vnd.on2.vp9".equals(str5) && codecProfileLevelArr.length == 0) {
                    int intValue = (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) ? 0 : videoCapabilities.getBitrateRange().getUpper().intValue();
                    codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[]{mz6.b(1, intValue >= 180000000 ? 1024 : intValue >= 120000000 ? 512 : intValue >= 60000000 ? 256 : intValue >= 30000000 ? 128 : intValue >= 18000000 ? 64 : intValue >= 12000000 ? 32 : intValue >= 7200000 ? 16 : intValue >= 3600000 ? 8 : intValue >= 1800000 ? i : intValue >= 800000 ? 2 : 1)};
                }
                for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArr) {
                    if (codecProfileLevel.profile == i6 && (codecProfileLevel.level >= i7 || !z)) {
                        HashSet hashSet = h57.a;
                        if (!"video/hevc".equals(str5) || 2 != i6) {
                            return true;
                        }
                        String str6 = Build.DEVICE;
                        if (!"sailfish".equals(str6) && !"marlin".equals(str6)) {
                            return true;
                        }
                    }
                }
                h("codec.profileLevel, " + ew4Var.l + ", " + str3);
                return false;
            }
        }
        c = 65535;
        z2 = 0;
        if (e != null) {
        }
    }

    public final boolean d(ew4 ew4Var) {
        return (Objects.equals(ew4Var.t, "audio/flac") && ew4Var.Q == 22 && Build.VERSION.SDK_INT < 34 && this.a.equals("c2.android.flac.decoder")) ? false : true;
    }

    public final boolean e(Context context, ew4 ew4Var) {
        int i;
        String str = ew4Var.t;
        String str2 = this.b;
        if ((!str2.equals(str) && !str2.equals(mz6.c(ew4Var))) || !c(context, ew4Var, true) || !d(ew4Var)) {
            return false;
        }
        if (this.i) {
            int i2 = ew4Var.A;
            if (i2 > 0 && (i = ew4Var.B) > 0) {
                return g(i2, i, ew4Var.F);
            }
        } else {
            int i3 = ew4Var.P;
            MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
            if (i3 != -1) {
                if (codecCapabilities == null) {
                    h("sampleRate.caps");
                    return false;
                }
                MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
                if (audioCapabilities == null) {
                    h("sampleRate.aCaps");
                    return false;
                }
                if (!audioCapabilities.isSampleRateSupported(i3)) {
                    h("sampleRate.support, " + i3);
                    return false;
                }
            }
            int i4 = ew4Var.N;
            if (i4 != -1) {
                if (codecCapabilities == null) {
                    h("channelCount.caps");
                    return false;
                }
                MediaCodecInfo.AudioCapabilities audioCapabilities2 = codecCapabilities.getAudioCapabilities();
                if (audioCapabilities2 == null) {
                    h("channelCount.aCaps");
                    return false;
                }
                int maxInputChannelCount = audioCapabilities2.getMaxInputChannelCount();
                if (maxInputChannelCount <= 1 && ((Build.VERSION.SDK_INT < 26 || maxInputChannelCount <= 0) && !"audio/mpeg".equals(str2) && !"audio/3gpp".equals(str2) && !"audio/amr-wb".equals(str2) && !"audio/mp4a-latm".equals(str2) && !"audio/vorbis".equals(str2) && !"audio/opus".equals(str2) && !"audio/raw".equals(str2) && !"audio/flac".equals(str2) && !"audio/g711-alaw".equals(str2) && !"audio/g711-mlaw".equals(str2) && !"audio/gsm".equals(str2))) {
                    int i5 = "audio/ac3".equals(str2) ? 6 : "audio/eac3".equals(str2) ? 16 : 30;
                    v0e.g("MediaCodecInfo", "AssumedMaxChannelAdjustment: " + this.a + ", [" + maxInputChannelCount + " to " + i5 + "]");
                    maxInputChannelCount = i5;
                }
                if (maxInputChannelCount < i4) {
                    h("channelCount.support, " + i4);
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean f(ew4 ew4Var) {
        boolean z;
        if (this.i) {
            return this.e;
        }
        fo2 e = go2.e(ew4Var);
        if (e == null || !(z = e.c)) {
            return false;
        }
        nif.q(z);
        return e.a == 42;
    }

    public final boolean g(int i, int i2, double d) {
        Boolean bool;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
        if (codecCapabilities == null) {
            h("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            h("sizeAndRate.vCaps");
            return false;
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 29) {
            int a = (i3 < 29 || ((bool = eff.a) != null && bool.booleanValue())) ? 0 : ud.a(videoCapabilities, i, i2, d);
            if (a != 2) {
                if (a == 1) {
                    StringBuilder p = xv2.p("sizeAndRate.cover, ", i, "x", i2, "@");
                    p.append(d);
                    h(p.toString());
                    return false;
                }
            }
            return true;
        }
        if (!a(videoCapabilities, i, i2, d)) {
            if (i < i2) {
                HashSet hashSet = h57.a;
                String str = this.a;
                if ((!"OMX.MTK.VIDEO.DECODER.HEVC".equals(str) || !"mcv5a".equals(Build.DEVICE)) && a(videoCapabilities, i2, i, d)) {
                    StringBuilder p2 = xv2.p("sizeAndRate.rotated, ", i, "x", i2, "@");
                    p2.append(d);
                    StringBuilder j = cyb.j("AssumedSupport [", p2.toString(), "] [", str, ", ");
                    j.append(this.b);
                    j.append("] [");
                    j.append(ovc.a);
                    j.append("]");
                    v0e.b("MediaCodecInfo", j.toString());
                    return true;
                }
            }
            StringBuilder p3 = xv2.p("sizeAndRate.support, ", i, "x", i2, "@");
            p3.append(d);
            h(p3.toString());
            return false;
        }
        return true;
    }

    public final void h(String str) {
        StringBuilder p = wz8.p("NoSupport [", str, "] [");
        p.append(this.a);
        p.append(", ");
        p.append(this.b);
        p.append("] [");
        p.append(ovc.a);
        p.append("]");
        v0e.b("MediaCodecInfo", p.toString());
    }

    public final String toString() {
        return this.a;
    }
}
