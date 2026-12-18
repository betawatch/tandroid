// default package

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class qs5 implements nd8 {
    public final ns5 a;
    public final js5 b;
    public static final Pattern c = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");
    public static final Pattern d = Pattern.compile("VIDEO=\"((?:.|\f)+?)\"");
    public static final Pattern e = Pattern.compile("AUDIO=\"((?:.|\f)+?)\"");
    public static final Pattern f = Pattern.compile("SUBTITLES=\"((?:.|\f)+?)\"");
    public static final Pattern h = Pattern.compile("CLOSED-CAPTIONS=\"((?:.|\f)+?)\"");
    public static final Pattern n = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");
    public static final Pattern r = Pattern.compile("CHANNELS=\"((?:.|\f)+?)\"");
    public static final Pattern s = Pattern.compile("SAMPLE-RATE=(\\d+)\\b");
    public static final Pattern w = Pattern.compile("VIDEO-RANGE=(SDR|PQ|HLG)");
    public static final Pattern x = Pattern.compile("CODECS=\"((?:.|\f)+?)\"");
    public static final Pattern y = Pattern.compile("SUPPLEMENTAL-CODECS=\"((?:.|\f)+?)\"");
    public static final Pattern H = Pattern.compile("MIME=\"(.+?)\"");
    public static final Pattern I = Pattern.compile("CACHED=\"(.+?)\"");
    public static final Pattern J = Pattern.compile("DOCID=\"(.+?)\"");
    public static final Pattern K = Pattern.compile("DOCFILENAME=\"(.+?)\"");
    public static final Pattern L = Pattern.compile("ACCOUNT=\"(.+?)\"");
    public static final Pattern M = Pattern.compile("RESOLUTION=(\\d+x\\d+)");
    public static final Pattern N = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");
    public static final Pattern O = Pattern.compile("SCORE=([\\d\\.]+)\\b");
    public static final Pattern P = Pattern.compile("SERVER-URI=\"((?:.|\f)+?)\"");
    public static final Pattern Q = Pattern.compile("PATHWAY-ID=\"((?:.|\f)+?)\"");
    public static final Pattern R = Pattern.compile("STABLE-VARIANT-ID=\"((?:.|\f)+?)\"");
    public static final Pattern S = Pattern.compile("STABLE-RENDITION-ID=\"((?:.|\f)+?)\"");
    public static final Pattern T = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");
    public static final Pattern U = Pattern.compile("DURATION=([\\d\\.]+)\\b");
    public static final Pattern V = Pattern.compile("[:,]DURATION=([\\d\\.]+)\\b");
    public static final Pattern W = Pattern.compile("PART-TARGET=([\\d\\.]+)\\b");
    public static final Pattern X = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");
    public static final Pattern Y = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");
    public static final Pattern Z = Pattern.compile("CAN-SKIP-UNTIL=([\\d\\.]+)\\b");
    public static final Pattern a0 = a("CAN-SKIP-DATERANGES");
    public static final Pattern b0 = Pattern.compile("SKIPPED-SEGMENTS=(\\d+)\\b");
    public static final Pattern c0 = Pattern.compile("[:|,]HOLD-BACK=([\\d\\.]+)\\b");
    public static final Pattern d0 = Pattern.compile("PART-HOLD-BACK=([\\d\\.]+)\\b");
    public static final Pattern e0 = a("CAN-BLOCK-RELOAD");
    public static final Pattern f0 = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");
    public static final Pattern g0 = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");
    public static final Pattern h0 = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");
    public static final Pattern i0 = Pattern.compile("LAST-MSN=(\\d+)\\b");
    public static final Pattern j0 = Pattern.compile("LAST-PART=(\\d+)\\b");
    public static final Pattern k0 = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");
    public static final Pattern l0 = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");
    public static final Pattern m0 = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");
    public static final Pattern n0 = Pattern.compile("BYTERANGE-START=(\\d+)\\b");
    public static final Pattern o0 = Pattern.compile("BYTERANGE-LENGTH=(\\d+)\\b");
    public static final Pattern p0 = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");
    public static final Pattern q0 = Pattern.compile("KEYFORMAT=\"((?:.|\f)+?)\"");
    public static final Pattern r0 = Pattern.compile("KEYFORMATVERSIONS=\"((?:.|\f)+?)\"");
    public static final Pattern s0 = Pattern.compile("URI=\"((?:.|\f)+?)\"");
    public static final Pattern t0 = Pattern.compile("IV=([^,.*]+)");
    public static final Pattern u0 = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");
    public static final Pattern v0 = Pattern.compile("TYPE=(PART|MAP)");
    public static final Pattern w0 = Pattern.compile("LANGUAGE=\"((?:.|\f)+?)\"");
    public static final Pattern x0 = Pattern.compile("NAME=\"((?:.|\f)+?)\"");
    public static final Pattern y0 = Pattern.compile("QUERYPARAM=\"((?:.|\f)+?)\"");
    public static final Pattern z0 = Pattern.compile("GROUP-ID=\"((?:.|\f)+?)\"");
    public static final Pattern A0 = Pattern.compile("CHARACTERISTICS=\"((?:.|\f)+?)\"");
    public static final Pattern B0 = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");
    public static final Pattern C0 = a("AUTOSELECT");
    public static final Pattern D0 = a("DEFAULT");
    public static final Pattern E0 = a("FORCED");
    public static final Pattern F0 = a("INDEPENDENT");
    public static final Pattern G0 = a("GAP");
    public static final Pattern H0 = a("PRECISE");
    public static final Pattern I0 = Pattern.compile("VALUE=\"((?:.|\f)+?)\"");
    public static final Pattern J0 = Pattern.compile("IMPORT=\"((?:.|\f)+?)\"");
    public static final Pattern K0 = Pattern.compile("[:,]ID=\"((?:.|\f)+?)\"");
    public static final Pattern L0 = Pattern.compile("CLASS=\"((?:.|\f)+?)\"");
    public static final Pattern M0 = Pattern.compile("START-DATE=\"((?:.|\f)+?)\"");
    public static final Pattern N0 = Pattern.compile("CUE=\"((?:.|\f)+?)\"");
    public static final Pattern O0 = Pattern.compile("END-DATE=\"((?:.|\f)+?)\"");
    public static final Pattern P0 = Pattern.compile("PLANNED-DURATION=([\\d\\.]+)\\b");
    public static final Pattern Q0 = a("END-ON-NEXT");
    public static final Pattern R0 = Pattern.compile("X-ASSET-URI=\"((?:.|\f)+?)\"");
    public static final Pattern S0 = Pattern.compile("X-ASSET-LIST=\"((?:.|\f)+?)\"");
    public static final Pattern T0 = Pattern.compile("X-RESUME-OFFSET=(-?[\\d\\.]+)\\b");
    public static final Pattern U0 = Pattern.compile("X-PLAYOUT-LIMIT=([\\d\\.]+)\\b");
    public static final Pattern V0 = Pattern.compile("X-SNAP=\"((?:.|\f)+?)\"");
    public static final Pattern W0 = Pattern.compile("X-RESTRICT=\"((?:.|\f)+?)\"");
    public static final Pattern X0 = Pattern.compile("X-CONTENT-MAY-VARY=\"((?:.|\f)+?)\"");
    public static final Pattern Y0 = Pattern.compile("X-TIMELINE-OCCUPIES=\"((?:.|\f)+?)\"");
    public static final Pattern Z0 = Pattern.compile("X-TIMELINE-STYLE=\"((?:.|\f)+?)\"");
    public static final Pattern a1 = Pattern.compile("X-SKIP-CONTROL-OFFSET=([\\d\\.]+)\\b");
    public static final Pattern b1 = Pattern.compile("X-SKIP-CONTROL-DURATION=([\\d\\.]+)\\b");
    public static final Pattern c1 = Pattern.compile("X-SKIP-CONTROL-LABEL-ID=\"((?:.|\f)+?)\"");
    public static final Pattern d1 = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");
    public static final Pattern e1 = Pattern.compile("\\b(X-[A-Z0-9-]+)=");

    public qs5(ns5 ns5Var, js5 js5Var) {
        this.a = ns5Var;
        this.b = js5Var;
    }

    public static Pattern a(String str) {
        return Pattern.compile(str.concat("=(NO|YES)"));
    }

    public static vw3 b(String str, uw3[] uw3VarArr) {
        uw3[] uw3VarArr2 = new uw3[uw3VarArr.length];
        for (int i = 0; i < uw3VarArr.length; i++) {
            uw3 uw3Var = uw3VarArr[i];
            uw3VarArr2[i] = new uw3(uw3Var.b, uw3Var.c, uw3Var.d, null);
        }
        return new vw3(str, true, uw3VarArr2);
    }

    public static uw3 c(String str, String str2, HashMap hashMap, uz4 uz4Var) {
        String j = j(str, r0, "1", hashMap, uz4Var);
        boolean equals = "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2);
        Pattern pattern = s0;
        if (equals) {
            String k = k(str, pattern, hashMap, uz4Var);
            return new uw3(r71.e, null, "video/mp4", Base64.decode(k.substring(k.indexOf(44)), 0));
        }
        if ("com.widevine".equals(str2)) {
            UUID uuid = r71.e;
            String str3 = ovc.a;
            return new uw3(uuid, null, "hls", str.getBytes(StandardCharsets.UTF_8));
        }
        if (!"com.microsoft.playready".equals(str2) || !"1".equals(j)) {
            return null;
        }
        String k2 = k(str, pattern, hashMap, uz4Var);
        byte[] decode = Base64.decode(k2.substring(k2.indexOf(44)), 0);
        UUID uuid2 = r71.f;
        return new uw3(uuid2, null, "video/mp4", ejf.a(uuid2, null, decode));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x0a0f, code lost:
    
        if (r5.equals(r13) == false) goto L356;
     */
    /* JADX WARN: Code restructure failed: missing block: B:505:0x09f5, code lost:
    
        if (r13.equals("POINT") == false) goto L349;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x07e3  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0a01  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0a22  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0a37  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0a65  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0ba3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:501:0x0a3d  */
    /* JADX WARN: Removed duplicated region for block: B:502:0x0a28  */
    /* JADX WARN: Removed duplicated region for block: B:577:0x06da  */
    /* JADX WARN: Removed duplicated region for block: B:777:0x1191  */
    /* JADX WARN: Removed duplicated region for block: B:780:0x1194 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static js5 d(ns5 ns5Var, js5 js5Var, re3 re3Var, Uri uri, uz4 uz4Var) {
        HashMap hashMap;
        Iterator it;
        ds5 ds5Var;
        ArrayList arrayList;
        LinkedHashMap linkedHashMap;
        String str;
        int i;
        String str2;
        int i2;
        long j;
        int i3;
        es5 es5Var;
        String str3;
        long j2;
        String str4;
        HashMap hashMap2;
        LinkedHashMap linkedHashMap2;
        ArrayList arrayList2;
        String str5;
        TreeMap treeMap;
        ArrayList arrayList3;
        String str6;
        vw3 vw3Var;
        vw3 vw3Var2;
        String str7;
        int i4;
        String str8;
        ArrayList arrayList4;
        ArrayList arrayList5;
        long j3;
        String str9;
        int i5;
        vw3 vw3Var3;
        String j4;
        String str10;
        String str11;
        Matcher b;
        String str12;
        ArrayList arrayList6;
        ArrayList arrayList7;
        ArrayList arrayList8;
        ArrayList arrayList9;
        char c2;
        ArrayList arrayList10;
        Matcher matcher;
        boolean z;
        ArrayList arrayList11;
        bs5 bs5Var;
        int i6;
        char c3;
        String str13;
        long j5;
        vw3 vw3Var4;
        vw3 vw3Var5;
        ns5 ns5Var2 = ns5Var;
        js5 js5Var2 = js5Var;
        String uri2 = uri.toString();
        boolean z2 = ns5Var2.c;
        gs5 gs5Var = js5Var2 != null ? js5Var2.x : null;
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        ArrayList arrayList12 = new ArrayList();
        ArrayList arrayList13 = new ArrayList();
        ArrayList arrayList14 = new ArrayList();
        ArrayList arrayList15 = new ArrayList();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        is5 is5Var = new is5(-9223372036854775807L, false, -9223372036854775807L, -9223372036854775807L, false);
        TreeMap treeMap2 = new TreeMap();
        String str14 = "";
        int i7 = 0;
        String str15 = "";
        gs5 gs5Var2 = gs5Var;
        long j6 = -1;
        boolean z3 = z2;
        long j7 = -9223372036854775807L;
        long j8 = -9223372036854775807L;
        long j9 = -9223372036854775807L;
        long j10 = 0;
        long j11 = 0;
        long j12 = 0;
        long j13 = 0;
        long j14 = 0;
        long j15 = 0;
        long j16 = 0;
        long j17 = 0;
        int i8 = 0;
        int i9 = 0;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        int i10 = 0;
        int i11 = 0;
        boolean z7 = false;
        int i12 = 1;
        vw3 vw3Var6 = null;
        vw3 vw3Var7 = null;
        String str16 = null;
        String str17 = null;
        es5 es5Var2 = null;
        String str18 = null;
        while (true) {
            int i13 = i8;
            String str19 = "POINT";
            is5 is5Var2 = is5Var;
            if (!re3Var.x()) {
                ArrayList arrayList16 = arrayList12;
                ArrayList arrayList17 = arrayList13;
                ArrayList arrayList18 = arrayList14;
                ArrayList arrayList19 = arrayList15;
                LinkedHashMap linkedHashMap4 = linkedHashMap3;
                es5 es5Var3 = es5Var2;
                HashMap hashMap5 = new HashMap();
                int i14 = i7;
                while (i14 < arrayList18.size()) {
                    ArrayList arrayList20 = arrayList18;
                    fs5 fs5Var = (fs5) arrayList20.get(i14);
                    long j18 = fs5Var.b;
                    if (j18 == -1) {
                        j18 = (j10 + arrayList16.size()) - (arrayList17.isEmpty() ? 1L : 0L);
                    }
                    int i15 = fs5Var.c;
                    if (i15 == -1 && j7 != -9223372036854775807L) {
                        i15 = (arrayList17.isEmpty() ? ((gs5) kcf.c(arrayList16)).y : arrayList17).size() - 1;
                    }
                    Uri uri3 = fs5Var.a;
                    hashMap5.put(uri3, new fs5(uri3, j18, i15));
                    i14++;
                    arrayList18 = arrayList20;
                }
                if (es5Var3 != null) {
                    arrayList17.add(es5Var3);
                }
                ArrayList arrayList21 = new ArrayList();
                Iterator it2 = linkedHashMap4.values().iterator();
                while (it2.hasNext()) {
                    cs5 cs5Var = (cs5) it2.next();
                    Uri uri4 = cs5Var.d;
                    Uri uri5 = cs5Var.c;
                    if (uri4 != null ? uri5 == null : uri5 != null) {
                        long j19 = cs5Var.e;
                        if (j19 != -9223372036854775807L) {
                            String str20 = cs5Var.a;
                            long j20 = cs5Var.f;
                            hashMap = hashMap5;
                            it = it2;
                            long j21 = cs5Var.g;
                            long j22 = cs5Var.h;
                            ArrayList arrayList22 = cs5Var.i;
                            boolean z8 = cs5Var.j;
                            long j23 = cs5Var.k;
                            long j24 = cs5Var.l;
                            ArrayList arrayList23 = cs5Var.m;
                            ArrayList arrayList24 = cs5Var.n;
                            ArrayList arrayList25 = new ArrayList(cs5Var.b.values());
                            Boolean bool = cs5Var.o;
                            boolean z9 = bool == null || bool.booleanValue();
                            String str21 = cs5Var.p;
                            String str22 = str21 != null ? str21 : "POINT";
                            String str23 = cs5Var.q;
                            ds5Var = new ds5(str20, uri5, uri4, j19, j20, j21, j22, arrayList22, z8, j23, j24, arrayList23, arrayList24, arrayList25, z9, str22, str23 != null ? str23 : "HIGHLIGHT", cs5Var.r, cs5Var.s, cs5Var.t);
                            if (ds5Var == null) {
                                arrayList21.add(ds5Var);
                            }
                            it2 = it;
                            hashMap5 = hashMap;
                        }
                    }
                    hashMap = hashMap5;
                    it = it2;
                    ds5Var = null;
                    if (ds5Var == null) {
                    }
                    it2 = it;
                    hashMap5 = hashMap;
                }
                HashMap hashMap6 = hashMap5;
                if (j12 == 0 && js5Var != null && js5Var.p) {
                    j12 = js5Var.h;
                }
                return new js5(i11, uri.toString(), arrayList19, j8, z5, j12, z4, i9, j10, i12, j9, j7, z3, z6, j12 != 0, vw3Var6, arrayList16, arrayList17, is5Var2, hashMap6, arrayList21, gs5Var2);
            }
            String z10 = re3Var.z();
            HashMap hashMap7 = hashMap4;
            if (z10.startsWith("#EXT")) {
                arrayList15.add(z10);
            }
            if (z10.startsWith("#EXT-X-PLAYLIST-TYPE")) {
                String k = k(z10, Y, hashMap3, uz4Var);
                if ("VOD".equals(k)) {
                    i11 = 1;
                } else if ("EVENT".equals(k)) {
                    i11 = 2;
                }
                i8 = i13;
                is5Var = is5Var2;
            } else if (z10.equals("#EXT-X-I-FRAMES-ONLY")) {
                i8 = i13;
                is5Var = is5Var2;
                hashMap4 = hashMap7;
                z7 = true;
            } else {
                if (z10.startsWith("#EXT-X-START")) {
                    arrayList = arrayList15;
                    linkedHashMap = linkedHashMap3;
                    long parseDouble = (long) (Double.parseDouble(k(z10, k0, Collections.EMPTY_MAP, uz4Var)) * 1000000.0d);
                    z5 = f(z10, H0, uz4Var);
                    j8 = parseDouble;
                } else {
                    arrayList = arrayList15;
                    linkedHashMap = linkedHashMap3;
                    if (z10.startsWith("#EXT-X-SERVER-CONTROL")) {
                        double g = g(z10, Z, -9.223372036854776E18d, uz4Var);
                        long j25 = g == -9.223372036854776E18d ? -9223372036854775807L : (long) (g * 1000000.0d);
                        boolean f2 = f(z10, a0, uz4Var);
                        double g2 = g(z10, c0, -9.223372036854776E18d, uz4Var);
                        long j26 = g2 == -9.223372036854776E18d ? -9223372036854775807L : (long) (g2 * 1000000.0d);
                        double g3 = g(z10, d0, -9.223372036854776E18d, uz4Var);
                        arrayList15 = arrayList;
                        i8 = i13;
                        hashMap4 = hashMap7;
                        linkedHashMap3 = linkedHashMap;
                        is5Var = new is5(j25, f2, j26, g3 == -9.223372036854776E18d ? -9223372036854775807L : (long) (g3 * 1000000.0d), f(z10, e0, uz4Var));
                    } else if (z10.startsWith("#EXT-X-PART-INF")) {
                        j7 = (long) (Double.parseDouble(k(z10, W, Collections.EMPTY_MAP, uz4Var)) * 1000000.0d);
                    } else {
                        boolean startsWith = z10.startsWith("#EXT-X-MAP");
                        Pattern pattern = m0;
                        Pattern pattern2 = s0;
                        if (startsWith) {
                            String k2 = k(z10, pattern2, hashMap3, uz4Var);
                            String j27 = j(z10, pattern, null, hashMap3, uz4Var);
                            if (j27 != null) {
                                String str24 = ovc.a;
                                String[] split = j27.split("@", -1);
                                j6 = Long.parseLong(split[i7]);
                                if (split.length > 1) {
                                    j14 = Long.parseLong(split[1]);
                                }
                            }
                            long j28 = j6;
                            long j29 = j28 == -1 ? 0L : j14;
                            if (str16 != null && str17 == null) {
                                throw md8.b("The encryption IV attribute must be present when an initialization segment is encrypted with METHOD=AES-128.", null);
                            }
                            gs5 gs5Var3 = new gs5(k2, j29, j28, str16, str17);
                            String str25 = str17;
                            if (j28 != -1) {
                                j29 += j28;
                            }
                            j14 = j29;
                            gs5Var2 = gs5Var3;
                            i8 = i13;
                            j6 = -1;
                            is5Var = is5Var2;
                            hashMap4 = hashMap7;
                            linkedHashMap3 = linkedHashMap;
                            arrayList15 = arrayList;
                            str17 = str25;
                        } else {
                            String str26 = str17;
                            ArrayList arrayList26 = arrayList13;
                            ArrayList arrayList27 = arrayList14;
                            if (z10.startsWith("#EXT-X-TARGETDURATION")) {
                                j9 = Integer.parseInt(k(z10, T, Collections.EMPTY_MAP, uz4Var)) * 1000000;
                            } else if (z10.startsWith("#EXT-X-MEDIA-SEQUENCE")) {
                                j13 = Long.parseLong(k(z10, f0, Collections.EMPTY_MAP, uz4Var));
                                i8 = i13;
                                j10 = j13;
                                is5Var = is5Var2;
                                hashMap4 = hashMap7;
                                linkedHashMap3 = linkedHashMap;
                                arrayList15 = arrayList;
                                str17 = str26;
                                arrayList14 = arrayList27;
                                arrayList13 = arrayList26;
                            } else if (z10.startsWith("#EXT-X-VERSION")) {
                                i12 = Integer.parseInt(k(z10, X, Collections.EMPTY_MAP, uz4Var));
                            } else {
                                if (z10.startsWith("#EXT-X-DEFINE")) {
                                    String j30 = j(z10, x0, null, hashMap3, uz4Var);
                                    String j31 = j(z10, y0, null, hashMap3, uz4Var);
                                    if (j30 != null) {
                                        m(j30, hashMap3);
                                        hashMap3.put(j30, k(z10, I0, hashMap3, uz4Var));
                                    } else if (j31 != null) {
                                        m(j31, hashMap3);
                                        String queryParameter = uri.getQueryParameter(j31);
                                        if (queryParameter == null) {
                                            throw md8.b("QUERYPARAM \"" + j31 + "\" not found in playlist URI", null);
                                        }
                                        hashMap3.put(j31, queryParameter);
                                    } else {
                                        String k3 = k(z10, J0, hashMap3, uz4Var);
                                        m(k3, hashMap3);
                                        String str27 = (String) ns5Var2.l.get(k3);
                                        if (str27 != null) {
                                            hashMap3.put(k3, str27);
                                        }
                                    }
                                    str = str16;
                                    i = i13;
                                    str2 = str14;
                                    i2 = i7;
                                    j = j6;
                                    i3 = i10;
                                    es5Var = es5Var2;
                                    str3 = str18;
                                    j2 = j16;
                                    str4 = str15;
                                    hashMap2 = hashMap7;
                                    linkedHashMap2 = linkedHashMap;
                                    arrayList2 = arrayList26;
                                    str5 = uri2;
                                    treeMap = treeMap2;
                                } else if (z10.startsWith("#EXTINF")) {
                                    j16 = new BigDecimal(k(z10, g0, Collections.EMPTY_MAP, uz4Var)).multiply(new BigDecimal(1000000L)).longValue();
                                    str15 = j(z10, h0, str14, hashMap3, uz4Var);
                                } else if (z10.startsWith("#EXT-X-SKIP")) {
                                    int parseInt = Integer.parseInt(k(z10, b0, Collections.EMPTY_MAP, uz4Var));
                                    nif.q((js5Var2 == null || !arrayList12.isEmpty()) ? i7 : 1);
                                    String str28 = ovc.a;
                                    long j32 = js5Var2.k;
                                    uz5 uz5Var = js5Var2.r;
                                    int i16 = (int) (j10 - j32);
                                    int i17 = parseInt + i16;
                                    if (i16 >= 0 && i17 <= uz5Var.size()) {
                                        long j33 = j15;
                                        str17 = str26;
                                        while (i16 < i17) {
                                            gs5 gs5Var4 = (gs5) uz5Var.get(i16);
                                            if (j10 != js5Var2.k) {
                                                int i18 = (js5Var2.j - i9) + gs5Var4.d;
                                                uz5 uz5Var2 = gs5Var4.y;
                                                ArrayList arrayList28 = new ArrayList();
                                                int i19 = i7;
                                                long j34 = j33;
                                                while (i19 < uz5Var2.size()) {
                                                    es5 es5Var4 = (es5) uz5Var2.get(i19);
                                                    arrayList28.add(new es5(es5Var4.a, es5Var4.b, es5Var4.c, i18, j34, es5Var4.f, es5Var4.h, es5Var4.n, es5Var4.r, es5Var4.s, es5Var4.w, es5Var4.x, es5Var4.y));
                                                    j34 += es5Var4.c;
                                                    i19++;
                                                    str14 = str14;
                                                }
                                                str6 = str14;
                                                gs5Var4 = new gs5(gs5Var4.a, gs5Var4.b, gs5Var4.x, gs5Var4.c, i18, j33, gs5Var4.f, gs5Var4.h, gs5Var4.n, gs5Var4.r, gs5Var4.s, gs5Var4.w, arrayList28);
                                            } else {
                                                str6 = str14;
                                            }
                                            arrayList12.add(gs5Var4);
                                            long j35 = gs5Var4.c;
                                            String str29 = gs5Var4.n;
                                            j33 += j35;
                                            long j36 = gs5Var4.s;
                                            if (j36 != -1) {
                                                j14 = gs5Var4.r + j36;
                                            }
                                            int i20 = gs5Var4.d;
                                            gs5 gs5Var5 = gs5Var4.b;
                                            vw3 vw3Var8 = gs5Var4.f;
                                            String str30 = gs5Var4.h;
                                            if (str29 == null || !str29.equals(Long.toHexString(j13))) {
                                                str17 = str29;
                                            }
                                            j13++;
                                            i16++;
                                            i13 = i20;
                                            gs5Var2 = gs5Var5;
                                            str16 = str30;
                                            vw3Var7 = vw3Var8;
                                            j11 = j33;
                                            str14 = str6;
                                        }
                                        ns5Var2 = ns5Var;
                                        i8 = i13;
                                        is5Var = is5Var2;
                                        hashMap4 = hashMap7;
                                        linkedHashMap3 = linkedHashMap;
                                        arrayList15 = arrayList;
                                        arrayList14 = arrayList27;
                                        arrayList13 = arrayList26;
                                        j15 = j33;
                                    }
                                } else {
                                    str2 = str14;
                                    if (z10.startsWith("#EXT-X-KEY")) {
                                        String k4 = k(z10, p0, hashMap3, uz4Var);
                                        String j37 = j(z10, q0, "identity", hashMap3, uz4Var);
                                        if ("NONE".equals(k4)) {
                                            treeMap2.clear();
                                            vw3Var7 = null;
                                            str16 = null;
                                            str17 = null;
                                        } else {
                                            String j38 = j(z10, t0, null, hashMap3, uz4Var);
                                            if (!"identity".equals(j37)) {
                                                String str31 = str18;
                                                if (str31 == null) {
                                                    str18 = ("SAMPLE-AES-CENC".equals(k4) || "SAMPLE-AES-CTR".equals(k4)) ? "cenc" : "cbcs";
                                                } else {
                                                    str18 = str31;
                                                }
                                                uw3 c4 = c(z10, j37, hashMap3, uz4Var);
                                                if (c4 != null) {
                                                    treeMap2.put(j37, c4);
                                                    str17 = j38;
                                                    vw3Var7 = null;
                                                    str16 = null;
                                                }
                                            } else if ("AES-128".equals(k4)) {
                                                str16 = k(z10, pattern2, hashMap3, uz4Var);
                                                str17 = j38;
                                            }
                                            str17 = j38;
                                            str16 = null;
                                        }
                                        ns5Var2 = ns5Var;
                                        i8 = i13;
                                        is5Var = is5Var2;
                                        hashMap4 = hashMap7;
                                        linkedHashMap3 = linkedHashMap;
                                        arrayList15 = arrayList;
                                    } else {
                                        String str32 = str18;
                                        if (z10.startsWith("#EXT-X-BYTERANGE")) {
                                            String k5 = k(z10, l0, hashMap3, uz4Var);
                                            String str33 = ovc.a;
                                            String[] split2 = k5.split("@", -1);
                                            j6 = Long.parseLong(split2[i7]);
                                            if (split2.length > 1) {
                                                j14 = Long.parseLong(split2[1]);
                                            }
                                        } else if (z10.startsWith("#EXT-X-DISCONTINUITY-SEQUENCE")) {
                                            i9 = Integer.parseInt(z10.substring(z10.indexOf(58) + 1));
                                            ns5Var2 = ns5Var;
                                            str18 = str32;
                                            i8 = i13;
                                            is5Var = is5Var2;
                                            hashMap4 = hashMap7;
                                            linkedHashMap3 = linkedHashMap;
                                            arrayList15 = arrayList;
                                            str17 = str26;
                                            arrayList14 = arrayList27;
                                            arrayList13 = arrayList26;
                                            str14 = str2;
                                            z4 = true;
                                        } else if (z10.equals("#EXT-X-DISCONTINUITY")) {
                                            i8 = i13 + 1;
                                            ns5Var2 = ns5Var;
                                            str18 = str32;
                                            is5Var = is5Var2;
                                            hashMap4 = hashMap7;
                                            linkedHashMap3 = linkedHashMap;
                                            arrayList15 = arrayList;
                                            str17 = str26;
                                        } else {
                                            if (z10.startsWith("#EXT-X-PROGRAM-DATE-TIME")) {
                                                if (j12 == 0) {
                                                    j12 = ovc.X(ovc.a0(z10.substring(z10.indexOf(58) + 1))) - j15;
                                                }
                                            } else if (z10.equals("#EXT-X-GAP")) {
                                                ns5Var2 = ns5Var;
                                                str18 = str32;
                                                i8 = i13;
                                                is5Var = is5Var2;
                                                hashMap4 = hashMap7;
                                                linkedHashMap3 = linkedHashMap;
                                                arrayList15 = arrayList;
                                                str17 = str26;
                                                arrayList14 = arrayList27;
                                                arrayList13 = arrayList26;
                                                str14 = str2;
                                                i10 = 1;
                                            } else if (z10.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                                                ns5Var2 = ns5Var;
                                                str18 = str32;
                                                i8 = i13;
                                                is5Var = is5Var2;
                                                hashMap4 = hashMap7;
                                                linkedHashMap3 = linkedHashMap;
                                                arrayList15 = arrayList;
                                                str17 = str26;
                                                arrayList14 = arrayList27;
                                                arrayList13 = arrayList26;
                                                str14 = str2;
                                                z3 = true;
                                            } else if (z10.equals("#EXT-X-ENDLIST")) {
                                                ns5Var2 = ns5Var;
                                                str18 = str32;
                                                i8 = i13;
                                                is5Var = is5Var2;
                                                hashMap4 = hashMap7;
                                                linkedHashMap3 = linkedHashMap;
                                                arrayList15 = arrayList;
                                                str17 = str26;
                                                arrayList14 = arrayList27;
                                                arrayList13 = arrayList26;
                                                str14 = str2;
                                                z6 = true;
                                            } else if (z10.startsWith("#EXT-X-RENDITION-REPORT")) {
                                                arrayList27.add(new fs5(Uri.parse(oof.c(uri2, k(z10, pattern2, hashMap3, uz4Var))), i(z10, i0, uz4Var), h(z10, j0, uz4Var)));
                                            } else if (z10.startsWith("#EXT-X-PRELOAD-HINT")) {
                                                es5 es5Var5 = es5Var2;
                                                if (es5Var5 == null && "PART".equals(k(z10, v0, hashMap3, uz4Var))) {
                                                    vw3 vw3Var9 = vw3Var7;
                                                    String k6 = k(z10, pattern2, hashMap3, uz4Var);
                                                    long i21 = i(z10, n0, uz4Var);
                                                    long i22 = i(z10, o0, uz4Var);
                                                    String hexString = str16 == null ? null : str26 != null ? str26 : Long.toHexString(j13);
                                                    if (vw3Var9 != null || treeMap2.isEmpty()) {
                                                        vw3Var = vw3Var9;
                                                    } else {
                                                        uw3[] uw3VarArr = (uw3[]) treeMap2.values().toArray(new uw3[i7]);
                                                        vw3 vw3Var10 = new vw3(str32, true, uw3VarArr);
                                                        if (vw3Var6 == null) {
                                                            vw3Var2 = b(str32, uw3VarArr);
                                                            vw3Var = vw3Var10;
                                                            if (i21 == -1 && i22 == -1) {
                                                                str7 = str16;
                                                                i4 = i13;
                                                                es5Var2 = es5Var5;
                                                            } else {
                                                                if (i21 == -1) {
                                                                    i21 = 0;
                                                                }
                                                                long j39 = j11;
                                                                es5 es5Var6 = new es5(k6, gs5Var2, 0L, i13, j39, vw3Var, str16, hexString, i21, i22, false, false, true);
                                                                j11 = j39;
                                                                str7 = str16;
                                                                i4 = i13;
                                                                es5Var2 = es5Var6;
                                                            }
                                                            arrayList14 = arrayList27;
                                                            str18 = str32;
                                                            vw3Var6 = vw3Var2;
                                                            vw3Var7 = vw3Var;
                                                            i8 = i4;
                                                            str16 = str7;
                                                            is5Var = is5Var2;
                                                            hashMap4 = hashMap7;
                                                            linkedHashMap3 = linkedHashMap;
                                                            arrayList15 = arrayList;
                                                            str17 = str26;
                                                            arrayList13 = arrayList26;
                                                            str14 = str2;
                                                            i7 = 0;
                                                            ns5Var2 = ns5Var;
                                                        } else {
                                                            vw3Var = vw3Var10;
                                                        }
                                                    }
                                                    vw3Var2 = vw3Var6;
                                                    if (i21 == -1) {
                                                    }
                                                    if (i21 == -1) {
                                                    }
                                                    long j392 = j11;
                                                    es5 es5Var62 = new es5(k6, gs5Var2, 0L, i13, j392, vw3Var, str16, hexString, i21, i22, false, false, true);
                                                    j11 = j392;
                                                    str7 = str16;
                                                    i4 = i13;
                                                    es5Var2 = es5Var62;
                                                    arrayList14 = arrayList27;
                                                    str18 = str32;
                                                    vw3Var6 = vw3Var2;
                                                    vw3Var7 = vw3Var;
                                                    i8 = i4;
                                                    str16 = str7;
                                                    is5Var = is5Var2;
                                                    hashMap4 = hashMap7;
                                                    linkedHashMap3 = linkedHashMap;
                                                    arrayList15 = arrayList;
                                                    str17 = str26;
                                                    arrayList13 = arrayList26;
                                                    str14 = str2;
                                                    i7 = 0;
                                                    ns5Var2 = ns5Var;
                                                } else {
                                                    str = str16;
                                                    i = i13;
                                                    arrayList27 = arrayList27;
                                                    str5 = uri2;
                                                    es5Var = es5Var5;
                                                    str3 = str32;
                                                    treeMap = treeMap2;
                                                    i2 = i7;
                                                    j = j6;
                                                    i3 = i10;
                                                    j2 = j16;
                                                    str4 = str15;
                                                    hashMap2 = hashMap7;
                                                    linkedHashMap2 = linkedHashMap;
                                                    arrayList2 = arrayList26;
                                                }
                                            } else {
                                                str = str16;
                                                i = i13;
                                                vw3 vw3Var11 = vw3Var7;
                                                es5 es5Var7 = es5Var2;
                                                if (z10.startsWith("#EXT-X-PART")) {
                                                    String hexString2 = str == null ? null : str26 != null ? str26 : Long.toHexString(j13);
                                                    String k7 = k(z10, pattern2, hashMap3, uz4Var);
                                                    long parseDouble2 = (long) (Double.parseDouble(k(z10, U, Collections.EMPTY_MAP, uz4Var)) * 1000000.0d);
                                                    boolean f3 = f(z10, F0, uz4Var) | (z3 && arrayList26.isEmpty());
                                                    boolean f4 = f(z10, G0, uz4Var);
                                                    String j40 = j(z10, pattern, null, hashMap3, uz4Var);
                                                    if (j40 != null) {
                                                        String str34 = ovc.a;
                                                        String[] split3 = j40.split("@", -1);
                                                        j5 = Long.parseLong(split3[0]);
                                                        str13 = uri2;
                                                        if (split3.length > 1) {
                                                            j17 = Long.parseLong(split3[1]);
                                                        }
                                                    } else {
                                                        str13 = uri2;
                                                        j5 = -1;
                                                    }
                                                    if (j5 == -1) {
                                                        j17 = 0;
                                                    }
                                                    if (vw3Var11 != null || treeMap2.isEmpty()) {
                                                        vw3Var4 = vw3Var11;
                                                    } else {
                                                        uw3[] uw3VarArr2 = (uw3[]) treeMap2.values().toArray(new uw3[0]);
                                                        vw3 vw3Var12 = new vw3(str32, true, uw3VarArr2);
                                                        if (vw3Var6 == null) {
                                                            vw3Var5 = b(str32, uw3VarArr2);
                                                            vw3Var4 = vw3Var12;
                                                            long j41 = j11;
                                                            arrayList26.add(new es5(k7, gs5Var2, parseDouble2, i, j41, vw3Var4, str, hexString2, j17, j5, f4, f3, false));
                                                            j11 = j41 + parseDouble2;
                                                            if (j5 != -1) {
                                                                j17 += j5;
                                                            }
                                                            arrayList14 = arrayList27;
                                                            str18 = str32;
                                                            vw3Var6 = vw3Var5;
                                                            arrayList13 = arrayList26;
                                                            vw3Var7 = vw3Var4;
                                                            i8 = i;
                                                            str16 = str;
                                                            uri2 = str13;
                                                            is5Var = is5Var2;
                                                            hashMap4 = hashMap7;
                                                            linkedHashMap3 = linkedHashMap;
                                                            arrayList15 = arrayList;
                                                            str17 = str26;
                                                            str14 = str2;
                                                            i7 = 0;
                                                            ns5Var2 = ns5Var;
                                                            es5Var2 = es5Var7;
                                                        } else {
                                                            vw3Var4 = vw3Var12;
                                                        }
                                                    }
                                                    vw3Var5 = vw3Var6;
                                                    long j412 = j11;
                                                    arrayList26.add(new es5(k7, gs5Var2, parseDouble2, i, j412, vw3Var4, str, hexString2, j17, j5, f4, f3, false));
                                                    j11 = j412 + parseDouble2;
                                                    if (j5 != -1) {
                                                    }
                                                    arrayList14 = arrayList27;
                                                    str18 = str32;
                                                    vw3Var6 = vw3Var5;
                                                    arrayList13 = arrayList26;
                                                    vw3Var7 = vw3Var4;
                                                    i8 = i;
                                                    str16 = str;
                                                    uri2 = str13;
                                                    is5Var = is5Var2;
                                                    hashMap4 = hashMap7;
                                                    linkedHashMap3 = linkedHashMap;
                                                    arrayList15 = arrayList;
                                                    str17 = str26;
                                                    str14 = str2;
                                                    i7 = 0;
                                                    ns5Var2 = ns5Var;
                                                    es5Var2 = es5Var7;
                                                } else {
                                                    str5 = uri2;
                                                    if (z10.startsWith("#EXT-X-DATERANGE")) {
                                                        if (j(z10, L0, str2, hashMap3, uz4Var).equals("com.apple.hls.interstitial")) {
                                                            String k8 = k(z10, K0, hashMap3, uz4Var);
                                                            String j42 = j(z10, R0, null, hashMap3, uz4Var);
                                                            Uri parse = j42 != null ? Uri.parse(j42) : null;
                                                            arrayList4 = arrayList26;
                                                            String j43 = j(z10, S0, null, hashMap3, uz4Var);
                                                            Uri parse2 = j43 != null ? Uri.parse(j43) : null;
                                                            vw3Var7 = vw3Var11;
                                                            String j44 = j(z10, M0, null, hashMap3, uz4Var);
                                                            long X2 = j44 != null ? ovc.X(ovc.a0(j44)) : -9223372036854775807L;
                                                            String j45 = j(z10, O0, null, hashMap3, uz4Var);
                                                            long X3 = j45 != null ? ovc.X(ovc.a0(j45)) : -9223372036854775807L;
                                                            ArrayList arrayList29 = new ArrayList();
                                                            str2 = str2;
                                                            String j46 = j(z10, N0, null, hashMap3, uz4Var);
                                                            if (j46 != null) {
                                                                String str35 = ovc.a;
                                                                treeMap = treeMap2;
                                                                String[] split4 = j46.split(",", -1);
                                                                int length = split4.length;
                                                                int i23 = 0;
                                                                while (i23 < length) {
                                                                    int i24 = i23;
                                                                    String trim = split4[i23].trim();
                                                                    trim.getClass();
                                                                    switch (trim.hashCode()) {
                                                                        case 79491:
                                                                            i6 = length;
                                                                            if (trim.equals("PRE")) {
                                                                                c3 = 0;
                                                                                break;
                                                                            }
                                                                            c3 = 65535;
                                                                            break;
                                                                        case 2430593:
                                                                            i6 = length;
                                                                            if (trim.equals("ONCE")) {
                                                                                c3 = 1;
                                                                                break;
                                                                            }
                                                                            c3 = 65535;
                                                                            break;
                                                                        case 2461856:
                                                                            i6 = length;
                                                                            if (trim.equals("POST")) {
                                                                                c3 = 2;
                                                                                break;
                                                                            }
                                                                            c3 = 65535;
                                                                            break;
                                                                        default:
                                                                            i6 = length;
                                                                            c3 = 65535;
                                                                            break;
                                                                    }
                                                                    switch (c3) {
                                                                        case 0:
                                                                        case 1:
                                                                        case 2:
                                                                            arrayList29.add(trim);
                                                                            break;
                                                                    }
                                                                    i23 = i24 + 1;
                                                                    length = i6;
                                                                }
                                                            } else {
                                                                treeMap = treeMap2;
                                                            }
                                                            arrayList27 = arrayList27;
                                                            double g4 = g(z10, V, -1.0d, uz4Var);
                                                            long j47 = g4 >= 0.0d ? (long) (g4 * 1000000.0d) : -9223372036854775807L;
                                                            es5 es5Var8 = es5Var7;
                                                            double g5 = g(z10, P0, -1.0d, uz4Var);
                                                            long j48 = g5 >= 0.0d ? (long) (g5 * 1000000.0d) : -9223372036854775807L;
                                                            boolean f5 = f(z10, Q0, uz4Var);
                                                            double g6 = g(z10, T0, Double.MIN_VALUE, uz4Var);
                                                            long j49 = g6 != Double.MIN_VALUE ? (long) (g6 * 1000000.0d) : -9223372036854775807L;
                                                            double g7 = g(z10, U0, -1.0d, uz4Var);
                                                            long j50 = g7 >= 0.0d ? (long) (g7 * 1000000.0d) : -9223372036854775807L;
                                                            ArrayList arrayList30 = new ArrayList();
                                                            String j51 = j(z10, V0, null, hashMap3, uz4Var);
                                                            if (j51 != null) {
                                                                String str36 = ovc.a;
                                                                String[] split5 = j51.split(",", -1);
                                                                int length2 = split5.length;
                                                                str8 = str32;
                                                                int i25 = 0;
                                                                while (i25 < length2) {
                                                                    int i26 = i25;
                                                                    String trim2 = split5[i25].trim();
                                                                    trim2.getClass();
                                                                    String[] strArr = split5;
                                                                    if (trim2.equals("IN") || trim2.equals("OUT")) {
                                                                        arrayList30.add(trim2);
                                                                    }
                                                                    i25 = i26 + 1;
                                                                    split5 = strArr;
                                                                }
                                                            } else {
                                                                str8 = str32;
                                                            }
                                                            ArrayList arrayList31 = new ArrayList();
                                                            String j52 = j(z10, W0, null, hashMap3, uz4Var);
                                                            if (j52 != null) {
                                                                String str37 = ovc.a;
                                                                String[] split6 = j52.split(",", -1);
                                                                int length3 = split6.length;
                                                                int i27 = 0;
                                                                while (i27 < length3) {
                                                                    String[] strArr2 = split6;
                                                                    String trim3 = split6[i27].trim();
                                                                    trim3.getClass();
                                                                    int i28 = length3;
                                                                    if (trim3.equals("JUMP") || trim3.equals("SKIP")) {
                                                                        arrayList31.add(trim3);
                                                                    }
                                                                    i27++;
                                                                    length3 = i28;
                                                                    split6 = strArr2;
                                                                }
                                                            }
                                                            Boolean valueOf = j(z10, X0, null, hashMap3, uz4Var) != null ? Boolean.valueOf(!r4.equals("NO")) : null;
                                                            String j53 = j(z10, Y0, null, hashMap3, uz4Var);
                                                            if (j53 != null) {
                                                                if (j53.equals("RANGE")) {
                                                                    str19 = "RANGE";
                                                                }
                                                                j4 = j(z10, Z0, null, hashMap3, uz4Var);
                                                                if (j4 != null) {
                                                                    str10 = "PRIMARY";
                                                                    if (!j4.equals("PRIMARY")) {
                                                                        str10 = "HIGHLIGHT";
                                                                    }
                                                                    double g8 = g(z10, a1, -1.0d, uz4Var);
                                                                    long j54 = g8 >= 0.0d ? (long) (g8 * 1000000.0d) : -9223372036854775807L;
                                                                    str11 = str19;
                                                                    double g9 = g(z10, b1, -1.0d, uz4Var);
                                                                    long j55 = g9 >= 0.0d ? (long) (g9 * 1000000.0d) : -9223372036854775807L;
                                                                    String j56 = j(z10, c1, null, hashMap3, uz4Var);
                                                                    ArrayList arrayList32 = new ArrayList();
                                                                    String substring = z10.substring(17);
                                                                    int i29 = uz4.b;
                                                                    b = uz4Var.b(e1, substring);
                                                                    while (true) {
                                                                        str12 = str11;
                                                                        if (b.find()) {
                                                                            String group = b.group();
                                                                            group.getClass();
                                                                            es5 es5Var9 = es5Var8;
                                                                            switch (group.hashCode()) {
                                                                                case -2136701954:
                                                                                    if (group.equals("X-SNAP=")) {
                                                                                        c2 = 0;
                                                                                        break;
                                                                                    }
                                                                                    c2 = 65535;
                                                                                    break;
                                                                                case -1843050726:
                                                                                    if (group.equals("X-CONTENT-MAY-VARY=")) {
                                                                                        c2 = 1;
                                                                                        break;
                                                                                    }
                                                                                    c2 = 65535;
                                                                                    break;
                                                                                case -148960310:
                                                                                    if (group.equals("X-PLAYOUT-LIMIT=")) {
                                                                                        c2 = 2;
                                                                                        break;
                                                                                    }
                                                                                    c2 = 65535;
                                                                                    break;
                                                                                case -36345757:
                                                                                    if (group.equals("X-TIMELINE-STYLE=")) {
                                                                                        c2 = 3;
                                                                                        break;
                                                                                    }
                                                                                    c2 = 65535;
                                                                                    break;
                                                                                case 397239341:
                                                                                    if (group.equals("X-ASSET-LIST=")) {
                                                                                        c2 = 4;
                                                                                        break;
                                                                                    }
                                                                                    c2 = 65535;
                                                                                    break;
                                                                                case 850193465:
                                                                                    if (group.equals("X-TIMELINE-OCCUPIES=")) {
                                                                                        c2 = 5;
                                                                                        break;
                                                                                    }
                                                                                    c2 = 65535;
                                                                                    break;
                                                                                case 1065650400:
                                                                                    if (group.equals("X-SKIP-CONTROL-DURATION=")) {
                                                                                        c2 = 6;
                                                                                        break;
                                                                                    }
                                                                                    c2 = 65535;
                                                                                    break;
                                                                                case 1274498945:
                                                                                    if (group.equals("X-SKIP-CONTROL-OFFSET=")) {
                                                                                        c2 = 7;
                                                                                        break;
                                                                                    }
                                                                                    c2 = 65535;
                                                                                    break;
                                                                                case 1472528844:
                                                                                    if (group.equals("X-RESTRICT=")) {
                                                                                        c2 = '\b';
                                                                                        break;
                                                                                    }
                                                                                    c2 = 65535;
                                                                                    break;
                                                                                case 1748487807:
                                                                                    if (group.equals("X-RESUME-OFFSET=")) {
                                                                                        c2 = '\t';
                                                                                        break;
                                                                                    }
                                                                                    c2 = 65535;
                                                                                    break;
                                                                                case 1814205923:
                                                                                    if (group.equals("X-ASSET-URI=")) {
                                                                                        c2 = '\n';
                                                                                        break;
                                                                                    }
                                                                                    c2 = 65535;
                                                                                    break;
                                                                                case 2080546752:
                                                                                    if (group.equals("X-SKIP-CONTROL-LABEL-ID=")) {
                                                                                        c2 = 11;
                                                                                        break;
                                                                                    }
                                                                                    c2 = 65535;
                                                                                    break;
                                                                                default:
                                                                                    c2 = 65535;
                                                                                    break;
                                                                            }
                                                                            switch (c2) {
                                                                                case 0:
                                                                                case 1:
                                                                                case 2:
                                                                                case 3:
                                                                                case 4:
                                                                                case 5:
                                                                                case 6:
                                                                                case 7:
                                                                                case '\b':
                                                                                case '\t':
                                                                                case '\n':
                                                                                case 11:
                                                                                    arrayList10 = arrayList29;
                                                                                    matcher = b;
                                                                                    z = f5;
                                                                                    arrayList11 = arrayList12;
                                                                                    break;
                                                                                default:
                                                                                    matcher = b;
                                                                                    String n2 = xv2.n(1, 0, group);
                                                                                    String concat = n2.concat("=");
                                                                                    int length4 = concat.length() + substring.indexOf(concat);
                                                                                    z = f5;
                                                                                    String substring2 = substring.substring(length4, (substring.length() == length4 + 1 ? 1 : 2) + length4);
                                                                                    if (substring2.startsWith("\"")) {
                                                                                        bs5Var = new bs5(0, n2, k(substring, Pattern.compile(n2.concat("=\"((?:.|\f)+?)\"")), hashMap3, uz4Var));
                                                                                        arrayList11 = arrayList12;
                                                                                        arrayList10 = arrayList29;
                                                                                    } else if (substring2.equals("0x") || substring2.equals("0X")) {
                                                                                        arrayList11 = arrayList12;
                                                                                        arrayList10 = arrayList29;
                                                                                        bs5Var = new bs5(1, n2, k(substring, Pattern.compile(n2.concat("=(0[xX][A-F0-9]+)")), hashMap3, uz4Var));
                                                                                    } else {
                                                                                        arrayList11 = arrayList12;
                                                                                        arrayList10 = arrayList29;
                                                                                        bs5Var = new bs5(n2, Double.parseDouble(k(substring, Pattern.compile(n2.concat("=([\\d\\.]+)\\b")), Collections.EMPTY_MAP, uz4Var)));
                                                                                    }
                                                                                    arrayList32.add(bs5Var);
                                                                                    break;
                                                                            }
                                                                            arrayList12 = arrayList11;
                                                                            str11 = str12;
                                                                            b = matcher;
                                                                            f5 = z;
                                                                            arrayList29 = arrayList10;
                                                                            es5Var8 = es5Var9;
                                                                        } else {
                                                                            ArrayList arrayList33 = arrayList29;
                                                                            es5Var = es5Var8;
                                                                            boolean z11 = f5;
                                                                            linkedHashMap2 = linkedHashMap;
                                                                            ArrayList arrayList34 = arrayList12;
                                                                            cs5 cs5Var2 = linkedHashMap2.containsKey(k8) ? (cs5) linkedHashMap2.get(k8) : new cs5(k8);
                                                                            if (parse == null) {
                                                                                cs5Var2.getClass();
                                                                            } else {
                                                                                Uri uri6 = cs5Var2.c;
                                                                                if (uri6 != null) {
                                                                                    nif.i(uri6.equals(parse), "Can't change assetUri from %s to %s", cs5Var2.c, parse);
                                                                                }
                                                                                cs5Var2.c = parse;
                                                                            }
                                                                            if (parse2 != null) {
                                                                                Uri uri7 = cs5Var2.d;
                                                                                if (uri7 != null) {
                                                                                    nif.i(uri7.equals(parse2), "Can't change assetListUri from %s to %s", cs5Var2.d, parse2);
                                                                                }
                                                                                cs5Var2.d = parse2;
                                                                            }
                                                                            if (X2 != -9223372036854775807L) {
                                                                                long j57 = cs5Var2.e;
                                                                                if (j57 != -9223372036854775807L) {
                                                                                    nif.g(j57 == X2, "Can't change startDateUnixUs from %s to %s", j57, X2);
                                                                                }
                                                                                cs5Var2.e = X2;
                                                                            }
                                                                            if (X3 != -9223372036854775807L) {
                                                                                long j58 = cs5Var2.f;
                                                                                if (j58 != -9223372036854775807L) {
                                                                                    nif.g(j58 == X3, "Can't change endDateUnixUs from %s to %s", j58, X3);
                                                                                }
                                                                                cs5Var2.f = X3;
                                                                            }
                                                                            if (j47 != -9223372036854775807L) {
                                                                                long j59 = cs5Var2.g;
                                                                                if (j59 != -9223372036854775807L) {
                                                                                    nif.g(j59 == j47, "Can't change durationUs from %s to %s", j59, j47);
                                                                                }
                                                                                cs5Var2.g = j47;
                                                                            }
                                                                            if (j48 != -9223372036854775807L) {
                                                                                long j60 = cs5Var2.h;
                                                                                if (j60 != -9223372036854775807L) {
                                                                                    nif.g(j60 == j48, "Can't change plannedDurationUs from %s to %s", j60, j48);
                                                                                }
                                                                                cs5Var2.h = j48;
                                                                            }
                                                                            if (arrayList33.isEmpty()) {
                                                                                arrayList5 = arrayList34;
                                                                            } else {
                                                                                if (cs5Var2.i.isEmpty()) {
                                                                                    arrayList5 = arrayList34;
                                                                                    arrayList6 = arrayList33;
                                                                                } else {
                                                                                    arrayList6 = arrayList33;
                                                                                    boolean equals = cs5Var2.i.equals(arrayList6);
                                                                                    StringBuilder sb = new StringBuilder("Can't change cue from ");
                                                                                    ArrayList arrayList35 = cs5Var2.i;
                                                                                    StringBuilder sb2 = new StringBuilder();
                                                                                    Iterator it3 = arrayList35.iterator();
                                                                                    if (it3.hasNext()) {
                                                                                        arrayList5 = arrayList34;
                                                                                        Object next = it3.next();
                                                                                        while (true) {
                                                                                            sb2.append((CharSequence) next);
                                                                                            if (it3.hasNext()) {
                                                                                                sb2.append((CharSequence) ", ");
                                                                                                next = it3.next();
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        arrayList5 = arrayList34;
                                                                                    }
                                                                                    sb.append(sb2.toString());
                                                                                    sb.append(" to ");
                                                                                    StringBuilder sb3 = new StringBuilder();
                                                                                    Iterator it4 = arrayList6.iterator();
                                                                                    if (it4.hasNext()) {
                                                                                        Object next2 = it4.next();
                                                                                        while (true) {
                                                                                            sb3.append((CharSequence) next2);
                                                                                            if (it4.hasNext()) {
                                                                                                sb3.append((CharSequence) ", ");
                                                                                                next2 = it4.next();
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    sb.append(sb3.toString());
                                                                                    nif.e(sb.toString(), equals);
                                                                                }
                                                                                cs5Var2.i = arrayList6;
                                                                            }
                                                                            if (z11) {
                                                                                cs5Var2.j = true;
                                                                            }
                                                                            if (j49 != -9223372036854775807L) {
                                                                                long j61 = cs5Var2.k;
                                                                                if (j61 != -9223372036854775807L) {
                                                                                    nif.g(j61 == j49, "Can't change resumeOffsetUs from %s to %s", j61, j49);
                                                                                }
                                                                                cs5Var2.k = j49;
                                                                            }
                                                                            if (j50 != -9223372036854775807L) {
                                                                                long j62 = cs5Var2.l;
                                                                                if (j62 != -9223372036854775807L) {
                                                                                    nif.g(j62 == j50, "Can't change playoutLimitUs from %s to %s", j62, j50);
                                                                                }
                                                                                cs5Var2.l = j50;
                                                                            }
                                                                            if (!arrayList30.isEmpty()) {
                                                                                if (cs5Var2.m.isEmpty()) {
                                                                                    arrayList9 = arrayList30;
                                                                                } else {
                                                                                    arrayList9 = arrayList30;
                                                                                    boolean equals2 = cs5Var2.m.equals(arrayList9);
                                                                                    StringBuilder sb4 = new StringBuilder("Can't change snapTypes from ");
                                                                                    ArrayList arrayList36 = cs5Var2.m;
                                                                                    StringBuilder sb5 = new StringBuilder();
                                                                                    Iterator it5 = arrayList36.iterator();
                                                                                    if (it5.hasNext()) {
                                                                                        Object next3 = it5.next();
                                                                                        while (true) {
                                                                                            sb5.append((CharSequence) next3);
                                                                                            if (it5.hasNext()) {
                                                                                                sb5.append((CharSequence) ", ");
                                                                                                next3 = it5.next();
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    sb4.append(sb5.toString());
                                                                                    sb4.append(" to ");
                                                                                    StringBuilder sb6 = new StringBuilder();
                                                                                    Iterator it6 = arrayList9.iterator();
                                                                                    if (it6.hasNext()) {
                                                                                        Object next4 = it6.next();
                                                                                        while (true) {
                                                                                            sb6.append((CharSequence) next4);
                                                                                            if (it6.hasNext()) {
                                                                                                sb6.append((CharSequence) ", ");
                                                                                                next4 = it6.next();
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    sb4.append(sb6.toString());
                                                                                    nif.e(sb4.toString(), equals2);
                                                                                }
                                                                                cs5Var2.m = arrayList9;
                                                                            }
                                                                            if (!arrayList31.isEmpty()) {
                                                                                if (cs5Var2.n.isEmpty()) {
                                                                                    arrayList8 = arrayList31;
                                                                                } else {
                                                                                    arrayList8 = arrayList31;
                                                                                    boolean equals3 = cs5Var2.n.equals(arrayList8);
                                                                                    StringBuilder sb7 = new StringBuilder("Can't change restrictions from ");
                                                                                    ArrayList arrayList37 = cs5Var2.n;
                                                                                    StringBuilder sb8 = new StringBuilder();
                                                                                    Iterator it7 = arrayList37.iterator();
                                                                                    if (it7.hasNext()) {
                                                                                        Object next5 = it7.next();
                                                                                        while (true) {
                                                                                            sb8.append((CharSequence) next5);
                                                                                            if (it7.hasNext()) {
                                                                                                sb8.append((CharSequence) ", ");
                                                                                                next5 = it7.next();
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    sb7.append(sb8.toString());
                                                                                    sb7.append(" to ");
                                                                                    StringBuilder sb9 = new StringBuilder();
                                                                                    Iterator it8 = arrayList8.iterator();
                                                                                    if (it8.hasNext()) {
                                                                                        while (true) {
                                                                                            sb9.append((CharSequence) it8.next());
                                                                                            if (it8.hasNext()) {
                                                                                                sb9.append((CharSequence) ", ");
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    sb7.append(sb9.toString());
                                                                                    nif.e(sb7.toString(), equals3);
                                                                                }
                                                                                cs5Var2.n = arrayList8;
                                                                            }
                                                                            HashMap hashMap8 = cs5Var2.b;
                                                                            if (!arrayList32.isEmpty()) {
                                                                                int i30 = 0;
                                                                                while (i30 < arrayList32.size()) {
                                                                                    bs5 bs5Var2 = (bs5) arrayList32.get(i30);
                                                                                    String str38 = bs5Var2.a;
                                                                                    bs5 bs5Var3 = (bs5) hashMap8.get(str38);
                                                                                    if (bs5Var3 != null) {
                                                                                        boolean equals4 = bs5Var3.equals(bs5Var2);
                                                                                        arrayList7 = arrayList32;
                                                                                        Object[] objArr = {str38, bs5Var3.d, Double.valueOf(bs5Var3.c), bs5Var2.d, Double.valueOf(bs5Var2.c)};
                                                                                        if (!equals4) {
                                                                                            nn6.k(jlf.a("Can't change %s from %s %s to %s %s", objArr));
                                                                                            return null;
                                                                                        }
                                                                                    } else {
                                                                                        arrayList7 = arrayList32;
                                                                                    }
                                                                                    hashMap8.put(str38, bs5Var2);
                                                                                    i30++;
                                                                                    arrayList32 = arrayList7;
                                                                                }
                                                                            }
                                                                            if (valueOf != null) {
                                                                                Boolean bool2 = cs5Var2.o;
                                                                                if (bool2 != null) {
                                                                                    nif.i(bool2.equals(valueOf), "Can't change contentMayVary from %s to %s", cs5Var2.o, valueOf);
                                                                                }
                                                                                cs5Var2.o = valueOf;
                                                                            }
                                                                            if (str12 != null) {
                                                                                String str39 = cs5Var2.p;
                                                                                if (str39 != null) {
                                                                                    nif.i(str39.equals(str12), "Can't change timelineOccupies from %s to %s", cs5Var2.p, str12);
                                                                                }
                                                                                cs5Var2.p = str12;
                                                                            }
                                                                            if (str10 != null) {
                                                                                String str40 = cs5Var2.q;
                                                                                if (str40 != null) {
                                                                                    nif.i(str40.equals(str10), "Can't change timelineStyle from %s to %s", cs5Var2.q, str10);
                                                                                }
                                                                                cs5Var2.q = str10;
                                                                            }
                                                                            if (j54 != -9223372036854775807L) {
                                                                                long j63 = cs5Var2.r;
                                                                                if (j63 != -9223372036854775807L) {
                                                                                    nif.g(j63 == j54, "Can't change skipControlOffsetUs from %s to %s", j63, j54);
                                                                                }
                                                                                cs5Var2.r = j54;
                                                                            }
                                                                            if (j55 != -9223372036854775807L) {
                                                                                long j64 = cs5Var2.s;
                                                                                if (j64 != -9223372036854775807L) {
                                                                                    nif.g(j64 == j55, "Can't change skipControlDurationUs from %s to %s", j64, j55);
                                                                                }
                                                                                cs5Var2.s = j55;
                                                                            }
                                                                            if (j56 != null) {
                                                                                String str41 = cs5Var2.t;
                                                                                if (str41 != null) {
                                                                                    nif.i(str41.equals(j56), "Can't change skipControlLabelId from %s to %s", cs5Var2.t, j56);
                                                                                }
                                                                                cs5Var2.t = j56;
                                                                            }
                                                                            linkedHashMap2.put(k8, cs5Var2);
                                                                            str3 = str8;
                                                                            j = j6;
                                                                            i3 = i10;
                                                                            j2 = j16;
                                                                            str4 = str15;
                                                                            hashMap2 = hashMap7;
                                                                            arrayList3 = arrayList5;
                                                                            arrayList2 = arrayList4;
                                                                            i2 = 0;
                                                                            ns5Var2 = ns5Var;
                                                                            linkedHashMap3 = linkedHashMap2;
                                                                            arrayList13 = arrayList2;
                                                                            i7 = i2;
                                                                            arrayList12 = arrayList3;
                                                                            str15 = str4;
                                                                            j16 = j2;
                                                                            i8 = i;
                                                                            str16 = str;
                                                                            i10 = i3;
                                                                            uri2 = str5;
                                                                            treeMap2 = treeMap;
                                                                            is5Var = is5Var2;
                                                                            str17 = str26;
                                                                            arrayList14 = arrayList27;
                                                                            es5Var2 = es5Var;
                                                                            js5Var2 = js5Var;
                                                                            hashMap4 = hashMap2;
                                                                            str18 = str3;
                                                                            j6 = j;
                                                                            arrayList15 = arrayList;
                                                                            str14 = str2;
                                                                        }
                                                                    }
                                                                }
                                                                str10 = null;
                                                                double g82 = g(z10, a1, -1.0d, uz4Var);
                                                                if (g82 >= 0.0d) {
                                                                }
                                                                str11 = str19;
                                                                double g92 = g(z10, b1, -1.0d, uz4Var);
                                                                if (g92 >= 0.0d) {
                                                                }
                                                                String j562 = j(z10, c1, null, hashMap3, uz4Var);
                                                                ArrayList arrayList322 = new ArrayList();
                                                                String substring3 = z10.substring(17);
                                                                int i292 = uz4.b;
                                                                b = uz4Var.b(e1, substring3);
                                                                while (true) {
                                                                    str12 = str11;
                                                                    if (b.find()) {
                                                                    }
                                                                    arrayList12 = arrayList11;
                                                                    str11 = str12;
                                                                    b = matcher;
                                                                    f5 = z;
                                                                    arrayList29 = arrayList10;
                                                                    es5Var8 = es5Var9;
                                                                }
                                                            }
                                                            str19 = null;
                                                            j4 = j(z10, Z0, null, hashMap3, uz4Var);
                                                            if (j4 != null) {
                                                            }
                                                            str10 = null;
                                                            double g822 = g(z10, a1, -1.0d, uz4Var);
                                                            if (g822 >= 0.0d) {
                                                            }
                                                            str11 = str19;
                                                            double g922 = g(z10, b1, -1.0d, uz4Var);
                                                            if (g922 >= 0.0d) {
                                                            }
                                                            String j5622 = j(z10, c1, null, hashMap3, uz4Var);
                                                            ArrayList arrayList3222 = new ArrayList();
                                                            String substring32 = z10.substring(17);
                                                            int i2922 = uz4.b;
                                                            b = uz4Var.b(e1, substring32);
                                                            while (true) {
                                                                str12 = str11;
                                                                if (b.find()) {
                                                                }
                                                                arrayList12 = arrayList11;
                                                                str11 = str12;
                                                                b = matcher;
                                                                f5 = z;
                                                                arrayList29 = arrayList10;
                                                                es5Var8 = es5Var9;
                                                            }
                                                        } else {
                                                            str2 = str2;
                                                        }
                                                    }
                                                    arrayList27 = arrayList27;
                                                    es5Var = es5Var7;
                                                    str8 = str32;
                                                    arrayList4 = arrayList26;
                                                    vw3Var7 = vw3Var11;
                                                    treeMap = treeMap2;
                                                    linkedHashMap2 = linkedHashMap;
                                                    arrayList5 = arrayList12;
                                                    if (z10.startsWith("#")) {
                                                        str3 = str8;
                                                        j = j6;
                                                        i3 = i10;
                                                        j2 = j16;
                                                        str4 = str15;
                                                        hashMap2 = hashMap7;
                                                        arrayList3 = arrayList5;
                                                        arrayList2 = arrayList4;
                                                        i2 = 0;
                                                        ns5Var2 = ns5Var;
                                                        linkedHashMap3 = linkedHashMap2;
                                                        arrayList13 = arrayList2;
                                                        i7 = i2;
                                                        arrayList12 = arrayList3;
                                                        str15 = str4;
                                                        j16 = j2;
                                                        i8 = i;
                                                        str16 = str;
                                                        i10 = i3;
                                                        uri2 = str5;
                                                        treeMap2 = treeMap;
                                                        is5Var = is5Var2;
                                                        str17 = str26;
                                                        arrayList14 = arrayList27;
                                                        es5Var2 = es5Var;
                                                        js5Var2 = js5Var;
                                                        hashMap4 = hashMap2;
                                                        str18 = str3;
                                                        j6 = j;
                                                        arrayList15 = arrayList;
                                                        str14 = str2;
                                                    } else {
                                                        String hexString3 = str == null ? null : str26 != null ? str26 : Long.toHexString(j13);
                                                        long j65 = j13 + 1;
                                                        String l = l(z10, hashMap3, uz4Var);
                                                        gs5 gs5Var6 = (gs5) hashMap7.get(l);
                                                        if (j6 == -1) {
                                                            j3 = 0;
                                                        } else {
                                                            if (z7 && gs5Var2 == null && gs5Var6 == null) {
                                                                gs5Var6 = new gs5(l, 0L, j14, null, null);
                                                                hashMap7.put(l, gs5Var6);
                                                            }
                                                            j3 = j14;
                                                        }
                                                        if (vw3Var7 != null || treeMap.isEmpty()) {
                                                            str9 = str8;
                                                            i5 = 0;
                                                            vw3Var3 = vw3Var7;
                                                        } else {
                                                            i5 = 0;
                                                            uw3[] uw3VarArr3 = (uw3[]) treeMap.values().toArray(new uw3[0]);
                                                            str9 = str8;
                                                            vw3 vw3Var13 = new vw3(str9, true, uw3VarArr3);
                                                            if (vw3Var6 == null) {
                                                                vw3Var6 = b(str9, uw3VarArr3);
                                                            }
                                                            vw3Var3 = vw3Var13;
                                                        }
                                                        String str42 = hexString3;
                                                        long j66 = j6;
                                                        long j67 = j15;
                                                        long j68 = j16;
                                                        arrayList5.add(new gs5(l, gs5Var2 != null ? gs5Var2 : gs5Var6, str15, j68, i, j67, vw3Var3, str, str42, j3, j66, i10, arrayList4));
                                                        long j69 = j67 + j68;
                                                        ArrayList arrayList38 = new ArrayList();
                                                        if (j6 != -1) {
                                                            j3 += j66;
                                                        }
                                                        j14 = j3;
                                                        linkedHashMap3 = linkedHashMap2;
                                                        j13 = j65;
                                                        hashMap4 = hashMap7;
                                                        j15 = j69;
                                                        i7 = i5;
                                                        i10 = i7;
                                                        i8 = i;
                                                        vw3Var7 = vw3Var3;
                                                        str16 = str;
                                                        uri2 = str5;
                                                        j6 = -1;
                                                        j16 = 0;
                                                        is5Var = is5Var2;
                                                        str17 = str26;
                                                        arrayList14 = arrayList27;
                                                        es5Var2 = es5Var;
                                                        str14 = str2;
                                                        str15 = str14;
                                                        js5Var2 = js5Var;
                                                        arrayList13 = arrayList38;
                                                        j11 = j15;
                                                        arrayList12 = arrayList5;
                                                        treeMap2 = treeMap;
                                                        ns5Var2 = ns5Var;
                                                        str18 = str9;
                                                        arrayList15 = arrayList;
                                                    }
                                                }
                                            }
                                            str = str16;
                                            i = i13;
                                            str3 = str32;
                                            treeMap = treeMap2;
                                            i2 = i7;
                                            j = j6;
                                            i3 = i10;
                                            es5Var = es5Var2;
                                            j2 = j16;
                                            str4 = str15;
                                            hashMap2 = hashMap7;
                                            linkedHashMap2 = linkedHashMap;
                                            arrayList2 = arrayList26;
                                            str5 = uri2;
                                        }
                                        ns5Var2 = ns5Var;
                                        str18 = str32;
                                        i8 = i13;
                                        is5Var = is5Var2;
                                        hashMap4 = hashMap7;
                                        linkedHashMap3 = linkedHashMap;
                                        arrayList15 = arrayList;
                                        str17 = str26;
                                    }
                                    arrayList14 = arrayList27;
                                    arrayList13 = arrayList26;
                                    str14 = str2;
                                }
                                arrayList3 = arrayList12;
                                ns5Var2 = ns5Var;
                                linkedHashMap3 = linkedHashMap2;
                                arrayList13 = arrayList2;
                                i7 = i2;
                                arrayList12 = arrayList3;
                                str15 = str4;
                                j16 = j2;
                                i8 = i;
                                str16 = str;
                                i10 = i3;
                                uri2 = str5;
                                treeMap2 = treeMap;
                                is5Var = is5Var2;
                                str17 = str26;
                                arrayList14 = arrayList27;
                                es5Var2 = es5Var;
                                js5Var2 = js5Var;
                                hashMap4 = hashMap2;
                                str18 = str3;
                                j6 = j;
                                arrayList15 = arrayList;
                                str14 = str2;
                            }
                            i8 = i13;
                            is5Var = is5Var2;
                            hashMap4 = hashMap7;
                            linkedHashMap3 = linkedHashMap;
                            arrayList15 = arrayList;
                            str17 = str26;
                            arrayList14 = arrayList27;
                            arrayList13 = arrayList26;
                        }
                    }
                }
                i8 = i13;
                is5Var = is5Var2;
                linkedHashMap3 = linkedHashMap;
                arrayList15 = arrayList;
            }
            hashMap4 = hashMap7;
        }
        throw new ps5();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Can't wrap try/catch for region: R(31:52|(1:54)(1:147)|55|(2:57|(26:59|60|(1:143)(7:77|(1:79)|80|(1:82)(4:127|(2:128|(3:130|(1:138)(4:132|(1:134)|135|136)|137)(1:139))|140|(3:142|(1:85)(1:126)|86))|83|(0)(0)|86)|87|(2:89|(0))(1:125)|124|92|(1:94)(1:123)|95|96|(1:98)|99|(1:101)(2:117|(1:119)(3:120|121|122))|102|103|104|105|106|107|108|109|(1:111)|112|14|15|16)(1:144))(1:146)|145|60|(0)|143|87|(0)(0)|124|92|(0)(0)|95|96|(0)|99|(0)(0)|102|103|104|105|106|107|108|109|(0)|112|14|15|16) */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x02c5, code lost:
    
        if (r6 > 0) goto L109;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02eb  */
    /* JADX WARN: Type inference failed for: r29v1 */
    /* JADX WARN: Type inference failed for: r29v13 */
    /* JADX WARN: Type inference failed for: r29v5 */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ns5 e(re3 re3Var, Uri uri, uz4 uz4Var) {
        int i;
        int i2;
        char c2;
        ArrayList arrayList;
        ArrayList arrayList2;
        ms5 ms5Var;
        String str;
        int parseInt;
        String str2;
        ms5 ms5Var2;
        String str3;
        ms5 ms5Var3;
        HashMap hashMap;
        HashSet hashSet;
        int i3;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        int i4;
        String str4;
        String str5;
        String y2;
        rp2 rp2Var;
        String j;
        String str6;
        int i5;
        int i6;
        Uri d2;
        ArrayList arrayList8;
        HashMap hashMap2;
        ArrayList arrayList9;
        rp2 rp2Var2;
        String sb;
        String uri2 = uri.toString();
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        ArrayList arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList();
        ArrayList arrayList12 = new ArrayList();
        ArrayList arrayList13 = new ArrayList();
        ArrayList arrayList14 = new ArrayList();
        ArrayList arrayList15 = new ArrayList();
        ArrayList arrayList16 = new ArrayList();
        ArrayList arrayList17 = new ArrayList();
        boolean z = false;
        boolean z2 = false;
        bb4 bb4Var = null;
        while (true) {
            boolean x2 = re3Var.x();
            Pattern pattern = s0;
            ArrayList arrayList18 = arrayList14;
            Pattern pattern2 = x0;
            boolean z3 = z;
            boolean z4 = z2;
            if (!x2) {
                ArrayList arrayList19 = arrayList10;
                HashMap hashMap5 = hashMap3;
                ArrayList arrayList20 = arrayList15;
                ArrayList arrayList21 = arrayList17;
                ArrayList arrayList22 = arrayList11;
                ArrayList arrayList23 = arrayList12;
                ArrayList arrayList24 = arrayList13;
                ArrayList arrayList25 = arrayList16;
                ArrayList arrayList26 = new ArrayList();
                HashSet hashSet2 = new HashSet();
                int i7 = 0;
                while (i7 < arrayList19.size()) {
                    ms5 ms5Var4 = (ms5) arrayList19.get(i7);
                    Uri uri3 = ms5Var4.a;
                    ew4 ew4Var = ms5Var4.b;
                    if (hashSet2.add(uri3)) {
                        nif.q(ew4Var.m == null);
                        ArrayList arrayList27 = (ArrayList) hashMap5.get(ms5Var4.a);
                        arrayList27.getClass();
                        hashMap = hashMap5;
                        hashSet = hashSet2;
                        es7 es7Var = new es7(new bt5(null, null, arrayList27));
                        dw4 a = ew4Var.a();
                        a.l = es7Var;
                        arrayList26.add(new ms5(ms5Var4.a, new ew4(a), ms5Var4.c, ms5Var4.d, ms5Var4.e, ms5Var4.f, ms5Var4.g, ms5Var4.h));
                    } else {
                        hashMap = hashMap5;
                        hashSet = hashSet2;
                    }
                    i7++;
                    hashSet2 = hashSet;
                    hashMap5 = hashMap;
                }
                int i8 = 0;
                ArrayList arrayList28 = null;
                ew4 ew4Var2 = null;
                while (i8 < arrayList20.size()) {
                    ArrayList arrayList29 = arrayList20;
                    String str7 = (String) arrayList29.get(i8);
                    String k = k(str7, z0, hashMap4, uz4Var);
                    String k2 = k(str7, pattern2, hashMap4, uz4Var);
                    ArrayList arrayList30 = arrayList28;
                    ArrayList arrayList31 = arrayList26;
                    String j2 = j(str7, S, null, hashMap4, uz4Var);
                    dw4 dw4Var = new dw4();
                    dw4Var.a = ny6.m(k, ":", k2);
                    dw4Var.b = k2;
                    dw4Var.r = ns7.n("application/x-mpegURL");
                    boolean f2 = f(str7, D0, uz4Var);
                    ?? r29 = f2;
                    if (f(str7, E0, uz4Var)) {
                        r29 = (f2 ? 1 : 0) | 2;
                    }
                    dw4Var.e = f(str7, C0, uz4Var) ? r29 | 4 : r29;
                    ew4 ew4Var3 = ew4Var2;
                    String j3 = j(str7, A0, null, hashMap4, uz4Var);
                    if (TextUtils.isEmpty(j3)) {
                        i2 = i8;
                        i = 0;
                    } else {
                        String str8 = ovc.a;
                        String[] split = j3.split(",", -1);
                        i = ovc.m(split, "public.accessibility.describes-video") ? 512 : 0;
                        i2 = i8;
                        if (ovc.m(split, "public.accessibility.transcribes-spoken-dialog")) {
                            i |= TLObject.FLAG_12;
                        }
                        if (ovc.m(split, "public.accessibility.describes-music-and-sound")) {
                            i |= 1024;
                        }
                        if (ovc.m(split, "public.easy-to-read")) {
                            i |= TLObject.FLAG_13;
                        }
                    }
                    dw4Var.f = i;
                    dw4Var.d = j(str7, w0, null, hashMap4, uz4Var);
                    String j4 = j(str7, pattern, null, hashMap4, uz4Var);
                    Uri d3 = j4 == null ? null : oof.d(uri2, j4);
                    String str9 = uri2;
                    es7 es7Var2 = new es7(new bt5(k, k2, Collections.EMPTY_LIST));
                    String k3 = k(str7, u0, hashMap4, uz4Var);
                    switch (k3.hashCode()) {
                        case -959297733:
                            if (k3.equals("SUBTITLES")) {
                                c2 = 0;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -333210994:
                            if (k3.equals("CLOSED-CAPTIONS")) {
                                c2 = 1;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 62628790:
                            if (k3.equals("AUDIO")) {
                                c2 = 2;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 81665115:
                            if (k3.equals("VIDEO")) {
                                c2 = 3;
                                break;
                            }
                            c2 = 65535;
                            break;
                        default:
                            c2 = 65535;
                            break;
                    }
                    switch (c2) {
                        case 0:
                            arrayList2 = arrayList23;
                            int i9 = 0;
                            while (true) {
                                if (i9 < arrayList19.size()) {
                                    ms5Var = (ms5) arrayList19.get(i9);
                                    if (!k.equals(ms5Var.e)) {
                                        i9++;
                                    }
                                } else {
                                    ms5Var = null;
                                }
                            }
                            if (ms5Var != null) {
                                String y3 = ovc.y(3, ms5Var.b.l);
                                dw4Var.k = y3;
                                str = ns7.d(y3);
                            } else {
                                str = null;
                            }
                            if (str == null) {
                                str = "text/vtt";
                            }
                            dw4Var.s = ns7.n(str);
                            dw4Var.l = es7Var2;
                            if (d3 != null) {
                                arrayList = arrayList24;
                                arrayList.add(new ls5(d3, new ew4(dw4Var), k, k2, j2));
                            } else {
                                arrayList = arrayList24;
                                v0e.g("HlsPlaylistParser", "EXT-X-MEDIA tag with missing mandatory URI attribute: skipping");
                            }
                            arrayList28 = arrayList30;
                            ew4Var2 = ew4Var3;
                            break;
                        case 1:
                            arrayList2 = arrayList23;
                            String k4 = k(str7, B0, hashMap4, uz4Var);
                            if (k4.startsWith("CC")) {
                                parseInt = Integer.parseInt(k4.substring(2));
                                str2 = "application/cea-608";
                            } else {
                                parseInt = Integer.parseInt(k4.substring(7));
                                str2 = "application/cea-708";
                            }
                            ArrayList arrayList32 = arrayList30 == null ? new ArrayList() : arrayList30;
                            dw4Var.s = ns7.n(str2);
                            dw4Var.S = parseInt;
                            arrayList32.add(new ew4(dw4Var));
                            arrayList28 = arrayList32;
                            arrayList = arrayList24;
                            ew4Var2 = ew4Var3;
                            break;
                        case 2:
                            ArrayList arrayList33 = arrayList22;
                            int i10 = 0;
                            while (true) {
                                if (i10 < arrayList19.size()) {
                                    ms5Var2 = (ms5) arrayList19.get(i10);
                                    if (!k.equals(ms5Var2.d)) {
                                        i10++;
                                    }
                                } else {
                                    ms5Var2 = null;
                                }
                            }
                            if (ms5Var2 != null) {
                                String y4 = ovc.y(1, ms5Var2.b.l);
                                dw4Var.k = y4;
                                str3 = ns7.d(y4);
                            } else {
                                str3 = null;
                            }
                            arrayList22 = arrayList33;
                            String j5 = j(str7, r, null, hashMap4, uz4Var);
                            if (j5 != null) {
                                String str10 = ovc.a;
                                dw4Var.M = Integer.parseInt(j5.split("/", 2)[0]);
                                if ("audio/eac3".equals(str3) && j5.endsWith("/JOC")) {
                                    dw4Var.k = "ec+3";
                                    str3 = "audio/eac3-joc";
                                }
                            }
                            int h2 = h(str7, s, uz4Var);
                            if (h2 != -1) {
                                dw4Var.O = h2;
                            }
                            dw4Var.s = ns7.n(str3);
                            if (d3 == null) {
                                arrayList2 = arrayList23;
                                if (ms5Var2 != null) {
                                    ew4 ew4Var4 = new ew4(dw4Var);
                                    arrayList28 = arrayList30;
                                    ew4Var2 = ew4Var4;
                                    arrayList = arrayList24;
                                    break;
                                }
                            } else {
                                dw4Var.l = es7Var2;
                                arrayList2 = arrayList23;
                                arrayList2.add(new ls5(d3, new ew4(dw4Var), k, k2, j2));
                            }
                            arrayList = arrayList24;
                            arrayList28 = arrayList30;
                            ew4Var2 = ew4Var3;
                            break;
                        case 3:
                            int i11 = 0;
                            while (true) {
                                if (i11 < arrayList19.size()) {
                                    ms5Var3 = (ms5) arrayList19.get(i11);
                                    if (!k.equals(ms5Var3.c)) {
                                        i11++;
                                    }
                                } else {
                                    ms5Var3 = null;
                                }
                            }
                            if (ms5Var3 != null) {
                                ew4 ew4Var5 = ms5Var3.b;
                                String y5 = ovc.y(2, ew4Var5.l);
                                dw4Var.k = y5;
                                dw4Var.s = ns7.n(ns7.d(y5));
                                dw4Var.z = ew4Var5.A;
                                dw4Var.A = ew4Var5.B;
                                dw4Var.a(ew4Var5.F);
                            }
                            if (d3 != null) {
                                dw4Var.l = es7Var2;
                                arrayList22.add(new ls5(d3, new ew4(dw4Var), k, k2, j2));
                            }
                        default:
                            arrayList = arrayList24;
                            arrayList2 = arrayList23;
                            arrayList28 = arrayList30;
                            ew4Var2 = ew4Var3;
                            break;
                    }
                    i8 = i2 + 1;
                    arrayList23 = arrayList2;
                    arrayList20 = arrayList29;
                    arrayList24 = arrayList;
                    arrayList26 = arrayList31;
                    uri2 = str9;
                }
                return new ns5(uri.toString(), arrayList21, arrayList26, arrayList22, arrayList23, arrayList24, arrayList18, ew4Var2, z3 ? Collections.EMPTY_LIST : arrayList28, z4, hashMap4, arrayList25, bb4Var);
            }
            String z5 = re3Var.z();
            ArrayList arrayList34 = arrayList13;
            if (z5.startsWith("#EXT")) {
                arrayList17.add(z5);
            }
            boolean startsWith = z5.startsWith("#EXT-X-I-FRAME-STREAM-INF");
            ArrayList arrayList35 = arrayList17;
            if (z5.startsWith("#EXT-X-DEFINE")) {
                String j6 = j(z5, pattern2, null, hashMap4, uz4Var);
                if (j6 != null) {
                    m(j6, hashMap4);
                    hashMap4.put(j6, k(z5, I0, hashMap4, uz4Var));
                } else {
                    String k5 = k(z5, y0, hashMap4, uz4Var);
                    m(k5, hashMap4);
                    String queryParameter = uri.getQueryParameter(k5);
                    if (queryParameter == null) {
                        throw md8.b("QUERYPARAM \"" + k5 + "\" not found in playlist URI", null);
                    }
                    hashMap4.put(k5, queryParameter);
                }
            } else if (z5.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                ArrayList arrayList36 = arrayList10;
                hashMap2 = hashMap3;
                arrayList8 = arrayList36;
                arrayList6 = arrayList15;
                arrayList5 = arrayList11;
                arrayList4 = arrayList12;
                arrayList3 = arrayList16;
                z = z3;
                z2 = true;
                HashMap hashMap6 = hashMap2;
                arrayList10 = arrayList8;
                hashMap3 = hashMap6;
                arrayList14 = arrayList18;
                arrayList13 = arrayList34;
                arrayList17 = arrayList35;
                arrayList16 = arrayList3;
                arrayList12 = arrayList4;
                arrayList11 = arrayList5;
                arrayList15 = arrayList6;
            } else if (z5.startsWith("#EXT-X-MEDIA")) {
                arrayList15.add(z5);
            } else if (z5.startsWith("#EXT-X-SESSION-KEY")) {
                uw3 c3 = c(z5, j(z5, q0, "identity", hashMap4, uz4Var), hashMap4, uz4Var);
                if (c3 != null) {
                    String k6 = k(z5, p0, hashMap4, uz4Var);
                    arrayList16.add(new vw3(("SAMPLE-AES-CENC".equals(k6) || "SAMPLE-AES-CTR".equals(k6)) ? "cenc" : "cbcs", true, c3));
                }
            } else {
                boolean startsWith2 = z5.startsWith("#EXT-X-CONTENT-STEERING");
                Pattern pattern3 = Q;
                if (startsWith2) {
                    if (bb4Var != null) {
                        throw md8.b("The #EXT-X-CONTENT-STEERING tag must not appear more than once in a multivariant playlist", null);
                    }
                    ArrayList arrayList37 = arrayList10;
                    hashMap2 = hashMap3;
                    arrayList8 = arrayList37;
                    arrayList6 = arrayList15;
                    arrayList5 = arrayList11;
                    arrayList4 = arrayList12;
                    bb4Var = new bb4(oof.d(uri2, k(z5, P, hashMap4, uz4Var)), j(z5, pattern3, null, hashMap4, uz4Var), (byte) 8);
                    arrayList3 = arrayList16;
                    z = z3;
                    z2 = z4;
                    HashMap hashMap62 = hashMap2;
                    arrayList10 = arrayList8;
                    hashMap3 = hashMap62;
                    arrayList14 = arrayList18;
                    arrayList13 = arrayList34;
                    arrayList17 = arrayList35;
                    arrayList16 = arrayList3;
                    arrayList12 = arrayList4;
                    arrayList11 = arrayList5;
                    arrayList15 = arrayList6;
                } else if (z5.startsWith("#EXT-X-STREAM-INF") || startsWith) {
                    boolean contains = z3 | z5.contains("CLOSED-CAPTIONS=NONE");
                    if (startsWith) {
                        z3 = contains;
                        i3 = 16384;
                    } else {
                        z3 = contains;
                        i3 = 0;
                    }
                    arrayList3 = arrayList16;
                    int parseInt2 = Integer.parseInt(k(z5, n, Collections.EMPTY_MAP, uz4Var));
                    int h3 = h(z5, c, uz4Var);
                    arrayList4 = arrayList12;
                    arrayList5 = arrayList11;
                    String j7 = j(z5, w, null, hashMap4, uz4Var);
                    arrayList6 = arrayList15;
                    String j8 = j(z5, x, null, hashMap4, uz4Var);
                    HashMap hashMap7 = hashMap3;
                    String j9 = j(z5, y, null, hashMap4, uz4Var);
                    if (j9 != null) {
                        String str11 = ovc.a;
                        String[] split2 = j9.split(",", 2)[0].split("/", -1);
                        str4 = split2[0];
                        if (split2.length > 1) {
                            str5 = split2[1];
                            arrayList7 = arrayList10;
                            i4 = 2;
                            y2 = ovc.y(i4, j8);
                            if (ns7.j(y2, str4) || (str4 != null && (j7 == null || str5 == null || ((j7.equals("PQ") && !str5.equals("db1p")) || ((j7.equals("SDR") && !str5.equals("db2g")) || (j7.equals("HLG") && !str5.startsWith("db4"))))))) {
                                rp2Var = null;
                            } else {
                                rp2 z6 = ovc.z(j8, str4, str5);
                                if (str4 == null) {
                                    str4 = y2;
                                }
                                String[] j02 = ovc.j0(j8);
                                if (j02.length == 0) {
                                    rp2Var2 = z6;
                                } else {
                                    StringBuilder sb2 = new StringBuilder();
                                    int length = j02.length;
                                    int i12 = 0;
                                    while (true) {
                                        rp2Var2 = z6;
                                        if (i12 >= length) {
                                            break;
                                        }
                                        String str12 = j02[i12];
                                        String[] strArr = j02;
                                        int i13 = length;
                                        if (2 != ns7.h(ns7.d(str12))) {
                                            if (sb2.length() > 0) {
                                                sb2.append(",");
                                            }
                                            sb2.append(str12);
                                        }
                                        i12++;
                                        z6 = rp2Var2;
                                        length = i13;
                                        j02 = strArr;
                                    }
                                    if (sb2.length() > 0) {
                                        sb = sb2.toString();
                                        j8 = sb == null ? nk4.r(str4, ",", sb) : str4;
                                        rp2Var = rp2Var2;
                                    }
                                }
                                sb = null;
                                if (sb == null) {
                                }
                                rp2Var = rp2Var2;
                            }
                            boolean equals = TextUtils.equals(j(z5, I, null, hashMap4, uz4Var), "true");
                            String j10 = j(z5, H, null, hashMap4, uz4Var);
                            String j11 = j(z5, J, null, hashMap4, uz4Var);
                            String j12 = j(z5, K, null, hashMap4, uz4Var);
                            String j13 = j(z5, L, null, hashMap4, uz4Var);
                            j = j(z5, M, null, hashMap4, uz4Var);
                            if (j == null) {
                                str6 = j11;
                                String[] split3 = j.split("x", -1);
                                i6 = Integer.parseInt(split3[0]);
                                i5 = Integer.parseInt(split3[1]);
                                if (i6 > 0) {
                                }
                            } else {
                                str6 = j11;
                            }
                            i5 = -1;
                            i6 = -1;
                            String j14 = j(z5, N, null, hashMap4, uz4Var);
                            float parseFloat = j14 == null ? Float.parseFloat(j14) : -1.0f;
                            String j15 = j(z5, O, null, hashMap4, uz4Var);
                            float parseFloat2 = j15 != null ? Float.parseFloat(j15) : -1.0f;
                            String j16 = j(z5, pattern3, null, hashMap4, uz4Var);
                            String j17 = j(z5, d, null, hashMap4, uz4Var);
                            String j18 = j(z5, e, null, hashMap4, uz4Var);
                            String j19 = j(z5, f, null, hashMap4, uz4Var);
                            String j20 = j(z5, h, null, hashMap4, uz4Var);
                            String j21 = j(z5, R, null, hashMap4, uz4Var);
                            if (!startsWith) {
                                d2 = oof.d(uri2, k(z5, pattern, hashMap4, uz4Var));
                            } else {
                                if (!re3Var.x()) {
                                    throw md8.b("#EXT-X-STREAM-INF must be followed by another line", null);
                                }
                                d2 = oof.d(uri2, l(re3Var.z(), hashMap4, uz4Var));
                            }
                            Uri uri4 = d2;
                            dw4 dw4Var2 = new dw4();
                            dw4Var2.a = Integer.toString(arrayList7.size());
                            dw4Var2.r = ns7.n("application/x-mpegURL");
                            dw4Var2.k = j8;
                            dw4Var2.i = h3;
                            dw4Var2.j = parseInt2;
                            dw4Var2.z = i6;
                            dw4Var2.A = i5;
                            dw4Var2.a(parseFloat);
                            dw4Var2.g = parseFloat2;
                            dw4Var2.f = i3;
                            dw4Var2.K = rp2Var;
                            dw4Var2.n = equals;
                            dw4Var2.s = ns7.n(j10);
                            dw4Var2.o = Long.parseLong(str6);
                            dw4Var2.p = j12;
                            dw4Var2.q = Integer.parseInt(j13);
                            arrayList8 = arrayList7;
                            arrayList8.add(new ms5(uri4, new ew4(dw4Var2), j17, j18, j19, j20, j16, j21));
                            hashMap2 = hashMap7;
                            arrayList9 = (ArrayList) hashMap2.get(uri4);
                            if (arrayList9 == null) {
                                arrayList9 = new ArrayList();
                                hashMap2.put(uri4, arrayList9);
                            }
                            arrayList9.add(new at5(h3, j17, parseInt2, j18, j19, j20));
                            z = z3;
                            z2 = z4;
                            HashMap hashMap622 = hashMap2;
                            arrayList10 = arrayList8;
                            hashMap3 = hashMap622;
                            arrayList14 = arrayList18;
                            arrayList13 = arrayList34;
                            arrayList17 = arrayList35;
                            arrayList16 = arrayList3;
                            arrayList12 = arrayList4;
                            arrayList11 = arrayList5;
                            arrayList15 = arrayList6;
                        } else {
                            arrayList7 = arrayList10;
                            i4 = 2;
                        }
                    } else {
                        arrayList7 = arrayList10;
                        i4 = 2;
                        str4 = null;
                    }
                    str5 = null;
                    y2 = ovc.y(i4, j8);
                    if (ns7.j(y2, str4)) {
                    }
                    rp2Var = null;
                    boolean equals2 = TextUtils.equals(j(z5, I, null, hashMap4, uz4Var), "true");
                    String j102 = j(z5, H, null, hashMap4, uz4Var);
                    String j112 = j(z5, J, null, hashMap4, uz4Var);
                    String j122 = j(z5, K, null, hashMap4, uz4Var);
                    String j132 = j(z5, L, null, hashMap4, uz4Var);
                    j = j(z5, M, null, hashMap4, uz4Var);
                    if (j == null) {
                    }
                    i5 = -1;
                    i6 = -1;
                    String j142 = j(z5, N, null, hashMap4, uz4Var);
                    if (j142 == null) {
                    }
                    String j152 = j(z5, O, null, hashMap4, uz4Var);
                    float parseFloat22 = j152 != null ? Float.parseFloat(j152) : -1.0f;
                    String j162 = j(z5, pattern3, null, hashMap4, uz4Var);
                    String j172 = j(z5, d, null, hashMap4, uz4Var);
                    String j182 = j(z5, e, null, hashMap4, uz4Var);
                    String j192 = j(z5, f, null, hashMap4, uz4Var);
                    String j202 = j(z5, h, null, hashMap4, uz4Var);
                    String j212 = j(z5, R, null, hashMap4, uz4Var);
                    if (!startsWith) {
                    }
                    Uri uri42 = d2;
                    dw4 dw4Var22 = new dw4();
                    dw4Var22.a = Integer.toString(arrayList7.size());
                    dw4Var22.r = ns7.n("application/x-mpegURL");
                    dw4Var22.k = j8;
                    dw4Var22.i = h3;
                    dw4Var22.j = parseInt2;
                    dw4Var22.z = i6;
                    dw4Var22.A = i5;
                    dw4Var22.a(parseFloat);
                    dw4Var22.g = parseFloat22;
                    dw4Var22.f = i3;
                    dw4Var22.K = rp2Var;
                    dw4Var22.n = equals2;
                    dw4Var22.s = ns7.n(j102);
                    dw4Var22.o = Long.parseLong(str6);
                    dw4Var22.p = j122;
                    dw4Var22.q = Integer.parseInt(j132);
                    arrayList8 = arrayList7;
                    arrayList8.add(new ms5(uri42, new ew4(dw4Var22), j172, j182, j192, j202, j162, j212));
                    hashMap2 = hashMap7;
                    arrayList9 = (ArrayList) hashMap2.get(uri42);
                    if (arrayList9 == null) {
                    }
                    arrayList9.add(new at5(h3, j172, parseInt2, j182, j192, j202));
                    z = z3;
                    z2 = z4;
                    HashMap hashMap6222 = hashMap2;
                    arrayList10 = arrayList8;
                    hashMap3 = hashMap6222;
                    arrayList14 = arrayList18;
                    arrayList13 = arrayList34;
                    arrayList17 = arrayList35;
                    arrayList16 = arrayList3;
                    arrayList12 = arrayList4;
                    arrayList11 = arrayList5;
                    arrayList15 = arrayList6;
                }
            }
            ArrayList arrayList38 = arrayList10;
            hashMap2 = hashMap3;
            arrayList8 = arrayList38;
            arrayList6 = arrayList15;
            arrayList5 = arrayList11;
            arrayList4 = arrayList12;
            arrayList3 = arrayList16;
            z = z3;
            z2 = z4;
            HashMap hashMap62222 = hashMap2;
            arrayList10 = arrayList8;
            hashMap3 = hashMap62222;
            arrayList14 = arrayList18;
            arrayList13 = arrayList34;
            arrayList17 = arrayList35;
            arrayList16 = arrayList3;
            arrayList12 = arrayList4;
            arrayList11 = arrayList5;
            arrayList15 = arrayList6;
        }
    }

    public static boolean f(String str, Pattern pattern, uz4 uz4Var) {
        int i = uz4.b;
        Matcher b = uz4Var.b(pattern, str);
        if (b.find()) {
            return "YES".equals(b.group(1));
        }
        return false;
    }

    public static double g(String str, Pattern pattern, double d2, uz4 uz4Var) {
        int i = uz4.b;
        Matcher b = uz4Var.b(pattern, str);
        if (!b.find()) {
            return d2;
        }
        String group = b.group(1);
        group.getClass();
        return Double.parseDouble(group);
    }

    public static int h(String str, Pattern pattern, uz4 uz4Var) {
        int i = uz4.b;
        Matcher b = uz4Var.b(pattern, str);
        if (!b.find()) {
            return -1;
        }
        String group = b.group(1);
        group.getClass();
        return Integer.parseInt(group);
    }

    public static long i(String str, Pattern pattern, uz4 uz4Var) {
        int i = uz4.b;
        Matcher b = uz4Var.b(pattern, str);
        if (!b.find()) {
            return -1L;
        }
        String group = b.group(1);
        group.getClass();
        return Long.parseLong(group);
    }

    public static String j(String str, Pattern pattern, String str2, Map map, uz4 uz4Var) {
        int i = uz4.b;
        Matcher b = uz4Var.b(pattern, str);
        if (b.find()) {
            str2 = b.group(1);
            str2.getClass();
        }
        return (map.isEmpty() || str2 == null) ? str2 : l(str2, map, uz4Var);
    }

    public static String k(String str, Pattern pattern, Map map, uz4 uz4Var) {
        String j = j(str, pattern, null, map, uz4Var);
        if (j != null) {
            return j;
        }
        throw md8.b("Couldn't match " + pattern.pattern() + " in " + str, null);
    }

    public static String l(String str, Map map, uz4 uz4Var) {
        int i = uz4.b;
        Matcher b = uz4Var.b(d1, str);
        StringBuffer stringBuffer = new StringBuffer();
        while (b.find()) {
            String group = b.group(1);
            if (map.containsKey(group)) {
                b.appendReplacement(stringBuffer, Matcher.quoteReplacement((String) map.get(group)));
            }
        }
        b.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    public static void m(String str, HashMap hashMap) {
        if (hashMap.containsKey(str)) {
            throw md8.b("duplicate variable name \"" + str + "\"", null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0071 A[Catch: all -> 0x00ff, LOOP:0: B:12:0x0071->B:37:0x0071, LOOP_START, TryCatch #0 {all -> 0x00ff, blocks: (B:3:0x0019, B:5:0x0022, B:7:0x002a, B:9:0x0032, B:12:0x0071, B:14:0x0077, B:17:0x0081, B:51:0x0089, B:19:0x0096, B:21:0x009e, B:23:0x00a6, B:25:0x00ae, B:27:0x00b6, B:29:0x00be, B:31:0x00c6, B:33:0x00ce, B:35:0x00d6, B:39:0x00da, B:56:0x00f8, B:57:0x00fe, B:61:0x0039, B:63:0x003f, B:68:0x0048, B:70:0x0050, B:74:0x0059, B:76:0x005f, B:78:0x0065, B:80:0x006a), top: B:2:0x0019 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f8 A[Catch: all -> 0x00ff, TRY_ENTER, TryCatch #0 {all -> 0x00ff, blocks: (B:3:0x0019, B:5:0x0022, B:7:0x002a, B:9:0x0032, B:12:0x0071, B:14:0x0077, B:17:0x0081, B:51:0x0089, B:19:0x0096, B:21:0x009e, B:23:0x00a6, B:25:0x00ae, B:27:0x00b6, B:29:0x00be, B:31:0x00c6, B:33:0x00ce, B:35:0x00d6, B:39:0x00da, B:56:0x00f8, B:57:0x00fe, B:61:0x0039, B:63:0x003f, B:68:0x0048, B:70:0x0050, B:74:0x0059, B:76:0x005f, B:78:0x0065, B:80:0x006a), top: B:2:0x0019 }] */
    @Override // nd8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b1(Uri uri, mb3 mb3Var) {
        String trim;
        Object e2;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(mb3Var));
        ArrayDeque arrayDeque = new ArrayDeque();
        uz4 uz4Var = new uz4(16, 0.75f, true, (byte) 1);
        try {
            int read = bufferedReader.read();
            boolean z = false;
            if (read == 239) {
                if (bufferedReader.read() == 187 && bufferedReader.read() == 191) {
                    read = bufferedReader.read();
                }
                if (z) {
                    throw md8.b("Input does not start with the #EXTM3U header.", null);
                }
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        ovc.h(bufferedReader);
                        throw md8.b("Failed to parse the playlist, could not identify any tags.", null);
                    }
                    trim = readLine.trim();
                    if (!trim.isEmpty()) {
                        if (trim.startsWith("#EXT-X-STREAM-INF")) {
                            arrayDeque.add(trim);
                            e2 = e(new re3(arrayDeque, bufferedReader), uri, uz4Var);
                            break;
                        }
                        if (trim.startsWith("#EXT-X-TARGETDURATION") || trim.startsWith("#EXT-X-MEDIA-SEQUENCE") || trim.startsWith("#EXTINF") || trim.startsWith("#EXT-X-KEY") || trim.startsWith("#EXT-X-BYTERANGE") || trim.equals("#EXT-X-DISCONTINUITY") || trim.equals("#EXT-X-DISCONTINUITY-SEQUENCE") || trim.equals("#EXT-X-ENDLIST")) {
                            break;
                        }
                        arrayDeque.add(trim);
                    }
                }
                arrayDeque.add(trim);
                e2 = d(this.a, this.b, new re3(arrayDeque, bufferedReader), uri, uz4Var);
                return e2;
            }
            while (read != -1 && Character.isWhitespace(read)) {
                read = bufferedReader.read();
            }
            int i = 0;
            while (true) {
                if (i >= 7) {
                    while (read != -1 && Character.isWhitespace(read) && !ovc.R(read)) {
                        read = bufferedReader.read();
                    }
                    z = ovc.R(read);
                } else {
                    if (read != "#EXTM3U".charAt(i)) {
                        break;
                    }
                    read = bufferedReader.read();
                    i++;
                }
            }
            if (z) {
            }
        } finally {
            ovc.h(bufferedReader);
        }
    }
}
