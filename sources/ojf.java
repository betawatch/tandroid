// default package

import android.app.UiModeManager;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.Display;
import android.view.WindowManager;
import j$.util.DesugarTimeZone;
import j$.util.Objects;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class ojf {
    public static final String a;
    public static final byte[] b;
    public static final long[] c;
    public static final Pattern d;
    public static final Pattern e;
    public static final Pattern f;
    public static HashMap g;
    public static final String[] h;
    public static final String[] i;
    public static final int[] j;
    public static final int[] k;
    public static final int[] l;

    static {
        String str = Build.DEVICE;
        String str2 = Build.MANUFACTURER;
        a = str + ", " + Build.MODEL + ", " + str2 + ", " + Build.VERSION.SDK_INT;
        b = new byte[0];
        c = new long[0];
        d = Pattern.compile("(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt ](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)?))?");
        e = Pattern.compile("^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
        Pattern.compile("%([A-Fa-f0-9]{2})");
        f = Pattern.compile("(?:.*\\.)?isml?(?:/(manifest(.*))?)?", 2);
        h = new String[]{"alb", "sq", "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", "zh", "cze", "cs", "dut", "nl", "ger", "de", "gre", "el", "fre", "fr", "geo", "ka", "ice", "is", "mac", "mk", "mao", "mi", "may", "ms", "per", "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", "id", "ms-ind", "iw", "he", "heb", "he", "ji", "yi", "arb", "ar-arb", "in", "ms-ind", "ind", "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi", "ak-twi", "bs", "hbs-bos", "bos", "hbs-bos", "hr", "hbs-hrv", "hrv", "hbs-hrv", "sr", "hbs-srp", "srp", "hbs-srp", "cmn", "zh-cmn", "hak", "zh-hak", "nan", "zh-nan", "hsn", "zh-hsn"};
        i = new String[]{"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};
        j = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
        k = new int[]{0, 4129, 8258, 12387, 16516, 20645, 24774, 28903, 33032, 37161, 41290, 45419, 49548, 53677, 57806, 61935};
        l = new int[]{0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, jq7.w1, jq7.D1, jq7.J1, jq7.F1, jq7.s1, jq7.r1, 98, 101, 72, 79, 70, 65, 84, 83, 90, 93, jq7.A3, jq7.H3, jq7.N3, jq7.J3, jq7.a4, jq7.Z3, jq7.Q3, jq7.T3, jq7.s3, jq7.z3, jq7.r3, jq7.m3, jq7.Z2, jq7.Y2, jq7.f3, jq7.i3, jq7.Z1, jq7.g2, jq7.n2, jq7.i2, jq7.V1, jq7.U1, jq7.N1, jq7.Q1, jq7.x2, jq7.E2, jq7.v2, jq7.q2, jq7.J2, jq7.I2, jq7.P2, jq7.S2, jq7.c3, jq7.V2, jq7.e3, jq7.j3, jq7.v3, jq7.w3, jq7.q3, jq7.n3, jq7.d4, jq7.W3, 241, jq7.U3, jq7.D3, jq7.E3, jq7.M3, 234, jq7.M2, jq7.F2, jq7.O2, jq7.T2, jq7.A2, jq7.B2, jq7.u2, jq7.r2, jq7.Y1, 136, jq7.M1, jq7.R1, jq7.c2, jq7.d2, jq7.m2, jq7.j2, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, jq7.v1, jq7.o1, 97, jq7.m1, jq7.z1, jq7.A1, jq7.I1, jq7.G1, 137, jq7.X1, jq7.S1, 128, jq7.e2, jq7.b2, jq7.k2, jq7.l2, jq7.G2, jq7.L2, jq7.U2, jq7.N2, jq7.C2, jq7.z2, jq7.s2, jq7.t2, jq7.X3, jq7.c4, jq7.V3, 240, jq7.F3, jq7.C3, jq7.K3, jq7.L3, jq7.W2, jq7.b3, jq7.k3, jq7.d3, jq7.x3, jq7.u3, jq7.o3, jq7.p3, jq7.p1, jq7.u1, jq7.n1, 96, jq7.B1, jq7.y1, 123, jq7.H1, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, jq7.C1, jq7.x1, jq7.E1, jq7.K1, jq7.q1, jq7.t1, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, jq7.D2, jq7.y2, jq7.p2, jq7.w2, jq7.H2, jq7.K2, jq7.R2, jq7.Q2, jq7.f2, jq7.a2, jq7.h2, jq7.o2, jq7.T1, jq7.W1, jq7.P1, jq7.O1, jq7.y3, jq7.t3, jq7.l3, 215, jq7.X2, jq7.a3, jq7.h3, 203, jq7.G3, jq7.B3, jq7.I3, jq7.O3, jq7.Y3, jq7.b4, jq7.S3, jq7.R3};
    }

    public static Point A(Context context) {
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        Display display = displayManager != null ? displayManager.getDisplay(0) : null;
        if (display == null) {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            windowManager.getClass();
            display = windowManager.getDefaultDisplay();
        }
        if (display.getDisplayId() == 0 && T(context)) {
            String L = Build.VERSION.SDK_INT < 28 ? L("sys.display-size") : L("vendor.display-size");
            if (!TextUtils.isEmpty(L)) {
                try {
                    String[] split = L.trim().split("x", -1);
                    if (split.length == 2) {
                        int parseInt = Integer.parseInt(split[0]);
                        int parseInt2 = Integer.parseInt(split[1]);
                        if (parseInt > 0 && parseInt2 > 0) {
                            return new Point(parseInt, parseInt2);
                        }
                    }
                } catch (NumberFormatException unused) {
                }
                dog.d("Util", "Invalid display size: " + L);
            }
            if ("Sony".equals(Build.MANUFACTURER) && Build.MODEL.startsWith("BRAVIA") && context.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd")) {
                return new Point(3840, 2160);
            }
        }
        Point point = new Point();
        Display.Mode mode = display.getMode();
        point.x = mode.getPhysicalWidth();
        point.y = mode.getPhysicalHeight();
        return point;
    }

    public static Looper B() {
        Looper myLooper = Looper.myLooper();
        return myLooper != null ? myLooper : Looper.getMainLooper();
    }

    public static int C(int i2) {
        if (i2 == 2 || i2 == 4) {
            return 6005;
        }
        if (i2 == 10) {
            return 6004;
        }
        if (i2 == 7) {
            return 6005;
        }
        if (i2 == 8) {
            return 6003;
        }
        switch (i2) {
            case 15:
                return 6003;
            case 16:
            case 18:
                return 6005;
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
                return 6004;
            default:
                switch (i2) {
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                        return 6002;
                    default:
                        return 6006;
                }
        }
    }

    public static int D(String str) {
        String[] split;
        int length;
        int i2 = 0;
        if (str == null || (length = (split = str.split("_", -1)).length) < 2) {
            return 0;
        }
        String str2 = split[length - 1];
        boolean z = length >= 3 && "neg".equals(split[length - 2]);
        try {
            str2.getClass();
            i2 = Integer.parseInt(str2);
            if (z) {
                return -i2;
            }
        } catch (NumberFormatException unused) {
        }
        return i2;
    }

    public static int E(int i2, ByteOrder byteOrder) {
        if (i2 == 32) {
            return byteOrder.equals(ByteOrder.LITTLE_ENDIAN) ? 4 : 1895825408;
        }
        if (i2 != 64) {
            return 0;
        }
        return byteOrder.equals(ByteOrder.LITTLE_ENDIAN) ? 1879048192 : 1912602624;
    }

    public static long F(long j2, float f2) {
        return f2 == 1.0f ? j2 : Math.round(j2 * f2);
    }

    public static long G(long j2) {
        return j2 == -9223372036854775807L ? System.currentTimeMillis() : SystemClock.elapsedRealtime() + j2;
    }

    public static int H(int i2, ByteOrder byteOrder) {
        if (i2 == 8) {
            return 3;
        }
        if (i2 == 16) {
            if (byteOrder.equals(ByteOrder.LITTLE_ENDIAN)) {
                return 2;
            }
            return TLObject.FLAG_28;
        }
        if (i2 == 24) {
            return byteOrder.equals(ByteOrder.LITTLE_ENDIAN) ? 21 : 1342177280;
        }
        if (i2 != 32) {
            return 0;
        }
        return byteOrder.equals(ByteOrder.LITTLE_ENDIAN) ? 22 : 1610612736;
    }

    public static wo4 I(int i2, int i3, int i4) {
        vo4 vo4Var = new vo4();
        vo4Var.s = ch7.n("audio/raw");
        vo4Var.M = i3;
        vo4Var.O = i4;
        vo4Var.P = i2;
        return new wo4(vo4Var);
    }

    public static long J(long j2, float f2) {
        return f2 == 1.0f ? j2 : Math.round(j2 / f2);
    }

    public static String[] K() {
        Configuration configuration = Resources.getSystem().getConfiguration();
        String[] split = Build.VERSION.SDK_INT >= 24 ? configuration.getLocales().toLanguageTags().split(",", -1) : new String[]{configuration.locale.toLanguageTag()};
        for (int i2 = 0; i2 < split.length; i2++) {
            split[i2] = Y(split[i2]);
        }
        return split;
    }

    public static String L(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls, str);
        } catch (Exception e2) {
            dog.e("Util", "Failed to read system property ".concat(str), e2);
            return null;
        }
    }

    public static String M(int i2) {
        switch (i2) {
            case -2:
                return "none";
            case -1:
                return "unknown";
            case 0:
                return "default";
            case 1:
                return MediaStreamTrack.AUDIO_TRACK_KIND;
            case 2:
                return MediaStreamTrack.VIDEO_TRACK_KIND;
            case 3:
                return "text";
            case 4:
                return "image";
            case 5:
                return "metadata";
            case 6:
                return "camera motion";
            default:
                return i2 >= 10000 ? vd4.q(i2, "custom (", ")") : "?";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002e A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean N(ti8 ti8Var) {
        boolean z = false;
        if (ti8Var == null) {
            return false;
        }
        int h2 = ti8Var.h();
        if (h2 != 1 || !ti8Var.m0(2)) {
            if (h2 == 4 && ti8Var.m0(4)) {
                ti8Var.E();
            }
            if (ti8Var.m0(1)) {
                return z;
            }
            ti8Var.k();
            return true;
        }
        ti8Var.a();
        z = true;
        if (ti8Var.m0(1)) {
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d4 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int O(Uri uri, String str) {
        int i2;
        if (str == null) {
            String scheme = uri.getScheme();
            if (scheme == null || (!k1h.a("rtsp", scheme) && !k1h.a("rtspt", scheme))) {
                String lastPathSegment = uri.getLastPathSegment();
                if (lastPathSegment != null) {
                    int lastIndexOf = lastPathSegment.lastIndexOf(46);
                    if (lastIndexOf >= 0) {
                        String c2 = k1h.c(lastPathSegment.substring(lastIndexOf + 1));
                        c2.getClass();
                        switch (c2) {
                            case "ism":
                            case "isml":
                                i2 = 1;
                                break;
                            case "mpd":
                                i2 = 0;
                                break;
                            case "m3u8":
                                i2 = 2;
                                break;
                            default:
                                i2 = 4;
                                break;
                        }
                        if (i2 != 4) {
                            return i2;
                        }
                    }
                    String path = uri.getPath();
                    path.getClass();
                    Matcher matcher = f.matcher(path);
                    if (matcher.matches()) {
                        String group = matcher.group(2);
                        if (group != null) {
                            if (!group.contains("format=mpd-time-csf")) {
                                if (group.contains("format=m3u8-aapl")) {
                                    return 2;
                                }
                            }
                            return 0;
                        }
                        return 1;
                    }
                }
                return 4;
            }
            return 3;
        }
        switch (str.hashCode()) {
            case -979127466:
                if (str.equals("application/x-mpegURL")) {
                    break;
                }
                break;
            case -156749520:
                if (str.equals("application/vnd.ms-sstr+xml")) {
                    break;
                }
                break;
            case 64194685:
                if (str.equals("application/dash+xml")) {
                    break;
                }
                break;
            case 1154777587:
                if (str.equals("application/x-rtsp")) {
                    break;
                }
                break;
        }
        /*  JADX ERROR: Method code generation error
            java.lang.NullPointerException: Switch insn not found in header
            	at java.base/java.util.Objects.requireNonNull(Objects.java:246)
            	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:246)
            	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:84)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.dex.regions.Region.generate(Region.java:35)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.dex.regions.Region.generate(Region.java:35)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.dex.regions.Region.generate(Region.java:35)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:297)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:276)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:406)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
            	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
            	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
            	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
            	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
            	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
            	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:297)
            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:286)
            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:270)
            	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:161)
            	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:103)
            	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
            	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
            	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
            	at jadx.core.ProcessClass.process(ProcessClass.java:79)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
            */
        /*
            r0 = -1
            r1 = 3
            r2 = 4
            r3 = 1
            r4 = 2
            r5 = 0
            if (r8 != 0) goto L9e
            java.lang.String r8 = r7.getScheme()
            if (r8 == 0) goto L1e
            java.lang.String r6 = "rtsp"
            boolean r6 = k1h.a(r6, r8)
            if (r6 != 0) goto Ld1
            java.lang.String r6 = "rtspt"
            boolean r8 = k1h.a(r6, r8)
            if (r8 != 0) goto Ld1
        L1e:
            java.lang.String r8 = r7.getLastPathSegment()
            if (r8 == 0) goto Ld0
            r6 = 46
            int r6 = r8.lastIndexOf(r6)
            if (r6 < 0) goto L74
            int r6 = r6 + r3
            java.lang.String r8 = r8.substring(r6)
            java.lang.String r8 = k1h.c(r8)
            r8.getClass()
            int r6 = r8.hashCode()
            switch(r6) {
                case 104579: goto L5e;
                case 108321: goto L54;
                case 3242057: goto L4a;
                case 3299913: goto L40;
                default: goto L3f;
            }
        L3f:
            goto L67
        L40:
            java.lang.String r6 = "m3u8"
            boolean r8 = r8.equals(r6)
            if (r8 == 0) goto L67
            r0 = r1
            goto L67
        L4a:
            java.lang.String r1 = "isml"
            boolean r8 = r8.equals(r1)
            if (r8 == 0) goto L67
            r0 = r4
            goto L67
        L54:
            java.lang.String r1 = "mpd"
            boolean r8 = r8.equals(r1)
            if (r8 == 0) goto L67
            r0 = r3
            goto L67
        L5e:
            java.lang.String r1 = "ism"
            boolean r8 = r8.equals(r1)
            if (r8 == 0) goto L67
            r0 = r5
        L67:
            switch(r0) {
                case 0: goto L70;
                case 1: goto L6e;
                case 2: goto L70;
                case 3: goto L6c;
                default: goto L6a;
            }
        L6a:
            r8 = r2
            goto L71
        L6c:
            r8 = r4
            goto L71
        L6e:
            r8 = r5
            goto L71
        L70:
            r8 = r3
        L71:
            if (r8 == r2) goto L74
            return r8
        L74:
            java.lang.String r7 = r7.getPath()
            r7.getClass()
            java.util.regex.Pattern r8 = ojf.f
            java.util.regex.Matcher r7 = r8.matcher(r7)
            boolean r8 = r7.matches()
            if (r8 == 0) goto Ld0
            java.lang.String r7 = r7.group(r4)
            if (r7 == 0) goto Ld3
            java.lang.String r8 = "format=mpd-time-csf"
            boolean r8 = r7.contains(r8)
            if (r8 != 0) goto Ld2
            java.lang.String r8 = "format=m3u8-aapl"
            boolean r7 = r7.contains(r8)
            if (r7 == 0) goto Ld3
            goto Ld4
        L9e:
            int r7 = r8.hashCode()
            switch(r7) {
                case -979127466: goto Lc4;
                case -156749520: goto Lba;
                case 64194685: goto Lb0;
                case 1154777587: goto La6;
                default: goto La5;
            }
        La5:
            goto Lcd
        La6:
            java.lang.String r7 = "application/x-rtsp"
            boolean r7 = r8.equals(r7)
            if (r7 == 0) goto Lcd
            r0 = r1
            goto Lcd
        Lb0:
            java.lang.String r7 = "application/dash+xml"
            boolean r7 = r8.equals(r7)
            if (r7 == 0) goto Lcd
            r0 = r4
            goto Lcd
        Lba:
            java.lang.String r7 = "application/vnd.ms-sstr+xml"
            boolean r7 = r8.equals(r7)
            if (r7 == 0) goto Lcd
            r0 = r3
            goto Lcd
        Lc4:
            java.lang.String r7 = "application/x-mpegURL"
            boolean r7 = r8.equals(r7)
            if (r7 == 0) goto Lcd
            r0 = r5
        Lcd:
            switch(r0) {
                case 0: goto Ld4;
                case 1: goto Ld3;
                case 2: goto Ld2;
                case 3: goto Ld1;
                default: goto Ld0;
            }
        Ld0:
            return r2
        Ld1:
            return r1
        Ld2:
            return r5
        Ld3:
            return r3
        Ld4:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ojf.O(android.net.Uri, java.lang.String):int");
    }

    public static boolean P(int i2) {
        return i2 == 3 || i2 == 2 || i2 == 268435456 || i2 == 21 || i2 == 1342177280 || i2 == 22 || i2 == 1610612736 || i2 == 4 || i2 == 1895825408 || i2 == 1879048192 || i2 == 1912602624;
    }

    public static boolean Q(Context context) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 29 || context.getApplicationInfo().targetSdkVersion < 29) {
            return true;
        }
        if (i2 == 30) {
            String str = Build.MODEL;
            if (k1h.a(str, "moto g(20)") || k1h.a(str, "rmx3231")) {
                return true;
            }
        }
        return i2 == 34 && k1h.a(Build.MODEL, "sm-x200");
    }

    public static boolean R(int i2) {
        return i2 == 10 || i2 == 13;
    }

    public static boolean S() {
        String c2 = k1h.c(Build.DEVICE);
        return c2.contains("emulator") || c2.contains("emu64a") || c2.contains("emu64x") || c2.contains("generic") || c2.contains("vsoc");
    }

    public static boolean T(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getApplicationContext().getSystemService("uimode");
        return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
    }

    public static String U(Context context, int i2) {
        InputStream inputStream = null;
        try {
            inputStream = context.getResources().openRawResource(i2);
            return t(l61.b(inputStream));
        } finally {
            h(inputStream);
        }
    }

    public static boolean V(r18 r18Var, r18 r18Var2, Inflater inflater) {
        if (r18Var.a() > 0 && r18Var.j() == 120 && r18Var.a() != 0) {
            if (r18Var2.a.length < r18Var.a()) {
                r18Var2.c(r18Var.a() << 1);
            }
            if (inflater == null) {
                inflater = new Inflater();
            }
            inflater.setInput(r18Var.a, r18Var.b, r18Var.a());
            int i2 = 0;
            while (true) {
                try {
                    byte[] bArr = r18Var2.a;
                    i2 += inflater.inflate(bArr, i2, bArr.length - i2);
                    if (!inflater.finished()) {
                        if (inflater.needsDictionary() || inflater.needsInput()) {
                            break;
                        }
                        byte[] bArr2 = r18Var2.a;
                        if (i2 == bArr2.length) {
                            r18Var2.c(bArr2.length << 1);
                        }
                    } else {
                        r18Var2.M(i2);
                        inflater.reset();
                        return true;
                    }
                } catch (DataFormatException unused) {
                } catch (Throwable th) {
                    inflater.reset();
                    throw th;
                }
            }
            inflater.reset();
        }
        return false;
    }

    public static void W(int i2, int i3, int i4, ArrayList arrayList) {
        ArrayDeque arrayDeque = new ArrayDeque();
        for (int i5 = (i3 - i2) - 1; i5 >= 0; i5--) {
            arrayDeque.addFirst(arrayList.remove(i2 + i5));
        }
        arrayList.addAll(Math.min(i4, arrayList.size()), arrayDeque);
    }

    public static long X(long j2) {
        return (j2 == -9223372036854775807L || j2 == Long.MIN_VALUE) ? j2 : j2 * 1000;
    }

    public static String Y(String str) {
        if (str == null) {
            return null;
        }
        String replace = str.replace('_', '-');
        if (!replace.isEmpty() && !replace.equals("und")) {
            str = replace;
        }
        String c2 = k1h.c(str);
        int i2 = 0;
        String str2 = c2.split("-", 2)[0];
        HashMap hashMap = g;
        if (hashMap == null) {
            String[] iSOLanguages = Locale.getISOLanguages();
            int length = iSOLanguages.length;
            String[] strArr = h;
            HashMap hashMap2 = new HashMap(length + strArr.length);
            for (String str3 : iSOLanguages) {
                try {
                    String iSO3Language = new Locale(str3).getISO3Language();
                    if (!TextUtils.isEmpty(iSO3Language)) {
                        hashMap2.put(iSO3Language, str3);
                    }
                } catch (MissingResourceException unused) {
                }
            }
            for (int i3 = 0; i3 < strArr.length; i3 += 2) {
                hashMap2.put(strArr[i3], strArr[i3 + 1]);
            }
            g = hashMap2;
            hashMap = hashMap2;
        }
        String str4 = (String) hashMap.get(str2);
        if (str4 != null) {
            c2 = str4.concat(c2.substring(str2.length()));
            str2 = str4;
        }
        if (!"no".equals(str2) && !"i".equals(str2) && !"zh".equals(str2)) {
            return c2;
        }
        while (true) {
            String[] strArr2 = i;
            if (i2 >= strArr2.length) {
                return c2;
            }
            if (c2.startsWith(strArr2[i2])) {
                return strArr2[i2 + 1] + c2.substring(strArr2[i2].length());
            }
            i2 += 2;
        }
    }

    public static Object[] Z(int i2, Object[] objArr) {
        d7i.f(i2 <= objArr.length);
        return Arrays.copyOf(objArr, i2);
    }

    public static long a(long j2, long j3) {
        long j4 = j2 + j3;
        long j5 = (((j3 ^ j2) > 0L ? 1 : ((j3 ^ j2) == 0L ? 0 : -1)) < 0) | ((j2 ^ j4) >= 0) ? j4 : ((j4 >>> 63) ^ 1) + Long.MAX_VALUE;
        if ((j5 != Long.MIN_VALUE || j4 == Long.MIN_VALUE) && (j5 != Long.MAX_VALUE || j4 == Long.MAX_VALUE)) {
            return j5;
        }
        return Long.MAX_VALUE;
    }

    public static long a0(String str) {
        Matcher matcher = d.matcher(str);
        if (!matcher.matches()) {
            throw u18.a("Invalid date/time format: " + str, null);
        }
        int i2 = 0;
        if (matcher.group(9) != null && !matcher.group(9).equalsIgnoreCase("Z")) {
            int parseInt = Integer.parseInt(matcher.group(12)) * 60;
            String group = matcher.group(13);
            i2 = group != null ? Integer.parseInt(group) + parseInt : parseInt;
            if ("-".equals(matcher.group(11))) {
                i2 *= -1;
            }
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(DesugarTimeZone.getTimeZone("GMT"));
        gregorianCalendar.clear();
        gregorianCalendar.set(Integer.parseInt(matcher.group(1)), Integer.parseInt(matcher.group(2)) - 1, Integer.parseInt(matcher.group(3)), Integer.parseInt(matcher.group(4)), Integer.parseInt(matcher.group(5)), Integer.parseInt(matcher.group(6)));
        if (!TextUtils.isEmpty(matcher.group(8))) {
            gregorianCalendar.set(14, new BigDecimal("0." + matcher.group(8)).movePointRight(3).intValue());
        }
        long timeInMillis = gregorianCalendar.getTimeInMillis();
        return i2 != 0 ? timeInMillis - (i2 * 60000) : timeInMillis;
    }

    public static int b(long[] jArr, long j2, boolean z) {
        int i2;
        int binarySearch = Arrays.binarySearch(jArr, j2);
        if (binarySearch < 0) {
            return ~binarySearch;
        }
        while (true) {
            i2 = binarySearch + 1;
            if (i2 >= jArr.length || jArr[i2] != j2) {
                break;
            }
            binarySearch = i2;
        }
        return z ? binarySearch : i2;
    }

    public static int b0(long j2, long j3) {
        long c2 = f3i.c(j2, 100L);
        return k1i.e((c2 == Long.MAX_VALUE || c2 == Long.MIN_VALUE) ? j2 / (j3 / 100) : c2 / j3);
    }

    public static int c(pe peVar, long j2) {
        int i2 = peVar.b - 1;
        int i3 = 0;
        while (i3 <= i2) {
            int i4 = (i3 + i2) >>> 1;
            if (peVar.s0(i4) < j2) {
                i3 = i4 + 1;
            } else {
                i2 = i4 - 1;
            }
        }
        int i5 = i2 + 1;
        if (i5 < peVar.b && peVar.s0(i5) == j2) {
            return i5;
        }
        if (i2 == -1) {
            return 0;
        }
        return i2;
    }

    public static void c0(Handler handler, Runnable runnable) {
        Looper looper = handler.getLooper();
        if (looper.getThread().isAlive()) {
            if (looper == Looper.myLooper()) {
                runnable.run();
            } else {
                handler.post(runnable);
            }
        }
    }

    public static int d(List list, Comparable comparable, boolean z) {
        int i2;
        int binarySearch = Collections.binarySearch(list, comparable);
        if (binarySearch < 0) {
            i2 = -(binarySearch + 2);
        } else {
            while (true) {
                int i3 = binarySearch - 1;
                if (i3 < 0 || ((Comparable) list.get(i3)).compareTo(comparable) != 0) {
                    break;
                }
                binarySearch = i3;
            }
            i2 = binarySearch;
        }
        return z ? Math.max(0, i2) : i2;
    }

    public static void d0(int i2, int i3, ArrayList arrayList) {
        if (i2 < 0 || i3 > arrayList.size() || i2 > i3) {
            r28.d();
        } else if (i2 != i3) {
            arrayList.subList(i2, i3).clear();
        }
    }

    public static int e(int[] iArr, int i2, boolean z, boolean z2) {
        int i3;
        int i4;
        int binarySearch = Arrays.binarySearch(iArr, i2);
        if (binarySearch < 0) {
            i4 = -(binarySearch + 2);
        } else {
            while (true) {
                i3 = binarySearch - 1;
                if (i3 < 0 || iArr[i3] != i2) {
                    break;
                }
                binarySearch = i3;
            }
            i4 = z ? binarySearch : i3;
        }
        return z2 ? Math.max(0, i4) : i4;
    }

    public static long e0(int i2, long j2) {
        return g0(j2, 1000000L, i2, RoundingMode.DOWN);
    }

    public static int f(long[] jArr, long j2, boolean z) {
        int i2;
        int binarySearch = Arrays.binarySearch(jArr, j2);
        if (binarySearch < 0) {
            i2 = -(binarySearch + 2);
        } else {
            while (true) {
                int i3 = binarySearch - 1;
                if (i3 < 0 || jArr[i3] != j2) {
                    break;
                }
                binarySearch = i3;
            }
            i2 = binarySearch;
        }
        return z ? Math.max(0, i2) : i2;
    }

    public static void f0(long j2, long[] jArr) {
        long j3;
        RoundingMode roundingMode = RoundingMode.DOWN;
        int i2 = 0;
        if (j2 >= 1000000) {
            if (j2 % 1000000 == 0) {
                long a2 = f3i.a(j2, 1000000L, RoundingMode.UNNECESSARY);
                while (i2 < jArr.length) {
                    jArr[i2] = f3i.a(jArr[i2], a2, roundingMode);
                    i2++;
                }
                return;
            }
        } else if (1000000 % j2 == 0) {
            long a3 = f3i.a(1000000L, j2, RoundingMode.UNNECESSARY);
            while (i2 < jArr.length) {
                jArr[i2] = f3i.c(jArr[i2], a3);
                i2++;
            }
            return;
        }
        int i3 = 0;
        while (i3 < jArr.length) {
            long j4 = jArr[i3];
            if (j4 != 0) {
                if (j2 >= j4) {
                    if (j2 % j4 == 0) {
                        jArr[i3] = f3i.a(1000000L, f3i.a(j2, j4, RoundingMode.UNNECESSARY), roundingMode);
                    }
                    j3 = j2;
                    jArr[i3] = h0(j4, 1000000L, j3, roundingMode);
                } else {
                    if (j4 % j2 == 0) {
                        jArr[i3] = f3i.c(1000000L, f3i.a(j4, j2, RoundingMode.UNNECESSARY));
                    }
                    j3 = j2;
                    jArr[i3] = h0(j4, 1000000L, j3, roundingMode);
                }
                i3++;
                j2 = j3;
            }
            j3 = j2;
            i3++;
            j2 = j3;
        }
    }

    public static int g(int i2, int i3) {
        return ((i2 + i3) - 1) / i3;
    }

    public static long g0(long j2, long j3, long j4, RoundingMode roundingMode) {
        if (j2 == 0 || j3 == 0) {
            return 0L;
        }
        if (j4 >= j3) {
            if (j4 % j3 == 0) {
                return f3i.a(j2, f3i.a(j4, j3, RoundingMode.UNNECESSARY), roundingMode);
            }
        } else if (j3 % j4 == 0) {
            return f3i.c(j2, f3i.a(j3, j4, RoundingMode.UNNECESSARY));
        }
        if (j4 >= j2) {
            if (j4 % j2 == 0) {
                return f3i.a(j3, f3i.a(j4, j2, RoundingMode.UNNECESSARY), roundingMode);
            }
        } else if (j2 % j4 == 0) {
            return f3i.c(j3, f3i.a(j2, j4, RoundingMode.UNNECESSARY));
        }
        return h0(j2, j3, j4, roundingMode);
    }

    public static void h(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0090, code lost:
    
        if (java.lang.Math.abs(r9 - r2) == 0.5d) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long h0(long j2, long j3, long j4, RoundingMode roundingMode) {
        double d2;
        long j5;
        long c2 = f3i.c(j2, j3);
        if (c2 != Long.MAX_VALUE && c2 != Long.MIN_VALUE) {
            return f3i.a(c2, j4, roundingMode);
        }
        long b2 = f3i.b(Math.abs(j3), Math.abs(j4));
        RoundingMode roundingMode2 = RoundingMode.UNNECESSARY;
        long a2 = f3i.a(j3, b2, roundingMode2);
        long a3 = f3i.a(j4, b2, roundingMode2);
        long b3 = f3i.b(Math.abs(j2), Math.abs(a3));
        long a4 = f3i.a(j2, b3, roundingMode2);
        long a5 = f3i.a(a3, b3, roundingMode2);
        long c3 = f3i.c(a4, a2);
        if (c3 != Long.MAX_VALUE && c3 != Long.MIN_VALUE) {
            return f3i.a(c3, a5, roundingMode);
        }
        double d3 = a4 * (a2 / a5);
        if (d3 > 9.223372036854776E18d) {
            return Long.MAX_VALUE;
        }
        if (d3 < -9.223372036854776E18d) {
            return Long.MIN_VALUE;
        }
        if (!kvh.b(d3)) {
            throw new ArithmeticException("input is infinite or NaN");
        }
        switch (kq3.a[roundingMode.ordinal()]) {
            case 1:
                n3i.b(evh.a(d3));
                d2 = d3;
                if (!((-9.223372036854776E18d) - d2 >= 1.0d) || !(d2 < 9.223372036854776E18d)) {
                    return (long) d2;
                }
                throw new ArithmeticException("rounded value is out of range for input " + d3 + " and rounding mode " + roundingMode);
            case 2:
                if (d3 < 0.0d && !evh.a(d3)) {
                    j5 = ((long) d3) - 1;
                    d2 = j5;
                    if (!(((-9.223372036854776E18d) - d2 >= 1.0d) & (d2 < 9.223372036854776E18d))) {
                    }
                }
                d2 = d3;
                if (!(((-9.223372036854776E18d) - d2 >= 1.0d) & (d2 < 9.223372036854776E18d))) {
                }
                break;
            case 3:
                if (d3 > 0.0d && !evh.a(d3)) {
                    j5 = ((long) d3) + 1;
                    d2 = j5;
                    if (!(((-9.223372036854776E18d) - d2 >= 1.0d) & (d2 < 9.223372036854776E18d))) {
                    }
                }
                d2 = d3;
                if (!(((-9.223372036854776E18d) - d2 >= 1.0d) & (d2 < 9.223372036854776E18d))) {
                }
                break;
            case 4:
                d2 = d3;
                if (!(((-9.223372036854776E18d) - d2 >= 1.0d) & (d2 < 9.223372036854776E18d))) {
                }
                break;
            case 5:
                if (!evh.a(d3)) {
                    d2 = ((long) d3) + (d3 > 0.0d ? 1 : -1);
                    if (!(((-9.223372036854776E18d) - d2 >= 1.0d) & (d2 < 9.223372036854776E18d))) {
                    }
                }
                d2 = d3;
                if (!(((-9.223372036854776E18d) - d2 >= 1.0d) & (d2 < 9.223372036854776E18d))) {
                }
                break;
            case 6:
                d2 = Math.rint(d3);
                if (!(((-9.223372036854776E18d) - d2 >= 1.0d) & (d2 < 9.223372036854776E18d))) {
                }
                break;
            case 7:
                d2 = Math.rint(d3);
                if (Math.abs(d3 - d2) == 0.5d) {
                    d2 = Math.copySign(0.5d, d3) + d3;
                }
                if (!(((-9.223372036854776E18d) - d2 >= 1.0d) & (d2 < 9.223372036854776E18d))) {
                }
                break;
            case 8:
                d2 = Math.rint(d3);
                break;
            default:
                g65.i();
                return 0L;
        }
    }

    public static float i(float f2, float f3, float f4) {
        return Math.max(f3, Math.min(f2, f4));
    }

    public static boolean i0(ti8 ti8Var, boolean z) {
        return ti8Var == null || !ti8Var.s() || ti8Var.h() == 1 || ti8Var.h() == 4 || !(!z || ti8Var.v0() == 0 || ti8Var.v0() == 4);
    }

    public static int j(int i2, int i3, int i4) {
        return Math.max(i3, Math.min(i2, i4));
    }

    public static String[] j0(String str) {
        return TextUtils.isEmpty(str) ? new String[0] : str.trim().split("(\\s*,\\s*)", -1);
    }

    public static long k(long j2, long j3, long j4) {
        return Math.max(j3, Math.min(j2, j4));
    }

    public static byte[] k0(int... iArr) {
        byte[] bArr = new byte[iArr.length << 2];
        int i2 = 0;
        for (int i3 : iArr) {
            bArr[i2] = (byte) (i3 >> 24);
            bArr[i2 + 1] = (byte) (i3 >> 16);
            int i4 = i2 + 3;
            bArr[i2 + 2] = (byte) (i3 >> 8);
            i2 += 4;
            bArr[i4] = (byte) i3;
        }
        return bArr;
    }

    public static boolean l(SparseArray sparseArray, int i2) {
        return sparseArray.indexOfKey(i2) >= 0;
    }

    public static String l0(byte[] bArr) {
        boolean z;
        int length = bArr.length;
        mh0 mh0Var = oh0.d;
        oh0 oh0Var = mh0Var.c;
        if (oh0Var == null) {
            lh0 lh0Var = mh0Var.a;
            char[] cArr = lh0Var.b;
            int length2 = cArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length2) {
                    break;
                }
                if (k1h.b(cArr[i2])) {
                    int length3 = cArr.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length3) {
                            z = false;
                            break;
                        }
                        char c2 = cArr[i3];
                        if (c2 >= 'a' && c2 <= 'z') {
                            z = true;
                            break;
                        }
                        i3++;
                    }
                    d7i.p("Cannot call lowerCase() on a mixed-case alphabet", !z);
                    char[] cArr2 = new char[cArr.length];
                    for (int i4 = 0; i4 < cArr.length; i4++) {
                        char c3 = cArr[i4];
                        if (k1h.b(c3)) {
                            c3 = (char) (c3 ^ ' ');
                        }
                        cArr2[i4] = c3;
                    }
                    lh0 lh0Var2 = new lh0(b50.k(new StringBuilder(), lh0Var.a, ".lowerCase()"), cArr2);
                    if (lh0Var.h) {
                        byte[] bArr2 = lh0Var2.g;
                        if (!lh0Var2.h) {
                            byte[] copyOf = Arrays.copyOf(bArr2, bArr2.length);
                            for (int i5 = 65; i5 <= 90; i5++) {
                                int i6 = i5 | 32;
                                byte b2 = bArr2[i5];
                                byte b3 = bArr2[i6];
                                if (b2 == -1) {
                                    copyOf[i5] = b3;
                                } else {
                                    char c4 = (char) i5;
                                    char c5 = (char) i6;
                                    if (!(b3 == -1)) {
                                        fce.b(nbi.a("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c4), Character.valueOf(c5)));
                                        return null;
                                    }
                                    copyOf[i6] = b2;
                                }
                            }
                            lh0Var = new lh0(b50.k(new StringBuilder(), lh0Var2.a, ".ignoreCase()"), lh0Var2.b, copyOf, true);
                        }
                    }
                    lh0Var = lh0Var2;
                } else {
                    i2++;
                }
            }
            oh0Var = lh0Var == mh0Var.a ? mh0Var : new mh0(lh0Var);
            mh0Var.c = oh0Var;
        }
        d7i.n(0, length, bArr.length);
        lh0 lh0Var3 = oh0Var.a;
        int i7 = lh0Var3.e;
        int i8 = lh0Var3.f;
        RoundingMode roundingMode = RoundingMode.CEILING;
        StringBuilder sb = new StringBuilder(e1i.a(length, i8) * i7);
        try {
            oh0Var.b(sb, bArr, length);
            return sb.toString();
        } catch (IOException e2) {
            ig7.j(e2);
            return null;
        }
    }

    public static boolean m(Object[] objArr, Object obj) {
        for (Object obj2 : objArr) {
            if (Objects.equals(obj2, obj)) {
                return true;
            }
        }
        return false;
    }

    public static kaa m0(f96 f96Var, ty tyVar) {
        kaa kaaVar = new kaa();
        mif mifVar = new mif(kaaVar, f96Var, (byte) 7);
        dp3 dp3Var = dp3.a;
        kaaVar.b(mifVar, dp3Var);
        f96Var.b(new r2b((Object) f96Var, (Object) kaaVar, (Object) tyVar, (byte) 25), dp3Var);
        return kaaVar;
    }

    public static boolean n(SparseArray sparseArray, SparseArray sparseArray2) {
        if (sparseArray == null) {
            return sparseArray2 == null;
        }
        if (sparseArray2 == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return sparseArray.contentEquals(sparseArray2);
        }
        int size = sparseArray.size();
        if (size != sparseArray2.size()) {
            return false;
        }
        for (int i2 = 0; i2 < size; i2++) {
            if (!Objects.equals(sparseArray.valueAt(i2), sparseArray2.get(sparseArray.keyAt(i2)))) {
                return false;
            }
        }
        return true;
    }

    public static long n0(long j2) {
        return (j2 == -9223372036854775807L || j2 == Long.MIN_VALUE) ? j2 : j2 / 1000;
    }

    public static int o(SparseArray sparseArray) {
        if (Build.VERSION.SDK_INT >= 31) {
            return sparseArray.contentHashCode();
        }
        int i2 = 17;
        for (int i3 = 0; i3 < sparseArray.size(); i3++) {
            i2 = Objects.hashCode(sparseArray.valueAt(i3)) + ((sparseArray.keyAt(i3) + (i2 * 31)) * 31);
        }
        return i2;
    }

    public static Bundle p(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        ClassLoader classLoader = ojf.class.getClassLoader();
        classLoader.getClass();
        bundle.setClassLoader(classLoader);
        try {
            bundle.isEmpty();
            return bundle;
        } catch (RuntimeException e2) {
            dog.e("Util", "Ignoring invalid bundle", e2);
            return null;
        }
    }

    public static int q(int i2, int i3, int i4, byte[] bArr) {
        while (i2 < i3) {
            i4 = j[((i4 >>> 24) ^ (bArr[i2] & 255)) & jq7.d4] ^ (i4 << 8);
            i2++;
        }
        return i4;
    }

    public static Handler r(Handler.Callback callback) {
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        return new Handler(myLooper, callback);
    }

    public static long s(int i2, long j2) {
        return g0(j2, i2, 1000000L, RoundingMode.UP);
    }

    public static String t(byte[] bArr) {
        return new String(bArr, StandardCharsets.UTF_8);
    }

    public static int u(int i2) {
        switch (i2) {
            case 2:
            case 3:
                return 3;
            case 4:
            case 5:
            case 6:
                return 21;
            case 7:
            case 8:
                return 23;
            case 9:
            case 10:
            case 11:
            case 12:
            case 15:
            case 16:
            case 17:
            case 18:
                return 28;
            case 13:
            case 19:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            default:
                return ConnectionsManager.DEFAULT_DATACENTER_ID;
            case 14:
                return 25;
            case 20:
                return 30;
            case 21:
            case 22:
                return 31;
            case jq7.S /* 30 */:
            case 31:
                return 34;
        }
    }

    public static int v(int i2) {
        if (i2 == 10) {
            return Build.VERSION.SDK_INT >= 32 ? 737532 : 6396;
        }
        if (i2 == 16) {
            return Build.VERSION.SDK_INT >= 32 ? 205215996 : 0;
        }
        if (i2 == 24) {
            return Build.VERSION.SDK_INT >= 32 ? 67108860 : 0;
        }
        switch (i2) {
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            default:
                switch (i2) {
                    case 13:
                        if (Build.VERSION.SDK_INT >= 32) {
                        }
                        break;
                    case 14:
                        if (Build.VERSION.SDK_INT >= 32) {
                        }
                        break;
                }
        }
        return 0;
    }

    public static int w(int i2) {
        if (i2 != 2) {
            if (i2 == 3) {
                return 1;
            }
            if (i2 != 4) {
                if (i2 != 21) {
                    if (i2 != 22) {
                        if (i2 != 268435456) {
                            if (i2 != 1342177280) {
                                if (i2 != 1610612736) {
                                    if (i2 == 1879048192) {
                                        return 8;
                                    }
                                    if (i2 != 1895825408) {
                                        if (i2 == 1912602624) {
                                            return 8;
                                        }
                                        r28.d();
                                        return 0;
                                    }
                                }
                            }
                        }
                    }
                }
                return 3;
            }
            return 4;
        }
        return 2;
    }

    public static int x(int i2, String str) {
        int i3 = 0;
        for (String str2 : j0(str)) {
            if (i2 == ch7.h(ch7.d(str2))) {
                i3++;
            }
        }
        return i3;
    }

    public static String y(int i2, String str) {
        String[] j0 = j0(str);
        if (j0.length == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (String str2 : j0) {
            if (i2 == ch7.h(ch7.d(str2))) {
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(str2);
            }
        }
        if (sb.length() > 0) {
            return sb.toString();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0049 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static nl2 z(String str, String str2, String str3) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (str == null || !ch7.j(str, str2)) {
            return null;
        }
        if (str.startsWith("dvhe") || str.startsWith("dvh1") || str.startsWith("dav1")) {
            i2 = 1;
        } else {
            if (str3 != null) {
                i2 = 2;
                if (!str3.equals("db1p")) {
                    if (str3.startsWith("db4")) {
                        i3 = 7;
                        i4 = 2;
                        i5 = 6;
                        if (i5 == -1) {
                            return null;
                        }
                        return new nl2(i5, i4, i3, null, -1, -1);
                    }
                }
            }
            i5 = -1;
            i4 = -1;
            i3 = -1;
            if (i5 == -1) {
            }
        }
        i4 = i2;
        i5 = 6;
        i3 = 6;
        if (i5 == -1) {
        }
    }
}
