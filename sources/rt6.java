// default package

import android.media.MediaCodecInfo;
import android.os.Build;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class rt6 {
    public static final HashMap a = new HashMap();

    public static void a(String str, ArrayList arrayList) {
        if ("audio/raw".equals(str)) {
            if (Build.VERSION.SDK_INT < 26 && Build.DEVICE.equals("R9") && arrayList.size() == 1 && ((it6) arrayList.get(0)).a.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                arrayList.add(it6.i("OMX.google.raw.decoder", "audio/raw", "audio/raw", null, false, true, false, false));
            }
            Collections.sort(arrayList, new a11(new ji6((byte) 11), (byte) 7));
        }
        if (Build.VERSION.SDK_INT >= 32 || arrayList.size() <= 1 || !"OMX.qti.audio.decoder.flac".equals(((it6) arrayList.get(0)).a)) {
            return;
        }
        arrayList.add((it6) arrayList.remove(0));
    }

    public static MediaCodecInfo.CodecProfileLevel b(int i, int i2) {
        MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
        codecProfileLevel.profile = i;
        codecProfileLevel.level = i2;
        return codecProfileLevel;
    }

    public static String c(dt4 dt4Var) {
        km2 e;
        boolean z;
        String str = dt4Var.t;
        if ("audio/eac3-joc".equals(str)) {
            if (Objects.equals(Build.MANUFACTURER, "Google")) {
                return null;
            }
            return "audio/eac3";
        }
        if ("audio/vnd.dts.hd".equals(str) || "audio/vnd.dts.uhd;profile=p2".equals(str)) {
            return "audio/vnd.dts";
        }
        if ("video/dolby-vision".equals(str) && (e = lm2.e(dt4Var)) != null && (z = e.c)) {
            evh.q(z);
            int i = e.a;
            if (i == 16 || i == 256) {
                return "video/hevc";
            }
            if (i == 512) {
                return "video/avc";
            }
            if (i == 1024) {
                wn2 wn2Var = dt4Var.L;
                if (wn2Var != null && wn2Var.c == 6 && wn2Var.b == 1) {
                    return null;
                }
                return "video/av01";
            }
        }
        if ("video/mv-hevc".equals(str)) {
            return "video/hevc";
        }
        return null;
    }

    public static String d(MediaCodecInfo mediaCodecInfo, String str, String str2) {
        for (String str3 : mediaCodecInfo.getSupportedTypes()) {
            if (str3.equalsIgnoreCase(str2)) {
                return str3;
            }
        }
        if (str2.equals("video/dolby-vision")) {
            if ("OMX.MS.HEVCDV.Decoder".equals(str)) {
                return "video/hevcdv";
            }
            if ("OMX.RTK.video.decoder".equals(str) || "OMX.realtek.video.decoder.tunneled".equals(str)) {
                return "video/dv_hevc";
            }
            return null;
        }
        if (str2.equals("video/mv-hevc")) {
            if ("c2.qti.mvhevc.decoder".equals(str) || "c2.qti.mvhevc.decoder.secure".equals(str)) {
                return "video/x-mvhevc";
            }
            return null;
        }
        if (str2.equals("audio/alac") && "OMX.lge.alac.decoder".equals(str)) {
            return "audio/x-lg-alac";
        }
        if (str2.equals("audio/flac") && "OMX.lge.flac.decoder".equals(str)) {
            return "audio/x-lg-flac";
        }
        if (str2.equals("audio/ac3") && "OMX.lge.ac3.decoder".equals(str)) {
            return "audio/lg-ac3";
        }
        return null;
    }

    public static synchronized List e(String str, boolean z, boolean z2) {
        synchronized (rt6.class) {
            nt6 nt6Var = new nt6(str, z, z2);
            HashMap hashMap = a;
            List list = (List) hashMap.get(nt6Var);
            if (list != null) {
                return list;
            }
            ArrayList f = f(nt6Var, new e51(z, z2, str.equals("video/mv-hevc")));
            if (z && f.isEmpty() && Build.VERSION.SDK_INT == 23) {
                f = f(nt6Var, new chi((byte) 22));
                if (!f.isEmpty()) {
                    cdg.g("MediaCodecUtil", "MediaCodecList API didn't list secure decoder for: " + str + ". Assuming: " + ((it6) f.get(0)).a);
                }
            }
            a(str, f);
            dv5 q = dv5.q(f);
            hashMap.put(nt6Var, q);
            return q;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ac, code lost:
    
        if (r3 != r11) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0068, code lost:
    
        if (r11 == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0059, code lost:
    
        if (r17 != false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00fe A[Catch: Exception -> 0x0148, TRY_ENTER, TryCatch #2 {Exception -> 0x0148, blocks: (B:3:0x000a, B:5:0x001f, B:7:0x0029, B:11:0x011d, B:12:0x002f, B:14:0x003f, B:42:0x00f6, B:45:0x00fe, B:47:0x0104, B:50:0x0125, B:51:0x0146), top: B:2:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0125 A[ADDED_TO_REGION, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList f(nt6 nt6Var, pt6 pt6Var) {
        boolean z;
        String str;
        int i;
        boolean j;
        boolean z2;
        nt6 nt6Var2 = nt6Var;
        boolean z3 = nt6Var2.b;
        try {
            ArrayList arrayList = new ArrayList();
            String str2 = nt6Var2.a;
            int p0 = pt6Var.p0();
            boolean M0 = pt6Var.M0();
            int i2 = 0;
            while (i2 < p0) {
                MediaCodecInfo d = pt6Var.d(i2);
                int i3 = Build.VERSION.SDK_INT;
                if (i3 < 29 || !d.isAlias()) {
                    String name = d.getName();
                    if (h(d, name, M0, str2)) {
                        int i4 = i2;
                        String d2 = d(d, name, str2);
                        if (d2 != null) {
                            try {
                                MediaCodecInfo.CodecCapabilities capabilitiesForType = d.getCapabilitiesForType(d2);
                                boolean v = pt6Var.v("tunneled-playback", d2, capabilitiesForType);
                                boolean j0 = pt6Var.j0("tunneled-playback", capabilitiesForType);
                                if (!nt6Var2.c) {
                                    if (!j0) {
                                        boolean v2 = pt6Var.v("secure-playback", d2, capabilitiesForType);
                                        boolean j02 = pt6Var.j0("secure-playback", capabilitiesForType);
                                        if (!z3) {
                                            if (!j02) {
                                                boolean i5 = i(d, str2);
                                                z = M0;
                                                try {
                                                    j = j(d, str2);
                                                    if (i3 >= 29) {
                                                        z2 = d.isVendor();
                                                    } else {
                                                        String c = iqg.c(d.getName());
                                                        z2 = (c.startsWith("omx.google.") || c.startsWith("c2.android.") || c.startsWith("c2.google.")) ? false : true;
                                                    }
                                                    if (!z) {
                                                        if (z3) {
                                                            boolean z4 = z2;
                                                            i = i4;
                                                            if (v2) {
                                                                str = name;
                                                                try {
                                                                    arrayList.add(it6.i(name + ".secure", str2, d2, capabilitiesForType, i5, j, z4, true));
                                                                    break;
                                                                } catch (Exception e) {
                                                                    e = e;
                                                                    if (Build.VERSION.SDK_INT != 23) {
                                                                    }
                                                                    cdg.d("MediaCodecUtil", "Failed to query codec " + str + " (" + d2 + ")");
                                                                    throw e;
                                                                }
                                                            }
                                                            continue;
                                                        }
                                                    }
                                                    i = i4;
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    str = name;
                                                    i = i4;
                                                    if (Build.VERSION.SDK_INT != 23 || arrayList.isEmpty()) {
                                                        cdg.d("MediaCodecUtil", "Failed to query codec " + str + " (" + d2 + ")");
                                                        throw e;
                                                    }
                                                    cdg.d("MediaCodecUtil", "Skipping codec " + str + " (failed to query capabilities)");
                                                    i2 = i + 1;
                                                    nt6Var2 = nt6Var;
                                                    M0 = z;
                                                }
                                                try {
                                                    arrayList.add(it6.i(name, str2, d2, capabilitiesForType, i5, j, z2, false));
                                                } catch (Exception e3) {
                                                    e = e3;
                                                    str = name;
                                                    if (Build.VERSION.SDK_INT != 23) {
                                                    }
                                                    cdg.d("MediaCodecUtil", "Failed to query codec " + str + " (" + d2 + ")");
                                                    throw e;
                                                }
                                            }
                                        }
                                    }
                                }
                            } catch (Exception e4) {
                                e = e4;
                                z = M0;
                                str = name;
                            }
                            i2 = i + 1;
                            nt6Var2 = nt6Var;
                            M0 = z;
                        }
                        z = M0;
                        i = i4;
                        i2 = i + 1;
                        nt6Var2 = nt6Var;
                        M0 = z;
                    }
                }
                z = M0;
                i = i2;
                i2 = i + 1;
                nt6Var2 = nt6Var;
                M0 = z;
            }
            return arrayList;
        } catch (Exception e5) {
            throw new ot6("Failed to query underlying media codecs", e5);
        }
    }

    public static oh9 g(dt4 dt4Var, boolean z, boolean z2) {
        Iterable e;
        List e2 = e(dt4Var.t, z, z2);
        String c = c(dt4Var);
        if (c == null) {
            xr4 xr4Var = dv5.b;
            e = oh9.e;
        } else {
            e = e(c, z, z2);
        }
        bv5 p = dv5.p();
        p.d(e2);
        p.d(e);
        return p.g();
    }

    public static boolean h(MediaCodecInfo mediaCodecInfo, String str, boolean z, String str2) {
        if (mediaCodecInfo.isEncoder()) {
            return false;
        }
        if (!z && str.endsWith(".secure")) {
            return false;
        }
        int i = Build.VERSION.SDK_INT;
        if (i < 24 && (("OMX.SEC.aac.dec".equals(str) || "OMX.Exynos.AAC.Decoder".equals(str)) && "samsung".equals(Build.MANUFACTURER))) {
            String str3 = Build.DEVICE;
            if (str3.startsWith("zeroflte") || str3.startsWith("zerolte") || str3.startsWith("zenlte") || "SC-05G".equals(str3) || "marinelteatt".equals(str3) || "404SC".equals(str3) || "SC-04G".equals(str3) || "SCV31".equals(str3)) {
                return false;
            }
        }
        return (i == 23 && "audio/eac3-joc".equals(str2) && "OMX.MTK.AUDIO.DECODER.DSPAC3".equals(str)) ? false : true;
    }

    public static boolean i(MediaCodecInfo mediaCodecInfo, String str) {
        return Build.VERSION.SDK_INT >= 29 ? mediaCodecInfo.isHardwareAccelerated() : !j(mediaCodecInfo, str);
    }

    public static boolean j(MediaCodecInfo mediaCodecInfo, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            return mediaCodecInfo.isSoftwareOnly();
        }
        if (sm7.i(str)) {
            return true;
        }
        String c = iqg.c(mediaCodecInfo.getName());
        if (c.startsWith("arc.")) {
            return false;
        }
        if (c.startsWith("omx.google.") || c.startsWith("omx.ffmpeg.")) {
            return true;
        }
        if ((c.startsWith("omx.sec.") && c.contains(".sw.")) || c.equals("omx.qcom.video.decoder.hevcswvdec") || c.startsWith("c2.android.") || c.startsWith("c2.google.")) {
            return true;
        }
        return (c.startsWith("omx.") || c.startsWith("c2.")) ? false : true;
    }
}
