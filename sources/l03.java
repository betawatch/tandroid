// default package

import android.util.Base64;
import android.util.JsonReader;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.io.StringReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class l03 {
    public static final bn3 a;

    static {
        h06 h06Var = new h06();
        q70 q70Var = q70.a;
        h06Var.a(j03.class, q70Var);
        h06Var.a(z90.class, q70Var);
        y70 y70Var = y70.a;
        h06Var.a(i03.class, y70Var);
        h06Var.a(ka0.class, y70Var);
        v70 v70Var = v70.a;
        h06Var.a(qz2.class, v70Var);
        h06Var.a(la0.class, v70Var);
        w70 w70Var = w70.a;
        h06Var.a(pz2.class, w70Var);
        h06Var.a(ma0.class, w70Var);
        o80 o80Var = o80.a;
        h06Var.a(h03.class, o80Var);
        h06Var.a(kb0.class, o80Var);
        n80 n80Var = n80.a;
        h06Var.a(g03.class, n80Var);
        h06Var.a(jb0.class, n80Var);
        x70 x70Var = x70.a;
        h06Var.a(rz2.class, x70Var);
        h06Var.a(oa0.class, x70Var);
        i80 i80Var = i80.a;
        h06Var.a(f03.class, i80Var);
        h06Var.a(qa0.class, i80Var);
        z70 z70Var = z70.a;
        h06Var.a(zz2.class, z70Var);
        h06Var.a(sa0.class, z70Var);
        b80 b80Var = b80.a;
        h06Var.a(xz2.class, b80Var);
        h06Var.a(ta0.class, b80Var);
        e80 e80Var = e80.a;
        h06Var.a(wz2.class, e80Var);
        h06Var.a(xa0.class, e80Var);
        f80 f80Var = f80.a;
        h06Var.a(vz2.class, f80Var);
        h06Var.a(za0.class, f80Var);
        c80 c80Var = c80.a;
        h06Var.a(tz2.class, c80Var);
        h06Var.a(va0.class, c80Var);
        o70 o70Var = o70.a;
        h06Var.a(jz2.class, o70Var);
        h06Var.a(ca0.class, o70Var);
        n70 n70Var = n70.a;
        h06Var.a(iz2.class, n70Var);
        h06Var.a(da0.class, n70Var);
        t70 t70Var = t70.a;
        h06Var.a(oz2.class, t70Var);
        h06Var.a(ha0.class, t70Var);
        u70 u70Var = u70.a;
        h06Var.a(nz2.class, u70Var);
        h06Var.a(ia0.class, u70Var);
        d80 d80Var = d80.a;
        h06Var.a(uz2.class, d80Var);
        h06Var.a(wa0.class, d80Var);
        a80 a80Var = a80.a;
        h06Var.a(sz2.class, a80Var);
        h06Var.a(ua0.class, a80Var);
        p70 p70Var = p70.a;
        h06Var.a(kz2.class, p70Var);
        h06Var.a(ea0.class, p70Var);
        g80 g80Var = g80.a;
        h06Var.a(yz2.class, g80Var);
        h06Var.a(ab0.class, g80Var);
        h80 h80Var = h80.a;
        h06Var.a(a03.class, h80Var);
        h06Var.a(cb0.class, h80Var);
        j80 j80Var = j80.a;
        h06Var.a(b03.class, j80Var);
        h06Var.a(db0.class, j80Var);
        m80 m80Var = m80.a;
        h06Var.a(e03.class, m80Var);
        h06Var.a(hb0.class, m80Var);
        k80 k80Var = k80.a;
        h06Var.a(d03.class, k80Var);
        h06Var.a(fb0.class, k80Var);
        l80 l80Var = l80.a;
        h06Var.a(c03.class, l80Var);
        h06Var.a(gb0.class, l80Var);
        r70 r70Var = r70.a;
        h06Var.a(mz2.class, r70Var);
        h06Var.a(fa0.class, r70Var);
        s70 s70Var = s70.a;
        h06Var.a(lz2.class, s70Var);
        h06Var.a(ga0.class, s70Var);
        h06Var.d = true;
        a = new bn3(h06Var, (byte) 14);
    }

    public static ca0 a(JsonReader jsonReader) {
        ba0 ba0Var = new ba0();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            switch (nextName) {
                case "buildIdMappingForArch":
                    ba0Var.i = b(jsonReader, new wn2((byte) 7));
                    break;
                case "pid":
                    ba0Var.a = jsonReader.nextInt();
                    ba0Var.j = (byte) (ba0Var.j | 1);
                    break;
                case "pss":
                    ba0Var.e = jsonReader.nextLong();
                    ba0Var.j = (byte) (ba0Var.j | 8);
                    break;
                case "rss":
                    ba0Var.f = jsonReader.nextLong();
                    ba0Var.j = (byte) (ba0Var.j | 16);
                    break;
                case "timestamp":
                    ba0Var.g = jsonReader.nextLong();
                    ba0Var.j = (byte) (ba0Var.j | 32);
                    break;
                case "processName":
                    String nextString = jsonReader.nextString();
                    if (nextString == null) {
                        scg.i("Null processName");
                        return null;
                    }
                    ba0Var.b = nextString;
                    break;
                case "reasonCode":
                    ba0Var.c = jsonReader.nextInt();
                    ba0Var.j = (byte) (ba0Var.j | 2);
                    break;
                case "traceFile":
                    ba0Var.h = jsonReader.nextString();
                    break;
                case "importance":
                    ba0Var.d = jsonReader.nextInt();
                    ba0Var.j = (byte) (ba0Var.j | 4);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return ba0Var.a();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x022b, code lost:
    
        r2 = new java.lang.StringBuilder();
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0230, code lost:
    
        if (r3 != null) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0232, code lost:
    
        r2.append(" rolloutId");
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0237, code lost:
    
        if (r4 != null) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0239, code lost:
    
        r2.append(" variantId");
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x023e, code lost:
    
        une.b(os2.o("Missing required properties:", r2));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List b(JsonReader jsonReader, wn2 wn2Var) {
        char c;
        char c2;
        char c3;
        Object obj;
        char c4;
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            Object obj2 = null;
            obj2 = null;
            obj2 = null;
            obj2 = null;
            obj2 = null;
            obj2 = null;
            obj2 = null;
            obj2 = null;
            obj2 = null;
            obj2 = null;
            obj2 = null;
            obj2 = null;
            obj2 = null;
            obj2 = null;
            obj2 = null;
            obj2 = null;
            obj2 = null;
            switch (wn2Var.a) {
                case 7:
                    jsonReader.beginObject();
                    String str = null;
                    String str2 = null;
                    String str3 = null;
                    while (true) {
                        if (!jsonReader.hasNext()) {
                            jsonReader.endObject();
                            if (str != null && str2 != null && str3 != null) {
                                obj2 = new da0(str, str2, str3);
                                break;
                            } else {
                                StringBuilder sb = new StringBuilder();
                                if (str == null) {
                                    sb.append(" arch");
                                }
                                if (str2 == null) {
                                    sb.append(" libraryName");
                                }
                                if (str3 == null) {
                                    sb.append(" buildId");
                                }
                                une.b(os2.o("Missing required properties:", sb));
                                break;
                            }
                        } else {
                            String nextName = jsonReader.nextName();
                            nextName.getClass();
                            switch (nextName.hashCode()) {
                                case -609862170:
                                    if (nextName.equals("libraryName")) {
                                        c = 0;
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case 3002454:
                                    if (nextName.equals("arch")) {
                                        c = 1;
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case 230943785:
                                    if (nextName.equals("buildId")) {
                                        c = 2;
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                default:
                                    c = 65535;
                                    break;
                            }
                            switch (c) {
                                case 0:
                                    str2 = jsonReader.nextString();
                                    if (str2 == null) {
                                        scg.i("Null libraryName");
                                        break;
                                    }
                                case 1:
                                    str = jsonReader.nextString();
                                    if (str == null) {
                                        scg.i("Null arch");
                                        break;
                                    }
                                case 2:
                                    str3 = jsonReader.nextString();
                                    if (str3 == null) {
                                        scg.i("Null buildId");
                                        break;
                                    }
                                default:
                                    jsonReader.skipValue();
                            }
                        }
                    }
                case 8:
                    jsonReader.beginObject();
                    String str4 = null;
                    byte[] bArr = null;
                    while (true) {
                        if (!jsonReader.hasNext()) {
                            jsonReader.endObject();
                            if (str4 != null && bArr != null) {
                                obj2 = new ga0(str4, bArr);
                                break;
                            } else {
                                StringBuilder sb2 = new StringBuilder();
                                if (str4 == null) {
                                    sb2.append(" filename");
                                }
                                if (bArr == null) {
                                    sb2.append(" contents");
                                }
                                une.b(os2.o("Missing required properties:", sb2));
                                break;
                            }
                        } else {
                            String nextName2 = jsonReader.nextName();
                            nextName2.getClass();
                            if (nextName2.equals("filename")) {
                                str4 = jsonReader.nextString();
                                if (str4 == null) {
                                    scg.i("Null filename");
                                    break;
                                }
                            } else if (nextName2.equals("contents")) {
                                bArr = Base64.decode(jsonReader.nextString(), 2);
                                if (bArr == null) {
                                    scg.i("Null contents");
                                    break;
                                }
                            } else {
                                jsonReader.skipValue();
                            }
                        }
                    }
                case 9:
                    eb0 eb0Var = new eb0();
                    jsonReader.beginObject();
                    while (true) {
                        if (!jsonReader.hasNext()) {
                            jsonReader.endObject();
                            obj2 = eb0Var.a();
                            break;
                        } else {
                            String nextName3 = jsonReader.nextName();
                            nextName3.getClass();
                            switch (nextName3.hashCode()) {
                                case -1536268810:
                                    if (nextName3.equals("parameterKey")) {
                                        c2 = 0;
                                        break;
                                    }
                                    c2 = 65535;
                                    break;
                                case -1027290370:
                                    if (nextName3.equals("templateVersion")) {
                                        c2 = 1;
                                        break;
                                    }
                                    c2 = 65535;
                                    break;
                                case 1098747284:
                                    if (nextName3.equals("rolloutVariant")) {
                                        c2 = 2;
                                        break;
                                    }
                                    c2 = 65535;
                                    break;
                                case 1124454216:
                                    if (nextName3.equals("parameterValue")) {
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
                                    String nextString = jsonReader.nextString();
                                    if (nextString == null) {
                                        scg.i("Null parameterKey");
                                        break;
                                    } else {
                                        eb0Var.b = nextString;
                                    }
                                case 1:
                                    eb0Var.d = jsonReader.nextLong();
                                    eb0Var.e = (byte) (eb0Var.e | 1);
                                case 2:
                                    jsonReader.beginObject();
                                    String str5 = null;
                                    String str6 = null;
                                    while (true) {
                                        if (!jsonReader.hasNext()) {
                                            jsonReader.endObject();
                                            if (str5 != null && str6 != null) {
                                                eb0Var.a = new gb0(str5, str6);
                                                break;
                                            }
                                        } else {
                                            String nextName4 = jsonReader.nextName();
                                            nextName4.getClass();
                                            if (nextName4.equals("variantId")) {
                                                str6 = jsonReader.nextString();
                                                if (str6 == null) {
                                                    scg.i("Null variantId");
                                                    break;
                                                }
                                            } else if (nextName4.equals("rolloutId")) {
                                                str5 = jsonReader.nextString();
                                                if (str5 == null) {
                                                    scg.i("Null rolloutId");
                                                    break;
                                                }
                                            } else {
                                                jsonReader.skipValue();
                                            }
                                        }
                                    }
                                    break;
                                case 3:
                                    String nextString2 = jsonReader.nextString();
                                    if (nextString2 == null) {
                                        scg.i("Null parameterValue");
                                        break;
                                    } else {
                                        eb0Var.c = nextString2;
                                    }
                                default:
                                    jsonReader.skipValue();
                            }
                        }
                    }
                    break;
                case 10:
                    jsonReader.beginObject();
                    byte b = 0;
                    int i = 0;
                    String str7 = null;
                    List list = null;
                    while (true) {
                        if (!jsonReader.hasNext()) {
                            jsonReader.endObject();
                            if (b == 1 && str7 != null && list != null) {
                                obj2 = new xa0(str7, i, list);
                                break;
                            } else {
                                StringBuilder sb3 = new StringBuilder();
                                if (str7 == null) {
                                    sb3.append(" name");
                                }
                                if ((b & 1) == 0) {
                                    sb3.append(" importance");
                                }
                                if (list == null) {
                                    sb3.append(" frames");
                                }
                                une.b(os2.o("Missing required properties:", sb3));
                                break;
                            }
                        } else {
                            String nextName5 = jsonReader.nextName();
                            nextName5.getClass();
                            switch (nextName5.hashCode()) {
                                case -1266514778:
                                    if (nextName5.equals("frames")) {
                                        c3 = 0;
                                        break;
                                    }
                                    c3 = 65535;
                                    break;
                                case 3373707:
                                    if (nextName5.equals("name")) {
                                        c3 = 1;
                                        break;
                                    }
                                    c3 = 65535;
                                    break;
                                case 2125650548:
                                    if (nextName5.equals("importance")) {
                                        c3 = 2;
                                        break;
                                    }
                                    c3 = 65535;
                                    break;
                                default:
                                    c3 = 65535;
                                    break;
                            }
                            switch (c3) {
                                case 0:
                                    list = b(jsonReader, new wn2((byte) 12));
                                    if (list == null) {
                                        scg.i("Null frames");
                                        break;
                                    }
                                case 1:
                                    str7 = jsonReader.nextString();
                                    if (str7 == null) {
                                        scg.i("Null name");
                                        break;
                                    }
                                case 2:
                                    i = jsonReader.nextInt();
                                    b = (byte) (b | 1);
                                default:
                                    jsonReader.skipValue();
                            }
                        }
                    }
                case 11:
                    jsonReader.beginObject();
                    byte b2 = 0;
                    String str8 = null;
                    String str9 = null;
                    long j = 0;
                    long j2 = 0;
                    while (true) {
                        if (!jsonReader.hasNext()) {
                            jsonReader.endObject();
                            if (b2 == 3 && str8 != null) {
                                obj2 = new ua0(str8, str9, j, j2);
                                break;
                            } else {
                                StringBuilder sb4 = new StringBuilder();
                                if ((b2 & 1) == 0) {
                                    sb4.append(" baseAddress");
                                }
                                if ((b2 & 2) == 0) {
                                    sb4.append(" size");
                                }
                                if (str8 == null) {
                                    sb4.append(" name");
                                }
                                une.b(os2.o("Missing required properties:", sb4));
                                break;
                            }
                        } else {
                            String nextName6 = jsonReader.nextName();
                            nextName6.getClass();
                            switch (nextName6.hashCode()) {
                                case 3373707:
                                    if (nextName6.equals("name")) {
                                        c4 = 0;
                                        break;
                                    }
                                    c4 = 65535;
                                    break;
                                case 3530753:
                                    if (nextName6.equals("size")) {
                                        c4 = 1;
                                        break;
                                    }
                                    c4 = 65535;
                                    break;
                                case 3601339:
                                    if (nextName6.equals("uuid")) {
                                        c4 = 2;
                                        break;
                                    }
                                    c4 = 65535;
                                    break;
                                case 1153765347:
                                    if (nextName6.equals("baseAddress")) {
                                        c4 = 3;
                                        break;
                                    }
                                    c4 = 65535;
                                    break;
                                default:
                                    c4 = 65535;
                                    break;
                            }
                            switch (c4) {
                                case 0:
                                    str8 = jsonReader.nextString();
                                    if (str8 == null) {
                                        scg.i("Null name");
                                        break;
                                    }
                                case 1:
                                    b2 = (byte) (b2 | 2);
                                    j2 = jsonReader.nextLong();
                                case 2:
                                    str9 = new String(Base64.decode(jsonReader.nextString(), 2), j03.a);
                                case 3:
                                    b2 = (byte) (b2 | 1);
                                    j = jsonReader.nextLong();
                                default:
                                    jsonReader.skipValue();
                            }
                        }
                    }
                default:
                    obj = f(jsonReader);
                    continue;
            }
            obj = obj2;
            arrayList.add(obj);
        }
        jsonReader.endArray();
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public static ea0 c(JsonReader jsonReader) {
        jsonReader.beginObject();
        String str = null;
        String str2 = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            if (nextName.equals("key")) {
                str = jsonReader.nextString();
                if (str == null) {
                    scg.i("Null key");
                    return null;
                }
            } else if (nextName.equals("value")) {
                str2 = jsonReader.nextString();
                if (str2 == null) {
                    scg.i("Null value");
                    return null;
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        if (str != null && str2 != null) {
            return new ea0(str, str2);
        }
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            sb.append(" key");
        }
        if (str2 == null) {
            sb.append(" value");
        }
        une.b(os2.o("Missing required properties:", sb));
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0281, code lost:
    
        if (r5 != null) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0283, code lost:
    
        r0.append(" name");
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0288, code lost:
    
        if (r6 != null) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x028a, code lost:
    
        r0.append(" code");
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0290, code lost:
    
        if ((r4 & 1) != 0) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0292, code lost:
    
        r0.append(" address");
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0297, code lost:
    
        une.b(os2.o("Missing required properties:", r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x029e, code lost:
    
        return r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x02c1, code lost:
    
        r0 = new java.lang.StringBuilder();
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x02c6, code lost:
    
        if (r26 != null) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x02c8, code lost:
    
        r0.append(" signal");
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x02cd, code lost:
    
        if (r27 != 0) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x02cf, code lost:
    
        r0.append(" binaries");
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x02d4, code lost:
    
        une.b(os2.o("Missing required properties:", r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x02db, code lost:
    
        return r19;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v1, types: [qa0] */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1, types: [va0] */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r23v3, types: [va0] */
    /* JADX WARN: Type inference failed for: r25v0 */
    /* JADX WARN: Type inference failed for: r25v1, types: [oz2] */
    /* JADX WARN: Type inference failed for: r25v2, types: [ha0] */
    /* JADX WARN: Type inference failed for: r25v3 */
    /* JADX WARN: Type inference failed for: r27v0 */
    /* JADX WARN: Type inference failed for: r27v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r27v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r27v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static qa0 d(JsonReader jsonReader) {
        char c;
        char c2;
        char c3;
        char c4;
        char c5;
        pa0 pa0Var = new pa0();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            switch (nextName.hashCode()) {
                case -1335157162:
                    if (nextName.equals("device")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case -259312414:
                    if (nextName.equals("rollouts")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 96801:
                    if (nextName.equals("app")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 107332:
                    if (nextName.equals("log")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 3575610:
                    if (nextName.equals(TeXSymbolParser.TYPE_ATTR)) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 55126294:
                    if (nextName.equals("timestamp")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            Object obj = null;
            switch (c) {
                case 0:
                    bb0 bb0Var = new bb0();
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String nextName2 = jsonReader.nextName();
                        nextName2.getClass();
                        switch (nextName2.hashCode()) {
                            case -1708606089:
                                if (nextName2.equals("batteryLevel")) {
                                    c2 = 0;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case -1455558134:
                                if (nextName2.equals("batteryVelocity")) {
                                    c2 = 1;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case -1439500848:
                                if (nextName2.equals("orientation")) {
                                    c2 = 2;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 279795450:
                                if (nextName2.equals("diskUsed")) {
                                    c2 = 3;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 976541947:
                                if (nextName2.equals("ramUsed")) {
                                    c2 = 4;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 1516795582:
                                if (nextName2.equals("proximityOn")) {
                                    c2 = 5;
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
                                bb0Var.a = Double.valueOf(jsonReader.nextDouble());
                                break;
                            case 1:
                                bb0Var.b = jsonReader.nextInt();
                                bb0Var.g = (byte) (bb0Var.g | 1);
                                break;
                            case 2:
                                bb0Var.d = jsonReader.nextInt();
                                bb0Var.g = (byte) (bb0Var.g | 4);
                                break;
                            case 3:
                                bb0Var.f = jsonReader.nextLong();
                                bb0Var.g = (byte) (bb0Var.g | 16);
                                break;
                            case 4:
                                bb0Var.e = jsonReader.nextLong();
                                bb0Var.g = (byte) (bb0Var.g | 8);
                                break;
                            case 5:
                                bb0Var.c = jsonReader.nextBoolean();
                                bb0Var.g = (byte) (bb0Var.g | 2);
                                break;
                            default:
                                jsonReader.skipValue();
                                break;
                        }
                    }
                    jsonReader.endObject();
                    pa0Var.e = bb0Var.a();
                    break;
                case 1:
                    jsonReader.beginObject();
                    List list = null;
                    while (jsonReader.hasNext()) {
                        String nextName3 = jsonReader.nextName();
                        nextName3.getClass();
                        if (nextName3.equals("assignments")) {
                            list = b(jsonReader, new wn2((byte) 9));
                            if (list == null) {
                                scg.i("Null rolloutAssignments");
                                return null;
                            }
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    if (list == null) {
                        une.b("Missing required properties: rolloutAssignments");
                        return null;
                    }
                    pa0Var.g = new hb0(list);
                    break;
                case 2:
                    jsonReader.beginObject();
                    ta0 ta0Var = null;
                    List list2 = null;
                    List list3 = null;
                    Boolean bool = null;
                    ab0 ab0Var = null;
                    List list4 = null;
                    boolean z = false;
                    int i = 0;
                    while (true) {
                        ?? r19 = obj;
                        if (!jsonReader.hasNext()) {
                            jsonReader.endObject();
                            if (z && ta0Var != null) {
                                pa0Var.d = new sa0(ta0Var, list2, list3, bool, ab0Var, list4, i);
                                break;
                            } else {
                                StringBuilder sb = new StringBuilder();
                                if (ta0Var == null) {
                                    sb.append(" execution");
                                }
                                if (!z) {
                                    sb.append(" uiOrientation");
                                }
                                une.b(os2.o("Missing required properties:", sb));
                                return r19;
                            }
                        } else {
                            String nextName4 = jsonReader.nextName();
                            nextName4.getClass();
                            switch (nextName4.hashCode()) {
                                case -1405314732:
                                    if (nextName4.equals("appProcessDetails")) {
                                        c3 = 0;
                                        break;
                                    }
                                    c3 = 65535;
                                    break;
                                case -1332194002:
                                    if (nextName4.equals("background")) {
                                        c3 = 1;
                                        break;
                                    }
                                    c3 = 65535;
                                    break;
                                case -1090974952:
                                    if (nextName4.equals("execution")) {
                                        c3 = 2;
                                        break;
                                    }
                                    c3 = 65535;
                                    break;
                                case -80231855:
                                    if (nextName4.equals("internalKeys")) {
                                        c3 = 3;
                                        break;
                                    }
                                    c3 = 65535;
                                    break;
                                case 555169704:
                                    if (nextName4.equals("customAttributes")) {
                                        c3 = 4;
                                        break;
                                    }
                                    c3 = 65535;
                                    break;
                                case 928737948:
                                    if (nextName4.equals("uiOrientation")) {
                                        c3 = 5;
                                        break;
                                    }
                                    c3 = 65535;
                                    break;
                                case 1847730860:
                                    if (nextName4.equals("currentProcessDetails")) {
                                        c3 = 6;
                                        break;
                                    }
                                    c3 = 65535;
                                    break;
                                default:
                                    c3 = 65535;
                                    break;
                            }
                            switch (c3) {
                                case 0:
                                    ArrayList arrayList = new ArrayList();
                                    jsonReader.beginArray();
                                    while (jsonReader.hasNext()) {
                                        arrayList.add(g(jsonReader));
                                    }
                                    jsonReader.endArray();
                                    list4 = DesugarCollections.unmodifiableList(arrayList);
                                    break;
                                case 1:
                                    bool = Boolean.valueOf(jsonReader.nextBoolean());
                                    break;
                                case 2:
                                    jsonReader.beginObject();
                                    List list5 = r19;
                                    ?? r23 = list5;
                                    ca0 ca0Var = r23;
                                    ?? r25 = ca0Var;
                                    wa0 wa0Var = r25;
                                    ?? r27 = wa0Var;
                                    while (jsonReader.hasNext()) {
                                        String nextName5 = jsonReader.nextName();
                                        nextName5.getClass();
                                        switch (nextName5.hashCode()) {
                                            case -1375141843:
                                                if (nextName5.equals("appExitInfo")) {
                                                    c4 = 0;
                                                    break;
                                                }
                                                c4 = 65535;
                                                break;
                                            case -1337936983:
                                                if (nextName5.equals("threads")) {
                                                    c4 = 1;
                                                    break;
                                                }
                                                c4 = 65535;
                                                break;
                                            case -902467928:
                                                if (nextName5.equals("signal")) {
                                                    c4 = 2;
                                                    break;
                                                }
                                                c4 = 65535;
                                                break;
                                            case 937615455:
                                                if (nextName5.equals("binaries")) {
                                                    c4 = 3;
                                                    break;
                                                }
                                                c4 = 65535;
                                                break;
                                            case 1467719157:
                                                if (nextName5.equals("profilingManagerInfo")) {
                                                    c4 = 4;
                                                    break;
                                                }
                                                c4 = 65535;
                                                break;
                                            case 1481625679:
                                                if (nextName5.equals("exception")) {
                                                    c4 = 5;
                                                    break;
                                                }
                                                c4 = 65535;
                                                break;
                                            default:
                                                c4 = 65535;
                                                break;
                                        }
                                        switch (c4) {
                                            case 0:
                                                ca0Var = a(jsonReader);
                                                break;
                                            case 1:
                                                list5 = b(jsonReader, new wn2((byte) 10));
                                                break;
                                            case 2:
                                                jsonReader.beginObject();
                                                long j = 0;
                                                byte b = 0;
                                                String str = r19;
                                                String str2 = str;
                                                while (jsonReader.hasNext()) {
                                                    String nextName6 = jsonReader.nextName();
                                                    nextName6.getClass();
                                                    switch (nextName6.hashCode()) {
                                                        case -1147692044:
                                                            if (nextName6.equals("address")) {
                                                                c5 = 0;
                                                                break;
                                                            }
                                                            c5 = 65535;
                                                            break;
                                                        case 3059181:
                                                            if (nextName6.equals("code")) {
                                                                c5 = 1;
                                                                break;
                                                            }
                                                            c5 = 65535;
                                                            break;
                                                        case 3373707:
                                                            if (nextName6.equals("name")) {
                                                                c5 = 2;
                                                                break;
                                                            }
                                                            c5 = 65535;
                                                            break;
                                                        default:
                                                            c5 = 65535;
                                                            break;
                                                    }
                                                    switch (c5) {
                                                        case 0:
                                                            b = (byte) (b | 1);
                                                            j = jsonReader.nextLong();
                                                            break;
                                                        case 1:
                                                            str2 = jsonReader.nextString();
                                                            if (str2 != null) {
                                                                break;
                                                            } else {
                                                                scg.i("Null code");
                                                                return r19;
                                                            }
                                                        case 2:
                                                            str = jsonReader.nextString();
                                                            if (str != null) {
                                                                break;
                                                            } else {
                                                                scg.i("Null name");
                                                                return r19;
                                                            }
                                                        default:
                                                            jsonReader.skipValue();
                                                            break;
                                                    }
                                                }
                                                jsonReader.endObject();
                                                if (b == 1 && str != null && str2 != null) {
                                                    wa0Var = new wa0(j, str, str2);
                                                    break;
                                                }
                                                break;
                                            case 3:
                                                r27 = b(jsonReader, new wn2((byte) 11));
                                                if (r27 != 0) {
                                                    break;
                                                } else {
                                                    scg.i("Null binaries");
                                                    return r19;
                                                }
                                            case 4:
                                                r25 = h(jsonReader);
                                                break;
                                            case 5:
                                                r23 = e(jsonReader);
                                                break;
                                            default:
                                                jsonReader.skipValue();
                                                break;
                                        }
                                    }
                                    jsonReader.endObject();
                                    if (wa0Var != null && r27 != 0) {
                                        ta0Var = new ta0(list5, r23, ca0Var, r25, wa0Var, r27);
                                        break;
                                    }
                                    break;
                                case 3:
                                    ArrayList arrayList2 = new ArrayList();
                                    jsonReader.beginArray();
                                    while (jsonReader.hasNext()) {
                                        arrayList2.add(c(jsonReader));
                                    }
                                    jsonReader.endArray();
                                    list3 = DesugarCollections.unmodifiableList(arrayList2);
                                    break;
                                case 4:
                                    ArrayList arrayList3 = new ArrayList();
                                    jsonReader.beginArray();
                                    while (jsonReader.hasNext()) {
                                        arrayList3.add(c(jsonReader));
                                    }
                                    jsonReader.endArray();
                                    list2 = DesugarCollections.unmodifiableList(arrayList3);
                                    break;
                                case 5:
                                    i = jsonReader.nextInt();
                                    z = true;
                                    break;
                                case 6:
                                    ab0Var = g(jsonReader);
                                    break;
                                default:
                                    jsonReader.skipValue();
                                    break;
                            }
                            obj = r19;
                        }
                    }
                    break;
                case 3:
                    jsonReader.beginObject();
                    String str3 = null;
                    while (jsonReader.hasNext()) {
                        if (jsonReader.nextName().equals("content")) {
                            str3 = jsonReader.nextString();
                            if (str3 == null) {
                                scg.i("Null content");
                                return null;
                            }
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    if (str3 == null) {
                        une.b("Missing required properties: content");
                        return null;
                    }
                    pa0Var.f = new db0(str3);
                    break;
                case 4:
                    String nextString = jsonReader.nextString();
                    if (nextString == null) {
                        scg.i("Null type");
                        return null;
                    }
                    pa0Var.c = nextString;
                    break;
                case 5:
                    pa0Var.b = jsonReader.nextLong();
                    pa0Var.a = (byte) (pa0Var.a | 1);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return pa0Var.a();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0046, code lost:
    
        if (r3.equals("reason") == false) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static va0 e(JsonReader jsonReader) {
        jsonReader.beginObject();
        byte b = 0;
        int i = 0;
        String str = null;
        String str2 = null;
        List list = null;
        va0 va0Var = null;
        while (true) {
            char c = 1;
            if (!jsonReader.hasNext()) {
                jsonReader.endObject();
                if (b == 1 && str != null && list != null) {
                    return new va0(str, str2, list, va0Var, i);
                }
                StringBuilder sb = new StringBuilder();
                if (str == null) {
                    sb.append(" type");
                }
                if (list == null) {
                    sb.append(" frames");
                }
                if ((b & 1) == 0) {
                    sb.append(" overflowCount");
                }
                une.b(os2.o("Missing required properties:", sb));
                return null;
            }
            String nextName = jsonReader.nextName();
            nextName.getClass();
            switch (nextName.hashCode()) {
                case -1266514778:
                    if (nextName.equals("frames")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case -934964668:
                    break;
                case 3575610:
                    if (nextName.equals(TeXSymbolParser.TYPE_ATTR)) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 91997906:
                    if (nextName.equals("causedBy")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 581754413:
                    if (nextName.equals("overflowCount")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    list = b(jsonReader, new wn2((byte) 12));
                    if (list != null) {
                        break;
                    } else {
                        scg.i("Null frames");
                        return null;
                    }
                case 1:
                    str2 = jsonReader.nextString();
                    break;
                case 2:
                    str = jsonReader.nextString();
                    if (str != null) {
                        break;
                    } else {
                        scg.i("Null type");
                        return null;
                    }
                case 3:
                    va0Var = e(jsonReader);
                    break;
                case 4:
                    i = jsonReader.nextInt();
                    b = (byte) (b | 1);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
    }

    public static za0 f(JsonReader jsonReader) {
        ya0 ya0Var = new ya0();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            switch (nextName) {
                case "offset":
                    ya0Var.d = jsonReader.nextLong();
                    ya0Var.f = (byte) (ya0Var.f | 2);
                    break;
                case "symbol":
                    String nextString = jsonReader.nextString();
                    if (nextString == null) {
                        scg.i("Null symbol");
                        return null;
                    }
                    ya0Var.b = nextString;
                    break;
                case "pc":
                    ya0Var.a = jsonReader.nextLong();
                    ya0Var.f = (byte) (ya0Var.f | 1);
                    break;
                case "file":
                    ya0Var.c = jsonReader.nextString();
                    break;
                case "importance":
                    ya0Var.e = jsonReader.nextInt();
                    ya0Var.f = (byte) (ya0Var.f | 4);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return ya0Var.a();
    }

    public static ab0 g(JsonReader jsonReader) {
        oh5 oh5Var = new oh5();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            switch (nextName) {
                case "pid":
                    oh5Var.a = jsonReader.nextInt();
                    oh5Var.d = (byte) (oh5Var.d | 1);
                    break;
                case "processName":
                    String nextString = jsonReader.nextString();
                    if (nextString == null) {
                        scg.i("Null processName");
                        return null;
                    }
                    oh5Var.e = nextString;
                    break;
                case "defaultProcess":
                    oh5Var.c = jsonReader.nextBoolean();
                    oh5Var.d = (byte) (oh5Var.d | 4);
                    break;
                case "importance":
                    oh5Var.b = jsonReader.nextInt();
                    oh5Var.d = (byte) (oh5Var.d | 2);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return oh5Var.a();
    }

    public static ha0 h(JsonReader jsonReader) {
        jsonReader.beginObject();
        ia0 ia0Var = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            if (nextName.equals("profilingTrigger")) {
                jsonReader.beginObject();
                boolean z = false;
                int i = 0;
                while (jsonReader.hasNext()) {
                    String nextName2 = jsonReader.nextName();
                    nextName2.getClass();
                    if (nextName2.equals("trigger")) {
                        i = jsonReader.nextInt();
                        z = true;
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                if (!z) {
                    une.b("Missing required properties: trigger");
                    return null;
                }
                ia0Var = new ia0(i);
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        if (ia0Var != null) {
            return new ha0(ia0Var);
        }
        une.b("Missing required properties: profilingTrigger");
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static z90 i(JsonReader jsonReader) {
        char c;
        char c2;
        char c3;
        boolean z;
        char c4;
        Charset charset = j03.a;
        y90 y90Var = new y90();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            switch (nextName.hashCode()) {
                case -2118372775:
                    if (nextName.equals("ndkPayload")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case -1962630338:
                    if (nextName.equals("sdkVersion")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case -1907185581:
                    if (nextName.equals("appQualitySessionId")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case -1375141843:
                    if (nextName.equals("appExitInfo")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case -911706486:
                    if (nextName.equals("buildVersion")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case -401988390:
                    if (nextName.equals("firebaseAuthenticationToken")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 344431858:
                    if (nextName.equals("gmpAppId")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case 719853845:
                    if (nextName.equals("installationUuid")) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case 1047652060:
                    if (nextName.equals("firebaseInstallationId")) {
                        c = '\b';
                        break;
                    }
                    c = 65535;
                    break;
                case 1874684019:
                    if (nextName.equals("platform")) {
                        c = '\t';
                        break;
                    }
                    c = 65535;
                    break;
                case 1975623094:
                    if (nextName.equals("displayVersion")) {
                        c = '\n';
                        break;
                    }
                    c = 65535;
                    break;
                case 1984987798:
                    if (nextName.equals("session")) {
                        c = 11;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    jsonReader.beginObject();
                    List list = null;
                    String str = null;
                    while (jsonReader.hasNext()) {
                        String nextName2 = jsonReader.nextName();
                        nextName2.getClass();
                        if (nextName2.equals("files")) {
                            list = b(jsonReader, new wn2((byte) 8));
                            if (list == null) {
                                scg.i("Null files");
                                return null;
                            }
                        } else if (nextName2.equals("orgId")) {
                            str = jsonReader.nextString();
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    if (list == null) {
                        une.b("Missing required properties: files");
                        return null;
                    }
                    y90Var.k = new fa0(str, list);
                    break;
                case 1:
                    String nextString = jsonReader.nextString();
                    if (nextString == null) {
                        scg.i("Null sdkVersion");
                        return null;
                    }
                    y90Var.a = nextString;
                    break;
                case 2:
                    y90Var.g = jsonReader.nextString();
                    break;
                case 3:
                    y90Var.l = a(jsonReader);
                    break;
                case 4:
                    String nextString2 = jsonReader.nextString();
                    if (nextString2 == null) {
                        scg.i("Null buildVersion");
                        return null;
                    }
                    y90Var.h = nextString2;
                    break;
                case 5:
                    y90Var.f = jsonReader.nextString();
                    break;
                case 6:
                    String nextString3 = jsonReader.nextString();
                    if (nextString3 == null) {
                        scg.i("Null gmpAppId");
                        return null;
                    }
                    y90Var.b = nextString3;
                    break;
                case 7:
                    String nextString4 = jsonReader.nextString();
                    if (nextString4 == null) {
                        scg.i("Null installationUuid");
                        return null;
                    }
                    y90Var.d = nextString4;
                    break;
                case '\b':
                    y90Var.e = jsonReader.nextString();
                    break;
                case '\t':
                    y90Var.c = jsonReader.nextInt();
                    y90Var.m = (byte) (y90Var.m | 1);
                    break;
                case '\n':
                    String nextString5 = jsonReader.nextString();
                    if (nextString5 == null) {
                        scg.i("Null displayVersion");
                        return null;
                    }
                    y90Var.i = nextString5;
                    break;
                case 11:
                    ja0 ja0Var = new ja0();
                    ja0Var.f = false;
                    ja0Var.m = (byte) (ja0Var.m | 2);
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String nextName3 = jsonReader.nextName();
                        nextName3.getClass();
                        switch (nextName3.hashCode()) {
                            case -2128794476:
                                if (nextName3.equals("startedAt")) {
                                    c2 = 0;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case -1907185581:
                                if (nextName3.equals("appQualitySessionId")) {
                                    c2 = 1;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case -1618432855:
                                if (nextName3.equals("identifier")) {
                                    c2 = 2;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case -1606742899:
                                if (nextName3.equals("endedAt")) {
                                    c2 = 3;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case -1335157162:
                                if (nextName3.equals("device")) {
                                    c2 = 4;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case -1291329255:
                                if (nextName3.equals("events")) {
                                    c2 = 5;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 3556:
                                if (nextName3.equals("os")) {
                                    c2 = 6;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 96801:
                                if (nextName3.equals("app")) {
                                    c2 = 7;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 3599307:
                                if (nextName3.equals("user")) {
                                    c2 = '\b';
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 286956243:
                                if (nextName3.equals("generator")) {
                                    c2 = '\t';
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 1025385094:
                                if (nextName3.equals("crashed")) {
                                    c2 = '\n';
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 2047016109:
                                if (nextName3.equals("generatorType")) {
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
                                ja0Var.d = jsonReader.nextLong();
                                ja0Var.m = (byte) (ja0Var.m | 1);
                                break;
                            case 1:
                                ja0Var.c = jsonReader.nextString();
                                break;
                            case 2:
                                ja0Var.b = new String(Base64.decode(jsonReader.nextString(), 2), j03.a);
                                break;
                            case 3:
                                ja0Var.e = Long.valueOf(jsonReader.nextLong());
                                break;
                            case 4:
                                na0 na0Var = new na0();
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String nextName4 = jsonReader.nextName();
                                    nextName4.getClass();
                                    switch (nextName4.hashCode()) {
                                        case -1981332476:
                                            if (nextName4.equals("simulator")) {
                                                c3 = 0;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case -1969347631:
                                            if (nextName4.equals("manufacturer")) {
                                                c3 = 1;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case 112670:
                                            if (nextName4.equals("ram")) {
                                                c3 = 2;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case 3002454:
                                            if (nextName4.equals("arch")) {
                                                c3 = 3;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case 81784169:
                                            if (nextName4.equals("diskSpace")) {
                                                c3 = 4;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case 94848180:
                                            if (nextName4.equals("cores")) {
                                                c3 = 5;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case 104069929:
                                            if (nextName4.equals("model")) {
                                                c3 = 6;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case 109757585:
                                            if (nextName4.equals("state")) {
                                                c3 = 7;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case 2078953423:
                                            if (nextName4.equals("modelClass")) {
                                                c3 = '\b';
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        default:
                                            c3 = 65535;
                                            break;
                                    }
                                    switch (c3) {
                                        case 0:
                                            na0Var.f = jsonReader.nextBoolean();
                                            na0Var.j = (byte) (na0Var.j | 16);
                                            break;
                                        case 1:
                                            String nextString6 = jsonReader.nextString();
                                            if (nextString6 == null) {
                                                scg.i("Null manufacturer");
                                                return null;
                                            }
                                            na0Var.h = nextString6;
                                            break;
                                        case 2:
                                            na0Var.d = jsonReader.nextLong();
                                            na0Var.j = (byte) (na0Var.j | 4);
                                            break;
                                        case 3:
                                            na0Var.a = jsonReader.nextInt();
                                            na0Var.j = (byte) (na0Var.j | 1);
                                            break;
                                        case 4:
                                            na0Var.e = jsonReader.nextLong();
                                            na0Var.j = (byte) (na0Var.j | 8);
                                            break;
                                        case 5:
                                            na0Var.c = jsonReader.nextInt();
                                            na0Var.j = (byte) (na0Var.j | 2);
                                            break;
                                        case 6:
                                            String nextString7 = jsonReader.nextString();
                                            if (nextString7 == null) {
                                                scg.i("Null model");
                                                return null;
                                            }
                                            na0Var.b = nextString7;
                                            break;
                                        case 7:
                                            na0Var.g = jsonReader.nextInt();
                                            na0Var.j = (byte) (na0Var.j | 32);
                                            break;
                                        case '\b':
                                            String nextString8 = jsonReader.nextString();
                                            if (nextString8 == null) {
                                                scg.i("Null modelClass");
                                                return null;
                                            }
                                            na0Var.i = nextString8;
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                ja0Var.j = na0Var.a();
                                break;
                            case 5:
                                ArrayList arrayList = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    arrayList.add(d(jsonReader));
                                }
                                jsonReader.endArray();
                                ja0Var.k = DesugarCollections.unmodifiableList(arrayList);
                                break;
                            case 6:
                                ib0 ib0Var = new ib0();
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String nextName5 = jsonReader.nextName();
                                    nextName5.getClass();
                                    switch (nextName5.hashCode()) {
                                        case -911706486:
                                            if (nextName5.equals("buildVersion")) {
                                                z = false;
                                                break;
                                            }
                                            z = -1;
                                            break;
                                        case -293026577:
                                            if (nextName5.equals("jailbroken")) {
                                                z = true;
                                                break;
                                            }
                                            z = -1;
                                            break;
                                        case 351608024:
                                            if (nextName5.equals("version")) {
                                                z = 2;
                                                break;
                                            }
                                            z = -1;
                                            break;
                                        case 1874684019:
                                            if (nextName5.equals("platform")) {
                                                z = 3;
                                                break;
                                            }
                                            z = -1;
                                            break;
                                        default:
                                            z = -1;
                                            break;
                                    }
                                    switch (z) {
                                        case false:
                                            String nextString9 = jsonReader.nextString();
                                            if (nextString9 == null) {
                                                scg.i("Null buildVersion");
                                                return null;
                                            }
                                            ib0Var.c = nextString9;
                                            break;
                                        case true:
                                            ib0Var.d = jsonReader.nextBoolean();
                                            ib0Var.e = (byte) (ib0Var.e | 2);
                                            break;
                                        case true:
                                            String nextString10 = jsonReader.nextString();
                                            if (nextString10 == null) {
                                                scg.i("Null version");
                                                return null;
                                            }
                                            ib0Var.b = nextString10;
                                            break;
                                        case true:
                                            ib0Var.a = jsonReader.nextInt();
                                            ib0Var.e = (byte) (ib0Var.e | 1);
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                ja0Var.i = ib0Var.a();
                                break;
                            case 7:
                                jsonReader.beginObject();
                                String str2 = null;
                                String str3 = null;
                                String str4 = null;
                                String str5 = null;
                                String str6 = null;
                                String str7 = null;
                                while (jsonReader.hasNext()) {
                                    String nextName6 = jsonReader.nextName();
                                    nextName6.getClass();
                                    switch (nextName6.hashCode()) {
                                        case -1618432855:
                                            if (nextName6.equals("identifier")) {
                                                c4 = 0;
                                                break;
                                            }
                                            c4 = 65535;
                                            break;
                                        case -519438642:
                                            if (nextName6.equals("developmentPlatform")) {
                                                c4 = 1;
                                                break;
                                            }
                                            c4 = 65535;
                                            break;
                                        case 213652010:
                                            if (nextName6.equals("developmentPlatformVersion")) {
                                                c4 = 2;
                                                break;
                                            }
                                            c4 = 65535;
                                            break;
                                        case 351608024:
                                            if (nextName6.equals("version")) {
                                                c4 = 3;
                                                break;
                                            }
                                            c4 = 65535;
                                            break;
                                        case 719853845:
                                            if (nextName6.equals("installationUuid")) {
                                                c4 = 4;
                                                break;
                                            }
                                            c4 = 65535;
                                            break;
                                        case 1975623094:
                                            if (nextName6.equals("displayVersion")) {
                                                c4 = 5;
                                                break;
                                            }
                                            c4 = 65535;
                                            break;
                                        default:
                                            c4 = 65535;
                                            break;
                                    }
                                    switch (c4) {
                                        case 0:
                                            str7 = jsonReader.nextString();
                                            if (str7 != null) {
                                                break;
                                            } else {
                                                scg.i("Null identifier");
                                                return null;
                                            }
                                        case 1:
                                            str5 = jsonReader.nextString();
                                            break;
                                        case 2:
                                            str6 = jsonReader.nextString();
                                            break;
                                        case 3:
                                            str2 = jsonReader.nextString();
                                            if (str2 != null) {
                                                break;
                                            } else {
                                                scg.i("Null version");
                                                return null;
                                            }
                                        case 4:
                                            str4 = jsonReader.nextString();
                                            break;
                                        case 5:
                                            str3 = jsonReader.nextString();
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                if (str7 != null && str2 != null) {
                                    ja0Var.g = new la0(str7, str2, str3, str4, str5, str6);
                                    break;
                                } else {
                                    StringBuilder sb = new StringBuilder();
                                    if (str7 == null) {
                                        sb.append(" identifier");
                                    }
                                    if (str2 == null) {
                                        sb.append(" version");
                                    }
                                    une.b(os2.o("Missing required properties:", sb));
                                    return null;
                                }
                            case '\b':
                                jsonReader.beginObject();
                                String str8 = null;
                                while (jsonReader.hasNext()) {
                                    if (jsonReader.nextName().equals("identifier")) {
                                        str8 = jsonReader.nextString();
                                        if (str8 == null) {
                                            scg.i("Null identifier");
                                            return null;
                                        }
                                    } else {
                                        jsonReader.skipValue();
                                    }
                                }
                                jsonReader.endObject();
                                if (str8 == null) {
                                    une.b("Missing required properties: identifier");
                                    return null;
                                }
                                ja0Var.h = new kb0(str8);
                                break;
                            case '\t':
                                String nextString11 = jsonReader.nextString();
                                if (nextString11 == null) {
                                    scg.i("Null generator");
                                    return null;
                                }
                                ja0Var.a = nextString11;
                                break;
                            case '\n':
                                ja0Var.f = jsonReader.nextBoolean();
                                ja0Var.m = (byte) (ja0Var.m | 2);
                                break;
                            case 11:
                                ja0Var.l = jsonReader.nextInt();
                                ja0Var.m = (byte) (ja0Var.m | 4);
                                break;
                            default:
                                jsonReader.skipValue();
                                break;
                        }
                    }
                    jsonReader.endObject();
                    y90Var.j = ja0Var.a();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return y90Var.a();
    }

    public static z90 j(String str) {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                z90 i = i(jsonReader);
                jsonReader.close();
                return i;
            } finally {
            }
        } catch (IllegalStateException e) {
            throw new IOException(e);
        }
    }
}
