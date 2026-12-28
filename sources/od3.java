// default package

import android.content.Context;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Locale;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class od3 implements im2 {
    public final Context a;
    public final boolean b;

    public od3(e51 e51Var) {
        this.a = (Context) e51Var.c;
        this.b = e51Var.b;
    }

    public static bb4 a(dt4 dt4Var, String str) {
        return bb4.c(new IllegalArgumentException(str), 4003, new h64(dt4Var.toString(), (String) null, sm7.m(dt4Var.t), false));
    }

    public static bb4 d(dt4 dt4Var, boolean z) {
        String str;
        wn2 wn2Var = dt4Var.L;
        if (z && wn2.h(wn2Var)) {
            str = "No MIME type is supported by both encoder and muxer. Requested HDR colorInfo: " + wn2Var;
        } else {
            str = "No MIME type is supported by both encoder and muxer.";
        }
        return bb4.c(new IllegalArgumentException(str), 4003, new h64(dt4Var.toString(), (String) null, z, false));
    }

    public static dv5 e(dv5 dv5Var, md3 md3Var) {
        ArrayList arrayList = new ArrayList(dv5Var.size());
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < dv5Var.size(); i2++) {
            MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) dv5Var.get(i2);
            int a = md3Var.a(mediaCodecInfo);
            if (a != Integer.MAX_VALUE) {
                if (a < i) {
                    arrayList.clear();
                    arrayList.add(mediaCodecInfo);
                    i = a;
                } else if (a == i) {
                    arrayList.add(mediaCodecInfo);
                }
            }
        }
        return dv5.q(arrayList);
    }

    @Override // im2
    public final uc3 b(dt4 dt4Var, LogSessionId logSessionId) {
        v37 v37Var;
        if (dt4Var.k == -1) {
            ct4 a = dt4Var.a();
            a.i = 131072;
            dt4Var = new dt4(a);
        }
        String str = dt4Var.t;
        if (str == null) {
            throw d(dt4Var, false);
        }
        MediaFormat d = pe.d(dt4Var);
        dv5 e = u64.e(str);
        if (e.isEmpty()) {
            throw a(dt4Var, "No audio media codec found");
        }
        MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) e.get(0);
        int i = dt4Var.P;
        if (e.isEmpty()) {
            v37Var = null;
        } else {
            ArrayList arrayList = new ArrayList(e.size());
            int i2 = Integer.MAX_VALUE;
            for (int i3 = 0; i3 < e.size(); i3++) {
                MediaCodecInfo mediaCodecInfo2 = (MediaCodecInfo) e.get(i3);
                int abs = Math.abs(u64.c(mediaCodecInfo2, str, i) - i);
                if (abs != Integer.MAX_VALUE) {
                    if (abs < i2) {
                        arrayList.clear();
                        arrayList.add(mediaCodecInfo2);
                        i2 = abs;
                    } else if (abs == i2) {
                        arrayList.add(mediaCodecInfo2);
                    }
                }
            }
            MediaCodecInfo mediaCodecInfo3 = (MediaCodecInfo) dv5.q(arrayList).get(0);
            int c = u64.c(mediaCodecInfo3, str, i);
            ct4 a2 = dt4Var.a();
            a2.O = c;
            v37Var = new v37(mediaCodecInfo3, new dt4(a2), (byte) 23);
        }
        if (v37Var != null) {
            mediaCodecInfo = (MediaCodecInfo) v37Var.b;
            dt4Var = (dt4) v37Var.c;
            d = pe.d(dt4Var);
        }
        dt4 dt4Var2 = dt4Var;
        MediaFormat mediaFormat = d;
        if (Build.VERSION.SDK_INT >= 35 && logSessionId != null) {
            vz.B(mediaFormat, logSessionId);
        }
        return new uc3(this.a, dt4Var2, mediaFormat, mediaCodecInfo.getName(), false, null);
    }

    @Override // im2
    public final boolean c() {
        faf fafVar = faf.e;
        return !fafVar.equals(fafVar);
    }

    @Override // im2
    public final boolean f() {
        return !true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // im2
    public final uc3 i(dt4 dt4Var, LogSessionId logSessionId) {
        dv5 g;
        int i;
        String j;
        int i2;
        int i3;
        dt4 dt4Var2 = dt4Var;
        if (dt4Var2.F == -1.0f || (Build.VERSION.SDK_INT < 30 && Build.DEVICE.equals("joyeuse"))) {
            ct4 a = dt4Var2.a();
            a.a(30.0f);
            dt4Var2 = new dt4(a);
        }
        final int i4 = dt4Var2.B;
        final int i5 = dt4Var2.A;
        final String str = dt4Var2.t;
        wn2 wn2Var = dt4Var2.L;
        if (str == null) {
            throw d(dt4Var2, true);
        }
        byte b = 0;
        evh.f(i5 != -1);
        evh.f(i4 != -1);
        evh.f(dt4Var2.G == 0);
        int i6 = dt4Var2.i;
        dv5 e = u64.e(str);
        cs8 cs8Var = new cs8() { // from class: t64
            @Override // cs8
            public final boolean apply(Object obj) {
                boolean z;
                MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) obj;
                wt wtVar = u64.a;
                int i7 = Build.VERSION.SDK_INT;
                if (i7 >= 29) {
                    return pe.o(mediaCodecInfo);
                }
                if (i7 >= 29) {
                    z = pe.q(mediaCodecInfo);
                } else {
                    if (!sm7.i(str)) {
                        String c = iqg.c(mediaCodecInfo.getName());
                        if (c.startsWith("arc.") || (!c.startsWith("omx.google.") && !c.startsWith("omx.ffmpeg.") && ((!c.startsWith("omx.sec.") || !c.contains(".sw.")) && !c.equals("omx.qcom.video.decoder.hevcswvdec") && !c.startsWith("c2.android.") && !c.startsWith("c2.google.") && (c.startsWith("omx.") || c.startsWith("c2."))))) {
                            z = false;
                        }
                    }
                    z = true;
                }
                return !z;
            }
        };
        e.getClass();
        Iterable n16Var = new n16(e, cs8Var);
        if (n16Var instanceof Collection) {
            g = dv5.q((Collection) n16Var);
        } else {
            o16 o16Var = (o16) n16Var.iterator();
            if (o16Var.hasNext()) {
                Object next = o16Var.next();
                if (o16Var.hasNext()) {
                    bv5 bv5Var = new bv5(4);
                    bv5Var.c(next);
                    while (o16Var.hasNext()) {
                        bv5Var.c(o16Var.next());
                    }
                    g = bv5Var.g();
                } else {
                    g = dv5.u(next);
                }
            } else {
                g = oh9.e;
            }
        }
        if (!g.isEmpty()) {
            e = g;
        }
        nd3 nd3Var = null;
        if (!e.isEmpty()) {
            dv5 q = (Build.VERSION.SDK_INT < 33 || !wn2.h(wn2Var)) ? dv5.q(e) : e(e, new e92((Object) str, (Object) wn2Var, (byte) 22));
            if (!q.isEmpty()) {
                final boolean z = this.b;
                dv5 e2 = e(q, new md3() { // from class: ld3
                    @Override // md3
                    public final int a(MediaCodecInfo mediaCodecInfo) {
                        String str2 = str;
                        int i7 = i5;
                        int i8 = i4;
                        Size g2 = u64.g(mediaCodecInfo, str2, i7, i8);
                        if (g2 == null) {
                            return ConnectionsManager.DEFAULT_DATACENTER_ID;
                        }
                        if (z) {
                            return Math.abs((i7 * i8) - (g2.getHeight() * g2.getWidth()));
                        }
                        if (g2.getWidth() == i7 && g2.getHeight() == i8) {
                            return 0;
                        }
                        return ConnectionsManager.DEFAULT_DATACENTER_ID;
                    }
                });
                if (!e2.isEmpty()) {
                    Size g2 = u64.g((MediaCodecInfo) e2.get(0), str, i5, i4);
                    g2.getClass();
                    int width = g2.getWidth();
                    int height = g2.getHeight();
                    ct4 a2 = dt4Var2.a();
                    a2.z = width;
                    a2.A = height;
                    dt4 dt4Var3 = new dt4(a2);
                    if (i6 != -1) {
                        cdg.b("DefaultEncoderFactory", "Using bitrate from requested Format");
                    } else {
                        cdg.b("DefaultEncoderFactory", "Using Kush Gauge bitrate");
                        i6 = (int) (width * height * dt4Var2.F * 0.07d * 2.0d);
                    }
                    ct4 a3 = dt4Var3.a();
                    dv5 e3 = e(e2, new oi((Object) str, i6, (byte) 7));
                    if (!e3.isEmpty()) {
                        dv5 e4 = e(e3, new kd3(str, b));
                        if (!e4.isEmpty()) {
                            MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) e4.get(0);
                            MediaCodecInfo.VideoCapabilities videoCapabilities = mediaCodecInfo.getCapabilitiesForType(str).getVideoCapabilities();
                            videoCapabilities.getClass();
                            int intValue = videoCapabilities.getBitrateRange().clamp(Integer.valueOf(i6)).intValue();
                            a3.i = intValue;
                            nd3Var = new nd3(mediaCodecInfo, new dt4(a3), new faf(intValue, -1, -1, -1));
                        }
                    }
                }
            }
        }
        if (nd3Var == null) {
            throw a(dt4Var2, "The requested video encoding format is not supported.");
        }
        MediaCodecInfo mediaCodecInfo2 = (MediaCodecInfo) nd3Var.b;
        dt4 dt4Var4 = (dt4) nd3Var.c;
        faf fafVar = nd3Var.h;
        String str2 = dt4Var4.t;
        str2.getClass();
        MediaFormat d = pe.d(dt4Var4);
        d.setInteger("bitrate-mode", 1);
        d.setInteger("frame-rate", Math.round(dt4Var4.F));
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 24 && wn2.h(wn2Var)) {
            wn2Var.getClass();
            d.setInteger("profile", ((Integer) u64.d(wn2Var.c, str2).get(0)).intValue());
        }
        if (str2.equals("video/avc")) {
            int i8 = 8;
            if (i7 >= 29) {
                if (wn2Var != null) {
                    oh9 d2 = u64.d(wn2Var.c, "video/avc");
                    if (!d2.isEmpty()) {
                        i8 = ((Integer) d2.get(0)).intValue();
                    }
                }
                int b2 = u64.b(mediaCodecInfo2, "video/avc", i8);
                if (b2 != -1) {
                    d.setInteger("profile", i8);
                    if (!d.containsKey("level")) {
                        d.setInteger("level", b2);
                    }
                }
            } else {
                if (i7 >= 26) {
                    if (i7 == 27) {
                        String str3 = Build.DEVICE;
                        if (str3.equals("ASUS_X00T_3") || str3.equals("TC77")) {
                            i3 = 24;
                            i2 = 1;
                        }
                    }
                    int b3 = u64.b(mediaCodecInfo2, "video/avc", 8);
                    if (b3 != -1) {
                        d.setInteger("profile", 8);
                        if (!d.containsKey("level")) {
                            d.setInteger("level", b3);
                        }
                        d.setInteger("latency", 1);
                    }
                } else {
                    i2 = 1;
                    i3 = 24;
                }
                if (i7 >= i3) {
                    int b4 = u64.b(mediaCodecInfo2, "video/avc", i2);
                    evh.q(b4 != -1 ? i2 : 0);
                    d.setInteger("profile", i2);
                    if (!d.containsKey("level")) {
                        d.setInteger("level", b4);
                    }
                }
            }
        }
        if (i7 < 31 || !wn2.h(wn2Var)) {
            d.setInteger("color-format", 2130708361);
        } else {
            if (i7 < 33 || !dv5.q(eph.a(mediaCodecInfo2.getCapabilitiesForType(str2).colorFormats)).contains(2130750114)) {
                throw a(dt4Var2, "Encoding HDR is not supported on this device.");
            }
            d.setInteger("color-format", 2130750114);
        }
        if (i7 >= 25) {
            d.setFloat("i-frame-interval", 1.0f);
            i = 1;
        } else {
            i = 1;
            d.setInteger("i-frame-interval", 1);
        }
        if (i7 >= 25) {
            d.setInteger("priority", i);
            if (i7 == 26) {
                d.setInteger("operating-rate", 30);
            } else {
                if (i7 >= 31 && i7 <= 34) {
                    String str4 = Build.SOC_MODEL;
                    if (str4.equals("SM8550") || str4.equals("SM7450") || str4.equals("SM6450") || str4.equals("SC9863A") || str4.equals("T612") || str4.equals("T606") || str4.equals("T603")) {
                        d.setInteger("operating-rate", 1000);
                    }
                }
                d.setInteger("operating-rate", ConnectionsManager.DEFAULT_DATACENTER_ID);
            }
        }
        if (i7 >= 35) {
            d.setInteger("importance", 2000);
            if (logSessionId != null) {
                vz.B(d, logSessionId);
            }
        }
        int i9 = fafVar.b;
        if (i7 >= 29 && i9 != -1) {
            d.setInteger("max-bframes", i9);
        }
        int i10 = fafVar.c;
        int i11 = fafVar.d;
        if (i7 >= 29 && i10 >= 0) {
            if (i11 > 0) {
                Locale locale = Locale.ROOT;
                j = h50.h(i10, i11, "android.generic.", "+");
            } else {
                Locale locale2 = Locale.ROOT;
                j = emb.j(i10, "android.generic.");
            }
            d.setString("ts-schema", j);
        }
        return new uc3(this.a, dt4Var4, d, mediaCodecInfo2.getName(), false, null);
    }
}
