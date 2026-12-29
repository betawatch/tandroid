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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class pd3 implements jm2 {
    public final Context a;
    public final boolean b;

    public pd3(f51 f51Var) {
        this.a = (Context) f51Var.c;
        this.b = f51Var.b;
    }

    public static cb4 a(et4 et4Var, String str) {
        return cb4.c(new IllegalArgumentException(str), 4003, new i64(et4Var.toString(), (String) null, xn7.m(et4Var.t), false));
    }

    public static cb4 d(et4 et4Var, boolean z) {
        String str;
        xn2 xn2Var = et4Var.L;
        if (z && xn2.h(xn2Var)) {
            str = "No MIME type is supported by both encoder and muxer. Requested HDR colorInfo: " + xn2Var;
        } else {
            str = "No MIME type is supported by both encoder and muxer.";
        }
        return cb4.c(new IllegalArgumentException(str), 4003, new i64(et4Var.toString(), (String) null, z, false));
    }

    public static fv5 e(fv5 fv5Var, nd3 nd3Var) {
        ArrayList arrayList = new ArrayList(fv5Var.size());
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < fv5Var.size(); i2++) {
            MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) fv5Var.get(i2);
            int a = nd3Var.a(mediaCodecInfo);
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
        return fv5.q(arrayList);
    }

    @Override // jm2
    public final vc3 b(et4 et4Var, LogSessionId logSessionId) {
        c57 c57Var;
        if (et4Var.k == -1) {
            dt4 a = et4Var.a();
            a.i = 131072;
            et4Var = new et4(a);
        }
        String str = et4Var.t;
        if (str == null) {
            throw d(et4Var, false);
        }
        MediaFormat d = pe.d(et4Var);
        fv5 e = v64.e(str);
        if (e.isEmpty()) {
            throw a(et4Var, "No audio media codec found");
        }
        MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) e.get(0);
        int i = et4Var.P;
        if (e.isEmpty()) {
            c57Var = null;
        } else {
            ArrayList arrayList = new ArrayList(e.size());
            int i2 = Integer.MAX_VALUE;
            for (int i3 = 0; i3 < e.size(); i3++) {
                MediaCodecInfo mediaCodecInfo2 = (MediaCodecInfo) e.get(i3);
                int abs = Math.abs(v64.c(mediaCodecInfo2, str, i) - i);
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
            MediaCodecInfo mediaCodecInfo3 = (MediaCodecInfo) fv5.q(arrayList).get(0);
            int c = v64.c(mediaCodecInfo3, str, i);
            dt4 a2 = et4Var.a();
            a2.O = c;
            c57Var = new c57(mediaCodecInfo3, new et4(a2), (byte) 23);
        }
        if (c57Var != null) {
            mediaCodecInfo = (MediaCodecInfo) c57Var.b;
            et4Var = (et4) c57Var.c;
            d = pe.d(et4Var);
        }
        et4 et4Var2 = et4Var;
        MediaFormat mediaFormat = d;
        if (Build.VERSION.SDK_INT >= 35 && logSessionId != null) {
            vz.B(mediaFormat, logSessionId);
        }
        return new vc3(this.a, et4Var2, mediaFormat, mediaCodecInfo.getName(), false, null);
    }

    @Override // jm2
    public final boolean c() {
        aef aefVar = aef.e;
        return !aefVar.equals(aefVar);
    }

    @Override // jm2
    public final boolean f() {
        return !true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jm2
    public final vc3 i(et4 et4Var, LogSessionId logSessionId) {
        fv5 g;
        int i;
        String j;
        int i2;
        int i3;
        et4 et4Var2 = et4Var;
        if (et4Var2.F == -1.0f || (Build.VERSION.SDK_INT < 30 && Build.DEVICE.equals("joyeuse"))) {
            dt4 a = et4Var2.a();
            a.a(30.0f);
            et4Var2 = new et4(a);
        }
        final int i4 = et4Var2.B;
        final int i5 = et4Var2.A;
        final String str = et4Var2.t;
        xn2 xn2Var = et4Var2.L;
        if (str == null) {
            throw d(et4Var2, true);
        }
        byte b = 0;
        wyh.f(i5 != -1);
        wyh.f(i4 != -1);
        wyh.f(et4Var2.G == 0);
        int i6 = et4Var2.i;
        fv5 e = v64.e(str);
        ut8 ut8Var = new ut8() { // from class: u64
            @Override // ut8
            public final boolean apply(Object obj) {
                boolean z;
                MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) obj;
                wt wtVar = v64.a;
                int i7 = Build.VERSION.SDK_INT;
                if (i7 >= 29) {
                    return pe.o(mediaCodecInfo);
                }
                if (i7 >= 29) {
                    z = pe.q(mediaCodecInfo);
                } else {
                    if (!xn7.i(str)) {
                        String c = aug.c(mediaCodecInfo.getName());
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
        Iterable o16Var = new o16(e, ut8Var);
        if (o16Var instanceof Collection) {
            g = fv5.q((Collection) o16Var);
        } else {
            p16 p16Var = (p16) o16Var.iterator();
            if (p16Var.hasNext()) {
                Object next = p16Var.next();
                if (p16Var.hasNext()) {
                    dv5 dv5Var = new dv5(4);
                    dv5Var.c(next);
                    while (p16Var.hasNext()) {
                        dv5Var.c(p16Var.next());
                    }
                    g = dv5Var.g();
                } else {
                    g = fv5.u(next);
                }
            } else {
                g = gj9.e;
            }
        }
        if (!g.isEmpty()) {
            e = g;
        }
        od3 od3Var = null;
        if (!e.isEmpty()) {
            fv5 q = (Build.VERSION.SDK_INT < 33 || !xn2.h(xn2Var)) ? fv5.q(e) : e(e, new f92((Object) str, (Object) xn2Var, (byte) 22));
            if (!q.isEmpty()) {
                final boolean z = this.b;
                fv5 e2 = e(q, new nd3() { // from class: md3
                    @Override // nd3
                    public final int a(MediaCodecInfo mediaCodecInfo) {
                        String str2 = str;
                        int i7 = i5;
                        int i8 = i4;
                        Size g2 = v64.g(mediaCodecInfo, str2, i7, i8);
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
                    Size g2 = v64.g((MediaCodecInfo) e2.get(0), str, i5, i4);
                    g2.getClass();
                    int width = g2.getWidth();
                    int height = g2.getHeight();
                    dt4 a2 = et4Var2.a();
                    a2.z = width;
                    a2.A = height;
                    et4 et4Var3 = new et4(a2);
                    if (i6 != -1) {
                        tgg.b("DefaultEncoderFactory", "Using bitrate from requested Format");
                    } else {
                        tgg.b("DefaultEncoderFactory", "Using Kush Gauge bitrate");
                        i6 = (int) (width * height * et4Var2.F * 0.07d * 2.0d);
                    }
                    dt4 a3 = et4Var3.a();
                    fv5 e3 = e(e2, new oi((Object) str, i6, (byte) 7));
                    if (!e3.isEmpty()) {
                        fv5 e4 = e(e3, new ld3(str, b));
                        if (!e4.isEmpty()) {
                            MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) e4.get(0);
                            MediaCodecInfo.VideoCapabilities videoCapabilities = mediaCodecInfo.getCapabilitiesForType(str).getVideoCapabilities();
                            videoCapabilities.getClass();
                            int intValue = videoCapabilities.getBitrateRange().clamp(Integer.valueOf(i6)).intValue();
                            a3.i = intValue;
                            od3Var = new od3(mediaCodecInfo, new et4(a3), new aef(intValue, -1, -1, -1));
                        }
                    }
                }
            }
        }
        if (od3Var == null) {
            throw a(et4Var2, "The requested video encoding format is not supported.");
        }
        MediaCodecInfo mediaCodecInfo2 = (MediaCodecInfo) od3Var.b;
        et4 et4Var4 = (et4) od3Var.c;
        aef aefVar = od3Var.h;
        String str2 = et4Var4.t;
        str2.getClass();
        MediaFormat d = pe.d(et4Var4);
        d.setInteger("bitrate-mode", 1);
        d.setInteger("frame-rate", Math.round(et4Var4.F));
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 24 && xn2.h(xn2Var)) {
            xn2Var.getClass();
            d.setInteger("profile", ((Integer) v64.d(xn2Var.c, str2).get(0)).intValue());
        }
        if (str2.equals("video/avc")) {
            int i8 = 8;
            if (i7 >= 29) {
                if (xn2Var != null) {
                    gj9 d2 = v64.d(xn2Var.c, "video/avc");
                    if (!d2.isEmpty()) {
                        i8 = ((Integer) d2.get(0)).intValue();
                    }
                }
                int b2 = v64.b(mediaCodecInfo2, "video/avc", i8);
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
                    int b3 = v64.b(mediaCodecInfo2, "video/avc", 8);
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
                    int b4 = v64.b(mediaCodecInfo2, "video/avc", i2);
                    wyh.q(b4 != -1 ? i2 : 0);
                    d.setInteger("profile", i2);
                    if (!d.containsKey("level")) {
                        d.setInteger("level", b4);
                    }
                }
            }
        }
        if (i7 < 31 || !xn2.h(xn2Var)) {
            d.setInteger("color-format", 2130708361);
        } else {
            if (i7 < 33 || !fv5.q(xsh.a(mediaCodecInfo2.getCapabilitiesForType(str2).colorFormats)).contains(2130750114)) {
                throw a(et4Var2, "Encoding HDR is not supported on this device.");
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
        int i9 = aefVar.b;
        if (i7 >= 29 && i9 != -1) {
            d.setInteger("max-bframes", i9);
        }
        int i10 = aefVar.c;
        int i11 = aefVar.d;
        if (i7 >= 29 && i10 >= 0) {
            if (i11 > 0) {
                Locale locale = Locale.ROOT;
                j = h50.h(i10, i11, "android.generic.", "+");
            } else {
                Locale locale2 = Locale.ROOT;
                j = mob.j(i10, "android.generic.");
            }
            d.setString("ts-schema", j);
        }
        return new vc3(this.a, et4Var4, d, mediaCodecInfo2.getName(), false, null);
    }
}
