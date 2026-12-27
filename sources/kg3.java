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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class kg3 implements wo2 {
    public final Context a;
    public final boolean b;

    public kg3(g61 g61Var) {
        this.a = (Context) g61Var.c;
        this.b = g61Var.b;
    }

    public static pe4 b(bx4 bx4Var, String str) {
        return pe4.c(new IllegalArgumentException(str), 4003, new w94(bx4Var.toString(), (String) null, ht7.m(bx4Var.t), false));
    }

    public static pe4 f(bx4 bx4Var, boolean z) {
        String str;
        kq2 kq2Var = bx4Var.L;
        if (z && kq2.h(kq2Var)) {
            str = "No MIME type is supported by both encoder and muxer. Requested HDR colorInfo: " + kq2Var;
        } else {
            str = "No MIME type is supported by both encoder and muxer.";
        }
        return pe4.c(new IllegalArgumentException(str), 4003, new w94(bx4Var.toString(), (String) null, z, false));
    }

    public static r06 g(r06 r06Var, ig3 ig3Var) {
        ArrayList arrayList = new ArrayList(r06Var.size());
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < r06Var.size(); i2++) {
            MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) r06Var.get(i2);
            int a = ig3Var.a(mediaCodecInfo);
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
        return r06.q(arrayList);
    }

    @Override // wo2
    public final qf3 a(bx4 bx4Var, LogSessionId logSessionId) {
        rl2 rl2Var;
        if (bx4Var.k == -1) {
            ax4 a = bx4Var.a();
            a.i = 131072;
            bx4Var = new bx4(a);
        }
        String str = bx4Var.t;
        boolean z = false;
        if (str == null) {
            throw f(bx4Var, false);
        }
        MediaFormat d = te.d(bx4Var);
        r06 e = ja4.e(str);
        if (e.isEmpty()) {
            throw b(bx4Var, "No audio media codec found");
        }
        MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) e.get(0);
        int i = bx4Var.P;
        if (e.isEmpty()) {
            rl2Var = null;
        } else {
            ArrayList arrayList = new ArrayList(e.size());
            int i2 = Integer.MAX_VALUE;
            for (int i3 = 0; i3 < e.size(); i3++) {
                MediaCodecInfo mediaCodecInfo2 = (MediaCodecInfo) e.get(i3);
                int abs = Math.abs(ja4.c(mediaCodecInfo2, str, i) - i);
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
            MediaCodecInfo mediaCodecInfo3 = (MediaCodecInfo) r06.q(arrayList).get(0);
            int c = ja4.c(mediaCodecInfo3, str, i);
            ax4 a2 = bx4Var.a();
            a2.O = c;
            rl2Var = new rl2(mediaCodecInfo3, new bx4(a2), z, (byte) 21);
        }
        if (rl2Var != null) {
            mediaCodecInfo = (MediaCodecInfo) rl2Var.b;
            bx4Var = (bx4) rl2Var.c;
            d = te.d(bx4Var);
        }
        bx4 bx4Var2 = bx4Var;
        MediaFormat mediaFormat = d;
        if (Build.VERSION.SDK_INT >= 35 && logSessionId != null) {
            k00.B(mediaFormat, logSessionId);
        }
        return new qf3(this.a, bx4Var2, mediaFormat, mediaCodecInfo.getName(), false, null);
    }

    @Override // wo2
    public final boolean c() {
        fie fieVar = fie.e;
        return !fieVar.equals(fieVar);
    }

    @Override // wo2
    public final boolean d() {
        return !true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // wo2
    public final qf3 e(bx4 bx4Var, LogSessionId logSessionId) {
        r06 g;
        int i;
        String i2;
        int i3;
        int i4;
        bx4 bx4Var2 = bx4Var;
        if (bx4Var2.F == -1.0f || (Build.VERSION.SDK_INT < 30 && Build.DEVICE.equals("joyeuse"))) {
            ax4 a = bx4Var2.a();
            a.a(30.0f);
            bx4Var2 = new bx4(a);
        }
        final int i5 = bx4Var2.B;
        final int i6 = bx4Var2.A;
        final String str = bx4Var2.t;
        kq2 kq2Var = bx4Var2.L;
        if (str == null) {
            throw f(bx4Var2, true);
        }
        byte b = 0;
        v2h.f(i6 != -1);
        v2h.f(i5 != -1);
        v2h.f(bx4Var2.G == 0);
        int i7 = bx4Var2.i;
        r06 e = ja4.e(str);
        nz8 nz8Var = new nz8() { // from class: ia4
            @Override // nz8
            public final boolean apply(Object obj) {
                boolean z;
                MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) obj;
                ku kuVar = ja4.a;
                int i8 = Build.VERSION.SDK_INT;
                if (i8 >= 29) {
                    return te.o(mediaCodecInfo);
                }
                if (i8 >= 29) {
                    z = te.q(mediaCodecInfo);
                } else {
                    if (!ht7.i(str)) {
                        String c = jyf.c(mediaCodecInfo.getName());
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
        Iterable d76Var = new d76(e, nz8Var);
        if (d76Var instanceof Collection) {
            g = r06.q((Collection) d76Var);
        } else {
            e76 e76Var = (e76) d76Var.iterator();
            if (e76Var.hasNext()) {
                Object next = e76Var.next();
                if (e76Var.hasNext()) {
                    p06 p06Var = new p06(4);
                    p06Var.c(next);
                    while (e76Var.hasNext()) {
                        p06Var.c(e76Var.next());
                    }
                    g = p06Var.g();
                } else {
                    g = r06.u(next);
                }
            } else {
                g = up9.e;
            }
        }
        if (!g.isEmpty()) {
            e = g;
        }
        jg3 jg3Var = null;
        if (!e.isEmpty()) {
            r06 q = (Build.VERSION.SDK_INT < 33 || !kq2.h(kq2Var)) ? r06.q(e) : g(e, new db2((Object) str, (Object) kq2Var, (byte) 22));
            if (!q.isEmpty()) {
                final boolean z = this.b;
                r06 g2 = g(q, new ig3() { // from class: hg3
                    @Override // ig3
                    public final int a(MediaCodecInfo mediaCodecInfo) {
                        String str2 = str;
                        int i8 = i6;
                        int i9 = i5;
                        Size g3 = ja4.g(mediaCodecInfo, str2, i8, i9);
                        if (g3 == null) {
                            return ConnectionsManager.DEFAULT_DATACENTER_ID;
                        }
                        if (z) {
                            return Math.abs((i8 * i9) - (g3.getHeight() * g3.getWidth()));
                        }
                        if (g3.getWidth() == i8 && g3.getHeight() == i9) {
                            return 0;
                        }
                        return ConnectionsManager.DEFAULT_DATACENTER_ID;
                    }
                });
                if (!g2.isEmpty()) {
                    Size g3 = ja4.g((MediaCodecInfo) g2.get(0), str, i6, i5);
                    g3.getClass();
                    int width = g3.getWidth();
                    int height = g3.getHeight();
                    ax4 a2 = bx4Var2.a();
                    a2.z = width;
                    a2.A = height;
                    bx4 bx4Var3 = new bx4(a2);
                    if (i7 != -1) {
                        flf.b("DefaultEncoderFactory", "Using bitrate from requested Format");
                    } else {
                        flf.b("DefaultEncoderFactory", "Using Kush Gauge bitrate");
                        i7 = (int) (width * height * bx4Var2.F * 0.07d * 2.0d);
                    }
                    ax4 a3 = bx4Var3.a();
                    r06 g4 = g(g2, new qi((Object) str, i7, (byte) 7));
                    if (!g4.isEmpty()) {
                        r06 g5 = g(g4, new gg3(str, b));
                        if (!g5.isEmpty()) {
                            MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) g5.get(0);
                            MediaCodecInfo.VideoCapabilities videoCapabilities = mediaCodecInfo.getCapabilitiesForType(str).getVideoCapabilities();
                            videoCapabilities.getClass();
                            int intValue = videoCapabilities.getBitrateRange().clamp(Integer.valueOf(i7)).intValue();
                            a3.i = intValue;
                            jg3Var = new jg3(mediaCodecInfo, new bx4(a3), new fie(intValue, -1, -1, -1));
                        }
                    }
                }
            }
        }
        if (jg3Var == null) {
            throw b(bx4Var2, "The requested video encoding format is not supported.");
        }
        MediaCodecInfo mediaCodecInfo2 = (MediaCodecInfo) jg3Var.b;
        bx4 bx4Var4 = (bx4) jg3Var.c;
        fie fieVar = jg3Var.r;
        String str2 = bx4Var4.t;
        str2.getClass();
        MediaFormat d = te.d(bx4Var4);
        d.setInteger("bitrate-mode", 1);
        d.setInteger("frame-rate", Math.round(bx4Var4.F));
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 24 && kq2.h(kq2Var)) {
            kq2Var.getClass();
            d.setInteger("profile", ((Integer) ja4.d(kq2Var.c, str2).get(0)).intValue());
        }
        if (str2.equals("video/avc")) {
            int i9 = 8;
            if (i8 >= 29) {
                if (kq2Var != null) {
                    up9 d2 = ja4.d(kq2Var.c, "video/avc");
                    if (!d2.isEmpty()) {
                        i9 = ((Integer) d2.get(0)).intValue();
                    }
                }
                int b2 = ja4.b(mediaCodecInfo2, "video/avc", i9);
                if (b2 != -1) {
                    d.setInteger("profile", i9);
                    if (!d.containsKey("level")) {
                        d.setInteger("level", b2);
                    }
                }
            } else {
                if (i8 >= 26) {
                    if (i8 == 27) {
                        String str3 = Build.DEVICE;
                        if (str3.equals("ASUS_X00T_3") || str3.equals("TC77")) {
                            i4 = 24;
                            i3 = 1;
                        }
                    }
                    int b3 = ja4.b(mediaCodecInfo2, "video/avc", 8);
                    if (b3 != -1) {
                        d.setInteger("profile", 8);
                        if (!d.containsKey("level")) {
                            d.setInteger("level", b3);
                        }
                        d.setInteger("latency", 1);
                    }
                } else {
                    i3 = 1;
                    i4 = 24;
                }
                if (i8 >= i4) {
                    int b4 = ja4.b(mediaCodecInfo2, "video/avc", i3);
                    v2h.q(b4 != -1 ? i3 : 0);
                    d.setInteger("profile", i3);
                    if (!d.containsKey("level")) {
                        d.setInteger("level", b4);
                    }
                }
            }
        }
        if (i8 < 31 || !kq2.h(kq2Var)) {
            d.setInteger("color-format", 2130708361);
        } else {
            if (i8 < 33 || !r06.q(lwg.a(mediaCodecInfo2.getCapabilitiesForType(str2).colorFormats)).contains(2130750114)) {
                throw b(bx4Var2, "Encoding HDR is not supported on this device.");
            }
            d.setInteger("color-format", 2130750114);
        }
        if (i8 >= 25) {
            d.setFloat("i-frame-interval", 1.0f);
            i = 1;
        } else {
            i = 1;
            d.setInteger("i-frame-interval", 1);
        }
        if (i8 >= 25) {
            d.setInteger("priority", i);
            if (i8 == 26) {
                d.setInteger("operating-rate", 30);
            } else {
                if (i8 >= 31 && i8 <= 34) {
                    String str4 = Build.SOC_MODEL;
                    if (str4.equals("SM8550") || str4.equals("SM7450") || str4.equals("SM6450") || str4.equals("SC9863A") || str4.equals("T612") || str4.equals("T606") || str4.equals("T603")) {
                        d.setInteger("operating-rate", 1000);
                    }
                }
                d.setInteger("operating-rate", ConnectionsManager.DEFAULT_DATACENTER_ID);
            }
        }
        if (i8 >= 35) {
            d.setInteger("importance", 2000);
            if (logSessionId != null) {
                k00.B(d, logSessionId);
            }
        }
        int i10 = fieVar.b;
        if (i8 >= 29 && i10 != -1) {
            d.setInteger("max-bframes", i10);
        }
        int i11 = fieVar.c;
        int i12 = fieVar.d;
        if (i8 >= 29 && i11 >= 0) {
            if (i12 > 0) {
                Locale locale = Locale.ROOT;
                i2 = w50.h(i11, i12, "android.generic.", "+");
            } else {
                Locale locale2 = Locale.ROOT;
                i2 = uwb.i(i11, "android.generic.");
            }
            d.setString("ts-schema", i2);
        }
        return new qf3(this.a, bx4Var4, d, mediaCodecInfo2.getName(), false, null);
    }
}
