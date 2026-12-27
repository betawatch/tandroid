// default package

import android.media.MediaCodecInfo;
import android.os.Build;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class p07 {
    public static final HashMap a = new HashMap();

    public static void a(String str, ArrayList arrayList) {
        if ("audio/raw".equals(str)) {
            if (Build.VERSION.SDK_INT < 26 && Build.DEVICE.equals("R9") && arrayList.size() == 1 && ((g07) arrayList.get(0)).a.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                arrayList.add(g07.i("OMX.google.raw.decoder", "audio/raw", "audio/raw", null, false, true, false, false));
            }
            Collections.sort(arrayList, new c21(new po6((byte) 11), (byte) 7));
        }
        if (Build.VERSION.SDK_INT >= 32 || arrayList.size() <= 1 || !"OMX.qti.audio.decoder.flac".equals(((g07) arrayList.get(0)).a)) {
            return;
        }
        arrayList.add((g07) arrayList.remove(0));
    }

    public static MediaCodecInfo.CodecProfileLevel b(int i, int i2) {
        MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
        codecProfileLevel.profile = i;
        codecProfileLevel.level = i2;
        return codecProfileLevel;
    }

    public static String c(cx4 cx4Var) {
        zo2 e;
        boolean z;
        String str = cx4Var.t;
        if ("audio/eac3-joc".equals(str)) {
            if (Objects.equals(Build.MANUFACTURER, "Google")) {
                return null;
            }
            return "audio/eac3";
        }
        if ("audio/vnd.dts.hd".equals(str) || "audio/vnd.dts.uhd;profile=p2".equals(str)) {
            return "audio/vnd.dts";
        }
        if ("video/dolby-vision".equals(str) && (e = ap2.e(cx4Var)) != null && (z = e.c)) {
            i4h.q(z);
            int i = e.a;
            if (i == 16 || i == 256) {
                return "video/hevc";
            }
            if (i == 512) {
                return "video/avc";
            }
            if (i == 1024) {
                lq2 lq2Var = cx4Var.L;
                if (lq2Var != null && lq2Var.c == 6 && lq2Var.b == 1) {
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
        synchronized (p07.class) {
            l07 l07Var = new l07(str, z, z2);
            HashMap hashMap = a;
            List list = (List) hashMap.get(l07Var);
            if (list != null) {
                return list;
            }
            ArrayList f = f(l07Var, new h61(z, z2, str.equals("video/mv-hevc")));
            if (z && f.isEmpty() && Build.VERSION.SDK_INT == 23) {
                f = f(l07Var, new ceh((byte) 22));
                if (!f.isEmpty()) {
                    rmf.g("MediaCodecUtil", "MediaCodecList API didn't list secure decoder for: " + str + ". Assuming: " + ((g07) f.get(0)).a);
                }
            }
            a(str, f);
            t06 q = t06.q(f);
            hashMap.put(l07Var, q);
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
    public static ArrayList f(l07 l07Var, n07 n07Var) {
        boolean z;
        String str;
        int i;
        boolean j;
        boolean z2;
        l07 l07Var2 = l07Var;
        boolean z3 = l07Var2.b;
        try {
            ArrayList arrayList = new ArrayList();
            String str2 = l07Var2.a;
            int s0 = n07Var.s0();
            boolean c1 = n07Var.c1();
            int i2 = 0;
            while (i2 < s0) {
                MediaCodecInfo e = n07Var.e(i2);
                int i3 = Build.VERSION.SDK_INT;
                if (i3 < 29 || !e.isAlias()) {
                    String name = e.getName();
                    if (h(e, name, c1, str2)) {
                        int i4 = i2;
                        String d = d(e, name, str2);
                        if (d != null) {
                            try {
                                MediaCodecInfo.CodecCapabilities capabilitiesForType = e.getCapabilitiesForType(d);
                                boolean v = n07Var.v("tunneled-playback", d, capabilitiesForType);
                                boolean j0 = n07Var.j0("tunneled-playback", capabilitiesForType);
                                if (!l07Var2.c) {
                                    if (!j0) {
                                        boolean v2 = n07Var.v("secure-playback", d, capabilitiesForType);
                                        boolean j02 = n07Var.j0("secure-playback", capabilitiesForType);
                                        if (!z3) {
                                            if (!j02) {
                                                boolean i5 = i(e, str2);
                                                z = c1;
                                                try {
                                                    j = j(e, str2);
                                                    if (i3 >= 29) {
                                                        z2 = e.isVendor();
                                                    } else {
                                                        String c = xzf.c(e.getName());
                                                        z2 = (c.startsWith("omx.google.") || c.startsWith("c2.android.") || c.startsWith("c2.google.")) ? false : true;
                                                    }
                                                    if (!z) {
                                                        if (z3) {
                                                            boolean z4 = z2;
                                                            i = i4;
                                                            if (v2) {
                                                                str = name;
                                                                try {
                                                                    arrayList.add(g07.i(name + ".secure", str2, d, capabilitiesForType, i5, j, z4, true));
                                                                    break;
                                                                } catch (Exception e2) {
                                                                    e = e2;
                                                                    if (Build.VERSION.SDK_INT != 23) {
                                                                    }
                                                                    rmf.d("MediaCodecUtil", "Failed to query codec " + str + " (" + d + ")");
                                                                    throw e;
                                                                }
                                                            }
                                                            continue;
                                                        }
                                                    }
                                                    i = i4;
                                                } catch (Exception e3) {
                                                    e = e3;
                                                    str = name;
                                                    i = i4;
                                                    if (Build.VERSION.SDK_INT != 23 || arrayList.isEmpty()) {
                                                        rmf.d("MediaCodecUtil", "Failed to query codec " + str + " (" + d + ")");
                                                        throw e;
                                                    }
                                                    rmf.d("MediaCodecUtil", "Skipping codec " + str + " (failed to query capabilities)");
                                                    i2 = i + 1;
                                                    l07Var2 = l07Var;
                                                    c1 = z;
                                                }
                                                try {
                                                    arrayList.add(g07.i(name, str2, d, capabilitiesForType, i5, j, z2, false));
                                                } catch (Exception e4) {
                                                    e = e4;
                                                    str = name;
                                                    if (Build.VERSION.SDK_INT != 23) {
                                                    }
                                                    rmf.d("MediaCodecUtil", "Failed to query codec " + str + " (" + d + ")");
                                                    throw e;
                                                }
                                            }
                                        }
                                    }
                                }
                            } catch (Exception e5) {
                                e = e5;
                                z = c1;
                                str = name;
                            }
                            i2 = i + 1;
                            l07Var2 = l07Var;
                            c1 = z;
                        }
                        z = c1;
                        i = i4;
                        i2 = i + 1;
                        l07Var2 = l07Var;
                        c1 = z;
                    }
                }
                z = c1;
                i = i2;
                i2 = i + 1;
                l07Var2 = l07Var;
                c1 = z;
            }
            return arrayList;
        } catch (Exception e6) {
            throw new m07("Failed to query underlying media codecs", e6);
        }
    }

    public static tq9 g(cx4 cx4Var, boolean z, boolean z2) {
        Iterable e;
        List e2 = e(cx4Var.t, z, z2);
        String c = c(cx4Var);
        if (c == null) {
            vv4 vv4Var = t06.b;
            e = tq9.e;
        } else {
            e = e(c, z, z2);
        }
        r06 p = t06.p();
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
        if (vt7.i(str)) {
            return true;
        }
        String c = xzf.c(mediaCodecInfo.getName());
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
