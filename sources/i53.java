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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class i53 extends DefaultHandler implements v18 {
    public static final Pattern b = Pattern.compile("(\\d+)(?:/(\\d+))?");
    public static final Pattern c = Pattern.compile("CC([1-4])=.*");
    public static final Pattern d = Pattern.compile("([1-9]|[1-5][0-9]|6[0-3])=.*");
    public static final int[] e = {2, 1, 2, 2, 2, 2, 1, 2, 2, 1, 1, 1, 1, 2, 1, 1, 2, 2, 2};
    public static final int[] f = {-1, 1, 2, 3, 4, 5, 6, 8, 2, 3, 4, 7, 8, 24, 8, 12, 10, 12, 14, 12, 14};
    public final XmlPullParserFactory a;

    public i53() {
        try {
            this.a = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e2) {
            o7f.g("Couldn't create XmlPullParserFactory instance", e2);
            throw null;
        }
    }

    public static long a(ArrayList arrayList, long j, long j2, int i, long j3) {
        int i2;
        if (i >= 0) {
            i2 = i + 1;
        } else {
            String str = ojf.a;
            i2 = (int) ((((j3 - j) + j2) - 1) / j2);
        }
        for (int i3 = 0; i3 < i2; i3++) {
            arrayList.add(new dz9(j, j2));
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
    /* JADX WARN: Code restructure failed: missing block: B:15:0x018b, code lost:
    
        r10 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00bb, code lost:
    
        if (r13.equals("fa01") == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0176, code lost:
    
        if (r13 == 0) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0189, code lost:
    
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
                        String[] j0 = ojf.j0(str);
                        if (j0.length != 0) {
                            List l0 = u38.O('.').l0(k1h.c(j0[0].trim()));
                            if (l0.size() == 4 && ((String) l0.get(0)).equals("ac-4")) {
                                String str2 = (String) l0.get(3);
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
                    String c4 = k1h.c(attributeValue5);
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
        } while (!ggi.b(xmlPullParser, "AudioChannelConfiguration"));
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
        } while (!ggi.b(xmlPullParser, "BaseURL"));
        if (str != null && yei.a(str)[0] != -1) {
            if (attributeValue3 == null) {
                attributeValue3 = str;
            }
            return z2i.a(new pi0(parseInt, parseInt2, str, attributeValue3));
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            pi0 pi0Var = (pi0) arrayList.get(i);
            String c2 = yei.c(pi0Var.a, str);
            String str2 = attributeValue3 == null ? c2 : attributeValue3;
            if (z) {
                parseInt = pi0Var.c;
                parseInt2 = pi0Var.d;
                str2 = pi0Var.b;
            }
            arrayList2.add(new pi0(parseInt, parseInt2, c2, str2));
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
            String c3 = k1h.c(attributeValue);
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
                    r7 = q61.d;
                    str = null;
                    str2 = null;
                    str3 = str2;
                    r8 = str2;
                    break;
                case 1:
                    r7 = q61.f;
                    str = null;
                    str2 = null;
                    str3 = str2;
                    r8 = str2;
                    break;
                case 2:
                    r7 = q61.e;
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
                        r7 = q61.c;
                        str3 = null;
                        r8 = o7i.a(r7, uuidArr, null);
                        break;
                    } else {
                        dog.g("MpdParser", "Ignoring <ContentProtection> with schemeIdUri=\"urn:mpeg:dash:mp4protection:2011\" (ClearKey) due to missing required default_KID attribute.");
                        r7 = null;
                        str2 = r7;
                        str3 = str2;
                        r8 = str2;
                        break;
                    }
            }
            do {
                xmlPullParser.next();
                if ((!ggi.c(xmlPullParser, "clearkey:Laurl") || ggi.c(xmlPullParser, "dashif:Laurl")) && xmlPullParser.next() == 4) {
                    str3 = xmlPullParser.getText();
                    r8 = r8;
                } else if (ggi.c(xmlPullParser, "ms:laurl")) {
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
                            iz8 b2 = o7i.b(decode);
                            UUID uuid = b2 == null ? null : (UUID) b2.c;
                            if (uuid == null) {
                                dog.g("MpdParser", "Skipping malformed cenc:pssh data");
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
                        ?? r10 = q61.f;
                        if (r10.equals(r7) && ggi.c(xmlPullParser, "mspr:pro") && xmlPullParser.next() == 4) {
                            r8 = o7i.a(r10, null, Base64.decode(xmlPullParser.getText(), 0));
                        }
                    }
                    b(xmlPullParser);
                    r8 = r8;
                }
            } while (!ggi.b(xmlPullParser, "ContentProtection"));
            return Pair.create(str, r7 != null ? new wr3(r7, str3, "video/mp4", r8) : null);
        }
        str = null;
        r7 = null;
        str2 = r7;
        str3 = str2;
        r8 = str2;
        do {
            xmlPullParser.next();
            if (ggi.c(xmlPullParser, "clearkey:Laurl")) {
            }
            str3 = xmlPullParser.getText();
            r8 = r8;
        } while (!ggi.b(xmlPullParser, "ContentProtection"));
        return Pair.create(str, r7 != null ? new wr3(r7, str3, "video/mp4", r8) : null);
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

    public static kf3 h(XmlPullParser xmlPullParser, String str) {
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
        } while (!ggi.b(xmlPullParser, str));
        return new kf3(attributeValue, attributeValue2, str2);
    }

    public static long i(XmlPullParser xmlPullParser, String str, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue == null) {
            return j;
        }
        Matcher matcher = ojf.e.matcher(attributeValue);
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

    public static float k(XmlPullParser xmlPullParser, float f2) {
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
    /* JADX WARN: Removed duplicated region for block: B:192:0x0fca A[LOOP:5: B:184:0x0455->B:192:0x0fca, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0e40 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0cd9 A[LOOP:11: B:354:0x0717->B:362:0x0cd9, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0901 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:377:0x097c  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x09c4  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x09d4  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x09f7  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x139c A[LOOP:1: B:31:0x00cc->B:39:0x139c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x136b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0a2b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:570:0x09e9  */
    /* JADX WARN: Removed duplicated region for block: B:582:0x09cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static g53 l(XmlPullParser xmlPullParser, Uri uri) {
        boolean z;
        boolean z2;
        long j;
        long j2;
        long j3;
        int i;
        ArrayList arrayList;
        String str;
        ArrayList arrayList2;
        ArrayList arrayList3;
        long j4;
        boolean z3;
        long j5;
        ArrayList arrayList4;
        boolean z4;
        long j6;
        ArrayList arrayList5;
        ArrayList arrayList6;
        long j7;
        String str2;
        String str3;
        String str4;
        ArrayList arrayList7;
        String str5;
        long j8;
        String str6;
        long j9;
        String str7;
        ArrayList arrayList8;
        String str8;
        String str9;
        String str10;
        long j10;
        String str11;
        long j11;
        ByteArrayOutputStream byteArrayOutputStream;
        String str12;
        long j12;
        ByteArrayOutputStream byteArrayOutputStream2;
        ArrayList arrayList9;
        ArrayList arrayList10;
        ArrayList arrayList11;
        ArrayList arrayList12;
        ArrayList arrayList13;
        ArrayList arrayList14;
        String str13;
        String str14;
        long j13;
        String str15;
        float f2;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        String str22;
        int i2;
        long j14;
        ArrayList arrayList15;
        long j15;
        String str23;
        String str24;
        String str25;
        String str26;
        ArrayList arrayList16;
        String str27;
        String str28;
        int parseInt;
        String str29;
        float f3;
        int parseInt2;
        String str30;
        int i3;
        int i4;
        String str31;
        String str32;
        ArrayList arrayList17;
        String str33;
        int i5;
        ArrayList arrayList18;
        long j16;
        String str34;
        String str35;
        String str36;
        long j17;
        ArrayList arrayList19;
        String str37;
        ArrayList arrayList20;
        long j18;
        String str38;
        ArrayList arrayList21;
        long j19;
        ArrayList arrayList22;
        String str39;
        String str40;
        String str41;
        int i6;
        String str42;
        String str43;
        String d2;
        ArrayList arrayList23;
        String str44;
        String str45;
        nl2 nl2Var;
        int i7;
        long j20;
        ArrayList arrayList24;
        Pair pair;
        int parseInt3;
        String str46;
        int i8;
        int i9;
        String str47;
        int i10;
        int i11;
        String str48;
        pc9 nc9Var;
        String str49;
        ArrayList arrayList25;
        mx8 mx8Var;
        r24 r24Var;
        ArrayList arrayList26;
        long j21;
        long j22;
        int i12 = 0;
        String[] strArr = new String[0];
        String str50 = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "profiles");
        if (attributeValue != null) {
            strArr = attributeValue.split(",");
        }
        int length = strArr.length;
        int i13 = 0;
        while (true) {
            z = true;
            if (i13 >= length) {
                z2 = false;
                break;
            }
            if (strArr[i13].startsWith("urn:dvb:dash:profile:dvb-dash:")) {
                z2 = true;
                break;
            }
            i13++;
        }
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "availabilityStartTime");
        long a0 = attributeValue2 == null ? -9223372036854775807L : ojf.a0(attributeValue2);
        long i14 = i(xmlPullParser, "mediaPresentationDuration", -9223372036854775807L);
        long i15 = i(xmlPullParser, "minBufferTime", -9223372036854775807L);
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
        long a02 = attributeValue3 == null ? -9223372036854775807L : ojf.a0(attributeValue3);
        ArrayList arrayList27 = new ArrayList();
        long j23 = equals ? 0L : -9223372036854775807L;
        String uri2 = uri.toString();
        ArrayList a = z2i.a(new pi0(z2 ? 1 : TLObject.FLAG_31, 1, uri2, uri2));
        ArrayList arrayList28 = new ArrayList();
        ArrayList arrayList29 = new ArrayList();
        long j24 = -9223372036854775807L;
        long j25 = equals ? -9223372036854775807L : 0L;
        boolean z5 = false;
        boolean z6 = false;
        mx8 mx8Var2 = null;
        r24 r24Var2 = null;
        iu6 iu6Var = null;
        while (true) {
            xmlPullParser.next();
            String str51 = "BaseURL";
            if (ggi.c(xmlPullParser, "BaseURL")) {
                if (!z5) {
                    j23 = d(xmlPullParser, j23);
                    z5 = z;
                }
                arrayList29.addAll(e(xmlPullParser, a, z2));
                arrayList = arrayList27;
                str = uri2;
                arrayList3 = a;
                arrayList2 = arrayList29;
                z3 = z2;
                i = i12;
                z4 = z;
                j5 = j24;
                arrayList4 = arrayList28;
                mx8Var = mx8Var2;
                r24Var = r24Var2;
            } else {
                i = i12;
                String str52 = "lang";
                if (ggi.c(xmlPullParser, "ProgramInformation")) {
                    String attributeValue4 = xmlPullParser.getAttributeValue(str50, "moreInformationURL");
                    String str53 = attributeValue4 == null ? str50 : attributeValue4;
                    String attributeValue5 = xmlPullParser.getAttributeValue(str50, "lang");
                    String str54 = attributeValue5 == null ? str50 : attributeValue5;
                    String str55 = str50;
                    String str56 = str55;
                    String str57 = str56;
                    while (true) {
                        xmlPullParser.next();
                        if (ggi.c(xmlPullParser, "Title")) {
                            str55 = xmlPullParser.nextText();
                        } else if (ggi.c(xmlPullParser, "Source")) {
                            str56 = xmlPullParser.nextText();
                        } else if (ggi.c(xmlPullParser, "Copyright")) {
                            str57 = xmlPullParser.nextText();
                        } else {
                            b(xmlPullParser);
                        }
                        String str58 = str55;
                        String str59 = str56;
                        String str60 = str57;
                        if (ggi.b(xmlPullParser, "ProgramInformation")) {
                            mx8 mx8Var3 = new mx8(str58, str59, str60, str53, str54);
                            arrayList = arrayList27;
                            str = uri2;
                            arrayList3 = a;
                            arrayList2 = arrayList29;
                            z3 = z2;
                            j5 = j24;
                            arrayList4 = arrayList28;
                            r24Var = r24Var2;
                            mx8Var = mx8Var3;
                        } else {
                            str55 = str58;
                            str56 = str59;
                            str57 = str60;
                        }
                    }
                } else {
                    long j26 = j23;
                    if (ggi.c(xmlPullParser, "UTCTiming")) {
                        arrayList = arrayList27;
                        str = uri2;
                        arrayList3 = a;
                        arrayList2 = arrayList29;
                        z3 = z2;
                        z4 = true;
                        arrayList4 = arrayList28;
                        j23 = j26;
                        j6 = j;
                        r24Var = new r24(xmlPullParser.getAttributeValue(null, "schemeIdUri"), xmlPullParser.getAttributeValue(null, "value"), (byte) 1);
                        j5 = j24;
                        mx8Var = mx8Var2;
                    } else {
                        if (ggi.c(xmlPullParser, "Location")) {
                            String attributeValue6 = xmlPullParser.getAttributeValue(null, "serviceLocation");
                            Uri parse = Uri.parse(yei.c(uri2, xmlPullParser.nextText()));
                            arrayList27.add(attributeValue6 != null ? new ud6(parse, attributeValue6) : new ud6(parse));
                            arrayList = arrayList27;
                            j4 = j25;
                            str = uri2;
                            arrayList3 = a;
                            arrayList2 = arrayList29;
                            z3 = z2;
                            j5 = j24;
                            arrayList4 = arrayList28;
                            z4 = true;
                            j6 = j;
                        } else if (ggi.c(xmlPullParser, "ServiceDescription")) {
                            long j27 = j24;
                            long j28 = j27;
                            long j29 = j28;
                            float f4 = -3.4028235E38f;
                            float f5 = -3.4028235E38f;
                            while (true) {
                                xmlPullParser.next();
                                arrayList = arrayList27;
                                if (ggi.c(xmlPullParser, "Latency")) {
                                    String attributeValue7 = xmlPullParser.getAttributeValue(null, "target");
                                    long parseLong = attributeValue7 == null ? j24 : Long.parseLong(attributeValue7);
                                    String attributeValue8 = xmlPullParser.getAttributeValue(null, "min");
                                    long parseLong2 = attributeValue8 == null ? j24 : Long.parseLong(attributeValue8);
                                    String attributeValue9 = xmlPullParser.getAttributeValue(null, "max");
                                    long parseLong3 = attributeValue9 == null ? j24 : Long.parseLong(attributeValue9);
                                    str = uri2;
                                    arrayList26 = a;
                                    j27 = parseLong;
                                    j21 = parseLong2;
                                    arrayList2 = arrayList29;
                                    j22 = parseLong3;
                                } else {
                                    str = uri2;
                                    if (ggi.c(xmlPullParser, "PlaybackRate")) {
                                        String attributeValue10 = xmlPullParser.getAttributeValue(null, "min");
                                        f4 = attributeValue10 == null ? -3.4028235E38f : Float.parseFloat(attributeValue10);
                                        String attributeValue11 = xmlPullParser.getAttributeValue(null, "max");
                                        f5 = attributeValue11 == null ? -3.4028235E38f : Float.parseFloat(attributeValue11);
                                    }
                                    arrayList26 = a;
                                    j21 = j28;
                                    arrayList2 = arrayList29;
                                    j22 = j29;
                                }
                                if (ggi.b(xmlPullParser, "ServiceDescription")) {
                                    iu6 iu6Var2 = new iu6();
                                    iu6Var2.a = j27;
                                    iu6Var2.b = j21;
                                    iu6Var2.c = j22;
                                    iu6Var2.d = f4;
                                    iu6Var2.e = f5;
                                    arrayList3 = arrayList26;
                                    iu6Var = iu6Var2;
                                    z3 = z2;
                                    j5 = j24;
                                    arrayList4 = arrayList28;
                                    mx8Var = mx8Var2;
                                    r24Var = r24Var2;
                                    j23 = j26;
                                } else {
                                    j29 = j22;
                                    arrayList29 = arrayList2;
                                    a = arrayList26;
                                    j28 = j21;
                                    arrayList27 = arrayList;
                                    uri2 = str;
                                }
                            }
                        } else {
                            arrayList = arrayList27;
                            str = uri2;
                            ArrayList arrayList30 = a;
                            arrayList2 = arrayList29;
                            String str61 = "Period";
                            if (!ggi.c(xmlPullParser, "Period") || z6) {
                                arrayList3 = arrayList30;
                                j4 = j25;
                                z3 = z2;
                                j5 = j24;
                                arrayList4 = arrayList28;
                                z4 = true;
                                j6 = j;
                                b(xmlPullParser);
                            } else {
                                ArrayList arrayList31 = !arrayList2.isEmpty() ? arrayList2 : arrayList30;
                                String str62 = "id";
                                String attributeValue12 = xmlPullParser.getAttributeValue(null, "id");
                                long i16 = i(xmlPullParser, "start", j25);
                                long j30 = a0 != j24 ? a0 + i16 : j24;
                                String str63 = "value";
                                long j31 = j25;
                                ArrayList arrayList32 = arrayList30;
                                long j32 = j24;
                                long i17 = i(xmlPullParser, "duration", j32);
                                String str64 = "duration";
                                ArrayList arrayList33 = new ArrayList();
                                String str65 = "schemeIdUri";
                                ArrayList arrayList34 = new ArrayList();
                                ArrayList arrayList35 = new ArrayList();
                                long j33 = j32;
                                int i18 = i;
                                long j34 = j26;
                                fz9 fz9Var = null;
                                while (true) {
                                    xmlPullParser.next();
                                    if (ggi.c(xmlPullParser, str51)) {
                                        if (i18 == 0) {
                                            j34 = d(xmlPullParser, j34);
                                            i18 = 1;
                                        }
                                        arrayList35.addAll(e(xmlPullParser, arrayList31, z2));
                                        arrayList3 = arrayList32;
                                        str5 = str62;
                                        str3 = str51;
                                        z3 = z2;
                                        arrayList5 = arrayList35;
                                        arrayList6 = arrayList33;
                                        str4 = str52;
                                        j34 = j34;
                                        j5 = -9223372036854775807L;
                                        z4 = true;
                                        j6 = j;
                                        long j35 = i17;
                                        str6 = str63;
                                        arrayList7 = arrayList31;
                                        j8 = j35;
                                        long j36 = j30;
                                        str7 = str61;
                                        j9 = j36;
                                    } else {
                                        arrayList5 = arrayList35;
                                        arrayList6 = arrayList33;
                                        String str66 = "AdaptationSet";
                                        String str67 = "SegmentTemplate";
                                        if (ggi.c(xmlPullParser, "AdaptationSet")) {
                                            j7 = j34;
                                            ArrayList arrayList36 = !arrayList5.isEmpty() ? arrayList5 : arrayList31;
                                            String attributeValue13 = xmlPullParser.getAttributeValue(null, str62);
                                            long parseLong4 = attributeValue13 == null ? -1L : Long.parseLong(attributeValue13);
                                            int g = g(xmlPullParser);
                                            arrayList3 = arrayList32;
                                            String str68 = "mimeType";
                                            String attributeValue14 = xmlPullParser.getAttributeValue(null, "mimeType");
                                            String str69 = str61;
                                            ArrayList arrayList37 = arrayList31;
                                            String attributeValue15 = xmlPullParser.getAttributeValue(null, "codecs");
                                            long j37 = j30;
                                            String attributeValue16 = xmlPullParser.getAttributeValue(null, "scte214:supplementalCodecs");
                                            String attributeValue17 = xmlPullParser.getAttributeValue(null, "scte214:supplementalProfiles");
                                            long j38 = j;
                                            String attributeValue18 = xmlPullParser.getAttributeValue(null, "width");
                                            int parseInt4 = attributeValue18 == null ? -1 : Integer.parseInt(attributeValue18);
                                            String attributeValue19 = xmlPullParser.getAttributeValue(null, "height");
                                            int parseInt5 = attributeValue19 == null ? -1 : Integer.parseInt(attributeValue19);
                                            float k = k(xmlPullParser, -1.0f);
                                            String str70 = "SegmentList";
                                            String str71 = "SegmentBase";
                                            String attributeValue20 = xmlPullParser.getAttributeValue(null, "audioSamplingRate");
                                            int parseInt6 = attributeValue20 == null ? -1 : Integer.parseInt(attributeValue20);
                                            String attributeValue21 = xmlPullParser.getAttributeValue(null, str52);
                                            String str72 = "audioSamplingRate";
                                            String attributeValue22 = xmlPullParser.getAttributeValue(null, "label");
                                            ArrayList arrayList38 = new ArrayList();
                                            String str73 = attributeValue22;
                                            ArrayList arrayList39 = new ArrayList();
                                            ArrayList arrayList40 = new ArrayList();
                                            ArrayList arrayList41 = new ArrayList();
                                            float f6 = k;
                                            ArrayList arrayList42 = new ArrayList();
                                            String str74 = "height";
                                            ArrayList arrayList43 = new ArrayList();
                                            String str75 = "width";
                                            ArrayList arrayList44 = new ArrayList();
                                            String str76 = "scte214:supplementalProfiles";
                                            ArrayList arrayList45 = new ArrayList();
                                            ArrayList arrayList46 = new ArrayList();
                                            String str77 = "codecs";
                                            ArrayList arrayList47 = arrayList44;
                                            ArrayList arrayList48 = arrayList43;
                                            int i19 = i;
                                            fz9 fz9Var2 = fz9Var;
                                            long j39 = j33;
                                            long j40 = j7;
                                            String str78 = attributeValue21;
                                            int i20 = -1;
                                            String str79 = "scte214:supplementalCodecs";
                                            int i21 = g;
                                            String str80 = null;
                                            while (true) {
                                                xmlPullParser.next();
                                                if (ggi.c(xmlPullParser, str51)) {
                                                    if (i19 == 0) {
                                                        j40 = d(xmlPullParser, j40);
                                                        i19 = 1;
                                                    }
                                                    arrayList46.addAll(e(xmlPullParser, arrayList36, z2));
                                                    str13 = str78;
                                                    str14 = attributeValue15;
                                                    str5 = str62;
                                                    arrayList11 = arrayList39;
                                                    arrayList13 = arrayList41;
                                                    j8 = i17;
                                                    str2 = str69;
                                                    arrayList7 = arrayList37;
                                                    str21 = str70;
                                                    str22 = str71;
                                                    f2 = f6;
                                                    str16 = str75;
                                                    str17 = str76;
                                                    arrayList14 = arrayList47;
                                                    j13 = j40;
                                                    arrayList9 = arrayList36;
                                                    arrayList12 = arrayList42;
                                                    arrayList10 = arrayList46;
                                                    str3 = str51;
                                                    str23 = str52;
                                                    str25 = str66;
                                                    str15 = str67;
                                                    str18 = str79;
                                                    arrayList15 = arrayList40;
                                                } else {
                                                    arrayList9 = arrayList36;
                                                    if (ggi.c(xmlPullParser, "ContentProtection")) {
                                                        Pair f7 = f(xmlPullParser);
                                                        arrayList10 = arrayList46;
                                                        Object obj = f7.first;
                                                        if (obj != null) {
                                                            str80 = (String) obj;
                                                        }
                                                        Object obj2 = f7.second;
                                                        if (obj2 != null) {
                                                            arrayList39.add((wr3) obj2);
                                                        }
                                                    } else {
                                                        arrayList10 = arrayList46;
                                                        if (ggi.c(xmlPullParser, "ContentComponent")) {
                                                            String attributeValue23 = xmlPullParser.getAttributeValue(null, str52);
                                                            if (str78 == null) {
                                                                str78 = attributeValue23;
                                                            } else if (attributeValue23 != null) {
                                                                d7i.q(str78.equals(attributeValue23));
                                                            }
                                                            int g2 = g(xmlPullParser);
                                                            if (i21 == -1) {
                                                                i21 = g2;
                                                            } else if (g2 != -1) {
                                                                d7i.q(i21 == g2 ? 1 : i);
                                                            }
                                                            str13 = str78;
                                                            str14 = attributeValue15;
                                                            str5 = str62;
                                                            j13 = j40;
                                                            arrayList11 = arrayList39;
                                                            arrayList13 = arrayList41;
                                                            j8 = i17;
                                                            str25 = str66;
                                                            str2 = str69;
                                                            arrayList7 = arrayList37;
                                                            str21 = str70;
                                                            str22 = str71;
                                                            arrayList15 = arrayList40;
                                                            f2 = f6;
                                                            str16 = str75;
                                                            str17 = str76;
                                                            arrayList14 = arrayList47;
                                                            arrayList12 = arrayList42;
                                                            str3 = str51;
                                                            str23 = str52;
                                                            str15 = str67;
                                                            str18 = str79;
                                                        } else {
                                                            if (ggi.c(xmlPullParser, "Role")) {
                                                                arrayList42.add(h(xmlPullParser, "Role"));
                                                            } else {
                                                                String str81 = "AudioChannelConfiguration";
                                                                if (ggi.c(xmlPullParser, "AudioChannelConfiguration")) {
                                                                    i20 = c(xmlPullParser, attributeValue15);
                                                                } else {
                                                                    String str82 = "ContentProtection";
                                                                    if (ggi.c(xmlPullParser, "Accessibility")) {
                                                                        arrayList41.add(h(xmlPullParser, "Accessibility"));
                                                                    } else if (ggi.c(xmlPullParser, "EssentialProperty")) {
                                                                        arrayList48.add(h(xmlPullParser, "EssentialProperty"));
                                                                    } else {
                                                                        ArrayList arrayList49 = arrayList48;
                                                                        String str83 = "EssentialProperty";
                                                                        arrayList11 = arrayList39;
                                                                        if (ggi.c(xmlPullParser, "SupplementalProperty")) {
                                                                            ArrayList arrayList50 = arrayList47;
                                                                            arrayList50.add(h(xmlPullParser, "SupplementalProperty"));
                                                                            arrayList48 = arrayList49;
                                                                            arrayList12 = arrayList42;
                                                                            str13 = str78;
                                                                            str14 = attributeValue15;
                                                                            str5 = str62;
                                                                            i2 = i21;
                                                                            j13 = j40;
                                                                            arrayList14 = arrayList50;
                                                                            arrayList13 = arrayList41;
                                                                            j8 = i17;
                                                                            str2 = str69;
                                                                            arrayList7 = arrayList37;
                                                                            str21 = str70;
                                                                            str22 = str71;
                                                                            arrayList15 = arrayList40;
                                                                            f2 = f6;
                                                                            str16 = str75;
                                                                            str17 = str76;
                                                                            str3 = str51;
                                                                            str23 = str52;
                                                                            str15 = str67;
                                                                            str18 = str79;
                                                                            str19 = str77;
                                                                            str20 = str68;
                                                                            z3 = z2;
                                                                            j14 = j37;
                                                                            j6 = j38;
                                                                            j15 = j39;
                                                                            str25 = str66;
                                                                            j39 = j15;
                                                                            i21 = i2;
                                                                            if (ggi.b(xmlPullParser, str25)) {
                                                                                j37 = j14;
                                                                                arrayList40 = arrayList15;
                                                                                j38 = j6;
                                                                                str71 = str22;
                                                                                j40 = j13;
                                                                                z2 = z3;
                                                                                str68 = str20;
                                                                                arrayList42 = arrayList12;
                                                                                arrayList46 = arrayList10;
                                                                                arrayList41 = arrayList13;
                                                                                arrayList47 = arrayList14;
                                                                                f6 = f2;
                                                                                str78 = str13;
                                                                                str69 = str2;
                                                                                str66 = str25;
                                                                                str67 = str15;
                                                                                str77 = str19;
                                                                                str79 = str18;
                                                                                arrayList36 = arrayList9;
                                                                                str52 = str23;
                                                                                str51 = str3;
                                                                                str76 = str17;
                                                                                str70 = str21;
                                                                                str75 = str16;
                                                                                arrayList39 = arrayList11;
                                                                                arrayList37 = arrayList7;
                                                                                i17 = j8;
                                                                                attributeValue15 = str14;
                                                                                str62 = str5;
                                                                            } else {
                                                                                ArrayList arrayList51 = new ArrayList(arrayList45.size());
                                                                                int i22 = i;
                                                                                while (i22 < arrayList45.size()) {
                                                                                    ArrayList arrayList52 = arrayList45;
                                                                                    h53 h53Var = (h53) arrayList52.get(i22);
                                                                                    vo4 a2 = h53Var.a.a();
                                                                                    if (str73 == null || !arrayList38.isEmpty()) {
                                                                                        str47 = str73;
                                                                                        i10 = i22;
                                                                                        a2.c = xp5.q(arrayList38);
                                                                                    } else {
                                                                                        str47 = str73;
                                                                                        a2.b = str47;
                                                                                        i10 = i22;
                                                                                    }
                                                                                    String str84 = h53Var.d;
                                                                                    if (str84 == null) {
                                                                                        str84 = str80;
                                                                                    }
                                                                                    long j41 = j14;
                                                                                    ArrayList arrayList53 = h53Var.e;
                                                                                    ArrayList arrayList54 = arrayList11;
                                                                                    arrayList53.addAll(arrayList54);
                                                                                    arrayList11 = arrayList54;
                                                                                    long j42 = j8;
                                                                                    if (arrayList53.isEmpty()) {
                                                                                        i11 = i21;
                                                                                        str48 = str23;
                                                                                        arrayList45 = arrayList52;
                                                                                    } else {
                                                                                        int i23 = i;
                                                                                        while (true) {
                                                                                            if (i23 < arrayList53.size()) {
                                                                                                wr3 wr3Var = (wr3) arrayList53.get(i23);
                                                                                                i11 = i21;
                                                                                                if (!q61.d.equals(wr3Var.b) || (str49 = wr3Var.c) == null) {
                                                                                                    i23++;
                                                                                                    i21 = i11;
                                                                                                } else {
                                                                                                    arrayList53.remove(i23);
                                                                                                }
                                                                                            } else {
                                                                                                i11 = i21;
                                                                                                str49 = null;
                                                                                            }
                                                                                        }
                                                                                        if (str49 != null) {
                                                                                            int i24 = i;
                                                                                            while (i24 < arrayList53.size()) {
                                                                                                wr3 wr3Var2 = (wr3) arrayList53.get(i24);
                                                                                                String str85 = str23;
                                                                                                if (q61.c.equals(wr3Var2.b) && wr3Var2.c == null) {
                                                                                                    arrayList25 = arrayList52;
                                                                                                    arrayList53.set(i24, new wr3(q61.d, str49, wr3Var2.d, wr3Var2.e));
                                                                                                } else {
                                                                                                    arrayList25 = arrayList52;
                                                                                                }
                                                                                                i24++;
                                                                                                arrayList52 = arrayList25;
                                                                                                str23 = str85;
                                                                                            }
                                                                                        }
                                                                                        str48 = str23;
                                                                                        arrayList45 = arrayList52;
                                                                                        for (int size = arrayList53.size() - 1; size >= 0; size--) {
                                                                                            wr3 wr3Var3 = (wr3) arrayList53.get(size);
                                                                                            if (wr3Var3.e == null) {
                                                                                                int i25 = i;
                                                                                                while (true) {
                                                                                                    if (i25 < arrayList53.size()) {
                                                                                                        wr3 wr3Var4 = (wr3) arrayList53.get(i25);
                                                                                                        if (wr3Var4.e != null && wr3Var3.e == null && wr3Var4.a(wr3Var3.b)) {
                                                                                                            arrayList53.remove(size);
                                                                                                        } else {
                                                                                                            i25++;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        a2.w = new xr3(str84, arrayList53);
                                                                                    }
                                                                                    ArrayList arrayList55 = h53Var.f;
                                                                                    arrayList55.addAll(arrayList15);
                                                                                    wo4 wo4Var = new wo4(a2);
                                                                                    xp5 xp5Var = h53Var.b;
                                                                                    fz9 fz9Var3 = h53Var.c;
                                                                                    ArrayList arrayList56 = h53Var.g;
                                                                                    ArrayList arrayList57 = h53Var.h;
                                                                                    if (fz9Var3 instanceof ez9) {
                                                                                        nc9Var = new oc9(wo4Var, xp5Var, (ez9) fz9Var3, arrayList55, arrayList56, arrayList57);
                                                                                    } else {
                                                                                        if (!(fz9Var3 instanceof az9)) {
                                                                                            ld6.l("segmentBase must be of type SingleSegmentBase or MultiSegmentBase");
                                                                                            return null;
                                                                                        }
                                                                                        nc9Var = new nc9(wo4Var, xp5Var, (az9) fz9Var3, arrayList55, arrayList56, arrayList57);
                                                                                    }
                                                                                    arrayList51.add(nc9Var);
                                                                                    i22 = i10 + 1;
                                                                                    str73 = str47;
                                                                                    i21 = i11;
                                                                                    str23 = str48;
                                                                                    j14 = j41;
                                                                                    j8 = j42;
                                                                                }
                                                                                str4 = str23;
                                                                                z4 = true;
                                                                                arrayList6.add(new ia(parseLong4, i21, arrayList51, arrayList13, arrayList48, arrayList14));
                                                                                str6 = str63;
                                                                                j9 = j14;
                                                                                j5 = -9223372036854775807L;
                                                                            }
                                                                        } else {
                                                                            ArrayList arrayList58 = arrayList47;
                                                                            arrayList12 = arrayList42;
                                                                            String str86 = str52;
                                                                            arrayList13 = arrayList41;
                                                                            if (ggi.c(xmlPullParser, "Representation")) {
                                                                                if (arrayList10.isEmpty()) {
                                                                                    str26 = "Representation";
                                                                                    arrayList16 = arrayList9;
                                                                                } else {
                                                                                    str26 = "Representation";
                                                                                    arrayList16 = arrayList10;
                                                                                }
                                                                                String str87 = str78;
                                                                                String str88 = "SupplementalProperty";
                                                                                String attributeValue24 = xmlPullParser.getAttributeValue(null, str62);
                                                                                str14 = attributeValue15;
                                                                                String attributeValue25 = xmlPullParser.getAttributeValue(null, "bandwidth");
                                                                                int parseInt7 = attributeValue25 == null ? -1 : Integer.parseInt(attributeValue25);
                                                                                String attributeValue26 = xmlPullParser.getAttributeValue(null, str68);
                                                                                String str89 = str77;
                                                                                str20 = str68;
                                                                                String str90 = attributeValue26 == null ? attributeValue14 : attributeValue26;
                                                                                String attributeValue27 = xmlPullParser.getAttributeValue(null, str89);
                                                                                String str91 = str79;
                                                                                str19 = str89;
                                                                                String str92 = attributeValue27 == null ? str14 : attributeValue27;
                                                                                String attributeValue28 = xmlPullParser.getAttributeValue(null, str91);
                                                                                String str93 = str76;
                                                                                str18 = str91;
                                                                                String str94 = attributeValue28 == null ? attributeValue16 : attributeValue28;
                                                                                String attributeValue29 = xmlPullParser.getAttributeValue(null, str93);
                                                                                String str95 = str75;
                                                                                str17 = str93;
                                                                                String str96 = attributeValue29 == null ? attributeValue17 : attributeValue29;
                                                                                String attributeValue30 = xmlPullParser.getAttributeValue(null, str95);
                                                                                if (attributeValue30 == null) {
                                                                                    String str97 = str74;
                                                                                    str27 = str95;
                                                                                    str28 = str97;
                                                                                    parseInt = parseInt4;
                                                                                } else {
                                                                                    String str98 = str74;
                                                                                    str27 = str95;
                                                                                    str28 = str98;
                                                                                    parseInt = Integer.parseInt(attributeValue30);
                                                                                }
                                                                                String attributeValue31 = xmlPullParser.getAttributeValue(null, str28);
                                                                                if (attributeValue31 == null) {
                                                                                    float f8 = f6;
                                                                                    str29 = str28;
                                                                                    f3 = f8;
                                                                                    parseInt2 = parseInt5;
                                                                                } else {
                                                                                    float f9 = f6;
                                                                                    str29 = str28;
                                                                                    f3 = f9;
                                                                                    parseInt2 = Integer.parseInt(attributeValue31);
                                                                                }
                                                                                String str99 = "InbandEventStream";
                                                                                float k2 = k(xmlPullParser, f3);
                                                                                String str100 = str72;
                                                                                String attributeValue32 = xmlPullParser.getAttributeValue(null, str100);
                                                                                int parseInt8 = attributeValue32 == null ? parseInt6 : Integer.parseInt(attributeValue32);
                                                                                str72 = str100;
                                                                                ArrayList arrayList59 = new ArrayList();
                                                                                ArrayList arrayList60 = new ArrayList();
                                                                                ArrayList arrayList61 = new ArrayList(arrayList49);
                                                                                ArrayList arrayList62 = new ArrayList(arrayList58);
                                                                                ArrayList arrayList63 = new ArrayList();
                                                                                ArrayList arrayList64 = arrayList49;
                                                                                arrayList14 = arrayList58;
                                                                                String str101 = str62;
                                                                                int i26 = i21;
                                                                                long j43 = j40;
                                                                                int i27 = i;
                                                                                fz9 fz9Var4 = fz9Var2;
                                                                                long j44 = j39;
                                                                                int i28 = i20;
                                                                                String str102 = null;
                                                                                while (true) {
                                                                                    xmlPullParser.next();
                                                                                    if (ggi.c(xmlPullParser, str51)) {
                                                                                        if (i27 == 0) {
                                                                                            j43 = d(xmlPullParser, j43);
                                                                                            i27 = 1;
                                                                                        }
                                                                                        f2 = f3;
                                                                                        arrayList63.addAll(e(xmlPullParser, arrayList16, z2));
                                                                                    } else {
                                                                                        f2 = f3;
                                                                                        if (ggi.c(xmlPullParser, str81)) {
                                                                                            i28 = c(xmlPullParser, str92);
                                                                                        } else {
                                                                                            String str103 = str71;
                                                                                            if (ggi.c(xmlPullParser, str103)) {
                                                                                                str71 = str103;
                                                                                                fz9Var4 = p(xmlPullParser, (ez9) fz9Var4);
                                                                                            } else {
                                                                                                String str104 = str70;
                                                                                                if (ggi.c(xmlPullParser, str104)) {
                                                                                                    str31 = str81;
                                                                                                    str3 = str51;
                                                                                                    long d3 = d(xmlPullParser, j44);
                                                                                                    str30 = str104;
                                                                                                    i3 = parseInt8;
                                                                                                    i4 = parseInt7;
                                                                                                    j13 = j40;
                                                                                                    long j45 = i17;
                                                                                                    str2 = str69;
                                                                                                    arrayList7 = arrayList37;
                                                                                                    long j46 = j37;
                                                                                                    long j47 = j38;
                                                                                                    str32 = str103;
                                                                                                    str16 = str27;
                                                                                                    arrayList17 = arrayList45;
                                                                                                    str33 = str87;
                                                                                                    i5 = i26;
                                                                                                    str5 = str101;
                                                                                                    str35 = str92;
                                                                                                    arrayList18 = arrayList63;
                                                                                                    str74 = str29;
                                                                                                    str34 = str83;
                                                                                                    str36 = str82;
                                                                                                    arrayList48 = arrayList64;
                                                                                                    fz9Var4 = q(xmlPullParser, (bz9) fz9Var4, j46, j45, j43, d3, j47);
                                                                                                    j16 = j45;
                                                                                                    j18 = d3;
                                                                                                    j17 = j43;
                                                                                                    str40 = str26;
                                                                                                    str39 = str88;
                                                                                                    str37 = str99;
                                                                                                    str41 = str102;
                                                                                                    arrayList21 = arrayList61;
                                                                                                    j19 = j46;
                                                                                                    arrayList19 = arrayList16;
                                                                                                    str15 = str67;
                                                                                                    arrayList22 = arrayList62;
                                                                                                    i6 = i28;
                                                                                                    z3 = z2;
                                                                                                    j6 = j47;
                                                                                                    arrayList20 = arrayList59;
                                                                                                } else {
                                                                                                    str30 = str104;
                                                                                                    i3 = parseInt8;
                                                                                                    i4 = parseInt7;
                                                                                                    str31 = str81;
                                                                                                    str3 = str51;
                                                                                                    j13 = j40;
                                                                                                    str2 = str69;
                                                                                                    long j48 = j37;
                                                                                                    long j49 = j38;
                                                                                                    str32 = str103;
                                                                                                    arrayList17 = arrayList45;
                                                                                                    str33 = str87;
                                                                                                    i5 = i26;
                                                                                                    str5 = str101;
                                                                                                    long j50 = j43;
                                                                                                    arrayList18 = arrayList63;
                                                                                                    j16 = i17;
                                                                                                    String str105 = str67;
                                                                                                    arrayList7 = arrayList37;
                                                                                                    str16 = str27;
                                                                                                    str34 = str83;
                                                                                                    arrayList48 = arrayList64;
                                                                                                    str35 = str92;
                                                                                                    str74 = str29;
                                                                                                    str36 = str82;
                                                                                                    if (ggi.c(xmlPullParser, str105)) {
                                                                                                        long d4 = d(xmlPullParser, j44);
                                                                                                        ArrayList arrayList65 = arrayList16;
                                                                                                        str15 = str105;
                                                                                                        j17 = j50;
                                                                                                        arrayList19 = arrayList65;
                                                                                                        z3 = z2;
                                                                                                        j6 = j49;
                                                                                                        fz9Var4 = r(xmlPullParser, (cz9) fz9Var4, arrayList14, j48, j16, j17, d4, j6);
                                                                                                        j18 = d4;
                                                                                                        str40 = str26;
                                                                                                        str39 = str88;
                                                                                                        str37 = str99;
                                                                                                        str41 = str102;
                                                                                                        arrayList20 = arrayList59;
                                                                                                    } else {
                                                                                                        ArrayList arrayList66 = arrayList16;
                                                                                                        str15 = str105;
                                                                                                        j17 = j50;
                                                                                                        arrayList19 = arrayList66;
                                                                                                        z3 = z2;
                                                                                                        j6 = j49;
                                                                                                        if (ggi.c(xmlPullParser, str36)) {
                                                                                                            Pair f10 = f(xmlPullParser);
                                                                                                            Object obj3 = f10.first;
                                                                                                            if (obj3 != null) {
                                                                                                                str102 = (String) obj3;
                                                                                                            }
                                                                                                            Object obj4 = f10.second;
                                                                                                            if (obj4 != null) {
                                                                                                                arrayList20 = arrayList59;
                                                                                                                arrayList20.add((wr3) obj4);
                                                                                                            } else {
                                                                                                                arrayList20 = arrayList59;
                                                                                                            }
                                                                                                            j18 = j44;
                                                                                                            str40 = str26;
                                                                                                            str39 = str88;
                                                                                                            str37 = str99;
                                                                                                            str41 = str102;
                                                                                                        } else {
                                                                                                            str37 = str99;
                                                                                                            arrayList20 = arrayList59;
                                                                                                            j18 = j44;
                                                                                                            if (ggi.c(xmlPullParser, str37)) {
                                                                                                                arrayList60.add(h(xmlPullParser, str37));
                                                                                                                str38 = str88;
                                                                                                                arrayList21 = arrayList61;
                                                                                                            } else {
                                                                                                                ArrayList arrayList67 = arrayList60;
                                                                                                                if (ggi.c(xmlPullParser, str34)) {
                                                                                                                    arrayList60 = arrayList67;
                                                                                                                    arrayList21 = arrayList61;
                                                                                                                    arrayList21.add(h(xmlPullParser, str34));
                                                                                                                    str38 = str88;
                                                                                                                } else {
                                                                                                                    arrayList60 = arrayList67;
                                                                                                                    str38 = str88;
                                                                                                                    arrayList21 = arrayList61;
                                                                                                                    j19 = j48;
                                                                                                                    if (ggi.c(xmlPullParser, str38)) {
                                                                                                                        arrayList22 = arrayList62;
                                                                                                                        arrayList22.add(h(xmlPullParser, str38));
                                                                                                                    } else {
                                                                                                                        arrayList22 = arrayList62;
                                                                                                                        b(xmlPullParser);
                                                                                                                    }
                                                                                                                    str39 = str38;
                                                                                                                    str40 = str26;
                                                                                                                    str41 = str102;
                                                                                                                    i6 = i28;
                                                                                                                }
                                                                                                            }
                                                                                                            j19 = j48;
                                                                                                            arrayList22 = arrayList62;
                                                                                                            str39 = str38;
                                                                                                            str40 = str26;
                                                                                                            str41 = str102;
                                                                                                            i6 = i28;
                                                                                                        }
                                                                                                    }
                                                                                                    arrayList21 = arrayList61;
                                                                                                    j19 = j48;
                                                                                                    arrayList22 = arrayList62;
                                                                                                    i6 = i28;
                                                                                                }
                                                                                                if (ggi.b(xmlPullParser, str40)) {
                                                                                                    arrayList61 = arrayList21;
                                                                                                    arrayList62 = arrayList22;
                                                                                                    arrayList59 = arrayList20;
                                                                                                    String str106 = str94;
                                                                                                    long j51 = j16;
                                                                                                    str26 = str40;
                                                                                                    i28 = i6;
                                                                                                    j43 = j17;
                                                                                                    str99 = str37;
                                                                                                    str82 = str36;
                                                                                                    str92 = str35;
                                                                                                    j44 = j18;
                                                                                                    str51 = str3;
                                                                                                    str29 = str74;
                                                                                                    str102 = str41;
                                                                                                    f3 = f2;
                                                                                                    str81 = str31;
                                                                                                    i26 = i5;
                                                                                                    arrayList45 = arrayList17;
                                                                                                    parseInt7 = i4;
                                                                                                    str70 = str30;
                                                                                                    str101 = str5;
                                                                                                    j38 = j6;
                                                                                                    j40 = j13;
                                                                                                    z2 = z3;
                                                                                                    str27 = str16;
                                                                                                    arrayList64 = arrayList48;
                                                                                                    str83 = str34;
                                                                                                    str67 = str15;
                                                                                                    arrayList37 = arrayList7;
                                                                                                    arrayList63 = arrayList18;
                                                                                                    arrayList16 = arrayList19;
                                                                                                    i17 = j51;
                                                                                                    str69 = str2;
                                                                                                    str94 = str106;
                                                                                                    str96 = str96;
                                                                                                    parseInt8 = i3;
                                                                                                    str71 = str32;
                                                                                                    str88 = str39;
                                                                                                    j37 = j19;
                                                                                                    str87 = str33;
                                                                                                } else if (ch7.i(str90)) {
                                                                                                    if (str35 != null) {
                                                                                                        String[] j0 = ojf.j0(str35);
                                                                                                        int length2 = j0.length;
                                                                                                        for (int i29 = i; i29 < length2; i29++) {
                                                                                                            d2 = ch7.d(j0[i29]);
                                                                                                            if (d2 != null && ch7.i(d2)) {
                                                                                                                str42 = d2;
                                                                                                                str43 = str90;
                                                                                                                if ("audio/eac3".equals(str42)) {
                                                                                                                    int i30 = i;
                                                                                                                    while (i30 < arrayList22.size()) {
                                                                                                                        kf3 kf3Var = (kf3) arrayList22.get(i30);
                                                                                                                        int i31 = i30;
                                                                                                                        String str107 = kf3Var.a;
                                                                                                                        String str108 = kf3Var.b;
                                                                                                                        arrayList23 = arrayList22;
                                                                                                                        if (("tag:dolby.com,2018:dash:EC3_ExtensionType:2018".equals(str107) && "JOC".equals(str108)) || ("tag:dolby.com,2014:dash:DolbyDigitalPlusExtensionType:2014".equals(str107) && "ec+3".equals(str108))) {
                                                                                                                            str42 = "audio/eac3-joc";
                                                                                                                            if ("audio/eac3-joc".equals(str42)) {
                                                                                                                                str44 = "ec+3";
                                                                                                                                str45 = str94;
                                                                                                                                if (ch7.j(str44, str45)) {
                                                                                                                                    nl2Var = null;
                                                                                                                                } else {
                                                                                                                                    nl2 z7 = ojf.z(str44, str45, str96);
                                                                                                                                    String str109 = str45 != null ? str45 : str44;
                                                                                                                                    nl2Var = z7;
                                                                                                                                    str42 = "video/dolby-vision";
                                                                                                                                    str44 = str109;
                                                                                                                                }
                                                                                                                                i7 = i;
                                                                                                                                int i32 = i7;
                                                                                                                                while (true) {
                                                                                                                                    j20 = j16;
                                                                                                                                    if (i7 >= arrayList12.size()) {
                                                                                                                                        ArrayList arrayList68 = arrayList12;
                                                                                                                                        kf3 kf3Var2 = (kf3) arrayList68.get(i7);
                                                                                                                                        String str110 = str43;
                                                                                                                                        if (k1h.a("urn:mpeg:dash:role:2011", kf3Var2.a)) {
                                                                                                                                            String str111 = kf3Var2.b;
                                                                                                                                            i32 |= (str111 == null || !(str111.equals("forced_subtitle") || str111.equals("forced-subtitle"))) ? i : 2;
                                                                                                                                        }
                                                                                                                                        i7++;
                                                                                                                                        arrayList12 = arrayList68;
                                                                                                                                        str43 = str110;
                                                                                                                                        j16 = j20;
                                                                                                                                    } else {
                                                                                                                                        String str112 = str43;
                                                                                                                                        int i33 = i;
                                                                                                                                        int i34 = i33;
                                                                                                                                        while (true) {
                                                                                                                                            ArrayList arrayList69 = arrayList12;
                                                                                                                                            if (i33 < arrayList69.size()) {
                                                                                                                                                kf3 kf3Var3 = (kf3) arrayList69.get(i33);
                                                                                                                                                arrayList12 = arrayList69;
                                                                                                                                                if (k1h.a("urn:mpeg:dash:role:2011", kf3Var3.a)) {
                                                                                                                                                    i34 |= n(kf3Var3.b);
                                                                                                                                                }
                                                                                                                                                i33++;
                                                                                                                                            } else {
                                                                                                                                                arrayList12 = arrayList69;
                                                                                                                                                int i35 = i;
                                                                                                                                                int i36 = i35;
                                                                                                                                                while (i35 < arrayList13.size()) {
                                                                                                                                                    ArrayList arrayList70 = arrayList13;
                                                                                                                                                    int i37 = i35;
                                                                                                                                                    kf3 kf3Var4 = (kf3) arrayList70.get(i35);
                                                                                                                                                    int i38 = i36;
                                                                                                                                                    String str113 = kf3Var4.a;
                                                                                                                                                    int i39 = i34;
                                                                                                                                                    String str114 = kf3Var4.b;
                                                                                                                                                    if (k1h.a("urn:mpeg:dash:role:2011", str113)) {
                                                                                                                                                        i8 = n(str114);
                                                                                                                                                    } else if (k1h.a("urn:tva:metadata:cs:AudioPurposeCS:2007", kf3Var4.a)) {
                                                                                                                                                        if (str114 != null) {
                                                                                                                                                            switch (str114.hashCode()) {
                                                                                                                                                                case 49:
                                                                                                                                                                    if (str114.equals("1")) {
                                                                                                                                                                        i9 = i;
                                                                                                                                                                        break;
                                                                                                                                                                    }
                                                                                                                                                                    i9 = -1;
                                                                                                                                                                    break;
                                                                                                                                                                case 50:
                                                                                                                                                                    if (str114.equals("2")) {
                                                                                                                                                                        i9 = 1;
                                                                                                                                                                        break;
                                                                                                                                                                    }
                                                                                                                                                                    i9 = -1;
                                                                                                                                                                    break;
                                                                                                                                                                case jq7.n0 /* 51 */:
                                                                                                                                                                    if (str114.equals("3")) {
                                                                                                                                                                        i9 = 2;
                                                                                                                                                                        break;
                                                                                                                                                                    }
                                                                                                                                                                    i9 = -1;
                                                                                                                                                                    break;
                                                                                                                                                                case jq7.o0 /* 52 */:
                                                                                                                                                                    if (str114.equals("4")) {
                                                                                                                                                                        i9 = 3;
                                                                                                                                                                        break;
                                                                                                                                                                    }
                                                                                                                                                                    i9 = -1;
                                                                                                                                                                    break;
                                                                                                                                                                case jq7.p0 /* 53 */:
                                                                                                                                                                default:
                                                                                                                                                                    i9 = -1;
                                                                                                                                                                    break;
                                                                                                                                                                case jq7.q0 /* 54 */:
                                                                                                                                                                    if (str114.equals("6")) {
                                                                                                                                                                        i9 = 4;
                                                                                                                                                                        break;
                                                                                                                                                                    }
                                                                                                                                                                    i9 = -1;
                                                                                                                                                                    break;
                                                                                                                                                            }
                                                                                                                                                            switch (i9) {
                                                                                                                                                                case 0:
                                                                                                                                                                    i8 = 512;
                                                                                                                                                                    break;
                                                                                                                                                                case 1:
                                                                                                                                                                    i8 = 2048;
                                                                                                                                                                    break;
                                                                                                                                                                case 2:
                                                                                                                                                                    i8 = 4;
                                                                                                                                                                    break;
                                                                                                                                                                case 3:
                                                                                                                                                                    i8 = 8;
                                                                                                                                                                    break;
                                                                                                                                                                case 4:
                                                                                                                                                                    i8 = 1;
                                                                                                                                                                    break;
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                        i8 = i;
                                                                                                                                                    } else {
                                                                                                                                                        i36 = i38;
                                                                                                                                                        i35 = i37 + 1;
                                                                                                                                                        arrayList13 = arrayList70;
                                                                                                                                                        i34 = i39;
                                                                                                                                                    }
                                                                                                                                                    i36 = i38 | i8;
                                                                                                                                                    i35 = i37 + 1;
                                                                                                                                                    arrayList13 = arrayList70;
                                                                                                                                                    i34 = i39;
                                                                                                                                                }
                                                                                                                                                ArrayList arrayList71 = arrayList13;
                                                                                                                                                int o = i34 | i36 | o(arrayList21) | o(arrayList23);
                                                                                                                                                int i40 = i;
                                                                                                                                                while (true) {
                                                                                                                                                    if (i40 < arrayList21.size()) {
                                                                                                                                                        kf3 kf3Var5 = (kf3) arrayList21.get(i40);
                                                                                                                                                        arrayList24 = arrayList21;
                                                                                                                                                        if ((k1h.a("http://dashif.org/thumbnail_tile", kf3Var5.a) || k1h.a("http://dashif.org/guidelines/thumbnail_tile", kf3Var5.a)) && (str46 = kf3Var5.b) != null) {
                                                                                                                                                            String str115 = ojf.a;
                                                                                                                                                            String[] split = str46.split("x", -1);
                                                                                                                                                            if (split.length == 2) {
                                                                                                                                                                try {
                                                                                                                                                                    pair = Pair.create(Integer.valueOf(Integer.parseInt(split[i])), Integer.valueOf(Integer.parseInt(split[1])));
                                                                                                                                                                } catch (NumberFormatException unused) {
                                                                                                                                                                    continue;
                                                                                                                                                                }
                                                                                                                                                            } else {
                                                                                                                                                                continue;
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                        i40++;
                                                                                                                                                        arrayList21 = arrayList24;
                                                                                                                                                    } else {
                                                                                                                                                        arrayList24 = arrayList21;
                                                                                                                                                        pair = null;
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                                vo4 vo4Var = new vo4();
                                                                                                                                                vo4Var.a = attributeValue24;
                                                                                                                                                vo4Var.r = ch7.n(str112);
                                                                                                                                                vo4Var.s = ch7.n(str42);
                                                                                                                                                vo4Var.k = str44;
                                                                                                                                                vo4Var.j = i4;
                                                                                                                                                vo4Var.e = i32;
                                                                                                                                                vo4Var.f = o;
                                                                                                                                                vo4Var.K = nl2Var;
                                                                                                                                                String str116 = str33;
                                                                                                                                                vo4Var.d = str116;
                                                                                                                                                vo4Var.U = pair != null ? ((Integer) pair.first).intValue() : -1;
                                                                                                                                                vo4Var.V = pair != null ? ((Integer) pair.second).intValue() : -1;
                                                                                                                                                if (ch7.m(str42)) {
                                                                                                                                                    vo4Var.z = parseInt;
                                                                                                                                                    vo4Var.A = parseInt2;
                                                                                                                                                    vo4Var.a(k2);
                                                                                                                                                } else {
                                                                                                                                                    int i41 = parseInt;
                                                                                                                                                    int i42 = parseInt2;
                                                                                                                                                    if (ch7.i(str42)) {
                                                                                                                                                        vo4Var.M = i6;
                                                                                                                                                        vo4Var.O = i3;
                                                                                                                                                    } else if (ch7.l(str42)) {
                                                                                                                                                        if ("application/cea-608".equals(str42)) {
                                                                                                                                                            for (int i43 = i; i43 < arrayList71.size(); i43++) {
                                                                                                                                                                kf3 kf3Var6 = (kf3) arrayList71.get(i43);
                                                                                                                                                                String str117 = kf3Var6.a;
                                                                                                                                                                String str118 = kf3Var6.b;
                                                                                                                                                                if ("urn:scte:dash:cc:cea-608:2015".equals(str117) && str118 != null) {
                                                                                                                                                                    Matcher matcher = c.matcher(str118);
                                                                                                                                                                    if (matcher.matches()) {
                                                                                                                                                                        parseInt3 = Integer.parseInt(matcher.group(1));
                                                                                                                                                                        vo4Var.S = parseInt3;
                                                                                                                                                                    } else {
                                                                                                                                                                        dog.g("MpdParser", "Unable to parse CEA-608 channel number from: ".concat(str118));
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                            parseInt3 = -1;
                                                                                                                                                            vo4Var.S = parseInt3;
                                                                                                                                                        } else {
                                                                                                                                                            if ("application/cea-708".equals(str42)) {
                                                                                                                                                                for (int i44 = i; i44 < arrayList71.size(); i44++) {
                                                                                                                                                                    kf3 kf3Var7 = (kf3) arrayList71.get(i44);
                                                                                                                                                                    String str119 = kf3Var7.a;
                                                                                                                                                                    String str120 = kf3Var7.b;
                                                                                                                                                                    if ("urn:scte:dash:cc:cea-708:2015".equals(str119) && str120 != null) {
                                                                                                                                                                        Matcher matcher2 = d.matcher(str120);
                                                                                                                                                                        if (matcher2.matches()) {
                                                                                                                                                                            parseInt3 = Integer.parseInt(matcher2.group(1));
                                                                                                                                                                            vo4Var.S = parseInt3;
                                                                                                                                                                        } else {
                                                                                                                                                                            dog.g("MpdParser", "Unable to parse CEA-708 service block number from: ".concat(str120));
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                            parseInt3 = -1;
                                                                                                                                                            vo4Var.S = parseInt3;
                                                                                                                                                        }
                                                                                                                                                    } else if (ch7.k(str42)) {
                                                                                                                                                        vo4Var.z = i41;
                                                                                                                                                        vo4Var.A = i42;
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                                wo4 wo4Var2 = new wo4(vo4Var);
                                                                                                                                                fz9 ez9Var = fz9Var4 != null ? fz9Var4 : new ez9(null, 1L, 0L, 0L, 0L);
                                                                                                                                                String str121 = wo4Var2.s;
                                                                                                                                                if (str121 != null && ch7.l(str121) && ez9Var.c != 0) {
                                                                                                                                                    ez9Var = ez9Var.a();
                                                                                                                                                }
                                                                                                                                                h53 h53Var2 = new h53(wo4Var2, !arrayList18.isEmpty() ? arrayList18 : arrayList19, ez9Var, str41, arrayList20, arrayList60, arrayList24, arrayList23);
                                                                                                                                                i21 = ch7.h(wo4Var2.t);
                                                                                                                                                int i45 = i5;
                                                                                                                                                if (i45 != -1) {
                                                                                                                                                    if (i21 != -1) {
                                                                                                                                                        d7i.q(i45 == i21 ? 1 : i);
                                                                                                                                                    }
                                                                                                                                                    i21 = i45;
                                                                                                                                                }
                                                                                                                                                ArrayList arrayList72 = arrayList17;
                                                                                                                                                arrayList72.add(h53Var2);
                                                                                                                                                arrayList45 = arrayList72;
                                                                                                                                                str13 = str116;
                                                                                                                                                arrayList13 = arrayList71;
                                                                                                                                                str25 = str66;
                                                                                                                                                arrayList15 = arrayList40;
                                                                                                                                                str23 = str86;
                                                                                                                                                j14 = j19;
                                                                                                                                                j8 = j20;
                                                                                                                                                str21 = str30;
                                                                                                                                                str22 = str32;
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            i30 = i31 + 1;
                                                                                                                            arrayList22 = arrayList23;
                                                                                                                        }
                                                                                                                    }
                                                                                                                    arrayList23 = arrayList22;
                                                                                                                    str42 = "audio/eac3";
                                                                                                                    if ("audio/eac3-joc".equals(str42)) {
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    arrayList23 = arrayList22;
                                                                                                                }
                                                                                                                str44 = str35;
                                                                                                                str45 = str94;
                                                                                                                if (ch7.j(str44, str45)) {
                                                                                                                }
                                                                                                                i7 = i;
                                                                                                                int i322 = i7;
                                                                                                                while (true) {
                                                                                                                    j20 = j16;
                                                                                                                    if (i7 >= arrayList12.size()) {
                                                                                                                    }
                                                                                                                    i7++;
                                                                                                                    arrayList12 = arrayList68;
                                                                                                                    str43 = str110;
                                                                                                                    j16 = j20;
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                    d2 = null;
                                                                                                    str42 = d2;
                                                                                                    str43 = str90;
                                                                                                    if ("audio/eac3".equals(str42)) {
                                                                                                    }
                                                                                                    str44 = str35;
                                                                                                    str45 = str94;
                                                                                                    if (ch7.j(str44, str45)) {
                                                                                                    }
                                                                                                    i7 = i;
                                                                                                    int i3222 = i7;
                                                                                                    while (true) {
                                                                                                        j20 = j16;
                                                                                                        if (i7 >= arrayList12.size()) {
                                                                                                        }
                                                                                                        i7++;
                                                                                                        arrayList12 = arrayList68;
                                                                                                        str43 = str110;
                                                                                                        j16 = j20;
                                                                                                    }
                                                                                                } else if (ch7.m(str90)) {
                                                                                                    if (str35 != null) {
                                                                                                        String[] j02 = ojf.j0(str35);
                                                                                                        int length3 = j02.length;
                                                                                                        for (int i46 = i; i46 < length3; i46++) {
                                                                                                            d2 = ch7.d(j02[i46]);
                                                                                                            if (d2 != null && ch7.m(d2)) {
                                                                                                                str42 = d2;
                                                                                                                str43 = str90;
                                                                                                                if ("audio/eac3".equals(str42)) {
                                                                                                                }
                                                                                                                str44 = str35;
                                                                                                                str45 = str94;
                                                                                                                if (ch7.j(str44, str45)) {
                                                                                                                }
                                                                                                                i7 = i;
                                                                                                                int i32222 = i7;
                                                                                                                while (true) {
                                                                                                                    j20 = j16;
                                                                                                                    if (i7 >= arrayList12.size()) {
                                                                                                                    }
                                                                                                                    i7++;
                                                                                                                    arrayList12 = arrayList68;
                                                                                                                    str43 = str110;
                                                                                                                    j16 = j20;
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                    d2 = null;
                                                                                                    str42 = d2;
                                                                                                    str43 = str90;
                                                                                                    if ("audio/eac3".equals(str42)) {
                                                                                                    }
                                                                                                    str44 = str35;
                                                                                                    str45 = str94;
                                                                                                    if (ch7.j(str44, str45)) {
                                                                                                    }
                                                                                                    i7 = i;
                                                                                                    int i322222 = i7;
                                                                                                    while (true) {
                                                                                                        j20 = j16;
                                                                                                        if (i7 >= arrayList12.size()) {
                                                                                                        }
                                                                                                        i7++;
                                                                                                        arrayList12 = arrayList68;
                                                                                                        str43 = str110;
                                                                                                        j16 = j20;
                                                                                                    }
                                                                                                } else {
                                                                                                    if (ch7.l(str90) || ch7.k(str90)) {
                                                                                                        str42 = str90;
                                                                                                        str43 = str42;
                                                                                                    } else {
                                                                                                        str43 = str90;
                                                                                                        if ("application/mp4".equals(str43)) {
                                                                                                            str42 = ch7.d(str35);
                                                                                                            if ("text/vtt".equals(str42)) {
                                                                                                                str42 = "application/x-mp4-vtt";
                                                                                                            }
                                                                                                        } else {
                                                                                                            str42 = null;
                                                                                                        }
                                                                                                    }
                                                                                                    if ("audio/eac3".equals(str42)) {
                                                                                                    }
                                                                                                    str44 = str35;
                                                                                                    str45 = str94;
                                                                                                    if (ch7.j(str44, str45)) {
                                                                                                    }
                                                                                                    i7 = i;
                                                                                                    int i3222222 = i7;
                                                                                                    while (true) {
                                                                                                        j20 = j16;
                                                                                                        if (i7 >= arrayList12.size()) {
                                                                                                        }
                                                                                                        i7++;
                                                                                                        arrayList12 = arrayList68;
                                                                                                        str43 = str110;
                                                                                                        j16 = j20;
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    i3 = parseInt8;
                                                                                    i4 = parseInt7;
                                                                                    str31 = str81;
                                                                                    j13 = j40;
                                                                                    str2 = str69;
                                                                                    str30 = str70;
                                                                                    str32 = str71;
                                                                                    arrayList17 = arrayList45;
                                                                                    str33 = str87;
                                                                                    i5 = i26;
                                                                                    arrayList20 = arrayList59;
                                                                                    arrayList22 = arrayList62;
                                                                                    i6 = i28;
                                                                                    str5 = str101;
                                                                                    j17 = j43;
                                                                                    str3 = str51;
                                                                                    arrayList18 = arrayList63;
                                                                                    j16 = i17;
                                                                                    arrayList7 = arrayList37;
                                                                                    str16 = str27;
                                                                                    str34 = str83;
                                                                                    str37 = str99;
                                                                                    arrayList48 = arrayList64;
                                                                                    str35 = str92;
                                                                                    str74 = str29;
                                                                                    str36 = str82;
                                                                                    str41 = str102;
                                                                                    String str122 = str67;
                                                                                    z3 = z2;
                                                                                    j6 = j38;
                                                                                    j18 = j44;
                                                                                    str40 = str26;
                                                                                    arrayList21 = arrayList61;
                                                                                    long j52 = j37;
                                                                                    arrayList19 = arrayList16;
                                                                                    str15 = str122;
                                                                                    str39 = str88;
                                                                                    j19 = j52;
                                                                                    if (ggi.b(xmlPullParser, str40)) {
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                arrayList48 = arrayList49;
                                                                                arrayList14 = arrayList58;
                                                                                str13 = str78;
                                                                                str14 = attributeValue15;
                                                                                str5 = str62;
                                                                                int i47 = i21;
                                                                                j13 = j40;
                                                                                long j53 = i17;
                                                                                str15 = str67;
                                                                                str2 = str69;
                                                                                arrayList7 = arrayList37;
                                                                                long j54 = j37;
                                                                                String str123 = str70;
                                                                                f2 = f6;
                                                                                str16 = str75;
                                                                                str17 = str76;
                                                                                str3 = str51;
                                                                                z3 = z2;
                                                                                j6 = j38;
                                                                                str18 = str79;
                                                                                str19 = str77;
                                                                                str20 = str68;
                                                                                String str124 = str71;
                                                                                if (ggi.c(xmlPullParser, str124)) {
                                                                                    fz9Var2 = p(xmlPullParser, (ez9) fz9Var2);
                                                                                    str22 = str124;
                                                                                    i21 = i47;
                                                                                    str25 = str66;
                                                                                    arrayList15 = arrayList40;
                                                                                    str23 = str86;
                                                                                    j14 = j54;
                                                                                    j8 = j53;
                                                                                    str21 = str123;
                                                                                } else {
                                                                                    str21 = str123;
                                                                                    if (ggi.c(xmlPullParser, str21)) {
                                                                                        long d5 = d(xmlPullParser, j39);
                                                                                        str22 = str124;
                                                                                        i2 = i47;
                                                                                        fz9Var2 = q(xmlPullParser, (bz9) fz9Var2, j54, j53, j13, d5, j6);
                                                                                        j8 = j53;
                                                                                        j14 = j54;
                                                                                        j39 = d5;
                                                                                        j6 = j6;
                                                                                    } else {
                                                                                        str22 = str124;
                                                                                        i2 = i47;
                                                                                        long j55 = j39;
                                                                                        j14 = j54;
                                                                                        j8 = j53;
                                                                                        j6 = j6;
                                                                                        if (ggi.c(xmlPullParser, str15)) {
                                                                                            long d6 = d(xmlPullParser, j55);
                                                                                            fz9Var2 = r(xmlPullParser, (cz9) fz9Var2, arrayList14, j14, j8, j13, d6, j6);
                                                                                            j39 = d6;
                                                                                        } else {
                                                                                            if (ggi.c(xmlPullParser, "InbandEventStream")) {
                                                                                                arrayList15 = arrayList40;
                                                                                                arrayList15.add(h(xmlPullParser, "InbandEventStream"));
                                                                                                j15 = j55;
                                                                                                str23 = str86;
                                                                                            } else {
                                                                                                arrayList15 = arrayList40;
                                                                                                j15 = j55;
                                                                                                if (ggi.c(xmlPullParser, "Label")) {
                                                                                                    str23 = str86;
                                                                                                    String attributeValue33 = xmlPullParser.getAttributeValue(null, str23);
                                                                                                    String str125 = "";
                                                                                                    while (true) {
                                                                                                        xmlPullParser.next();
                                                                                                        String str126 = str125;
                                                                                                        if (xmlPullParser.getEventType() == 4) {
                                                                                                            str24 = xmlPullParser.getText();
                                                                                                        } else {
                                                                                                            b(xmlPullParser);
                                                                                                            str24 = str126;
                                                                                                        }
                                                                                                        if (ggi.b(xmlPullParser, "Label")) {
                                                                                                            arrayList38.add(new h06(attributeValue33, str24));
                                                                                                        } else {
                                                                                                            str125 = str24;
                                                                                                        }
                                                                                                    }
                                                                                                } else {
                                                                                                    str23 = str86;
                                                                                                    if (xmlPullParser.getEventType() == 2) {
                                                                                                        b(xmlPullParser);
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            str25 = str66;
                                                                                            j39 = j15;
                                                                                            i21 = i2;
                                                                                        }
                                                                                    }
                                                                                    str25 = str66;
                                                                                    arrayList15 = arrayList40;
                                                                                    str23 = str86;
                                                                                    i21 = i2;
                                                                                }
                                                                            }
                                                                            if (ggi.b(xmlPullParser, str25)) {
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            str13 = str78;
                                                            str14 = attributeValue15;
                                                            str5 = str62;
                                                            i2 = i21;
                                                            j13 = j40;
                                                            arrayList11 = arrayList39;
                                                            arrayList13 = arrayList41;
                                                            j8 = i17;
                                                            str2 = str69;
                                                            arrayList7 = arrayList37;
                                                            str21 = str70;
                                                            str22 = str71;
                                                            arrayList15 = arrayList40;
                                                            f2 = f6;
                                                            str16 = str75;
                                                            str17 = str76;
                                                            arrayList14 = arrayList47;
                                                            arrayList12 = arrayList42;
                                                            str3 = str51;
                                                            str23 = str52;
                                                            str15 = str67;
                                                            str18 = str79;
                                                            str19 = str77;
                                                            str20 = str68;
                                                            z3 = z2;
                                                            j14 = j37;
                                                            j6 = j38;
                                                            j15 = j39;
                                                            str25 = str66;
                                                            j39 = j15;
                                                            i21 = i2;
                                                            if (ggi.b(xmlPullParser, str25)) {
                                                            }
                                                        }
                                                    }
                                                    str13 = str78;
                                                    str14 = attributeValue15;
                                                    str5 = str62;
                                                    j13 = j40;
                                                    arrayList11 = arrayList39;
                                                    arrayList13 = arrayList41;
                                                    j8 = i17;
                                                    str25 = str66;
                                                    str2 = str69;
                                                    arrayList7 = arrayList37;
                                                    str21 = str70;
                                                    str22 = str71;
                                                    arrayList15 = arrayList40;
                                                    f2 = f6;
                                                    str16 = str75;
                                                    str17 = str76;
                                                    arrayList14 = arrayList47;
                                                    arrayList12 = arrayList42;
                                                    str3 = str51;
                                                    str23 = str52;
                                                    str15 = str67;
                                                    str18 = str79;
                                                }
                                                str19 = str77;
                                                str20 = str68;
                                                z3 = z2;
                                                j14 = j37;
                                                j6 = j38;
                                                if (ggi.b(xmlPullParser, str25)) {
                                                }
                                            }
                                        } else {
                                            j7 = j34;
                                            arrayList3 = arrayList32;
                                            str2 = str61;
                                            String str127 = str62;
                                            long j56 = j30;
                                            str3 = str51;
                                            str4 = str52;
                                            long j57 = i17;
                                            ArrayList arrayList73 = arrayList6;
                                            z4 = true;
                                            arrayList7 = arrayList31;
                                            z3 = z2;
                                            j6 = j;
                                            if (ggi.c(xmlPullParser, "EventStream")) {
                                                String str128 = str65;
                                                String attributeValue34 = xmlPullParser.getAttributeValue(null, str128);
                                                String str129 = attributeValue34 == null ? "" : attributeValue34;
                                                String str130 = str63;
                                                String attributeValue35 = xmlPullParser.getAttributeValue(null, str130);
                                                String str131 = attributeValue35 == null ? "" : attributeValue35;
                                                String attributeValue36 = xmlPullParser.getAttributeValue(null, "timescale");
                                                long parseLong5 = attributeValue36 == null ? 1L : Long.parseLong(attributeValue36);
                                                String attributeValue37 = xmlPullParser.getAttributeValue(null, "presentationTimeOffset");
                                                long parseLong6 = attributeValue37 == null ? 0L : Long.parseLong(attributeValue37);
                                                ArrayList arrayList74 = new ArrayList();
                                                ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream(512);
                                                while (true) {
                                                    xmlPullParser.next();
                                                    if (ggi.c(xmlPullParser, "Event")) {
                                                        str11 = str127;
                                                        String attributeValue38 = xmlPullParser.getAttributeValue(null, str11);
                                                        long parseLong7 = attributeValue38 == null ? 0L : Long.parseLong(attributeValue38);
                                                        str9 = str64;
                                                        String attributeValue39 = xmlPullParser.getAttributeValue(null, str9);
                                                        long parseLong8 = attributeValue39 == null ? -9223372036854775807L : Long.parseLong(attributeValue39);
                                                        String attributeValue40 = xmlPullParser.getAttributeValue(null, "presentationTime");
                                                        long parseLong9 = attributeValue40 == null ? 0L : Long.parseLong(attributeValue40);
                                                        String str132 = ojf.a;
                                                        RoundingMode roundingMode = RoundingMode.DOWN;
                                                        long g0 = ojf.g0(parseLong8, 1000L, parseLong5, roundingMode);
                                                        long g02 = ojf.g0(parseLong9 - parseLong6, 1000000L, parseLong5, roundingMode);
                                                        arrayList8 = arrayList73;
                                                        j10 = parseLong5;
                                                        str65 = str128;
                                                        String attributeValue41 = xmlPullParser.getAttributeValue(null, "messageData");
                                                        if (attributeValue41 == null) {
                                                            attributeValue41 = null;
                                                        }
                                                        byteArrayOutputStream3.reset();
                                                        XmlSerializer newSerializer = Xml.newSerializer();
                                                        str8 = str130;
                                                        newSerializer.setOutput(byteArrayOutputStream3, StandardCharsets.UTF_8.name());
                                                        xmlPullParser.nextToken();
                                                        while (!ggi.b(xmlPullParser, "Event")) {
                                                            switch (xmlPullParser.getEventType()) {
                                                                case 0:
                                                                    j12 = parseLong6;
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    newSerializer.startDocument(null, Boolean.FALSE);
                                                                    break;
                                                                case 1:
                                                                    j12 = parseLong6;
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    newSerializer.endDocument();
                                                                    break;
                                                                case 2:
                                                                    j12 = parseLong6;
                                                                    newSerializer.startTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                                                                    int i48 = i;
                                                                    while (i48 < xmlPullParser.getAttributeCount()) {
                                                                        newSerializer.attribute(xmlPullParser.getAttributeNamespace(i48), xmlPullParser.getAttributeName(i48), xmlPullParser.getAttributeValue(i48));
                                                                        i48++;
                                                                        byteArrayOutputStream3 = byteArrayOutputStream3;
                                                                    }
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                case 3:
                                                                    j12 = parseLong6;
                                                                    newSerializer.endTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                case 4:
                                                                    newSerializer.text(xmlPullParser.getText());
                                                                    j12 = parseLong6;
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                case 5:
                                                                    newSerializer.cdsect(xmlPullParser.getText());
                                                                    j12 = parseLong6;
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                case 6:
                                                                    newSerializer.entityRef(xmlPullParser.getText());
                                                                    j12 = parseLong6;
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                case 7:
                                                                    newSerializer.ignorableWhitespace(xmlPullParser.getText());
                                                                    j12 = parseLong6;
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                case 8:
                                                                    newSerializer.processingInstruction(xmlPullParser.getText());
                                                                    j12 = parseLong6;
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                case 9:
                                                                    newSerializer.comment(xmlPullParser.getText());
                                                                    j12 = parseLong6;
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                case 10:
                                                                    newSerializer.docdecl(xmlPullParser.getText());
                                                                    j12 = parseLong6;
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                default:
                                                                    j12 = parseLong6;
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                            }
                                                            xmlPullParser.nextToken();
                                                            byteArrayOutputStream3 = byteArrayOutputStream2;
                                                            parseLong6 = j12;
                                                        }
                                                        j11 = parseLong6;
                                                        byteArrayOutputStream = byteArrayOutputStream3;
                                                        newSerializer.flush();
                                                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                                                        Long valueOf = Long.valueOf(g02);
                                                        if (attributeValue41 != null) {
                                                            byteArray = attributeValue41.getBytes(StandardCharsets.UTF_8);
                                                        }
                                                        str10 = str129;
                                                        str12 = str131;
                                                        arrayList74.add(Pair.create(valueOf, new t44(str129, str131, g0, parseLong7, byteArray)));
                                                    } else {
                                                        arrayList8 = arrayList73;
                                                        str65 = str128;
                                                        str8 = str130;
                                                        str9 = str64;
                                                        str10 = str129;
                                                        j10 = parseLong5;
                                                        str11 = str127;
                                                        j11 = parseLong6;
                                                        byteArrayOutputStream = byteArrayOutputStream3;
                                                        str12 = str131;
                                                        b(xmlPullParser);
                                                    }
                                                    if (ggi.b(xmlPullParser, "EventStream")) {
                                                        long[] jArr = new long[arrayList74.size()];
                                                        t44[] t44VarArr = new t44[arrayList74.size()];
                                                        for (int i49 = i; i49 < arrayList74.size(); i49++) {
                                                            Pair pair2 = (Pair) arrayList74.get(i49);
                                                            jArr[i49] = ((Long) pair2.first).longValue();
                                                            t44VarArr[i49] = (t44) pair2.second;
                                                        }
                                                        arrayList34.add(new w44(str10, str12, jArr, t44VarArr));
                                                        str5 = str11;
                                                        str64 = str9;
                                                        arrayList6 = arrayList8;
                                                        j9 = j56;
                                                        j8 = j57;
                                                        j5 = -9223372036854775807L;
                                                        str6 = str8;
                                                    } else {
                                                        str130 = str8;
                                                        str129 = str10;
                                                        str131 = str12;
                                                        str127 = str11;
                                                        arrayList73 = arrayList8;
                                                        byteArrayOutputStream3 = byteArrayOutputStream;
                                                        str128 = str65;
                                                        parseLong6 = j11;
                                                        str64 = str9;
                                                        parseLong5 = j10;
                                                    }
                                                }
                                            } else {
                                                ArrayList arrayList75 = arrayList34;
                                                String str133 = str64;
                                                if (ggi.c(xmlPullParser, "SegmentBase")) {
                                                    fz9Var = p(xmlPullParser, null);
                                                    str5 = str127;
                                                    arrayList6 = arrayList73;
                                                    str64 = str133;
                                                    j34 = j7;
                                                    j8 = j57;
                                                    str7 = str2;
                                                    j5 = -9223372036854775807L;
                                                    str6 = str63;
                                                    arrayList34 = arrayList75;
                                                    j9 = j56;
                                                } else if (ggi.c(xmlPullParser, "SegmentList")) {
                                                    j5 = -9223372036854775807L;
                                                    long d7 = d(xmlPullParser, -9223372036854775807L);
                                                    str5 = str127;
                                                    arrayList6 = arrayList73;
                                                    str64 = str133;
                                                    str6 = str63;
                                                    arrayList34 = arrayList75;
                                                    fz9Var = q(xmlPullParser, null, j56, j57, j7, d7, j6);
                                                    j6 = j6;
                                                    j8 = j57;
                                                    j9 = j56;
                                                    j33 = d7;
                                                } else {
                                                    str5 = str127;
                                                    arrayList6 = arrayList73;
                                                    str64 = str133;
                                                    j8 = j57;
                                                    j5 = -9223372036854775807L;
                                                    str6 = str63;
                                                    arrayList34 = arrayList75;
                                                    j9 = j56;
                                                    if (ggi.c(xmlPullParser, str67)) {
                                                        long d8 = d(xmlPullParser, -9223372036854775807L);
                                                        sn4 sn4Var = xp5.b;
                                                        fz9Var = r(xmlPullParser, null, da9.e, j9, j8, j7, d8, j6);
                                                        j33 = d8;
                                                    } else if (ggi.c(xmlPullParser, "AssetIdentifier")) {
                                                        h(xmlPullParser, "AssetIdentifier");
                                                    } else {
                                                        b(xmlPullParser);
                                                    }
                                                }
                                            }
                                        }
                                        j34 = j7;
                                        str7 = str2;
                                    }
                                    if (ggi.b(xmlPullParser, str7)) {
                                        Pair create = Pair.create(new m98(attributeValue12, i16, arrayList6, arrayList34), Long.valueOf(j8));
                                        m98 m98Var = (m98) create.first;
                                        if (m98Var.b != j5) {
                                            long longValue = ((Long) create.second).longValue();
                                            long j58 = longValue == j5 ? j5 : longValue + m98Var.b;
                                            arrayList4 = arrayList28;
                                            arrayList4.add(m98Var);
                                            j25 = j58;
                                        } else {
                                            if (!equals) {
                                                throw u18.b("Unable to determine start of period " + arrayList28.size(), null);
                                            }
                                            arrayList4 = arrayList28;
                                            z6 = z4;
                                            j25 = j31;
                                        }
                                        mx8Var = mx8Var2;
                                        r24Var = r24Var2;
                                        j23 = j26;
                                    } else {
                                        str61 = str7;
                                        j30 = j9;
                                        j = j6;
                                        str63 = str6;
                                        arrayList35 = arrayList5;
                                        arrayList33 = arrayList6;
                                        z2 = z3;
                                        arrayList32 = arrayList3;
                                        str51 = str3;
                                        str52 = str4;
                                        long j59 = j8;
                                        arrayList31 = arrayList7;
                                        i17 = j59;
                                        str62 = str5;
                                    }
                                }
                            }
                        }
                        mx8Var = mx8Var2;
                        r24Var = r24Var2;
                        j23 = j26;
                        j25 = j4;
                    }
                    if (!ggi.b(xmlPullParser, "MPD")) {
                        if (i14 == j5) {
                            if (j25 != j5) {
                                i14 = j25;
                            } else if (!equals) {
                                throw u18.b("Unable to determine duration of static manifest.", null);
                            }
                        }
                        if (arrayList4.isEmpty()) {
                            throw u18.b("No periods found.", null);
                        }
                        return new g53(a0, i14, i15, equals, j2, j6, j3, a02, mx8Var, r24Var, iu6Var, arrayList4, arrayList);
                    }
                    arrayList28 = arrayList4;
                    j = j6;
                    mx8Var2 = mx8Var;
                    r24Var2 = r24Var;
                    z = z4;
                    arrayList29 = arrayList2;
                    arrayList27 = arrayList;
                    uri2 = str;
                    z2 = z3;
                    a = arrayList3;
                    j24 = j5;
                    i12 = i;
                    str50 = null;
                }
                z4 = true;
            }
            j6 = j;
            if (!ggi.b(xmlPullParser, "MPD")) {
            }
        }
    }

    public static z39 m(XmlPullParser xmlPullParser, String str, String str2) {
        long j;
        long j2;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        String attributeValue2 = xmlPullParser.getAttributeValue(null, str2);
        if (attributeValue2 != null) {
            String[] split = attributeValue2.split("-");
            j = Long.parseLong(split[0]);
            if (split.length == 2) {
                j2 = (Long.parseLong(split[1]) - j) + 1;
                return new z39(j, j2, attributeValue);
            }
        } else {
            j = 0;
        }
        j2 = -1;
        return new z39(j, j2, attributeValue);
    }

    public static int n(String str) {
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

    public static int o(ArrayList arrayList) {
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (k1h.a("http://dashif.org/guidelines/trickmode", ((kf3) arrayList.get(i2)).a)) {
                i = TLObject.FLAG_14;
            }
        }
        return i;
    }

    public static ez9 p(XmlPullParser xmlPullParser, ez9 ez9Var) {
        long j;
        long j2 = ez9Var != null ? ez9Var.b : 1L;
        String attributeValue = xmlPullParser.getAttributeValue(null, "timescale");
        if (attributeValue != null) {
            j2 = Long.parseLong(attributeValue);
        }
        long j3 = j2;
        long j4 = 0;
        long j5 = ez9Var != null ? ez9Var.c : 0L;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "presentationTimeOffset");
        if (attributeValue2 != null) {
            j5 = Long.parseLong(attributeValue2);
        }
        long j6 = j5;
        if (ez9Var != null) {
            j = ez9Var.d;
            j4 = ez9Var.e;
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
        z39 z39Var = ez9Var != null ? ez9Var.a : null;
        while (true) {
            xmlPullParser.next();
            if (ggi.c(xmlPullParser, "Initialization")) {
                z39Var = m(xmlPullParser, "sourceURL", "range");
            } else {
                b(xmlPullParser);
            }
            z39 z39Var2 = z39Var;
            if (ggi.b(xmlPullParser, "SegmentBase")) {
                return new ez9(z39Var2, j3, j6, j8, j7);
            }
            z39Var = z39Var2;
        }
    }

    public static bz9 q(XmlPullParser xmlPullParser, bz9 bz9Var, long j, long j2, long j3, long j4, long j5) {
        long j6 = bz9Var != null ? bz9Var.b : 1L;
        ArrayList arrayList = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "timescale");
        if (attributeValue != null) {
            j6 = Long.parseLong(attributeValue);
        }
        long j7 = j6;
        long j8 = bz9Var != null ? bz9Var.c : 0L;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "presentationTimeOffset");
        if (attributeValue2 != null) {
            j8 = Long.parseLong(attributeValue2);
        }
        long j9 = j8;
        long j10 = bz9Var != null ? bz9Var.e : -9223372036854775807L;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "duration");
        if (attributeValue3 != null) {
            j10 = Long.parseLong(attributeValue3);
        }
        long j11 = j10;
        long j12 = bz9Var != null ? bz9Var.d : 1L;
        String attributeValue4 = xmlPullParser.getAttributeValue(null, "startNumber");
        if (attributeValue4 != null) {
            j12 = Long.parseLong(attributeValue4);
        }
        long j13 = j12;
        long j14 = j4 == -9223372036854775807L ? j3 : j4;
        long j15 = j14 == Long.MAX_VALUE ? -9223372036854775807L : j14;
        z39 z39Var = null;
        ArrayList arrayList2 = null;
        do {
            xmlPullParser.next();
            if (ggi.c(xmlPullParser, "Initialization")) {
                z39Var = m(xmlPullParser, "sourceURL", "range");
            } else if (ggi.c(xmlPullParser, "SegmentTimeline")) {
                arrayList2 = s(xmlPullParser, j7, j2);
            } else if (ggi.c(xmlPullParser, "SegmentURL")) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(m(xmlPullParser, "media", "mediaRange"));
            } else {
                b(xmlPullParser);
            }
        } while (!ggi.b(xmlPullParser, "SegmentList"));
        if (bz9Var != null) {
            if (z39Var == null) {
                z39Var = bz9Var.a;
            }
            if (arrayList2 == null) {
                arrayList2 = bz9Var.f;
            }
            if (arrayList == null) {
                arrayList = bz9Var.j;
            }
        }
        return new bz9(z39Var, j7, j9, j13, j11, arrayList2, j15, arrayList, ojf.X(j5), ojf.X(j));
    }

    public static cz9 r(XmlPullParser xmlPullParser, cz9 cz9Var, List list, long j, long j2, long j3, long j4, long j5) {
        long j6;
        long j7 = cz9Var != null ? cz9Var.b : 1L;
        z39 z39Var = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "timescale");
        if (attributeValue != null) {
            j7 = Long.parseLong(attributeValue);
        }
        long j8 = j7;
        long j9 = cz9Var != null ? cz9Var.c : 0L;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "presentationTimeOffset");
        if (attributeValue2 != null) {
            j9 = Long.parseLong(attributeValue2);
        }
        long j10 = j9;
        long j11 = cz9Var != null ? cz9Var.e : -9223372036854775807L;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "duration");
        if (attributeValue3 != null) {
            j11 = Long.parseLong(attributeValue3);
        }
        long j12 = j11;
        long j13 = cz9Var != null ? cz9Var.d : 1L;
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
            kf3 kf3Var = (kf3) list.get(i);
            if (k1h.a("http://dashif.org/guidelines/last-segment-number", kf3Var.a)) {
                j6 = Long.parseLong(kf3Var.b);
                break;
            }
            i++;
        }
        long j15 = j6;
        long j16 = j4 == -9223372036854775807L ? j3 : j4;
        long j17 = j16 == Long.MAX_VALUE ? -9223372036854775807L : j16;
        lu6 t = t(xmlPullParser, "media", cz9Var != null ? cz9Var.k : null);
        lu6 t2 = t(xmlPullParser, "initialization", cz9Var != null ? cz9Var.j : null);
        ArrayList arrayList = null;
        do {
            xmlPullParser.next();
            if (ggi.c(xmlPullParser, "Initialization")) {
                z39Var = m(xmlPullParser, "sourceURL", "range");
            } else if (ggi.c(xmlPullParser, "SegmentTimeline")) {
                arrayList = s(xmlPullParser, j8, j2);
            } else {
                b(xmlPullParser);
            }
        } while (!ggi.b(xmlPullParser, "SegmentTemplate"));
        if (cz9Var != null) {
            if (z39Var == null) {
                z39Var = cz9Var.a;
            }
            if (arrayList == null) {
                arrayList = cz9Var.f;
            }
        }
        return new cz9(z39Var, j8, j10, j14, j15, j12, arrayList, j17, t2, t, ojf.X(j5), ojf.X(j));
    }

    public static ArrayList s(XmlPullParser xmlPullParser, long j, long j2) {
        long j3;
        ArrayList arrayList = new ArrayList();
        long j4 = 0;
        long j5 = -9223372036854775807L;
        boolean z = false;
        int i = 0;
        do {
            xmlPullParser.next();
            if (ggi.c(xmlPullParser, "S")) {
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
        } while (!ggi.b(xmlPullParser, "SegmentTimeline"));
        if (z) {
            String str = ojf.a;
            a(arrayList, j4, j5, i, ojf.g0(j2, j, 1000L, RoundingMode.DOWN));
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
    
        r3.add(3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0143, code lost:
    
        r4.set(r3.size() - 1, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0133, code lost:
    
        r3.add(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x013c, code lost:
    
        r3.add(2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0120, code lost:
    
        ld6.l("Invalid template: ".concat(r12));
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0129, code lost:
    
        return null;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static lu6 t(XmlPullParser xmlPullParser, String str, lu6 lu6Var) {
        String str2;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue == null) {
            return lu6Var;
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
        return new lu6(arrayList, arrayList2, arrayList3, false, (byte) 29);
    }

    @Override // v18
    public final Object j(Uri uri, t63 t63Var) {
        try {
            XmlPullParser newPullParser = this.a.newPullParser();
            newPullParser.setInput(t63Var, null);
            if (newPullParser.next() == 2 && "MPD".equals(newPullParser.getName())) {
                return l(newPullParser, uri);
            }
            throw u18.b("inputStream does not contain a valid media presentation description", null);
        } catch (XmlPullParserException e2) {
            if (e2.getDetail() instanceof IOException) {
                throw ((IOException) e2.getDetail());
            }
            throw u18.b(null, e2);
        }
    }
}
