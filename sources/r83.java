// default package

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import android.util.Xml;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.tgnet.TLObject;
import org.webrtc.MediaStreamTrack;
import org.xml.sax.helpers.DefaultHandler;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import org.xmlpull.v1.XmlSerializer;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class r83 extends DefaultHandler implements q88 {
    public static final Pattern b = Pattern.compile("(\\d+)(?:/(\\d+))?");
    public static final Pattern c = Pattern.compile("CC([1-4])=.*");
    public static final Pattern d = Pattern.compile("([1-9]|[1-5][0-9]|6[0-3])=.*");
    public static final int[] e = {2, 1, 2, 2, 2, 2, 1, 2, 2, 1, 1, 1, 1, 2, 1, 1, 2, 2, 2};
    public static final int[] f = {-1, 1, 2, 3, 4, 5, 6, 8, 2, 3, 4, 7, 8, 24, 8, 12, 10, 12, 14, 12, 14};
    public final XmlPullParserFactory a;

    public r83() {
        try {
            this.a = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e2) {
            gic.h("Couldn't create XmlPullParserFactory instance", e2);
            throw null;
        }
    }

    public static long a(ArrayList arrayList, long j, long j2, int i, long j3) {
        int i2;
        if (i >= 0) {
            i2 = i + 1;
        } else {
            String str = spc.a;
            i2 = (int) ((((j3 - j) + j2) - 1) / j2);
        }
        for (int i3 = 0; i3 < i2; i3++) {
            arrayList.add(new haa(j, j2));
            j += j2;
        }
        return j;
    }

    public static void b(XmlPullParser xmlPullParser) {
        if (xmlPullParser.getEventType() == 2) {
            int i = 1;
            while (i != 0) {
                xmlPullParser.next();
                if (xmlPullParser.getEventType() == 2) {
                    i++;
                } else if (xmlPullParser.getEventType() == 3) {
                    i--;
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0085, code lost:
    
        if (r13 != 0) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0198, code lost:
    
        r10 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00bb, code lost:
    
        if (r13.equals("fa01") == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0183, code lost:
    
        if (r13 == 0) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0196, code lost:
    
        if (r13 < 33) goto L111;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int c(XmlPullParser xmlPullParser, String str) {
        char c2;
        int parseInt;
        String attributeValue = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        if (attributeValue == null) {
            attributeValue = null;
        }
        attributeValue.getClass();
        int i = 5;
        char c3 = 4;
        int i2 = 0;
        int i3 = -1;
        switch (attributeValue.hashCode()) {
            case -2128649360:
                if (attributeValue.equals("urn:dts:dash:audio_channel_configuration:2012")) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case -2060825028:
                if (attributeValue.equals("tag:dolby.com,2015:dash:audio_channel_configuration:2015")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case -1352850286:
                if (attributeValue.equals("urn:mpeg:dash:23003:3:audio_channel_configuration:2011")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case -1138141449:
                if (attributeValue.equals("tag:dolby.com,2014:dash:audio_channel_configuration:2011")) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case -986633423:
                if (attributeValue.equals("urn:mpeg:mpegB:cicp:ChannelConfiguration")) {
                    c2 = 4;
                    break;
                }
                c2 = 65535;
                break;
            case -79006963:
                if (attributeValue.equals("tag:dts.com,2014:dash:audio_channel_configuration:2012")) {
                    c2 = 5;
                    break;
                }
                c2 = 65535;
                break;
            case 312179081:
                if (attributeValue.equals("tag:dts.com,2018:uhd:audio_channel_configuration")) {
                    c2 = 6;
                    break;
                }
                c2 = 65535;
                break;
            case 2036691300:
                if (attributeValue.equals("urn:dolby:dash:audio_channel_configuration:2011")) {
                    c2 = 7;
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
            case 5:
                String attributeValue2 = xmlPullParser.getAttributeValue(null, "value");
                parseInt = attributeValue2 == null ? -1 : Integer.parseInt(attributeValue2);
                if (parseInt > 0) {
                    break;
                }
                break;
            case 1:
                String attributeValue3 = xmlPullParser.getAttributeValue(null, "value");
                if (attributeValue3 != null && attributeValue3.length() == 6) {
                    int parseInt2 = Integer.parseInt(attributeValue3, 16);
                    if ((8388608 & parseInt2) == 0) {
                        parseInt = 0;
                        while (true) {
                            int[] iArr = e;
                            if (i2 >= iArr.length) {
                                break;
                            } else {
                                parseInt += ((parseInt2 >> i2) & 1) * iArr[i2];
                                i2++;
                            }
                        }
                    } else {
                        String[] e0 = spc.e0(str);
                        if (e0.length != 0) {
                            List n0 = new xq4(new k59(new ll1('.', (byte) 0), (byte) 14)).n0(b6e.c(e0[0].trim()));
                            if (n0.size() == 4 && ((String) n0.get(0)).equals("ac-4")) {
                                String str2 = (String) n0.get(3);
                                str2.getClass();
                                if (!str2.equals("03")) {
                                    if (str2.equals("04")) {
                                        i3 = 21;
                                        break;
                                    }
                                } else {
                                    i3 = 18;
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 2:
                String attributeValue4 = xmlPullParser.getAttributeValue(null, "value");
                if (attributeValue4 != null) {
                    i3 = Integer.parseInt(attributeValue4);
                    break;
                }
                break;
            case 3:
            case 7:
                String attributeValue5 = xmlPullParser.getAttributeValue(null, "value");
                if (attributeValue5 != null) {
                    String c4 = b6e.c(attributeValue5);
                    c4.getClass();
                    switch (c4.hashCode()) {
                        case 1596796:
                            if (c4.equals("4000")) {
                                c3 = 0;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 2937391:
                            if (c4.equals("a000")) {
                                c3 = 1;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 3094034:
                            if (c4.equals("f800")) {
                                c3 = 2;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 3094035:
                            if (c4.equals("f801")) {
                                c3 = 3;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 3133436:
                            break;
                        default:
                            c3 = 65535;
                            break;
                    }
                    switch (c3) {
                        case 0:
                            i = 1;
                            break;
                        case 1:
                            i = 2;
                            break;
                        case 3:
                            i = 6;
                            break;
                        case 4:
                            i = 8;
                            break;
                    }
                    i3 = i;
                    break;
                }
                i = -1;
                i3 = i;
            case 4:
                String attributeValue6 = xmlPullParser.getAttributeValue(null, "value");
                int parseInt3 = attributeValue6 == null ? -1 : Integer.parseInt(attributeValue6);
                if (parseInt3 >= 0) {
                    int[] iArr2 = f;
                    if (parseInt3 < iArr2.length) {
                        i3 = iArr2[parseInt3];
                        break;
                    }
                }
                break;
            case 6:
                String attributeValue7 = xmlPullParser.getAttributeValue(null, "value");
                if (attributeValue7 != null) {
                    parseInt = Integer.bitCount(Integer.parseInt(attributeValue7, 16));
                    break;
                }
                break;
        }
        do {
            xmlPullParser.next();
        } while (!bif.b(xmlPullParser, "AudioChannelConfiguration"));
        return i3;
    }

    public static long d(XmlPullParser xmlPullParser, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "availabilityTimeOffset");
        if (attributeValue == null) {
            return j;
        }
        if ("INF".equals(attributeValue)) {
            return Long.MAX_VALUE;
        }
        return (long) (Float.parseFloat(attributeValue) * 1000000.0f);
    }

    public static ArrayList e(XmlPullParser xmlPullParser, ArrayList arrayList, boolean z) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "dvb:priority");
        int parseInt = attributeValue != null ? Integer.parseInt(attributeValue) : z ? 1 : TLObject.FLAG_31;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "dvb:weight");
        int parseInt2 = attributeValue2 != null ? Integer.parseInt(attributeValue2) : 1;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "serviceLocation");
        String str = "";
        do {
            xmlPullParser.next();
            if (xmlPullParser.getEventType() == 4) {
                str = xmlPullParser.getText();
            } else {
                b(xmlPullParser);
            }
        } while (!bif.b(xmlPullParser, "BaseURL"));
        if (str != null && xgf.a(str)[0] != -1) {
            if (attributeValue3 == null) {
                attributeValue3 = str;
            }
            return e7f.a(new gi0(parseInt, parseInt2, str, attributeValue3));
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            gi0 gi0Var = (gi0) arrayList.get(i);
            String c2 = xgf.c(gi0Var.a, str);
            String str2 = attributeValue3 == null ? c2 : attributeValue3;
            if (z) {
                parseInt = gi0Var.c;
                parseInt2 = gi0Var.d;
                str2 = gi0Var.b;
            }
            arrayList2.add(new gi0(parseInt, parseInt2, c2, str2));
        }
        return arrayList2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x016a  */
    /* JADX WARN: Type inference failed for: r10v7, types: [java.util.UUID] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v15, types: [java.util.UUID] */
    /* JADX WARN: Type inference failed for: r7v16, types: [java.util.UUID] */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18, types: [java.util.UUID] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v25, types: [java.util.UUID] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.util.UUID] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v4, types: [byte[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Pair f(XmlPullParser xmlPullParser) {
        String str;
        ?? r7;
        String str2;
        String str3;
        ?? r8;
        char c2;
        String str4;
        String attributeValue = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        if (attributeValue != null) {
            String c3 = b6e.c(attributeValue);
            c3.getClass();
            switch (c3.hashCode()) {
                case -1980789791:
                    if (c3.equals("urn:uuid:e2719d58-a985-b3c9-781a-b030af78d30e")) {
                        c2 = 0;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 489446379:
                    if (c3.equals("urn:uuid:9a04f079-9840-4286-ab92-e65be0885f95")) {
                        c2 = 1;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 755418770:
                    if (c3.equals("urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed")) {
                        c2 = 2;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1812765994:
                    if (c3.equals("urn:mpeg:dash:mp4protection:2011")) {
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
                    r7 = x61.d;
                    str = null;
                    str2 = null;
                    str3 = str2;
                    r8 = str2;
                    break;
                case 1:
                    r7 = x61.f;
                    str = null;
                    str2 = null;
                    str3 = str2;
                    r8 = str2;
                    break;
                case 2:
                    r7 = x61.e;
                    str = null;
                    str2 = null;
                    str3 = str2;
                    r8 = str2;
                    break;
                case 3:
                    str = xmlPullParser.getAttributeValue(null, "value");
                    int attributeCount = xmlPullParser.getAttributeCount();
                    int i = 0;
                    while (true) {
                        if (i >= attributeCount) {
                            str4 = null;
                        } else {
                            String attributeName = xmlPullParser.getAttributeName(i);
                            int indexOf = attributeName.indexOf(58);
                            if (indexOf != -1) {
                                attributeName = attributeName.substring(indexOf + 1);
                            }
                            if (attributeName.equals("default_KID")) {
                                str4 = xmlPullParser.getAttributeValue(i);
                            } else {
                                i++;
                            }
                        }
                    }
                    if (!TextUtils.isEmpty(str4) && !"00000000-0000-0000-0000-000000000000".equals(str4)) {
                        String[] split = str4.split("\\s+");
                        UUID[] uuidArr = new UUID[split.length];
                        for (int i2 = 0; i2 < split.length; i2++) {
                            uuidArr[i2] = UUID.fromString(split[i2]);
                        }
                        r7 = x61.c;
                        str3 = null;
                        r8 = nbf.a(r7, uuidArr, null);
                        break;
                    } else {
                        rtd.f("MpdParser", "Ignoring <ContentProtection> with schemeIdUri=\"urn:mpeg:dash:mp4protection:2011\" (ClearKey) due to missing required default_KID attribute.");
                        r7 = null;
                        str2 = r7;
                        str3 = str2;
                        r8 = str2;
                        break;
                    }
            }
            do {
                xmlPullParser.next();
                if ((!bif.c(xmlPullParser, "clearkey:Laurl") || bif.c(xmlPullParser, "dashif:Laurl")) && xmlPullParser.next() == 4) {
                    str3 = xmlPullParser.getText();
                    r8 = r8;
                } else if (bif.c(xmlPullParser, "ms:laurl")) {
                    str3 = xmlPullParser.getAttributeValue(null, "licenseUrl");
                    r8 = r8;
                } else {
                    if (r8 == 0 && xmlPullParser.getEventType() == 2) {
                        String name = xmlPullParser.getName();
                        int indexOf2 = name.indexOf(58);
                        if (indexOf2 != -1) {
                            name = name.substring(indexOf2 + 1);
                        }
                        if (name.equals("pssh") && xmlPullParser.next() == 4) {
                            byte[] decode = Base64.decode(xmlPullParser.getText(), 0);
                            u89 b2 = nbf.b(decode);
                            UUID uuid = b2 == null ? null : (UUID) b2.c;
                            if (uuid == null) {
                                rtd.f("MpdParser", "Skipping malformed cenc:pssh data");
                                r7 = uuid;
                                r8 = 0;
                            } else {
                                UUID uuid2 = uuid;
                                r8 = decode;
                                r7 = uuid2;
                            }
                        }
                    }
                    if (r8 == 0) {
                        ?? r10 = x61.f;
                        if (r10.equals(r7) && bif.c(xmlPullParser, "mspr:pro") && xmlPullParser.next() == 4) {
                            r8 = nbf.a(r10, null, Base64.decode(xmlPullParser.getText(), 0));
                        }
                    }
                    b(xmlPullParser);
                    r8 = r8;
                }
            } while (!bif.b(xmlPullParser, "ContentProtection"));
            return Pair.create(str, r7 != null ? new hu3(r7, str3, "video/mp4", r8) : null);
        }
        str = null;
        r7 = null;
        str2 = r7;
        str3 = str2;
        r8 = str2;
        do {
            xmlPullParser.next();
            if (bif.c(xmlPullParser, "clearkey:Laurl")) {
            }
            str3 = xmlPullParser.getText();
            r8 = r8;
        } while (!bif.b(xmlPullParser, "ContentProtection"));
        return Pair.create(str, r7 != null ? new hu3(r7, str3, "video/mp4", r8) : null);
    }

    public static int g(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "contentType");
        if (TextUtils.isEmpty(attributeValue)) {
            return -1;
        }
        if (MediaStreamTrack.AUDIO_TRACK_KIND.equals(attributeValue)) {
            return 1;
        }
        if (MediaStreamTrack.VIDEO_TRACK_KIND.equals(attributeValue)) {
            return 2;
        }
        if ("text".equals(attributeValue)) {
            return 3;
        }
        return "image".equals(attributeValue) ? 4 : -1;
    }

    public static lh3 h(XmlPullParser xmlPullParser, String str) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        if (attributeValue == null) {
            attributeValue = "";
        }
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "value");
        if (attributeValue2 == null) {
            attributeValue2 = null;
        }
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "id");
        String str2 = attributeValue3 != null ? attributeValue3 : null;
        do {
            xmlPullParser.next();
        } while (!bif.b(xmlPullParser, str));
        return new lh3(attributeValue, attributeValue2, str2);
    }

    public static long i(XmlPullParser xmlPullParser, String str, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue == null) {
            return j;
        }
        Matcher matcher = spc.e.matcher(attributeValue);
        if (!matcher.matches()) {
            return (long) (Double.parseDouble(attributeValue) * 3600.0d * 1000.0d);
        }
        boolean isEmpty = TextUtils.isEmpty(matcher.group(1));
        String group = matcher.group(3);
        double parseDouble = group != null ? Double.parseDouble(group) * 3.1556908E7d : 0.0d;
        String group2 = matcher.group(5);
        double parseDouble2 = parseDouble + (group2 != null ? Double.parseDouble(group2) * 2629739.0d : 0.0d);
        String group3 = matcher.group(7);
        double parseDouble3 = parseDouble2 + (group3 != null ? Double.parseDouble(group3) * 86400.0d : 0.0d);
        String group4 = matcher.group(10);
        double parseDouble4 = parseDouble3 + (group4 != null ? Double.parseDouble(group4) * 3600.0d : 0.0d);
        String group5 = matcher.group(12);
        double parseDouble5 = parseDouble4 + (group5 != null ? Double.parseDouble(group5) * 60.0d : 0.0d);
        String group6 = matcher.group(14);
        long parseDouble6 = (long) ((parseDouble5 + (group6 != null ? Double.parseDouble(group6) : 0.0d)) * 1000.0d);
        return !isEmpty ? -parseDouble6 : parseDouble6;
    }

    public static float j(XmlPullParser xmlPullParser, float f2) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "frameRate");
        if (attributeValue != null) {
            Matcher matcher = b.matcher(attributeValue);
            if (matcher.matches()) {
                int parseInt = Integer.parseInt(matcher.group(1));
                return !TextUtils.isEmpty(matcher.group(2)) ? parseInt / Integer.parseInt(r2) : parseInt;
            }
        }
        return f2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0fc6 A[LOOP:5: B:184:0x0450->B:192:0x0fc6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0e3c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0cd5 A[LOOP:11: B:354:0x0709->B:362:0x0cd5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:363:0x08f9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0974  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x09bc  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x09cc  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x09ef  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x138e A[LOOP:1: B:31:0x00cc->B:39:0x138e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x135d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0a23 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:570:0x09e1  */
    /* JADX WARN: Removed duplicated region for block: B:582:0x09c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static p83 k(XmlPullParser xmlPullParser, Uri uri) {
        int i;
        boolean z;
        long j;
        long j2;
        long j3;
        int i2;
        int i3;
        long j4;
        ArrayList arrayList;
        String str;
        ArrayList arrayList2;
        ArrayList arrayList3;
        long j5;
        boolean z2;
        long j6;
        ArrayList arrayList4;
        long j7;
        ArrayList arrayList5;
        ArrayList arrayList6;
        long j8;
        String str2;
        String str3;
        String str4;
        ArrayList arrayList7;
        String str5;
        long j9;
        long j10;
        String str6;
        String str7;
        String str8;
        String str9;
        long j11;
        String str10;
        String str11;
        String str12;
        long j12;
        String str13;
        ByteArrayOutputStream byteArrayOutputStream;
        long j13;
        ByteArrayOutputStream byteArrayOutputStream2;
        ArrayList arrayList8;
        ArrayList arrayList9;
        ArrayList arrayList10;
        ArrayList arrayList11;
        ArrayList arrayList12;
        ArrayList arrayList13;
        String str14;
        String str15;
        long j14;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        String str22;
        String str23;
        int i4;
        long j15;
        ArrayList arrayList14;
        long j16;
        String str24;
        String str25;
        String str26;
        String str27;
        ArrayList arrayList15;
        String str28;
        String str29;
        int parseInt;
        String str30;
        float f2;
        int parseInt2;
        float f3;
        String str31;
        int i5;
        int i6;
        String str32;
        String str33;
        ArrayList arrayList16;
        String str34;
        int i7;
        ArrayList arrayList17;
        long j17;
        String str35;
        String str36;
        String str37;
        long j18;
        ArrayList arrayList18;
        String str38;
        ArrayList arrayList19;
        long j19;
        String str39;
        ArrayList arrayList20;
        long j20;
        ArrayList arrayList21;
        String str40;
        String str41;
        String str42;
        int i8;
        String str43;
        String str44;
        String d2;
        ArrayList arrayList22;
        String str45;
        String str46;
        lo2 lo2Var;
        int i9;
        long j21;
        ArrayList arrayList23;
        Pair pair;
        int parseInt3;
        String str47;
        int i10;
        int i11;
        String str48;
        int i12;
        int i13;
        String str49;
        tm9 rm9Var;
        String str50;
        ArrayList arrayList24;
        v69 v69Var;
        oh3 oh3Var;
        ArrayList arrayList25;
        long j22;
        long j23;
        int i14 = 0;
        String[] strArr = new String[0];
        String str51 = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "profiles");
        if (attributeValue != null) {
            strArr = attributeValue.split(",");
        }
        int length = strArr.length;
        int i15 = 0;
        while (true) {
            i = 1;
            if (i15 >= length) {
                z = false;
                break;
            }
            if (strArr[i15].startsWith("urn:dvb:dash:profile:dvb-dash:")) {
                z = true;
                break;
            }
            i15++;
        }
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "availabilityStartTime");
        long W = attributeValue2 == null ? -9223372036854775807L : spc.W(attributeValue2);
        long i16 = i(xmlPullParser, "mediaPresentationDuration", -9223372036854775807L);
        long i17 = i(xmlPullParser, "minBufferTime", -9223372036854775807L);
        boolean equals = "dynamic".equals(xmlPullParser.getAttributeValue(null, TeXSymbolParser.TYPE_ATTR));
        if (equals) {
            j2 = i(xmlPullParser, "minimumUpdatePeriod", -9223372036854775807L);
            j = i(xmlPullParser, "timeShiftBufferDepth", -9223372036854775807L);
            j3 = i(xmlPullParser, "suggestedPresentationDelay", -9223372036854775807L);
        } else {
            j = -9223372036854775807L;
            j2 = -9223372036854775807L;
            j3 = -9223372036854775807L;
        }
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "publishTime");
        long W2 = attributeValue3 == null ? -9223372036854775807L : spc.W(attributeValue3);
        ArrayList arrayList26 = new ArrayList();
        long j24 = equals ? 0L : -9223372036854775807L;
        String uri2 = uri.toString();
        ArrayList a = e7f.a(new gi0(z ? 1 : TLObject.FLAG_31, 1, uri2, uri2));
        ArrayList arrayList27 = new ArrayList();
        ArrayList arrayList28 = new ArrayList();
        long j25 = -9223372036854775807L;
        long j26 = equals ? -9223372036854775807L : 0L;
        int i18 = 0;
        int i19 = 0;
        v69 v69Var2 = null;
        oh3 oh3Var2 = null;
        i07 i07Var = null;
        while (true) {
            xmlPullParser.next();
            String str52 = "BaseURL";
            if (bif.c(xmlPullParser, "BaseURL")) {
                if (i18 == 0) {
                    j24 = d(xmlPullParser, j24);
                    i18 = i;
                }
                arrayList28.addAll(e(xmlPullParser, a, z));
                arrayList = arrayList26;
                str = uri2;
                arrayList3 = a;
                arrayList2 = arrayList28;
                z2 = z;
                i2 = i14;
                i3 = i;
                j6 = j25;
                arrayList4 = arrayList27;
                v69Var = v69Var2;
                oh3Var = oh3Var2;
            } else {
                i2 = i14;
                i3 = i;
                String str53 = "lang";
                if (bif.c(xmlPullParser, "ProgramInformation")) {
                    String attributeValue4 = xmlPullParser.getAttributeValue(str51, "moreInformationURL");
                    String str54 = attributeValue4 == null ? str51 : attributeValue4;
                    String attributeValue5 = xmlPullParser.getAttributeValue(str51, "lang");
                    String str55 = attributeValue5 == null ? str51 : attributeValue5;
                    String str56 = str51;
                    String str57 = str56;
                    String str58 = str57;
                    while (true) {
                        xmlPullParser.next();
                        if (bif.c(xmlPullParser, "Title")) {
                            str56 = xmlPullParser.nextText();
                        } else if (bif.c(xmlPullParser, "Source")) {
                            str57 = xmlPullParser.nextText();
                        } else if (bif.c(xmlPullParser, "Copyright")) {
                            str58 = xmlPullParser.nextText();
                        } else {
                            b(xmlPullParser);
                        }
                        String str59 = str56;
                        String str60 = str57;
                        String str61 = str58;
                        if (bif.b(xmlPullParser, "ProgramInformation")) {
                            v69 v69Var3 = new v69(str59, str60, str61, str54, str55);
                            arrayList = arrayList26;
                            str = uri2;
                            arrayList3 = a;
                            arrayList2 = arrayList28;
                            z2 = z;
                            j6 = j25;
                            arrayList4 = arrayList27;
                            oh3Var = oh3Var2;
                            v69Var = v69Var3;
                        } else {
                            str56 = str59;
                            str57 = str60;
                            str58 = str61;
                        }
                    }
                } else {
                    if (bif.c(xmlPullParser, "UTCTiming")) {
                        j4 = j24;
                        oh3Var = new oh3(xmlPullParser.getAttributeValue(null, "schemeIdUri"), xmlPullParser.getAttributeValue(null, "value"), (byte) 3);
                        j6 = j25;
                        arrayList = arrayList26;
                        str = uri2;
                        arrayList3 = a;
                        arrayList2 = arrayList28;
                        z2 = z;
                        arrayList4 = arrayList27;
                        v69Var = v69Var2;
                    } else {
                        j4 = j24;
                        if (bif.c(xmlPullParser, "Location")) {
                            String attributeValue6 = xmlPullParser.getAttributeValue(null, "serviceLocation");
                            Uri parse = Uri.parse(xgf.c(uri2, xmlPullParser.nextText()));
                            arrayList26.add(attributeValue6 != null ? new ej6(parse, attributeValue6) : new ej6(parse));
                            arrayList = arrayList26;
                            j5 = j26;
                            str = uri2;
                            arrayList3 = a;
                            arrayList2 = arrayList28;
                            z2 = z;
                            j6 = j25;
                            arrayList4 = arrayList27;
                            j7 = j;
                        } else if (bif.c(xmlPullParser, "ServiceDescription")) {
                            long j27 = j25;
                            long j28 = j27;
                            long j29 = j28;
                            float f4 = -3.4028235E38f;
                            float f5 = -3.4028235E38f;
                            while (true) {
                                xmlPullParser.next();
                                arrayList = arrayList26;
                                if (bif.c(xmlPullParser, "Latency")) {
                                    String attributeValue7 = xmlPullParser.getAttributeValue(null, "target");
                                    long parseLong = attributeValue7 == null ? j25 : Long.parseLong(attributeValue7);
                                    String attributeValue8 = xmlPullParser.getAttributeValue(null, "min");
                                    long parseLong2 = attributeValue8 == null ? j25 : Long.parseLong(attributeValue8);
                                    String attributeValue9 = xmlPullParser.getAttributeValue(null, "max");
                                    long parseLong3 = attributeValue9 == null ? j25 : Long.parseLong(attributeValue9);
                                    str = uri2;
                                    arrayList25 = a;
                                    j27 = parseLong;
                                    j22 = parseLong2;
                                    arrayList2 = arrayList28;
                                    j23 = parseLong3;
                                } else {
                                    str = uri2;
                                    if (bif.c(xmlPullParser, "PlaybackRate")) {
                                        String attributeValue10 = xmlPullParser.getAttributeValue(null, "min");
                                        f4 = attributeValue10 == null ? -3.4028235E38f : Float.parseFloat(attributeValue10);
                                        String attributeValue11 = xmlPullParser.getAttributeValue(null, "max");
                                        f5 = attributeValue11 == null ? -3.4028235E38f : Float.parseFloat(attributeValue11);
                                    }
                                    arrayList25 = a;
                                    j22 = j28;
                                    arrayList2 = arrayList28;
                                    j23 = j29;
                                }
                                if (bif.b(xmlPullParser, "ServiceDescription")) {
                                    i07 i07Var2 = new i07();
                                    i07Var2.a = j27;
                                    i07Var2.b = j22;
                                    i07Var2.c = j23;
                                    i07Var2.d = f4;
                                    i07Var2.e = f5;
                                    arrayList3 = arrayList25;
                                    i07Var = i07Var2;
                                    z2 = z;
                                    j6 = j25;
                                    arrayList4 = arrayList27;
                                    v69Var = v69Var2;
                                    oh3Var = oh3Var2;
                                } else {
                                    j29 = j23;
                                    arrayList28 = arrayList2;
                                    a = arrayList25;
                                    j28 = j22;
                                    arrayList26 = arrayList;
                                    uri2 = str;
                                }
                            }
                        } else {
                            arrayList = arrayList26;
                            str = uri2;
                            ArrayList arrayList29 = a;
                            arrayList2 = arrayList28;
                            String str62 = "Period";
                            if (bif.c(xmlPullParser, "Period") && i19 == 0) {
                                ArrayList arrayList30 = !arrayList2.isEmpty() ? arrayList2 : arrayList29;
                                String str63 = "id";
                                String attributeValue12 = xmlPullParser.getAttributeValue(null, "id");
                                long i20 = i(xmlPullParser, "start", j26);
                                long j30 = W != j25 ? W + i20 : j25;
                                String str64 = "value";
                                long j31 = j26;
                                ArrayList arrayList31 = arrayList29;
                                long j32 = j25;
                                long i21 = i(xmlPullParser, "duration", j32);
                                String str65 = "duration";
                                ArrayList arrayList32 = new ArrayList();
                                String str66 = "schemeIdUri";
                                ArrayList arrayList33 = new ArrayList();
                                ArrayList arrayList34 = new ArrayList();
                                long j33 = j32;
                                int i22 = i2;
                                long j34 = j4;
                                jaa jaaVar = null;
                                while (true) {
                                    xmlPullParser.next();
                                    if (bif.c(xmlPullParser, str52)) {
                                        if (i22 == 0) {
                                            j34 = d(xmlPullParser, j34);
                                            i22 = i3;
                                        }
                                        arrayList34.addAll(e(xmlPullParser, arrayList30, z));
                                        arrayList3 = arrayList31;
                                        str5 = str63;
                                        str3 = str52;
                                        z2 = z;
                                        arrayList6 = arrayList32;
                                        str4 = str53;
                                        j34 = j34;
                                        j7 = j;
                                        arrayList5 = arrayList34;
                                        j6 = -9223372036854775807L;
                                        long j35 = i21;
                                        str6 = str64;
                                        arrayList7 = arrayList30;
                                        j10 = j35;
                                        long j36 = j30;
                                        str7 = str62;
                                        j9 = j36;
                                    } else {
                                        arrayList5 = arrayList34;
                                        arrayList6 = arrayList32;
                                        String str67 = "AdaptationSet";
                                        String str68 = "SegmentTemplate";
                                        if (bif.c(xmlPullParser, "AdaptationSet")) {
                                            j8 = j34;
                                            ArrayList arrayList35 = !arrayList5.isEmpty() ? arrayList5 : arrayList30;
                                            String attributeValue13 = xmlPullParser.getAttributeValue(null, str63);
                                            long parseLong4 = attributeValue13 == null ? -1L : Long.parseLong(attributeValue13);
                                            int g = g(xmlPullParser);
                                            arrayList3 = arrayList31;
                                            String str69 = "mimeType";
                                            String attributeValue14 = xmlPullParser.getAttributeValue(null, "mimeType");
                                            String str70 = str62;
                                            ArrayList arrayList36 = arrayList30;
                                            String attributeValue15 = xmlPullParser.getAttributeValue(null, "codecs");
                                            long j37 = j30;
                                            String attributeValue16 = xmlPullParser.getAttributeValue(null, "scte214:supplementalCodecs");
                                            String attributeValue17 = xmlPullParser.getAttributeValue(null, "scte214:supplementalProfiles");
                                            long j38 = j;
                                            String attributeValue18 = xmlPullParser.getAttributeValue(null, "width");
                                            int parseInt4 = attributeValue18 == null ? -1 : Integer.parseInt(attributeValue18);
                                            String attributeValue19 = xmlPullParser.getAttributeValue(null, "height");
                                            int parseInt5 = attributeValue19 == null ? -1 : Integer.parseInt(attributeValue19);
                                            float j39 = j(xmlPullParser, -1.0f);
                                            String str71 = "SegmentList";
                                            String str72 = "SegmentBase";
                                            String attributeValue20 = xmlPullParser.getAttributeValue(null, "audioSamplingRate");
                                            int parseInt6 = attributeValue20 == null ? -1 : Integer.parseInt(attributeValue20);
                                            String attributeValue21 = xmlPullParser.getAttributeValue(null, str53);
                                            String str73 = "audioSamplingRate";
                                            String attributeValue22 = xmlPullParser.getAttributeValue(null, "label");
                                            ArrayList arrayList37 = new ArrayList();
                                            String str74 = attributeValue22;
                                            ArrayList arrayList38 = new ArrayList();
                                            ArrayList arrayList39 = new ArrayList();
                                            ArrayList arrayList40 = new ArrayList();
                                            float f6 = j39;
                                            ArrayList arrayList41 = new ArrayList();
                                            String str75 = "height";
                                            ArrayList arrayList42 = new ArrayList();
                                            String str76 = "width";
                                            ArrayList arrayList43 = new ArrayList();
                                            String str77 = "scte214:supplementalProfiles";
                                            ArrayList arrayList44 = new ArrayList();
                                            ArrayList arrayList45 = new ArrayList();
                                            String str78 = "codecs";
                                            ArrayList arrayList46 = arrayList43;
                                            ArrayList arrayList47 = arrayList42;
                                            int i23 = i2;
                                            jaa jaaVar2 = jaaVar;
                                            long j40 = j33;
                                            long j41 = j8;
                                            String str79 = attributeValue21;
                                            int i24 = -1;
                                            String str80 = "scte214:supplementalCodecs";
                                            int i25 = g;
                                            String str81 = null;
                                            while (true) {
                                                xmlPullParser.next();
                                                if (bif.c(xmlPullParser, str52)) {
                                                    if (i23 == 0) {
                                                        j41 = d(xmlPullParser, j41);
                                                        i23 = i3;
                                                    }
                                                    arrayList45.addAll(e(xmlPullParser, arrayList35, z));
                                                    str14 = str79;
                                                    str15 = attributeValue15;
                                                    str5 = str63;
                                                    arrayList10 = arrayList38;
                                                    arrayList12 = arrayList40;
                                                    j10 = i21;
                                                    str2 = str70;
                                                    arrayList7 = arrayList36;
                                                    str22 = str71;
                                                    str23 = str72;
                                                    str17 = str76;
                                                    str18 = str77;
                                                    arrayList13 = arrayList46;
                                                    j14 = j41;
                                                    arrayList8 = arrayList35;
                                                    arrayList11 = arrayList41;
                                                    arrayList9 = arrayList45;
                                                    str3 = str52;
                                                    str24 = str53;
                                                    str26 = str67;
                                                    str16 = str68;
                                                    str19 = str80;
                                                    arrayList14 = arrayList39;
                                                } else {
                                                    arrayList8 = arrayList35;
                                                    if (bif.c(xmlPullParser, "ContentProtection")) {
                                                        Pair f7 = f(xmlPullParser);
                                                        arrayList9 = arrayList45;
                                                        Object obj = f7.first;
                                                        if (obj != null) {
                                                            str81 = (String) obj;
                                                        }
                                                        Object obj2 = f7.second;
                                                        if (obj2 != null) {
                                                            arrayList38.add((hu3) obj2);
                                                        }
                                                    } else {
                                                        arrayList9 = arrayList45;
                                                        if (bif.c(xmlPullParser, "ContentComponent")) {
                                                            String attributeValue23 = xmlPullParser.getAttributeValue(null, str53);
                                                            if (str79 == null) {
                                                                str79 = attributeValue23;
                                                            } else if (attributeValue23 != null) {
                                                                uaf.p(str79.equals(attributeValue23));
                                                            }
                                                            int g2 = g(xmlPullParser);
                                                            if (i25 == -1) {
                                                                i25 = g2;
                                                            } else if (g2 != -1) {
                                                                uaf.p(i25 == g2 ? i3 : i2);
                                                            }
                                                            str14 = str79;
                                                            str15 = attributeValue15;
                                                            str5 = str63;
                                                            j14 = j41;
                                                            arrayList10 = arrayList38;
                                                            arrayList12 = arrayList40;
                                                            j10 = i21;
                                                            str26 = str67;
                                                            str2 = str70;
                                                            arrayList7 = arrayList36;
                                                            str22 = str71;
                                                            str23 = str72;
                                                            arrayList14 = arrayList39;
                                                            str17 = str76;
                                                            str18 = str77;
                                                            arrayList13 = arrayList46;
                                                            arrayList11 = arrayList41;
                                                            str3 = str52;
                                                            str24 = str53;
                                                            str16 = str68;
                                                            str19 = str80;
                                                        } else {
                                                            if (bif.c(xmlPullParser, "Role")) {
                                                                arrayList41.add(h(xmlPullParser, "Role"));
                                                            } else {
                                                                String str82 = "AudioChannelConfiguration";
                                                                if (bif.c(xmlPullParser, "AudioChannelConfiguration")) {
                                                                    i24 = c(xmlPullParser, attributeValue15);
                                                                } else {
                                                                    String str83 = "ContentProtection";
                                                                    if (bif.c(xmlPullParser, "Accessibility")) {
                                                                        arrayList40.add(h(xmlPullParser, "Accessibility"));
                                                                    } else if (bif.c(xmlPullParser, "EssentialProperty")) {
                                                                        arrayList47.add(h(xmlPullParser, "EssentialProperty"));
                                                                    } else {
                                                                        ArrayList arrayList48 = arrayList47;
                                                                        String str84 = "EssentialProperty";
                                                                        arrayList10 = arrayList38;
                                                                        if (bif.c(xmlPullParser, "SupplementalProperty")) {
                                                                            ArrayList arrayList49 = arrayList46;
                                                                            arrayList49.add(h(xmlPullParser, "SupplementalProperty"));
                                                                            arrayList47 = arrayList48;
                                                                            arrayList11 = arrayList41;
                                                                            str14 = str79;
                                                                            str15 = attributeValue15;
                                                                            str5 = str63;
                                                                            i4 = i25;
                                                                            j14 = j41;
                                                                            arrayList13 = arrayList49;
                                                                            arrayList12 = arrayList40;
                                                                            j10 = i21;
                                                                            str2 = str70;
                                                                            arrayList7 = arrayList36;
                                                                            str22 = str71;
                                                                            str23 = str72;
                                                                            arrayList14 = arrayList39;
                                                                            str17 = str76;
                                                                            str18 = str77;
                                                                            str3 = str52;
                                                                            str24 = str53;
                                                                            str16 = str68;
                                                                            str19 = str80;
                                                                            str20 = str78;
                                                                            str21 = str69;
                                                                            z2 = z;
                                                                            j15 = j37;
                                                                            j7 = j38;
                                                                            j16 = j40;
                                                                            str26 = str67;
                                                                            j40 = j16;
                                                                            i25 = i4;
                                                                            if (bif.b(xmlPullParser, str26)) {
                                                                                i3 = 1;
                                                                                j37 = j15;
                                                                                arrayList39 = arrayList14;
                                                                                j38 = j7;
                                                                                str72 = str23;
                                                                                j41 = j14;
                                                                                z = z2;
                                                                                str69 = str21;
                                                                                arrayList41 = arrayList11;
                                                                                arrayList45 = arrayList9;
                                                                                arrayList40 = arrayList12;
                                                                                arrayList46 = arrayList13;
                                                                                str79 = str14;
                                                                                str70 = str2;
                                                                                str67 = str26;
                                                                                str68 = str16;
                                                                                str78 = str20;
                                                                                str80 = str19;
                                                                                arrayList35 = arrayList8;
                                                                                str53 = str24;
                                                                                str52 = str3;
                                                                                str77 = str18;
                                                                                str71 = str22;
                                                                                str76 = str17;
                                                                                arrayList38 = arrayList10;
                                                                                arrayList36 = arrayList7;
                                                                                i21 = j10;
                                                                                attributeValue15 = str15;
                                                                                str63 = str5;
                                                                            } else {
                                                                                ArrayList arrayList50 = new ArrayList(arrayList44.size());
                                                                                int i26 = i2;
                                                                                while (i26 < arrayList44.size()) {
                                                                                    ArrayList arrayList51 = arrayList44;
                                                                                    q83 q83Var = (q83) arrayList51.get(i26);
                                                                                    hs4 a2 = q83Var.a.a();
                                                                                    if (str74 == null || !arrayList37.isEmpty()) {
                                                                                        str48 = str74;
                                                                                        i12 = i26;
                                                                                        a2.c = lv5.q(arrayList37);
                                                                                    } else {
                                                                                        str48 = str74;
                                                                                        a2.b = str48;
                                                                                        i12 = i26;
                                                                                    }
                                                                                    String str85 = q83Var.d;
                                                                                    if (str85 == null) {
                                                                                        str85 = str81;
                                                                                    }
                                                                                    long j42 = j15;
                                                                                    ArrayList arrayList52 = q83Var.e;
                                                                                    ArrayList arrayList53 = arrayList10;
                                                                                    arrayList52.addAll(arrayList53);
                                                                                    arrayList10 = arrayList53;
                                                                                    long j43 = j10;
                                                                                    if (arrayList52.isEmpty()) {
                                                                                        i13 = i25;
                                                                                        str49 = str24;
                                                                                        arrayList44 = arrayList51;
                                                                                    } else {
                                                                                        int i27 = i2;
                                                                                        while (true) {
                                                                                            if (i27 < arrayList52.size()) {
                                                                                                hu3 hu3Var = (hu3) arrayList52.get(i27);
                                                                                                i13 = i25;
                                                                                                if (!x61.d.equals(hu3Var.b) || (str50 = hu3Var.c) == null) {
                                                                                                    i27++;
                                                                                                    i25 = i13;
                                                                                                } else {
                                                                                                    arrayList52.remove(i27);
                                                                                                }
                                                                                            } else {
                                                                                                i13 = i25;
                                                                                                str50 = null;
                                                                                            }
                                                                                        }
                                                                                        if (str50 != null) {
                                                                                            int i28 = i2;
                                                                                            while (i28 < arrayList52.size()) {
                                                                                                hu3 hu3Var2 = (hu3) arrayList52.get(i28);
                                                                                                String str86 = str24;
                                                                                                if (x61.c.equals(hu3Var2.b) && hu3Var2.c == null) {
                                                                                                    arrayList24 = arrayList51;
                                                                                                    arrayList52.set(i28, new hu3(x61.d, str50, hu3Var2.d, hu3Var2.e));
                                                                                                } else {
                                                                                                    arrayList24 = arrayList51;
                                                                                                }
                                                                                                i28++;
                                                                                                arrayList51 = arrayList24;
                                                                                                str24 = str86;
                                                                                            }
                                                                                        }
                                                                                        str49 = str24;
                                                                                        arrayList44 = arrayList51;
                                                                                        for (int size = arrayList52.size() - 1; size >= 0; size--) {
                                                                                            hu3 hu3Var3 = (hu3) arrayList52.get(size);
                                                                                            if (hu3Var3.e == null) {
                                                                                                int i29 = i2;
                                                                                                while (true) {
                                                                                                    if (i29 < arrayList52.size()) {
                                                                                                        hu3 hu3Var4 = (hu3) arrayList52.get(i29);
                                                                                                        if (hu3Var4.e != null && hu3Var3.e == null && hu3Var4.a(hu3Var3.b)) {
                                                                                                            arrayList52.remove(size);
                                                                                                        } else {
                                                                                                            i29++;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        a2.w = new iu3(str85, arrayList52);
                                                                                    }
                                                                                    ArrayList arrayList54 = q83Var.f;
                                                                                    arrayList54.addAll(arrayList14);
                                                                                    is4 is4Var = new is4(a2);
                                                                                    lv5 lv5Var = q83Var.b;
                                                                                    jaa jaaVar3 = q83Var.c;
                                                                                    ArrayList arrayList55 = q83Var.g;
                                                                                    ArrayList arrayList56 = q83Var.h;
                                                                                    if (jaaVar3 instanceof iaa) {
                                                                                        rm9Var = new sm9(is4Var, lv5Var, (iaa) jaaVar3, arrayList54, arrayList55, arrayList56);
                                                                                    } else {
                                                                                        if (!(jaaVar3 instanceof eaa)) {
                                                                                            vi6.i("segmentBase must be of type SingleSegmentBase or MultiSegmentBase");
                                                                                            return null;
                                                                                        }
                                                                                        rm9Var = new rm9(is4Var, lv5Var, (eaa) jaaVar3, arrayList54, arrayList55, arrayList56);
                                                                                    }
                                                                                    arrayList50.add(rm9Var);
                                                                                    i26 = i12 + 1;
                                                                                    str74 = str48;
                                                                                    i25 = i13;
                                                                                    str24 = str49;
                                                                                    j15 = j42;
                                                                                    j10 = j43;
                                                                                }
                                                                                str4 = str24;
                                                                                i3 = 1;
                                                                                arrayList6.add(new ia(parseLong4, i25, arrayList50, arrayList12, arrayList47, arrayList13));
                                                                                str6 = str64;
                                                                                j9 = j15;
                                                                                j6 = -9223372036854775807L;
                                                                            }
                                                                        } else {
                                                                            ArrayList arrayList57 = arrayList46;
                                                                            arrayList11 = arrayList41;
                                                                            String str87 = str53;
                                                                            arrayList12 = arrayList40;
                                                                            if (bif.c(xmlPullParser, "Representation")) {
                                                                                if (arrayList9.isEmpty()) {
                                                                                    str27 = "Representation";
                                                                                    arrayList15 = arrayList8;
                                                                                } else {
                                                                                    str27 = "Representation";
                                                                                    arrayList15 = arrayList9;
                                                                                }
                                                                                String str88 = str79;
                                                                                String str89 = "SupplementalProperty";
                                                                                String attributeValue24 = xmlPullParser.getAttributeValue(null, str63);
                                                                                str15 = attributeValue15;
                                                                                String attributeValue25 = xmlPullParser.getAttributeValue(null, "bandwidth");
                                                                                int parseInt7 = attributeValue25 == null ? -1 : Integer.parseInt(attributeValue25);
                                                                                String attributeValue26 = xmlPullParser.getAttributeValue(null, str69);
                                                                                String str90 = str78;
                                                                                str21 = str69;
                                                                                String str91 = attributeValue26 == null ? attributeValue14 : attributeValue26;
                                                                                String attributeValue27 = xmlPullParser.getAttributeValue(null, str90);
                                                                                String str92 = str80;
                                                                                str20 = str90;
                                                                                String str93 = attributeValue27 == null ? str15 : attributeValue27;
                                                                                String attributeValue28 = xmlPullParser.getAttributeValue(null, str92);
                                                                                String str94 = str77;
                                                                                str19 = str92;
                                                                                String str95 = attributeValue28 == null ? attributeValue16 : attributeValue28;
                                                                                String attributeValue29 = xmlPullParser.getAttributeValue(null, str94);
                                                                                String str96 = str76;
                                                                                str18 = str94;
                                                                                String str97 = attributeValue29 == null ? attributeValue17 : attributeValue29;
                                                                                String attributeValue30 = xmlPullParser.getAttributeValue(null, str96);
                                                                                if (attributeValue30 == null) {
                                                                                    String str98 = str75;
                                                                                    str28 = str96;
                                                                                    str29 = str98;
                                                                                    parseInt = parseInt4;
                                                                                } else {
                                                                                    String str99 = str75;
                                                                                    str28 = str96;
                                                                                    str29 = str99;
                                                                                    parseInt = Integer.parseInt(attributeValue30);
                                                                                }
                                                                                String attributeValue31 = xmlPullParser.getAttributeValue(null, str29);
                                                                                if (attributeValue31 == null) {
                                                                                    float f8 = f6;
                                                                                    str30 = str29;
                                                                                    f2 = f8;
                                                                                    parseInt2 = parseInt5;
                                                                                } else {
                                                                                    float f9 = f6;
                                                                                    str30 = str29;
                                                                                    f2 = f9;
                                                                                    parseInt2 = Integer.parseInt(attributeValue31);
                                                                                }
                                                                                String str100 = "InbandEventStream";
                                                                                float j44 = j(xmlPullParser, f2);
                                                                                String str101 = str73;
                                                                                String attributeValue32 = xmlPullParser.getAttributeValue(null, str101);
                                                                                int parseInt8 = attributeValue32 == null ? parseInt6 : Integer.parseInt(attributeValue32);
                                                                                str73 = str101;
                                                                                ArrayList arrayList58 = new ArrayList();
                                                                                ArrayList arrayList59 = new ArrayList();
                                                                                ArrayList arrayList60 = new ArrayList(arrayList48);
                                                                                ArrayList arrayList61 = new ArrayList(arrayList57);
                                                                                ArrayList arrayList62 = new ArrayList();
                                                                                ArrayList arrayList63 = arrayList48;
                                                                                arrayList13 = arrayList57;
                                                                                String str102 = str63;
                                                                                int i30 = i25;
                                                                                long j45 = j41;
                                                                                int i31 = i2;
                                                                                jaa jaaVar4 = jaaVar2;
                                                                                long j46 = j40;
                                                                                int i32 = i24;
                                                                                String str103 = null;
                                                                                while (true) {
                                                                                    xmlPullParser.next();
                                                                                    if (bif.c(xmlPullParser, str52)) {
                                                                                        if (i31 == 0) {
                                                                                            j45 = d(xmlPullParser, j45);
                                                                                            i31 = i3;
                                                                                        }
                                                                                        f3 = f2;
                                                                                        arrayList62.addAll(e(xmlPullParser, arrayList15, z));
                                                                                    } else {
                                                                                        f3 = f2;
                                                                                        if (bif.c(xmlPullParser, str82)) {
                                                                                            i32 = c(xmlPullParser, str93);
                                                                                        } else {
                                                                                            String str104 = str72;
                                                                                            if (bif.c(xmlPullParser, str104)) {
                                                                                                str72 = str104;
                                                                                                jaaVar4 = o(xmlPullParser, (iaa) jaaVar4);
                                                                                            } else {
                                                                                                String str105 = str71;
                                                                                                if (bif.c(xmlPullParser, str105)) {
                                                                                                    str32 = str82;
                                                                                                    str3 = str52;
                                                                                                    long d3 = d(xmlPullParser, j46);
                                                                                                    str31 = str105;
                                                                                                    i5 = parseInt8;
                                                                                                    i6 = parseInt7;
                                                                                                    j14 = j41;
                                                                                                    long j47 = i21;
                                                                                                    str2 = str70;
                                                                                                    arrayList7 = arrayList36;
                                                                                                    long j48 = j37;
                                                                                                    long j49 = j38;
                                                                                                    str33 = str104;
                                                                                                    str17 = str28;
                                                                                                    arrayList16 = arrayList44;
                                                                                                    str34 = str88;
                                                                                                    i7 = i30;
                                                                                                    str5 = str102;
                                                                                                    str36 = str93;
                                                                                                    arrayList17 = arrayList62;
                                                                                                    str75 = str30;
                                                                                                    str35 = str84;
                                                                                                    str37 = str83;
                                                                                                    arrayList47 = arrayList63;
                                                                                                    f6 = f3;
                                                                                                    jaaVar4 = p(xmlPullParser, (faa) jaaVar4, j48, j47, j45, d3, j49);
                                                                                                    j17 = j47;
                                                                                                    j19 = d3;
                                                                                                    j18 = j45;
                                                                                                    str41 = str27;
                                                                                                    str40 = str89;
                                                                                                    str38 = str100;
                                                                                                    str42 = str103;
                                                                                                    arrayList20 = arrayList60;
                                                                                                    j20 = j48;
                                                                                                    arrayList18 = arrayList15;
                                                                                                    str16 = str68;
                                                                                                    arrayList21 = arrayList61;
                                                                                                    i8 = i32;
                                                                                                    z2 = z;
                                                                                                    j7 = j49;
                                                                                                    arrayList19 = arrayList58;
                                                                                                } else {
                                                                                                    str31 = str105;
                                                                                                    i5 = parseInt8;
                                                                                                    i6 = parseInt7;
                                                                                                    str32 = str82;
                                                                                                    str3 = str52;
                                                                                                    j14 = j41;
                                                                                                    str2 = str70;
                                                                                                    long j50 = j37;
                                                                                                    long j51 = j38;
                                                                                                    str33 = str104;
                                                                                                    arrayList16 = arrayList44;
                                                                                                    str34 = str88;
                                                                                                    i7 = i30;
                                                                                                    str5 = str102;
                                                                                                    long j52 = j45;
                                                                                                    arrayList17 = arrayList62;
                                                                                                    j17 = i21;
                                                                                                    String str106 = str68;
                                                                                                    arrayList7 = arrayList36;
                                                                                                    str17 = str28;
                                                                                                    str35 = str84;
                                                                                                    arrayList47 = arrayList63;
                                                                                                    str36 = str93;
                                                                                                    str75 = str30;
                                                                                                    str37 = str83;
                                                                                                    f6 = f3;
                                                                                                    if (bif.c(xmlPullParser, str106)) {
                                                                                                        long d4 = d(xmlPullParser, j46);
                                                                                                        ArrayList arrayList64 = arrayList15;
                                                                                                        str16 = str106;
                                                                                                        j18 = j52;
                                                                                                        arrayList18 = arrayList64;
                                                                                                        z2 = z;
                                                                                                        j7 = j51;
                                                                                                        jaaVar4 = q(xmlPullParser, (gaa) jaaVar4, arrayList13, j50, j17, j18, d4, j7);
                                                                                                        j19 = d4;
                                                                                                        str41 = str27;
                                                                                                        str40 = str89;
                                                                                                        str38 = str100;
                                                                                                        str42 = str103;
                                                                                                        arrayList19 = arrayList58;
                                                                                                    } else {
                                                                                                        ArrayList arrayList65 = arrayList15;
                                                                                                        str16 = str106;
                                                                                                        j18 = j52;
                                                                                                        arrayList18 = arrayList65;
                                                                                                        z2 = z;
                                                                                                        j7 = j51;
                                                                                                        if (bif.c(xmlPullParser, str37)) {
                                                                                                            Pair f10 = f(xmlPullParser);
                                                                                                            Object obj3 = f10.first;
                                                                                                            if (obj3 != null) {
                                                                                                                str103 = (String) obj3;
                                                                                                            }
                                                                                                            Object obj4 = f10.second;
                                                                                                            if (obj4 != null) {
                                                                                                                arrayList19 = arrayList58;
                                                                                                                arrayList19.add((hu3) obj4);
                                                                                                            } else {
                                                                                                                arrayList19 = arrayList58;
                                                                                                            }
                                                                                                            j19 = j46;
                                                                                                            str41 = str27;
                                                                                                            str40 = str89;
                                                                                                            str38 = str100;
                                                                                                            str42 = str103;
                                                                                                        } else {
                                                                                                            str38 = str100;
                                                                                                            arrayList19 = arrayList58;
                                                                                                            j19 = j46;
                                                                                                            if (bif.c(xmlPullParser, str38)) {
                                                                                                                arrayList59.add(h(xmlPullParser, str38));
                                                                                                                str39 = str89;
                                                                                                                arrayList20 = arrayList60;
                                                                                                            } else {
                                                                                                                ArrayList arrayList66 = arrayList59;
                                                                                                                if (bif.c(xmlPullParser, str35)) {
                                                                                                                    arrayList59 = arrayList66;
                                                                                                                    arrayList20 = arrayList60;
                                                                                                                    arrayList20.add(h(xmlPullParser, str35));
                                                                                                                    str39 = str89;
                                                                                                                } else {
                                                                                                                    arrayList59 = arrayList66;
                                                                                                                    str39 = str89;
                                                                                                                    arrayList20 = arrayList60;
                                                                                                                    j20 = j50;
                                                                                                                    if (bif.c(xmlPullParser, str39)) {
                                                                                                                        arrayList21 = arrayList61;
                                                                                                                        arrayList21.add(h(xmlPullParser, str39));
                                                                                                                    } else {
                                                                                                                        arrayList21 = arrayList61;
                                                                                                                        b(xmlPullParser);
                                                                                                                    }
                                                                                                                    str40 = str39;
                                                                                                                    str41 = str27;
                                                                                                                    str42 = str103;
                                                                                                                    i8 = i32;
                                                                                                                }
                                                                                                            }
                                                                                                            j20 = j50;
                                                                                                            arrayList21 = arrayList61;
                                                                                                            str40 = str39;
                                                                                                            str41 = str27;
                                                                                                            str42 = str103;
                                                                                                            i8 = i32;
                                                                                                        }
                                                                                                    }
                                                                                                    arrayList20 = arrayList60;
                                                                                                    j20 = j50;
                                                                                                    arrayList21 = arrayList61;
                                                                                                    i8 = i32;
                                                                                                }
                                                                                                if (bif.b(xmlPullParser, str41)) {
                                                                                                    arrayList60 = arrayList20;
                                                                                                    arrayList61 = arrayList21;
                                                                                                    arrayList58 = arrayList19;
                                                                                                    String str107 = str95;
                                                                                                    long j53 = j17;
                                                                                                    str27 = str41;
                                                                                                    i32 = i8;
                                                                                                    j45 = j18;
                                                                                                    str100 = str38;
                                                                                                    str83 = str37;
                                                                                                    str93 = str36;
                                                                                                    j46 = j19;
                                                                                                    str52 = str3;
                                                                                                    f2 = f6;
                                                                                                    str30 = str75;
                                                                                                    str103 = str42;
                                                                                                    str82 = str32;
                                                                                                    i30 = i7;
                                                                                                    arrayList44 = arrayList16;
                                                                                                    parseInt7 = i6;
                                                                                                    str71 = str31;
                                                                                                    str102 = str5;
                                                                                                    i3 = 1;
                                                                                                    j38 = j7;
                                                                                                    j41 = j14;
                                                                                                    z = z2;
                                                                                                    str28 = str17;
                                                                                                    arrayList63 = arrayList47;
                                                                                                    str84 = str35;
                                                                                                    str68 = str16;
                                                                                                    arrayList36 = arrayList7;
                                                                                                    arrayList62 = arrayList17;
                                                                                                    arrayList15 = arrayList18;
                                                                                                    i21 = j53;
                                                                                                    str70 = str2;
                                                                                                    str95 = str107;
                                                                                                    str97 = str97;
                                                                                                    parseInt8 = i5;
                                                                                                    str72 = str33;
                                                                                                    str89 = str40;
                                                                                                    j37 = j20;
                                                                                                    str88 = str34;
                                                                                                } else if (yn7.i(str91)) {
                                                                                                    if (str36 != null) {
                                                                                                        String[] e0 = spc.e0(str36);
                                                                                                        int length2 = e0.length;
                                                                                                        for (int i33 = i2; i33 < length2; i33++) {
                                                                                                            d2 = yn7.d(e0[i33]);
                                                                                                            if (d2 != null && yn7.i(d2)) {
                                                                                                                str43 = d2;
                                                                                                                str44 = str91;
                                                                                                                if ("audio/eac3".equals(str43)) {
                                                                                                                    int i34 = i2;
                                                                                                                    while (i34 < arrayList21.size()) {
                                                                                                                        lh3 lh3Var = (lh3) arrayList21.get(i34);
                                                                                                                        int i35 = i34;
                                                                                                                        String str108 = lh3Var.a;
                                                                                                                        String str109 = lh3Var.b;
                                                                                                                        arrayList22 = arrayList21;
                                                                                                                        if (("tag:dolby.com,2018:dash:EC3_ExtensionType:2018".equals(str108) && "JOC".equals(str109)) || ("tag:dolby.com,2014:dash:DolbyDigitalPlusExtensionType:2014".equals(str108) && "ec+3".equals(str109))) {
                                                                                                                            str43 = "audio/eac3-joc";
                                                                                                                            if ("audio/eac3-joc".equals(str43)) {
                                                                                                                                str45 = "ec+3";
                                                                                                                                str46 = str95;
                                                                                                                                if (yn7.j(str45, str46)) {
                                                                                                                                    lo2Var = null;
                                                                                                                                } else {
                                                                                                                                    lo2 x = spc.x(str45, str46, str97);
                                                                                                                                    String str110 = str46 != null ? str46 : str45;
                                                                                                                                    lo2Var = x;
                                                                                                                                    str43 = "video/dolby-vision";
                                                                                                                                    str45 = str110;
                                                                                                                                }
                                                                                                                                i9 = i2;
                                                                                                                                int i36 = i9;
                                                                                                                                while (true) {
                                                                                                                                    j21 = j17;
                                                                                                                                    if (i9 >= arrayList11.size()) {
                                                                                                                                        ArrayList arrayList67 = arrayList11;
                                                                                                                                        lh3 lh3Var2 = (lh3) arrayList67.get(i9);
                                                                                                                                        String str111 = str44;
                                                                                                                                        if (b6e.a("urn:mpeg:dash:role:2011", lh3Var2.a)) {
                                                                                                                                            String str112 = lh3Var2.b;
                                                                                                                                            i36 |= (str112 == null || !(str112.equals("forced_subtitle") || str112.equals("forced-subtitle"))) ? i2 : 2;
                                                                                                                                        }
                                                                                                                                        i9++;
                                                                                                                                        arrayList11 = arrayList67;
                                                                                                                                        str44 = str111;
                                                                                                                                        j17 = j21;
                                                                                                                                    } else {
                                                                                                                                        String str113 = str44;
                                                                                                                                        int i37 = i2;
                                                                                                                                        int i38 = i37;
                                                                                                                                        while (true) {
                                                                                                                                            ArrayList arrayList68 = arrayList11;
                                                                                                                                            if (i37 < arrayList68.size()) {
                                                                                                                                                lh3 lh3Var3 = (lh3) arrayList68.get(i37);
                                                                                                                                                arrayList11 = arrayList68;
                                                                                                                                                if (b6e.a("urn:mpeg:dash:role:2011", lh3Var3.a)) {
                                                                                                                                                    i38 |= m(lh3Var3.b);
                                                                                                                                                }
                                                                                                                                                i37++;
                                                                                                                                            } else {
                                                                                                                                                arrayList11 = arrayList68;
                                                                                                                                                int i39 = i2;
                                                                                                                                                int i40 = i39;
                                                                                                                                                while (i39 < arrayList12.size()) {
                                                                                                                                                    ArrayList arrayList69 = arrayList12;
                                                                                                                                                    int i41 = i39;
                                                                                                                                                    lh3 lh3Var4 = (lh3) arrayList69.get(i39);
                                                                                                                                                    int i42 = i40;
                                                                                                                                                    String str114 = lh3Var4.a;
                                                                                                                                                    int i43 = i38;
                                                                                                                                                    String str115 = lh3Var4.b;
                                                                                                                                                    if (b6e.a("urn:mpeg:dash:role:2011", str114)) {
                                                                                                                                                        i10 = m(str115);
                                                                                                                                                    } else if (b6e.a("urn:tva:metadata:cs:AudioPurposeCS:2007", lh3Var4.a)) {
                                                                                                                                                        if (str115 != null) {
                                                                                                                                                            switch (str115.hashCode()) {
                                                                                                                                                                case 49:
                                                                                                                                                                    if (str115.equals("1")) {
                                                                                                                                                                        i11 = i2;
                                                                                                                                                                        break;
                                                                                                                                                                    }
                                                                                                                                                                    i11 = -1;
                                                                                                                                                                    break;
                                                                                                                                                                case 50:
                                                                                                                                                                    if (str115.equals("2")) {
                                                                                                                                                                        i11 = i3;
                                                                                                                                                                        break;
                                                                                                                                                                    }
                                                                                                                                                                    i11 = -1;
                                                                                                                                                                    break;
                                                                                                                                                                case xw7.n0 /* 51 */:
                                                                                                                                                                    if (str115.equals("3")) {
                                                                                                                                                                        i11 = 2;
                                                                                                                                                                        break;
                                                                                                                                                                    }
                                                                                                                                                                    i11 = -1;
                                                                                                                                                                    break;
                                                                                                                                                                case xw7.o0 /* 52 */:
                                                                                                                                                                    if (str115.equals("4")) {
                                                                                                                                                                        i11 = 3;
                                                                                                                                                                        break;
                                                                                                                                                                    }
                                                                                                                                                                    i11 = -1;
                                                                                                                                                                    break;
                                                                                                                                                                case xw7.p0 /* 53 */:
                                                                                                                                                                default:
                                                                                                                                                                    i11 = -1;
                                                                                                                                                                    break;
                                                                                                                                                                case xw7.q0 /* 54 */:
                                                                                                                                                                    if (str115.equals("6")) {
                                                                                                                                                                        i11 = 4;
                                                                                                                                                                        break;
                                                                                                                                                                    }
                                                                                                                                                                    i11 = -1;
                                                                                                                                                                    break;
                                                                                                                                                            }
                                                                                                                                                            switch (i11) {
                                                                                                                                                                case 0:
                                                                                                                                                                    i10 = 512;
                                                                                                                                                                    break;
                                                                                                                                                                case 1:
                                                                                                                                                                    i10 = 2048;
                                                                                                                                                                    break;
                                                                                                                                                                case 2:
                                                                                                                                                                    i10 = 4;
                                                                                                                                                                    break;
                                                                                                                                                                case 3:
                                                                                                                                                                    i10 = 8;
                                                                                                                                                                    break;
                                                                                                                                                                case 4:
                                                                                                                                                                    i10 = i3;
                                                                                                                                                                    break;
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                        i10 = i2;
                                                                                                                                                    } else {
                                                                                                                                                        i40 = i42;
                                                                                                                                                        i39 = i41 + 1;
                                                                                                                                                        arrayList12 = arrayList69;
                                                                                                                                                        i38 = i43;
                                                                                                                                                    }
                                                                                                                                                    i40 = i42 | i10;
                                                                                                                                                    i39 = i41 + 1;
                                                                                                                                                    arrayList12 = arrayList69;
                                                                                                                                                    i38 = i43;
                                                                                                                                                }
                                                                                                                                                ArrayList arrayList70 = arrayList12;
                                                                                                                                                int n = i38 | i40 | n(arrayList20) | n(arrayList22);
                                                                                                                                                int i44 = i2;
                                                                                                                                                while (true) {
                                                                                                                                                    if (i44 < arrayList20.size()) {
                                                                                                                                                        lh3 lh3Var5 = (lh3) arrayList20.get(i44);
                                                                                                                                                        arrayList23 = arrayList20;
                                                                                                                                                        if ((b6e.a("http://dashif.org/thumbnail_tile", lh3Var5.a) || b6e.a("http://dashif.org/guidelines/thumbnail_tile", lh3Var5.a)) && (str47 = lh3Var5.b) != null) {
                                                                                                                                                            String str116 = spc.a;
                                                                                                                                                            String[] split = str47.split("x", -1);
                                                                                                                                                            if (split.length == 2) {
                                                                                                                                                                try {
                                                                                                                                                                    pair = Pair.create(Integer.valueOf(Integer.parseInt(split[i2])), Integer.valueOf(Integer.parseInt(split[i3])));
                                                                                                                                                                } catch (NumberFormatException unused) {
                                                                                                                                                                    continue;
                                                                                                                                                                }
                                                                                                                                                            } else {
                                                                                                                                                                continue;
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                        i44++;
                                                                                                                                                        arrayList20 = arrayList23;
                                                                                                                                                    } else {
                                                                                                                                                        arrayList23 = arrayList20;
                                                                                                                                                        pair = null;
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                                hs4 hs4Var = new hs4();
                                                                                                                                                hs4Var.a = attributeValue24;
                                                                                                                                                hs4Var.r = yn7.n(str113);
                                                                                                                                                hs4Var.s = yn7.n(str43);
                                                                                                                                                hs4Var.k = str45;
                                                                                                                                                hs4Var.j = i6;
                                                                                                                                                hs4Var.e = i36;
                                                                                                                                                hs4Var.f = n;
                                                                                                                                                hs4Var.K = lo2Var;
                                                                                                                                                String str117 = str34;
                                                                                                                                                hs4Var.d = str117;
                                                                                                                                                hs4Var.U = pair != null ? ((Integer) pair.first).intValue() : -1;
                                                                                                                                                hs4Var.V = pair != null ? ((Integer) pair.second).intValue() : -1;
                                                                                                                                                if (yn7.m(str43)) {
                                                                                                                                                    hs4Var.z = parseInt;
                                                                                                                                                    hs4Var.A = parseInt2;
                                                                                                                                                    hs4Var.a(j44);
                                                                                                                                                } else {
                                                                                                                                                    int i45 = parseInt;
                                                                                                                                                    int i46 = parseInt2;
                                                                                                                                                    if (yn7.i(str43)) {
                                                                                                                                                        hs4Var.M = i8;
                                                                                                                                                        hs4Var.O = i5;
                                                                                                                                                    } else if (yn7.l(str43)) {
                                                                                                                                                        if ("application/cea-608".equals(str43)) {
                                                                                                                                                            int i47 = i2;
                                                                                                                                                            while (i47 < arrayList70.size()) {
                                                                                                                                                                lh3 lh3Var6 = (lh3) arrayList70.get(i47);
                                                                                                                                                                String str118 = lh3Var6.a;
                                                                                                                                                                String str119 = lh3Var6.b;
                                                                                                                                                                if ("urn:scte:dash:cc:cea-608:2015".equals(str118) && str119 != null) {
                                                                                                                                                                    Matcher matcher = c.matcher(str119);
                                                                                                                                                                    if (matcher.matches()) {
                                                                                                                                                                        parseInt3 = Integer.parseInt(matcher.group(i3));
                                                                                                                                                                        hs4Var.S = parseInt3;
                                                                                                                                                                    } else {
                                                                                                                                                                        rtd.f("MpdParser", "Unable to parse CEA-608 channel number from: ".concat(str119));
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                                i47++;
                                                                                                                                                                i3 = 1;
                                                                                                                                                            }
                                                                                                                                                            parseInt3 = -1;
                                                                                                                                                            hs4Var.S = parseInt3;
                                                                                                                                                        } else {
                                                                                                                                                            if ("application/cea-708".equals(str43)) {
                                                                                                                                                                for (int i48 = i2; i48 < arrayList70.size(); i48++) {
                                                                                                                                                                    lh3 lh3Var7 = (lh3) arrayList70.get(i48);
                                                                                                                                                                    String str120 = lh3Var7.a;
                                                                                                                                                                    String str121 = lh3Var7.b;
                                                                                                                                                                    if ("urn:scte:dash:cc:cea-708:2015".equals(str120) && str121 != null) {
                                                                                                                                                                        Matcher matcher2 = d.matcher(str121);
                                                                                                                                                                        if (matcher2.matches()) {
                                                                                                                                                                            parseInt3 = Integer.parseInt(matcher2.group(1));
                                                                                                                                                                            hs4Var.S = parseInt3;
                                                                                                                                                                        } else {
                                                                                                                                                                            rtd.f("MpdParser", "Unable to parse CEA-708 service block number from: ".concat(str121));
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                            parseInt3 = -1;
                                                                                                                                                            hs4Var.S = parseInt3;
                                                                                                                                                        }
                                                                                                                                                    } else if (yn7.k(str43)) {
                                                                                                                                                        hs4Var.z = i45;
                                                                                                                                                        hs4Var.A = i46;
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                                is4 is4Var2 = new is4(hs4Var);
                                                                                                                                                jaa iaaVar = jaaVar4 != null ? jaaVar4 : new iaa(null, 1L, 0L, 0L, 0L);
                                                                                                                                                String str122 = is4Var2.s;
                                                                                                                                                if (str122 != null && yn7.l(str122) && iaaVar.c != 0) {
                                                                                                                                                    iaaVar = iaaVar.a();
                                                                                                                                                }
                                                                                                                                                q83 q83Var2 = new q83(is4Var2, !arrayList17.isEmpty() ? arrayList17 : arrayList18, iaaVar, str42, arrayList19, arrayList59, arrayList23, arrayList22);
                                                                                                                                                i25 = yn7.h(is4Var2.t);
                                                                                                                                                int i49 = i7;
                                                                                                                                                if (i49 != -1) {
                                                                                                                                                    if (i25 != -1) {
                                                                                                                                                        uaf.p(i49 == i25 ? 1 : i2);
                                                                                                                                                    }
                                                                                                                                                    i25 = i49;
                                                                                                                                                }
                                                                                                                                                ArrayList arrayList71 = arrayList16;
                                                                                                                                                arrayList71.add(q83Var2);
                                                                                                                                                arrayList44 = arrayList71;
                                                                                                                                                str14 = str117;
                                                                                                                                                arrayList12 = arrayList70;
                                                                                                                                                str26 = str67;
                                                                                                                                                arrayList14 = arrayList39;
                                                                                                                                                str24 = str87;
                                                                                                                                                j15 = j20;
                                                                                                                                                j10 = j21;
                                                                                                                                                str22 = str31;
                                                                                                                                                str23 = str33;
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            i34 = i35 + 1;
                                                                                                                            arrayList21 = arrayList22;
                                                                                                                        }
                                                                                                                    }
                                                                                                                    arrayList22 = arrayList21;
                                                                                                                    str43 = "audio/eac3";
                                                                                                                    if ("audio/eac3-joc".equals(str43)) {
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    arrayList22 = arrayList21;
                                                                                                                }
                                                                                                                str45 = str36;
                                                                                                                str46 = str95;
                                                                                                                if (yn7.j(str45, str46)) {
                                                                                                                }
                                                                                                                i9 = i2;
                                                                                                                int i362 = i9;
                                                                                                                while (true) {
                                                                                                                    j21 = j17;
                                                                                                                    if (i9 >= arrayList11.size()) {
                                                                                                                    }
                                                                                                                    i9++;
                                                                                                                    arrayList11 = arrayList67;
                                                                                                                    str44 = str111;
                                                                                                                    j17 = j21;
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                    d2 = null;
                                                                                                    str43 = d2;
                                                                                                    str44 = str91;
                                                                                                    if ("audio/eac3".equals(str43)) {
                                                                                                    }
                                                                                                    str45 = str36;
                                                                                                    str46 = str95;
                                                                                                    if (yn7.j(str45, str46)) {
                                                                                                    }
                                                                                                    i9 = i2;
                                                                                                    int i3622 = i9;
                                                                                                    while (true) {
                                                                                                        j21 = j17;
                                                                                                        if (i9 >= arrayList11.size()) {
                                                                                                        }
                                                                                                        i9++;
                                                                                                        arrayList11 = arrayList67;
                                                                                                        str44 = str111;
                                                                                                        j17 = j21;
                                                                                                    }
                                                                                                } else if (yn7.m(str91)) {
                                                                                                    if (str36 != null) {
                                                                                                        String[] e02 = spc.e0(str36);
                                                                                                        int length3 = e02.length;
                                                                                                        for (int i50 = i2; i50 < length3; i50++) {
                                                                                                            d2 = yn7.d(e02[i50]);
                                                                                                            if (d2 != null && yn7.m(d2)) {
                                                                                                                str43 = d2;
                                                                                                                str44 = str91;
                                                                                                                if ("audio/eac3".equals(str43)) {
                                                                                                                }
                                                                                                                str45 = str36;
                                                                                                                str46 = str95;
                                                                                                                if (yn7.j(str45, str46)) {
                                                                                                                }
                                                                                                                i9 = i2;
                                                                                                                int i36222 = i9;
                                                                                                                while (true) {
                                                                                                                    j21 = j17;
                                                                                                                    if (i9 >= arrayList11.size()) {
                                                                                                                    }
                                                                                                                    i9++;
                                                                                                                    arrayList11 = arrayList67;
                                                                                                                    str44 = str111;
                                                                                                                    j17 = j21;
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                    d2 = null;
                                                                                                    str43 = d2;
                                                                                                    str44 = str91;
                                                                                                    if ("audio/eac3".equals(str43)) {
                                                                                                    }
                                                                                                    str45 = str36;
                                                                                                    str46 = str95;
                                                                                                    if (yn7.j(str45, str46)) {
                                                                                                    }
                                                                                                    i9 = i2;
                                                                                                    int i362222 = i9;
                                                                                                    while (true) {
                                                                                                        j21 = j17;
                                                                                                        if (i9 >= arrayList11.size()) {
                                                                                                        }
                                                                                                        i9++;
                                                                                                        arrayList11 = arrayList67;
                                                                                                        str44 = str111;
                                                                                                        j17 = j21;
                                                                                                    }
                                                                                                } else {
                                                                                                    if (yn7.l(str91) || yn7.k(str91)) {
                                                                                                        str43 = str91;
                                                                                                        str44 = str43;
                                                                                                    } else {
                                                                                                        str44 = str91;
                                                                                                        if ("application/mp4".equals(str44)) {
                                                                                                            str43 = yn7.d(str36);
                                                                                                            if ("text/vtt".equals(str43)) {
                                                                                                                str43 = "application/x-mp4-vtt";
                                                                                                            }
                                                                                                        } else {
                                                                                                            str43 = null;
                                                                                                        }
                                                                                                    }
                                                                                                    if ("audio/eac3".equals(str43)) {
                                                                                                    }
                                                                                                    str45 = str36;
                                                                                                    str46 = str95;
                                                                                                    if (yn7.j(str45, str46)) {
                                                                                                    }
                                                                                                    i9 = i2;
                                                                                                    int i3622222 = i9;
                                                                                                    while (true) {
                                                                                                        j21 = j17;
                                                                                                        if (i9 >= arrayList11.size()) {
                                                                                                        }
                                                                                                        i9++;
                                                                                                        arrayList11 = arrayList67;
                                                                                                        str44 = str111;
                                                                                                        j17 = j21;
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    i5 = parseInt8;
                                                                                    i6 = parseInt7;
                                                                                    str32 = str82;
                                                                                    j14 = j41;
                                                                                    str2 = str70;
                                                                                    str31 = str71;
                                                                                    str33 = str72;
                                                                                    arrayList16 = arrayList44;
                                                                                    str34 = str88;
                                                                                    i7 = i30;
                                                                                    arrayList19 = arrayList58;
                                                                                    arrayList21 = arrayList61;
                                                                                    i8 = i32;
                                                                                    str5 = str102;
                                                                                    j18 = j45;
                                                                                    str3 = str52;
                                                                                    arrayList17 = arrayList62;
                                                                                    j17 = i21;
                                                                                    arrayList7 = arrayList36;
                                                                                    str17 = str28;
                                                                                    str35 = str84;
                                                                                    str38 = str100;
                                                                                    arrayList47 = arrayList63;
                                                                                    str36 = str93;
                                                                                    str75 = str30;
                                                                                    str37 = str83;
                                                                                    str42 = str103;
                                                                                    f6 = f3;
                                                                                    String str123 = str68;
                                                                                    z2 = z;
                                                                                    j7 = j38;
                                                                                    j19 = j46;
                                                                                    str41 = str27;
                                                                                    arrayList20 = arrayList60;
                                                                                    long j54 = j37;
                                                                                    arrayList18 = arrayList15;
                                                                                    str16 = str123;
                                                                                    str40 = str89;
                                                                                    j20 = j54;
                                                                                    if (bif.b(xmlPullParser, str41)) {
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                arrayList47 = arrayList48;
                                                                                arrayList13 = arrayList57;
                                                                                str14 = str79;
                                                                                str15 = attributeValue15;
                                                                                str5 = str63;
                                                                                int i51 = i25;
                                                                                j14 = j41;
                                                                                long j55 = i21;
                                                                                str16 = str68;
                                                                                str2 = str70;
                                                                                arrayList7 = arrayList36;
                                                                                long j56 = j37;
                                                                                String str124 = str71;
                                                                                str17 = str76;
                                                                                str18 = str77;
                                                                                str3 = str52;
                                                                                z2 = z;
                                                                                j7 = j38;
                                                                                str19 = str80;
                                                                                str20 = str78;
                                                                                str21 = str69;
                                                                                String str125 = str72;
                                                                                if (bif.c(xmlPullParser, str125)) {
                                                                                    jaaVar2 = o(xmlPullParser, (iaa) jaaVar2);
                                                                                    str23 = str125;
                                                                                    i25 = i51;
                                                                                    str26 = str67;
                                                                                    arrayList14 = arrayList39;
                                                                                    str24 = str87;
                                                                                    j15 = j56;
                                                                                    j10 = j55;
                                                                                    str22 = str124;
                                                                                } else {
                                                                                    str22 = str124;
                                                                                    if (bif.c(xmlPullParser, str22)) {
                                                                                        long d5 = d(xmlPullParser, j40);
                                                                                        str23 = str125;
                                                                                        i4 = i51;
                                                                                        jaaVar2 = p(xmlPullParser, (faa) jaaVar2, j56, j55, j14, d5, j7);
                                                                                        j10 = j55;
                                                                                        j15 = j56;
                                                                                        j40 = d5;
                                                                                        j7 = j7;
                                                                                    } else {
                                                                                        str23 = str125;
                                                                                        i4 = i51;
                                                                                        long j57 = j40;
                                                                                        j15 = j56;
                                                                                        j10 = j55;
                                                                                        j7 = j7;
                                                                                        if (bif.c(xmlPullParser, str16)) {
                                                                                            long d6 = d(xmlPullParser, j57);
                                                                                            jaaVar2 = q(xmlPullParser, (gaa) jaaVar2, arrayList13, j15, j10, j14, d6, j7);
                                                                                            j40 = d6;
                                                                                        } else {
                                                                                            if (bif.c(xmlPullParser, "InbandEventStream")) {
                                                                                                arrayList14 = arrayList39;
                                                                                                arrayList14.add(h(xmlPullParser, "InbandEventStream"));
                                                                                                j16 = j57;
                                                                                                str24 = str87;
                                                                                            } else {
                                                                                                arrayList14 = arrayList39;
                                                                                                j16 = j57;
                                                                                                if (bif.c(xmlPullParser, "Label")) {
                                                                                                    str24 = str87;
                                                                                                    String attributeValue33 = xmlPullParser.getAttributeValue(null, str24);
                                                                                                    String str126 = "";
                                                                                                    while (true) {
                                                                                                        xmlPullParser.next();
                                                                                                        String str127 = str126;
                                                                                                        if (xmlPullParser.getEventType() == 4) {
                                                                                                            str25 = xmlPullParser.getText();
                                                                                                        } else {
                                                                                                            b(xmlPullParser);
                                                                                                            str25 = str127;
                                                                                                        }
                                                                                                        if (bif.b(xmlPullParser, "Label")) {
                                                                                                            arrayList37.add(new z56(attributeValue33, str25));
                                                                                                        } else {
                                                                                                            str126 = str25;
                                                                                                        }
                                                                                                    }
                                                                                                } else {
                                                                                                    str24 = str87;
                                                                                                    if (xmlPullParser.getEventType() == 2) {
                                                                                                        b(xmlPullParser);
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            str26 = str67;
                                                                                            j40 = j16;
                                                                                            i25 = i4;
                                                                                        }
                                                                                    }
                                                                                    str26 = str67;
                                                                                    arrayList14 = arrayList39;
                                                                                    str24 = str87;
                                                                                    i25 = i4;
                                                                                }
                                                                            }
                                                                            if (bif.b(xmlPullParser, str26)) {
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            str14 = str79;
                                                            str15 = attributeValue15;
                                                            str5 = str63;
                                                            i4 = i25;
                                                            j14 = j41;
                                                            arrayList10 = arrayList38;
                                                            arrayList12 = arrayList40;
                                                            j10 = i21;
                                                            str2 = str70;
                                                            arrayList7 = arrayList36;
                                                            str22 = str71;
                                                            str23 = str72;
                                                            arrayList14 = arrayList39;
                                                            str17 = str76;
                                                            str18 = str77;
                                                            arrayList13 = arrayList46;
                                                            arrayList11 = arrayList41;
                                                            str3 = str52;
                                                            str24 = str53;
                                                            str16 = str68;
                                                            str19 = str80;
                                                            str20 = str78;
                                                            str21 = str69;
                                                            z2 = z;
                                                            j15 = j37;
                                                            j7 = j38;
                                                            j16 = j40;
                                                            str26 = str67;
                                                            j40 = j16;
                                                            i25 = i4;
                                                            if (bif.b(xmlPullParser, str26)) {
                                                            }
                                                        }
                                                    }
                                                    str14 = str79;
                                                    str15 = attributeValue15;
                                                    str5 = str63;
                                                    j14 = j41;
                                                    arrayList10 = arrayList38;
                                                    arrayList12 = arrayList40;
                                                    j10 = i21;
                                                    str26 = str67;
                                                    str2 = str70;
                                                    arrayList7 = arrayList36;
                                                    str22 = str71;
                                                    str23 = str72;
                                                    arrayList14 = arrayList39;
                                                    str17 = str76;
                                                    str18 = str77;
                                                    arrayList13 = arrayList46;
                                                    arrayList11 = arrayList41;
                                                    str3 = str52;
                                                    str24 = str53;
                                                    str16 = str68;
                                                    str19 = str80;
                                                }
                                                str20 = str78;
                                                str21 = str69;
                                                z2 = z;
                                                j15 = j37;
                                                j7 = j38;
                                                if (bif.b(xmlPullParser, str26)) {
                                                }
                                            }
                                        } else {
                                            j8 = j34;
                                            arrayList3 = arrayList31;
                                            str2 = str62;
                                            String str128 = str63;
                                            long j58 = j30;
                                            str3 = str52;
                                            str4 = str53;
                                            long j59 = i21;
                                            ArrayList arrayList72 = arrayList6;
                                            arrayList7 = arrayList30;
                                            z2 = z;
                                            j7 = j;
                                            if (bif.c(xmlPullParser, "EventStream")) {
                                                String str129 = str66;
                                                String attributeValue34 = xmlPullParser.getAttributeValue(null, str129);
                                                String str130 = attributeValue34 == null ? "" : attributeValue34;
                                                String str131 = str64;
                                                String attributeValue35 = xmlPullParser.getAttributeValue(null, str131);
                                                String str132 = attributeValue35 == null ? "" : attributeValue35;
                                                String attributeValue36 = xmlPullParser.getAttributeValue(null, "timescale");
                                                long parseLong5 = attributeValue36 == null ? 1L : Long.parseLong(attributeValue36);
                                                String attributeValue37 = xmlPullParser.getAttributeValue(null, "presentationTimeOffset");
                                                long parseLong6 = attributeValue37 == null ? 0L : Long.parseLong(attributeValue37);
                                                ArrayList arrayList73 = new ArrayList();
                                                ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream(512);
                                                while (true) {
                                                    xmlPullParser.next();
                                                    if (bif.c(xmlPullParser, "Event")) {
                                                        str13 = str128;
                                                        String attributeValue38 = xmlPullParser.getAttributeValue(null, str13);
                                                        long parseLong7 = attributeValue38 == null ? 0L : Long.parseLong(attributeValue38);
                                                        str10 = str65;
                                                        String attributeValue39 = xmlPullParser.getAttributeValue(null, str10);
                                                        long parseLong8 = attributeValue39 == null ? -9223372036854775807L : Long.parseLong(attributeValue39);
                                                        String attributeValue40 = xmlPullParser.getAttributeValue(null, "presentationTime");
                                                        long parseLong9 = attributeValue40 == null ? 0L : Long.parseLong(attributeValue40);
                                                        String str133 = spc.a;
                                                        RoundingMode roundingMode = RoundingMode.DOWN;
                                                        long b0 = spc.b0(parseLong8, 1000L, parseLong5, roundingMode);
                                                        long b02 = spc.b0(parseLong9 - parseLong6, 1000000L, parseLong5, roundingMode);
                                                        arrayList6 = arrayList72;
                                                        j12 = parseLong5;
                                                        str8 = str129;
                                                        String attributeValue41 = xmlPullParser.getAttributeValue(null, "messageData");
                                                        if (attributeValue41 == null) {
                                                            attributeValue41 = null;
                                                        }
                                                        byteArrayOutputStream3.reset();
                                                        XmlSerializer newSerializer = Xml.newSerializer();
                                                        str9 = str131;
                                                        newSerializer.setOutput(byteArrayOutputStream3, StandardCharsets.UTF_8.name());
                                                        xmlPullParser.nextToken();
                                                        while (!bif.b(xmlPullParser, "Event")) {
                                                            switch (xmlPullParser.getEventType()) {
                                                                case 0:
                                                                    j13 = parseLong6;
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    newSerializer.startDocument(null, Boolean.FALSE);
                                                                    break;
                                                                case 1:
                                                                    j13 = parseLong6;
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    newSerializer.endDocument();
                                                                    break;
                                                                case 2:
                                                                    j13 = parseLong6;
                                                                    newSerializer.startTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                                                                    int i52 = i2;
                                                                    while (i52 < xmlPullParser.getAttributeCount()) {
                                                                        newSerializer.attribute(xmlPullParser.getAttributeNamespace(i52), xmlPullParser.getAttributeName(i52), xmlPullParser.getAttributeValue(i52));
                                                                        i52++;
                                                                        byteArrayOutputStream3 = byteArrayOutputStream3;
                                                                    }
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                case 3:
                                                                    j13 = parseLong6;
                                                                    newSerializer.endTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                case 4:
                                                                    newSerializer.text(xmlPullParser.getText());
                                                                    j13 = parseLong6;
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                case 5:
                                                                    newSerializer.cdsect(xmlPullParser.getText());
                                                                    j13 = parseLong6;
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                case 6:
                                                                    newSerializer.entityRef(xmlPullParser.getText());
                                                                    j13 = parseLong6;
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                case 7:
                                                                    newSerializer.ignorableWhitespace(xmlPullParser.getText());
                                                                    j13 = parseLong6;
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                case 8:
                                                                    newSerializer.processingInstruction(xmlPullParser.getText());
                                                                    j13 = parseLong6;
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                case 9:
                                                                    newSerializer.comment(xmlPullParser.getText());
                                                                    j13 = parseLong6;
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                case 10:
                                                                    newSerializer.docdecl(xmlPullParser.getText());
                                                                    j13 = parseLong6;
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                default:
                                                                    j13 = parseLong6;
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                            }
                                                            xmlPullParser.nextToken();
                                                            parseLong6 = j13;
                                                            byteArrayOutputStream3 = byteArrayOutputStream2;
                                                        }
                                                        j11 = parseLong6;
                                                        byteArrayOutputStream = byteArrayOutputStream3;
                                                        newSerializer.flush();
                                                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                                                        Long valueOf = Long.valueOf(b02);
                                                        if (attributeValue41 != null) {
                                                            byteArray = attributeValue41.getBytes(StandardCharsets.UTF_8);
                                                        }
                                                        str11 = str130;
                                                        str12 = str132;
                                                        arrayList73.add(Pair.create(valueOf, new b84(str130, str132, b0, parseLong7, byteArray)));
                                                    } else {
                                                        arrayList6 = arrayList72;
                                                        str8 = str129;
                                                        str9 = str131;
                                                        j11 = parseLong6;
                                                        str10 = str65;
                                                        str11 = str130;
                                                        str12 = str132;
                                                        j12 = parseLong5;
                                                        str13 = str128;
                                                        byteArrayOutputStream = byteArrayOutputStream3;
                                                        b(xmlPullParser);
                                                    }
                                                    if (bif.b(xmlPullParser, "EventStream")) {
                                                        long[] jArr = new long[arrayList73.size()];
                                                        b84[] b84VarArr = new b84[arrayList73.size()];
                                                        for (int i53 = i2; i53 < arrayList73.size(); i53++) {
                                                            Pair pair2 = (Pair) arrayList73.get(i53);
                                                            jArr[i53] = ((Long) pair2.first).longValue();
                                                            b84VarArr[i53] = (b84) pair2.second;
                                                        }
                                                        arrayList33.add(new e84(str11, str12, jArr, b84VarArr));
                                                        str5 = str13;
                                                        str65 = str10;
                                                        str66 = str8;
                                                        j9 = j58;
                                                        j10 = j59;
                                                        j6 = -9223372036854775807L;
                                                        str6 = str9;
                                                    } else {
                                                        str131 = str9;
                                                        str130 = str11;
                                                        str132 = str12;
                                                        str128 = str13;
                                                        str65 = str10;
                                                        str129 = str8;
                                                        arrayList72 = arrayList6;
                                                        parseLong6 = j11;
                                                        byteArrayOutputStream3 = byteArrayOutputStream;
                                                        parseLong5 = j12;
                                                    }
                                                }
                                            } else {
                                                arrayList6 = arrayList72;
                                                String str134 = str66;
                                                ArrayList arrayList74 = arrayList33;
                                                if (bif.c(xmlPullParser, "SegmentBase")) {
                                                    jaaVar = o(xmlPullParser, null);
                                                    arrayList33 = arrayList74;
                                                    str5 = str128;
                                                    str66 = str134;
                                                    j34 = j8;
                                                    j9 = j58;
                                                    j10 = j59;
                                                    str7 = str2;
                                                    j6 = -9223372036854775807L;
                                                    str6 = str64;
                                                } else if (bif.c(xmlPullParser, "SegmentList")) {
                                                    j6 = -9223372036854775807L;
                                                    long d7 = d(xmlPullParser, -9223372036854775807L);
                                                    arrayList33 = arrayList74;
                                                    str5 = str128;
                                                    str66 = str134;
                                                    str6 = str64;
                                                    jaaVar = p(xmlPullParser, null, j58, j59, j8, d7, j7);
                                                    j7 = j7;
                                                    j10 = j59;
                                                    j9 = j58;
                                                    j33 = d7;
                                                } else {
                                                    arrayList33 = arrayList74;
                                                    str5 = str128;
                                                    str66 = str134;
                                                    j9 = j58;
                                                    j10 = j59;
                                                    j6 = -9223372036854775807L;
                                                    str6 = str64;
                                                    if (bif.c(xmlPullParser, str68)) {
                                                        long d8 = d(xmlPullParser, -9223372036854775807L);
                                                        jv5 jv5Var = lv5.b;
                                                        jaaVar = q(xmlPullParser, null, gk9.e, j9, j10, j8, d8, j7);
                                                        j33 = d8;
                                                    } else if (bif.c(xmlPullParser, "AssetIdentifier")) {
                                                        h(xmlPullParser, "AssetIdentifier");
                                                    } else {
                                                        b(xmlPullParser);
                                                    }
                                                }
                                            }
                                        }
                                        j34 = j8;
                                        str7 = str2;
                                    }
                                    if (bif.b(xmlPullParser, str7)) {
                                        Pair create = Pair.create(new ch8(attributeValue12, i20, arrayList6, arrayList33), Long.valueOf(j10));
                                        ch8 ch8Var = (ch8) create.first;
                                        if (ch8Var.b != j6) {
                                            long longValue = ((Long) create.second).longValue();
                                            long j60 = longValue == j6 ? j6 : longValue + ch8Var.b;
                                            arrayList4 = arrayList27;
                                            arrayList4.add(ch8Var);
                                            j26 = j60;
                                        } else {
                                            if (!equals) {
                                                throw p88.b("Unable to determine start of period " + arrayList27.size(), null);
                                            }
                                            arrayList4 = arrayList27;
                                            i19 = i3;
                                            j26 = j31;
                                        }
                                        v69Var = v69Var2;
                                        oh3Var = oh3Var2;
                                        j24 = j4;
                                    } else {
                                        str62 = str7;
                                        j30 = j9;
                                        j = j7;
                                        str64 = str6;
                                        arrayList34 = arrayList5;
                                        arrayList32 = arrayList6;
                                        z = z2;
                                        arrayList31 = arrayList3;
                                        str52 = str3;
                                        str53 = str4;
                                        long j61 = j10;
                                        arrayList30 = arrayList7;
                                        i21 = j61;
                                        str63 = str5;
                                    }
                                }
                            } else {
                                arrayList3 = arrayList29;
                                j5 = j26;
                                z2 = z;
                                j6 = j25;
                                arrayList4 = arrayList27;
                                j7 = j;
                                b(xmlPullParser);
                            }
                        }
                        v69Var = v69Var2;
                        oh3Var = oh3Var2;
                        j24 = j4;
                        j26 = j5;
                        if (!bif.b(xmlPullParser, "MPD")) {
                            if (i16 == j6) {
                                if (j26 != j6) {
                                    i16 = j26;
                                } else if (!equals) {
                                    throw p88.b("Unable to determine duration of static manifest.", null);
                                }
                            }
                            if (arrayList4.isEmpty()) {
                                throw p88.b("No periods found.", null);
                            }
                            return new p83(W, i16, i17, equals, j2, j7, j3, W2, v69Var, oh3Var, i07Var, arrayList4, arrayList);
                        }
                        arrayList27 = arrayList4;
                        j = j7;
                        v69Var2 = v69Var;
                        oh3Var2 = oh3Var;
                        i = i3;
                        arrayList28 = arrayList2;
                        arrayList26 = arrayList;
                        uri2 = str;
                        z = z2;
                        a = arrayList3;
                        j25 = j6;
                        i14 = i2;
                        str51 = null;
                    }
                    j24 = j4;
                }
            }
            j7 = j;
            if (!bif.b(xmlPullParser, "MPD")) {
            }
        }
    }

    public static od9 l(XmlPullParser xmlPullParser, String str, String str2) {
        long j;
        long j2;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        String attributeValue2 = xmlPullParser.getAttributeValue(null, str2);
        if (attributeValue2 != null) {
            String[] split = attributeValue2.split("-");
            j = Long.parseLong(split[0]);
            if (split.length == 2) {
                j2 = (Long.parseLong(split[1]) - j) + 1;
                return new od9(j, j2, attributeValue);
            }
        } else {
            j = 0;
        }
        j2 = -1;
        return new od9(j, j2, attributeValue);
    }

    public static int m(String str) {
        if (str != null) {
            switch (str) {
                case "subtitle":
                case "forced_subtitle":
                case "forced-subtitle":
                    return 128;
                case "description":
                    return 512;
                case "enhanced-audio-intelligibility":
                    return 2048;
                case "alternate":
                    return 2;
                case "dub":
                    return 16;
                case "main":
                    return 1;
                case "sign":
                    return 256;
                case "caption":
                    return 64;
                case "commentary":
                    return 8;
                case "emergency":
                    return 32;
                case "supplementary":
                    return 4;
            }
        }
        return 0;
    }

    public static int n(ArrayList arrayList) {
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (b6e.a("http://dashif.org/guidelines/trickmode", ((lh3) arrayList.get(i2)).a)) {
                i = TLObject.FLAG_14;
            }
        }
        return i;
    }

    public static iaa o(XmlPullParser xmlPullParser, iaa iaaVar) {
        long j;
        long j2 = iaaVar != null ? iaaVar.b : 1L;
        String attributeValue = xmlPullParser.getAttributeValue(null, "timescale");
        if (attributeValue != null) {
            j2 = Long.parseLong(attributeValue);
        }
        long j3 = j2;
        long j4 = 0;
        long j5 = iaaVar != null ? iaaVar.c : 0L;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "presentationTimeOffset");
        if (attributeValue2 != null) {
            j5 = Long.parseLong(attributeValue2);
        }
        long j6 = j5;
        if (iaaVar != null) {
            j = iaaVar.d;
            j4 = iaaVar.e;
        } else {
            j = 0;
        }
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "indexRange");
        if (attributeValue3 != null) {
            String[] split = attributeValue3.split("-");
            j = Long.parseLong(split[0]);
            j4 = (Long.parseLong(split[1]) - j) + 1;
        }
        long j7 = j4;
        long j8 = j;
        od9 od9Var = iaaVar != null ? iaaVar.a : null;
        while (true) {
            xmlPullParser.next();
            if (bif.c(xmlPullParser, "Initialization")) {
                od9Var = l(xmlPullParser, "sourceURL", "range");
            } else {
                b(xmlPullParser);
            }
            od9 od9Var2 = od9Var;
            if (bif.b(xmlPullParser, "SegmentBase")) {
                return new iaa(od9Var2, j3, j6, j8, j7);
            }
            od9Var = od9Var2;
        }
    }

    public static faa p(XmlPullParser xmlPullParser, faa faaVar, long j, long j2, long j3, long j4, long j5) {
        long j6 = faaVar != null ? faaVar.b : 1L;
        ArrayList arrayList = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "timescale");
        if (attributeValue != null) {
            j6 = Long.parseLong(attributeValue);
        }
        long j7 = j6;
        long j8 = faaVar != null ? faaVar.c : 0L;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "presentationTimeOffset");
        if (attributeValue2 != null) {
            j8 = Long.parseLong(attributeValue2);
        }
        long j9 = j8;
        long j10 = faaVar != null ? faaVar.e : -9223372036854775807L;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "duration");
        if (attributeValue3 != null) {
            j10 = Long.parseLong(attributeValue3);
        }
        long j11 = j10;
        long j12 = faaVar != null ? faaVar.d : 1L;
        String attributeValue4 = xmlPullParser.getAttributeValue(null, "startNumber");
        if (attributeValue4 != null) {
            j12 = Long.parseLong(attributeValue4);
        }
        long j13 = j12;
        long j14 = j4 == -9223372036854775807L ? j3 : j4;
        long j15 = j14 == Long.MAX_VALUE ? -9223372036854775807L : j14;
        od9 od9Var = null;
        ArrayList arrayList2 = null;
        do {
            xmlPullParser.next();
            if (bif.c(xmlPullParser, "Initialization")) {
                od9Var = l(xmlPullParser, "sourceURL", "range");
            } else if (bif.c(xmlPullParser, "SegmentTimeline")) {
                arrayList2 = r(xmlPullParser, j7, j2);
            } else if (bif.c(xmlPullParser, "SegmentURL")) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(l(xmlPullParser, "media", "mediaRange"));
            } else {
                b(xmlPullParser);
            }
        } while (!bif.b(xmlPullParser, "SegmentList"));
        if (faaVar != null) {
            if (od9Var == null) {
                od9Var = faaVar.a;
            }
            if (arrayList2 == null) {
                arrayList2 = faaVar.f;
            }
            if (arrayList == null) {
                arrayList = faaVar.j;
            }
        }
        return new faa(od9Var, j7, j9, j13, j11, arrayList2, j15, arrayList, spc.T(j5), spc.T(j));
    }

    public static gaa q(XmlPullParser xmlPullParser, gaa gaaVar, List list, long j, long j2, long j3, long j4, long j5) {
        long j6;
        long j7 = gaaVar != null ? gaaVar.b : 1L;
        od9 od9Var = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "timescale");
        if (attributeValue != null) {
            j7 = Long.parseLong(attributeValue);
        }
        long j8 = j7;
        long j9 = gaaVar != null ? gaaVar.c : 0L;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "presentationTimeOffset");
        if (attributeValue2 != null) {
            j9 = Long.parseLong(attributeValue2);
        }
        long j10 = j9;
        long j11 = gaaVar != null ? gaaVar.e : -9223372036854775807L;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "duration");
        if (attributeValue3 != null) {
            j11 = Long.parseLong(attributeValue3);
        }
        long j12 = j11;
        long j13 = gaaVar != null ? gaaVar.d : 1L;
        String attributeValue4 = xmlPullParser.getAttributeValue(null, "startNumber");
        if (attributeValue4 != null) {
            j13 = Long.parseLong(attributeValue4);
        }
        long j14 = j13;
        int i = 0;
        while (true) {
            if (i >= list.size()) {
                j6 = -1;
                break;
            }
            lh3 lh3Var = (lh3) list.get(i);
            if (b6e.a("http://dashif.org/guidelines/last-segment-number", lh3Var.a)) {
                j6 = Long.parseLong(lh3Var.b);
                break;
            }
            i++;
        }
        long j15 = j6;
        long j16 = j4 == -9223372036854775807L ? j3 : j4;
        long j17 = j16 == Long.MAX_VALUE ? -9223372036854775807L : j16;
        on9 t = t(xmlPullParser, "media", gaaVar != null ? gaaVar.k : null);
        on9 t2 = t(xmlPullParser, "initialization", gaaVar != null ? gaaVar.j : null);
        ArrayList arrayList = null;
        do {
            xmlPullParser.next();
            if (bif.c(xmlPullParser, "Initialization")) {
                od9Var = l(xmlPullParser, "sourceURL", "range");
            } else if (bif.c(xmlPullParser, "SegmentTimeline")) {
                arrayList = r(xmlPullParser, j8, j2);
            } else {
                b(xmlPullParser);
            }
        } while (!bif.b(xmlPullParser, "SegmentTemplate"));
        if (gaaVar != null) {
            if (od9Var == null) {
                od9Var = gaaVar.a;
            }
            if (arrayList == null) {
                arrayList = gaaVar.f;
            }
        }
        return new gaa(od9Var, j8, j10, j14, j15, j12, arrayList, j17, t2, t, spc.T(j5), spc.T(j));
    }

    public static ArrayList r(XmlPullParser xmlPullParser, long j, long j2) {
        long j3;
        ArrayList arrayList = new ArrayList();
        long j4 = 0;
        long j5 = -9223372036854775807L;
        boolean z = false;
        int i = 0;
        do {
            xmlPullParser.next();
            if (bif.c(xmlPullParser, "S")) {
                String attributeValue = xmlPullParser.getAttributeValue(null, "t");
                long parseLong = attributeValue == null ? -9223372036854775807L : Long.parseLong(attributeValue);
                if (z) {
                    int i2 = i;
                    j3 = parseLong;
                    j4 = a(arrayList, j4, j5, i2, j3);
                } else {
                    j3 = parseLong;
                }
                if (j3 != -9223372036854775807L) {
                    j4 = j3;
                }
                String attributeValue2 = xmlPullParser.getAttributeValue(null, "d");
                j5 = attributeValue2 == null ? -9223372036854775807L : Long.parseLong(attributeValue2);
                String attributeValue3 = xmlPullParser.getAttributeValue(null, "r");
                i = attributeValue3 == null ? 0 : Integer.parseInt(attributeValue3);
                z = true;
            } else {
                b(xmlPullParser);
            }
        } while (!bif.b(xmlPullParser, "SegmentTimeline"));
        if (z) {
            String str = spc.a;
            a(arrayList, j4, j5, i, spc.b0(j2, j, 1000L, RoundingMode.DOWN));
        }
        return arrayList;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x011d, code lost:
    
        switch(r7) {
            case 0: goto L46;
            case 1: goto L45;
            case 2: goto L44;
            default: goto L59;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x012a, code lost:
    
        r14.add(3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0143, code lost:
    
        r1.set(r14.size() - 1, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0133, code lost:
    
        r14.add(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x013c, code lost:
    
        r14.add(2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0120, code lost:
    
        vi6.i("Invalid template: ".concat(r12));
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0129, code lost:
    
        return null;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static on9 t(XmlPullParser xmlPullParser, String str, on9 on9Var) {
        String str2;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue == null) {
            return on9Var;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        arrayList.add("");
        int i = 0;
        while (i < attributeValue.length()) {
            int indexOf = attributeValue.indexOf("$", i);
            char c2 = 65535;
            if (indexOf == -1) {
                arrayList.set(arrayList2.size(), ((String) arrayList.get(arrayList2.size())) + attributeValue.substring(i));
                i = attributeValue.length();
            } else if (indexOf != i) {
                arrayList.set(arrayList2.size(), ((String) arrayList.get(arrayList2.size())) + attributeValue.substring(i, indexOf));
                i = indexOf;
            } else if (attributeValue.startsWith("$$", i)) {
                arrayList.set(arrayList2.size(), ((String) arrayList.get(arrayList2.size())) + "$");
                i += 2;
            } else {
                arrayList3.add("");
                int i2 = i + 1;
                int indexOf2 = attributeValue.indexOf("$", i2);
                String substring = attributeValue.substring(i2, indexOf2);
                if (!substring.equals("RepresentationID")) {
                    int indexOf3 = substring.indexOf("%0");
                    if (indexOf3 != -1) {
                        str2 = substring.substring(indexOf3);
                        if (!str2.endsWith("d") && !str2.endsWith("x") && !str2.endsWith("X")) {
                            str2 = str2.concat("d");
                        }
                        substring = substring.substring(0, indexOf3);
                    } else {
                        str2 = "%01d";
                    }
                    switch (substring.hashCode()) {
                        case -1950496919:
                            if (substring.equals("Number")) {
                                c2 = 0;
                                break;
                            }
                            break;
                        case 2606829:
                            if (substring.equals("Time")) {
                                c2 = 1;
                                break;
                            }
                            break;
                        case 38199441:
                            if (substring.equals("Bandwidth")) {
                                c2 = 2;
                                break;
                            }
                            break;
                    }
                } else {
                    arrayList2.add(1);
                }
                arrayList.add("");
                i = indexOf2 + 1;
            }
        }
        return new on9(arrayList, arrayList2, arrayList3, (byte) 16);
    }

    @Override // q88
    public final Object s(Uri uri, ba3 ba3Var) {
        try {
            XmlPullParser newPullParser = this.a.newPullParser();
            newPullParser.setInput(ba3Var, null);
            if (newPullParser.next() == 2 && "MPD".equals(newPullParser.getName())) {
                return k(newPullParser, uri);
            }
            throw p88.b("inputStream does not contain a valid media presentation description", null);
        } catch (XmlPullParserException e2) {
            if (e2.getDetail() instanceof IOException) {
                throw ((IOException) e2.getDetail());
            }
            throw p88.b(null, e2);
        }
    }
}
