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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class a23 {
    public static final zd3 a;

    static {
        s36 s36Var = new s36();
        v70 v70Var = v70.a;
        s36Var.a(y13.class, v70Var);
        s36Var.a(ea0.class, v70Var);
        d80 d80Var = d80.a;
        s36Var.a(x13.class, d80Var);
        s36Var.a(pa0.class, d80Var);
        a80 a80Var = a80.a;
        s36Var.a(f13.class, a80Var);
        s36Var.a(qa0.class, a80Var);
        b80 b80Var = b80.a;
        s36Var.a(e13.class, b80Var);
        s36Var.a(ra0.class, b80Var);
        t80 t80Var = t80.a;
        s36Var.a(w13.class, t80Var);
        s36Var.a(pb0.class, t80Var);
        s80 s80Var = s80.a;
        s36Var.a(v13.class, s80Var);
        s36Var.a(ob0.class, s80Var);
        c80 c80Var = c80.a;
        s36Var.a(g13.class, c80Var);
        s36Var.a(ta0.class, c80Var);
        n80 n80Var = n80.a;
        s36Var.a(u13.class, n80Var);
        s36Var.a(va0.class, n80Var);
        e80 e80Var = e80.a;
        s36Var.a(o13.class, e80Var);
        s36Var.a(xa0.class, e80Var);
        g80 g80Var = g80.a;
        s36Var.a(m13.class, g80Var);
        s36Var.a(ya0.class, g80Var);
        j80 j80Var = j80.a;
        s36Var.a(l13.class, j80Var);
        s36Var.a(cb0.class, j80Var);
        k80 k80Var = k80.a;
        s36Var.a(k13.class, k80Var);
        s36Var.a(eb0.class, k80Var);
        h80 h80Var = h80.a;
        s36Var.a(i13.class, h80Var);
        s36Var.a(ab0.class, h80Var);
        t70 t70Var = t70.a;
        s36Var.a(y03.class, t70Var);
        s36Var.a(ha0.class, t70Var);
        s70 s70Var = s70.a;
        s36Var.a(x03.class, s70Var);
        s36Var.a(ia0.class, s70Var);
        y70 y70Var = y70.a;
        s36Var.a(d13.class, y70Var);
        s36Var.a(ma0.class, y70Var);
        z70 z70Var = z70.a;
        s36Var.a(c13.class, z70Var);
        s36Var.a(na0.class, z70Var);
        i80 i80Var = i80.a;
        s36Var.a(j13.class, i80Var);
        s36Var.a(bb0.class, i80Var);
        f80 f80Var = f80.a;
        s36Var.a(h13.class, f80Var);
        s36Var.a(za0.class, f80Var);
        u70 u70Var = u70.a;
        s36Var.a(z03.class, u70Var);
        s36Var.a(ja0.class, u70Var);
        l80 l80Var = l80.a;
        s36Var.a(n13.class, l80Var);
        s36Var.a(fb0.class, l80Var);
        m80 m80Var = m80.a;
        s36Var.a(p13.class, m80Var);
        s36Var.a(hb0.class, m80Var);
        o80 o80Var = o80.a;
        s36Var.a(q13.class, o80Var);
        s36Var.a(ib0.class, o80Var);
        r80 r80Var = r80.a;
        s36Var.a(t13.class, r80Var);
        s36Var.a(mb0.class, r80Var);
        p80 p80Var = p80.a;
        s36Var.a(s13.class, p80Var);
        s36Var.a(kb0.class, p80Var);
        q80 q80Var = q80.a;
        s36Var.a(r13.class, q80Var);
        s36Var.a(lb0.class, q80Var);
        w70 w70Var = w70.a;
        s36Var.a(b13.class, w70Var);
        s36Var.a(ka0.class, w70Var);
        x70 x70Var = x70.a;
        s36Var.a(a13.class, x70Var);
        s36Var.a(la0.class, x70Var);
        s36Var.d = true;
        a = new zd3((Object) s36Var, (byte) 21);
    }

    public static ha0 a(JsonReader jsonReader) {
        ga0 ga0Var = new ga0();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            switch (nextName) {
                case "buildIdMappingForArch":
                    ga0Var.i = b(jsonReader, new kp2((byte) 7));
                    break;
                case "pid":
                    ga0Var.a = jsonReader.nextInt();
                    ga0Var.j = (byte) (ga0Var.j | 1);
                    break;
                case "pss":
                    ga0Var.e = jsonReader.nextLong();
                    ga0Var.j = (byte) (ga0Var.j | 8);
                    break;
                case "rss":
                    ga0Var.f = jsonReader.nextLong();
                    ga0Var.j = (byte) (ga0Var.j | 16);
                    break;
                case "timestamp":
                    ga0Var.g = jsonReader.nextLong();
                    ga0Var.j = (byte) (ga0Var.j | 32);
                    break;
                case "processName":
                    String nextString = jsonReader.nextString();
                    if (nextString == null) {
                        i3g.j("Null processName");
                        return null;
                    }
                    ga0Var.b = nextString;
                    break;
                case "reasonCode":
                    ga0Var.c = jsonReader.nextInt();
                    ga0Var.j = (byte) (ga0Var.j | 2);
                    break;
                case "traceFile":
                    ga0Var.h = jsonReader.nextString();
                    break;
                case "importance":
                    ga0Var.d = jsonReader.nextInt();
                    ga0Var.j = (byte) (ga0Var.j | 4);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return ga0Var.a();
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
    
        rfe.b(eu2.o("Missing required properties:", r2));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List b(JsonReader jsonReader, kp2 kp2Var) {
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
            switch (kp2Var.a) {
                case 7:
                    jsonReader.beginObject();
                    String str = null;
                    String str2 = null;
                    String str3 = null;
                    while (true) {
                        if (!jsonReader.hasNext()) {
                            jsonReader.endObject();
                            if (str != null && str2 != null && str3 != null) {
                                obj2 = new ia0(str, str2, str3);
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
                                rfe.b(eu2.o("Missing required properties:", sb));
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
                                        i3g.j("Null libraryName");
                                        break;
                                    }
                                case 1:
                                    str = jsonReader.nextString();
                                    if (str == null) {
                                        i3g.j("Null arch");
                                        break;
                                    }
                                case 2:
                                    str3 = jsonReader.nextString();
                                    if (str3 == null) {
                                        i3g.j("Null buildId");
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
                                obj2 = new la0(str4, bArr);
                                break;
                            } else {
                                StringBuilder sb2 = new StringBuilder();
                                if (str4 == null) {
                                    sb2.append(" filename");
                                }
                                if (bArr == null) {
                                    sb2.append(" contents");
                                }
                                rfe.b(eu2.o("Missing required properties:", sb2));
                                break;
                            }
                        } else {
                            String nextName2 = jsonReader.nextName();
                            nextName2.getClass();
                            if (nextName2.equals("filename")) {
                                str4 = jsonReader.nextString();
                                if (str4 == null) {
                                    i3g.j("Null filename");
                                    break;
                                }
                            } else if (nextName2.equals("contents")) {
                                bArr = Base64.decode(jsonReader.nextString(), 2);
                                if (bArr == null) {
                                    i3g.j("Null contents");
                                    break;
                                }
                            } else {
                                jsonReader.skipValue();
                            }
                        }
                    }
                case 9:
                    jb0 jb0Var = new jb0();
                    jsonReader.beginObject();
                    while (true) {
                        if (!jsonReader.hasNext()) {
                            jsonReader.endObject();
                            obj2 = jb0Var.a();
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
                                        i3g.j("Null parameterKey");
                                        break;
                                    } else {
                                        jb0Var.b = nextString;
                                    }
                                case 1:
                                    jb0Var.d = jsonReader.nextLong();
                                    jb0Var.e = (byte) (jb0Var.e | 1);
                                case 2:
                                    jsonReader.beginObject();
                                    String str5 = null;
                                    String str6 = null;
                                    while (true) {
                                        if (!jsonReader.hasNext()) {
                                            jsonReader.endObject();
                                            if (str5 != null && str6 != null) {
                                                jb0Var.a = new lb0(str5, str6);
                                                break;
                                            }
                                        } else {
                                            String nextName4 = jsonReader.nextName();
                                            nextName4.getClass();
                                            if (nextName4.equals("variantId")) {
                                                str6 = jsonReader.nextString();
                                                if (str6 == null) {
                                                    i3g.j("Null variantId");
                                                    break;
                                                }
                                            } else if (nextName4.equals("rolloutId")) {
                                                str5 = jsonReader.nextString();
                                                if (str5 == null) {
                                                    i3g.j("Null rolloutId");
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
                                        i3g.j("Null parameterValue");
                                        break;
                                    } else {
                                        jb0Var.c = nextString2;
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
                                obj2 = new cb0(str7, i, list);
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
                                rfe.b(eu2.o("Missing required properties:", sb3));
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
                                    list = b(jsonReader, new kp2((byte) 12));
                                    if (list == null) {
                                        i3g.j("Null frames");
                                        break;
                                    }
                                case 1:
                                    str7 = jsonReader.nextString();
                                    if (str7 == null) {
                                        i3g.j("Null name");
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
                                obj2 = new za0(str8, str9, j, j2);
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
                                rfe.b(eu2.o("Missing required properties:", sb4));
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
                                        i3g.j("Null name");
                                        break;
                                    }
                                case 1:
                                    b2 = (byte) (b2 | 2);
                                    j2 = jsonReader.nextLong();
                                case 2:
                                    str9 = new String(Base64.decode(jsonReader.nextString(), 2), y13.a);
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

    public static ja0 c(JsonReader jsonReader) {
        jsonReader.beginObject();
        String str = null;
        String str2 = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            if (nextName.equals("key")) {
                str = jsonReader.nextString();
                if (str == null) {
                    i3g.j("Null key");
                    return null;
                }
            } else if (nextName.equals("value")) {
                str2 = jsonReader.nextString();
                if (str2 == null) {
                    i3g.j("Null value");
                    return null;
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        if (str != null && str2 != null) {
            return new ja0(str, str2);
        }
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            sb.append(" key");
        }
        if (str2 == null) {
            sb.append(" value");
        }
        rfe.b(eu2.o("Missing required properties:", sb));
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
    
        rfe.b(eu2.o("Missing required properties:", r0));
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
    
        rfe.b(eu2.o("Missing required properties:", r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x02db, code lost:
    
        return r19;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v1, types: [va0] */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1, types: [ab0] */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r23v3, types: [ab0] */
    /* JADX WARN: Type inference failed for: r25v0 */
    /* JADX WARN: Type inference failed for: r25v1, types: [d13] */
    /* JADX WARN: Type inference failed for: r25v2, types: [ma0] */
    /* JADX WARN: Type inference failed for: r25v3 */
    /* JADX WARN: Type inference failed for: r27v0 */
    /* JADX WARN: Type inference failed for: r27v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r27v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r27v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static va0 d(JsonReader jsonReader) {
        char c;
        char c2;
        char c3;
        char c4;
        char c5;
        ua0 ua0Var = new ua0();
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
                    gb0 gb0Var = new gb0();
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
                                gb0Var.a = Double.valueOf(jsonReader.nextDouble());
                                break;
                            case 1:
                                gb0Var.b = jsonReader.nextInt();
                                gb0Var.g = (byte) (gb0Var.g | 1);
                                break;
                            case 2:
                                gb0Var.d = jsonReader.nextInt();
                                gb0Var.g = (byte) (gb0Var.g | 4);
                                break;
                            case 3:
                                gb0Var.f = jsonReader.nextLong();
                                gb0Var.g = (byte) (gb0Var.g | 16);
                                break;
                            case 4:
                                gb0Var.e = jsonReader.nextLong();
                                gb0Var.g = (byte) (gb0Var.g | 8);
                                break;
                            case 5:
                                gb0Var.c = jsonReader.nextBoolean();
                                gb0Var.g = (byte) (gb0Var.g | 2);
                                break;
                            default:
                                jsonReader.skipValue();
                                break;
                        }
                    }
                    jsonReader.endObject();
                    ua0Var.e = gb0Var.a();
                    break;
                case 1:
                    jsonReader.beginObject();
                    List list = null;
                    while (jsonReader.hasNext()) {
                        String nextName3 = jsonReader.nextName();
                        nextName3.getClass();
                        if (nextName3.equals("assignments")) {
                            list = b(jsonReader, new kp2((byte) 9));
                            if (list == null) {
                                i3g.j("Null rolloutAssignments");
                                return null;
                            }
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    if (list == null) {
                        rfe.b("Missing required properties: rolloutAssignments");
                        return null;
                    }
                    ua0Var.g = new mb0(list);
                    break;
                case 2:
                    jsonReader.beginObject();
                    ya0 ya0Var = null;
                    List list2 = null;
                    List list3 = null;
                    Boolean bool = null;
                    fb0 fb0Var = null;
                    List list4 = null;
                    boolean z = false;
                    int i = 0;
                    while (true) {
                        ?? r19 = obj;
                        if (!jsonReader.hasNext()) {
                            jsonReader.endObject();
                            if (z && ya0Var != null) {
                                ua0Var.d = new xa0(ya0Var, list2, list3, bool, fb0Var, list4, i);
                                break;
                            } else {
                                StringBuilder sb = new StringBuilder();
                                if (ya0Var == null) {
                                    sb.append(" execution");
                                }
                                if (!z) {
                                    sb.append(" uiOrientation");
                                }
                                rfe.b(eu2.o("Missing required properties:", sb));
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
                                    ha0 ha0Var = r23;
                                    ?? r25 = ha0Var;
                                    bb0 bb0Var = r25;
                                    ?? r27 = bb0Var;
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
                                                ha0Var = a(jsonReader);
                                                break;
                                            case 1:
                                                list5 = b(jsonReader, new kp2((byte) 10));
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
                                                                i3g.j("Null code");
                                                                return r19;
                                                            }
                                                        case 2:
                                                            str = jsonReader.nextString();
                                                            if (str != null) {
                                                                break;
                                                            } else {
                                                                i3g.j("Null name");
                                                                return r19;
                                                            }
                                                        default:
                                                            jsonReader.skipValue();
                                                            break;
                                                    }
                                                }
                                                jsonReader.endObject();
                                                if (b == 1 && str != null && str2 != null) {
                                                    bb0Var = new bb0(j, str, str2);
                                                    break;
                                                }
                                                break;
                                            case 3:
                                                r27 = b(jsonReader, new kp2((byte) 11));
                                                if (r27 != 0) {
                                                    break;
                                                } else {
                                                    i3g.j("Null binaries");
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
                                    if (bb0Var != null && r27 != 0) {
                                        ya0Var = new ya0(list5, r23, ha0Var, r25, bb0Var, r27);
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
                                    fb0Var = g(jsonReader);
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
                                i3g.j("Null content");
                                return null;
                            }
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    if (str3 == null) {
                        rfe.b("Missing required properties: content");
                        return null;
                    }
                    ua0Var.f = new ib0(str3);
                    break;
                case 4:
                    String nextString = jsonReader.nextString();
                    if (nextString == null) {
                        i3g.j("Null type");
                        return null;
                    }
                    ua0Var.c = nextString;
                    break;
                case 5:
                    ua0Var.b = jsonReader.nextLong();
                    ua0Var.a = (byte) (ua0Var.a | 1);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return ua0Var.a();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0046, code lost:
    
        if (r3.equals("reason") == false) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ab0 e(JsonReader jsonReader) {
        jsonReader.beginObject();
        byte b = 0;
        int i = 0;
        String str = null;
        String str2 = null;
        List list = null;
        ab0 ab0Var = null;
        while (true) {
            char c = 1;
            if (!jsonReader.hasNext()) {
                jsonReader.endObject();
                if (b == 1 && str != null && list != null) {
                    return new ab0(str, str2, list, ab0Var, i);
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
                rfe.b(eu2.o("Missing required properties:", sb));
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
                    list = b(jsonReader, new kp2((byte) 12));
                    if (list != null) {
                        break;
                    } else {
                        i3g.j("Null frames");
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
                        i3g.j("Null type");
                        return null;
                    }
                case 3:
                    ab0Var = e(jsonReader);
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

    public static eb0 f(JsonReader jsonReader) {
        db0 db0Var = new db0();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            switch (nextName) {
                case "offset":
                    db0Var.d = jsonReader.nextLong();
                    db0Var.f = (byte) (db0Var.f | 2);
                    break;
                case "symbol":
                    String nextString = jsonReader.nextString();
                    if (nextString == null) {
                        i3g.j("Null symbol");
                        return null;
                    }
                    db0Var.b = nextString;
                    break;
                case "pc":
                    db0Var.a = jsonReader.nextLong();
                    db0Var.f = (byte) (db0Var.f | 1);
                    break;
                case "file":
                    db0Var.c = jsonReader.nextString();
                    break;
                case "importance":
                    db0Var.e = jsonReader.nextInt();
                    db0Var.f = (byte) (db0Var.f | 4);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return db0Var.a();
    }

    public static fb0 g(JsonReader jsonReader) {
        qk5 qk5Var = new qk5();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            switch (nextName) {
                case "pid":
                    qk5Var.a = jsonReader.nextInt();
                    qk5Var.d = (byte) (qk5Var.d | 1);
                    break;
                case "processName":
                    String nextString = jsonReader.nextString();
                    if (nextString == null) {
                        i3g.j("Null processName");
                        return null;
                    }
                    qk5Var.e = nextString;
                    break;
                case "defaultProcess":
                    qk5Var.c = jsonReader.nextBoolean();
                    qk5Var.d = (byte) (qk5Var.d | 4);
                    break;
                case "importance":
                    qk5Var.b = jsonReader.nextInt();
                    qk5Var.d = (byte) (qk5Var.d | 2);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return qk5Var.a();
    }

    public static ma0 h(JsonReader jsonReader) {
        jsonReader.beginObject();
        na0 na0Var = null;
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
                    rfe.b("Missing required properties: trigger");
                    return null;
                }
                na0Var = new na0(i);
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        if (na0Var != null) {
            return new ma0(na0Var);
        }
        rfe.b("Missing required properties: profilingTrigger");
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static ea0 i(JsonReader jsonReader) {
        char c;
        char c2;
        char c3;
        boolean z;
        char c4;
        Charset charset = y13.a;
        da0 da0Var = new da0();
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
                            list = b(jsonReader, new kp2((byte) 8));
                            if (list == null) {
                                i3g.j("Null files");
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
                        rfe.b("Missing required properties: files");
                        return null;
                    }
                    da0Var.k = new ka0(str, list);
                    break;
                case 1:
                    String nextString = jsonReader.nextString();
                    if (nextString == null) {
                        i3g.j("Null sdkVersion");
                        return null;
                    }
                    da0Var.a = nextString;
                    break;
                case 2:
                    da0Var.g = jsonReader.nextString();
                    break;
                case 3:
                    da0Var.l = a(jsonReader);
                    break;
                case 4:
                    String nextString2 = jsonReader.nextString();
                    if (nextString2 == null) {
                        i3g.j("Null buildVersion");
                        return null;
                    }
                    da0Var.h = nextString2;
                    break;
                case 5:
                    da0Var.f = jsonReader.nextString();
                    break;
                case 6:
                    String nextString3 = jsonReader.nextString();
                    if (nextString3 == null) {
                        i3g.j("Null gmpAppId");
                        return null;
                    }
                    da0Var.b = nextString3;
                    break;
                case 7:
                    String nextString4 = jsonReader.nextString();
                    if (nextString4 == null) {
                        i3g.j("Null installationUuid");
                        return null;
                    }
                    da0Var.d = nextString4;
                    break;
                case '\b':
                    da0Var.e = jsonReader.nextString();
                    break;
                case '\t':
                    da0Var.c = jsonReader.nextInt();
                    da0Var.m = (byte) (da0Var.m | 1);
                    break;
                case '\n':
                    String nextString5 = jsonReader.nextString();
                    if (nextString5 == null) {
                        i3g.j("Null displayVersion");
                        return null;
                    }
                    da0Var.i = nextString5;
                    break;
                case 11:
                    oa0 oa0Var = new oa0();
                    oa0Var.f = false;
                    oa0Var.m = (byte) (oa0Var.m | 2);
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
                                oa0Var.d = jsonReader.nextLong();
                                oa0Var.m = (byte) (oa0Var.m | 1);
                                break;
                            case 1:
                                oa0Var.c = jsonReader.nextString();
                                break;
                            case 2:
                                oa0Var.b = new String(Base64.decode(jsonReader.nextString(), 2), y13.a);
                                break;
                            case 3:
                                oa0Var.e = Long.valueOf(jsonReader.nextLong());
                                break;
                            case 4:
                                sa0 sa0Var = new sa0();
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
                                            sa0Var.f = jsonReader.nextBoolean();
                                            sa0Var.j = (byte) (sa0Var.j | 16);
                                            break;
                                        case 1:
                                            String nextString6 = jsonReader.nextString();
                                            if (nextString6 == null) {
                                                i3g.j("Null manufacturer");
                                                return null;
                                            }
                                            sa0Var.h = nextString6;
                                            break;
                                        case 2:
                                            sa0Var.d = jsonReader.nextLong();
                                            sa0Var.j = (byte) (sa0Var.j | 4);
                                            break;
                                        case 3:
                                            sa0Var.a = jsonReader.nextInt();
                                            sa0Var.j = (byte) (sa0Var.j | 1);
                                            break;
                                        case 4:
                                            sa0Var.e = jsonReader.nextLong();
                                            sa0Var.j = (byte) (sa0Var.j | 8);
                                            break;
                                        case 5:
                                            sa0Var.c = jsonReader.nextInt();
                                            sa0Var.j = (byte) (sa0Var.j | 2);
                                            break;
                                        case 6:
                                            String nextString7 = jsonReader.nextString();
                                            if (nextString7 == null) {
                                                i3g.j("Null model");
                                                return null;
                                            }
                                            sa0Var.b = nextString7;
                                            break;
                                        case 7:
                                            sa0Var.g = jsonReader.nextInt();
                                            sa0Var.j = (byte) (sa0Var.j | 32);
                                            break;
                                        case '\b':
                                            String nextString8 = jsonReader.nextString();
                                            if (nextString8 == null) {
                                                i3g.j("Null modelClass");
                                                return null;
                                            }
                                            sa0Var.i = nextString8;
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                oa0Var.j = sa0Var.a();
                                break;
                            case 5:
                                ArrayList arrayList = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    arrayList.add(d(jsonReader));
                                }
                                jsonReader.endArray();
                                oa0Var.k = DesugarCollections.unmodifiableList(arrayList);
                                break;
                            case 6:
                                nb0 nb0Var = new nb0();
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
                                                i3g.j("Null buildVersion");
                                                return null;
                                            }
                                            nb0Var.c = nextString9;
                                            break;
                                        case true:
                                            nb0Var.d = jsonReader.nextBoolean();
                                            nb0Var.e = (byte) (nb0Var.e | 2);
                                            break;
                                        case true:
                                            String nextString10 = jsonReader.nextString();
                                            if (nextString10 == null) {
                                                i3g.j("Null version");
                                                return null;
                                            }
                                            nb0Var.b = nextString10;
                                            break;
                                        case true:
                                            nb0Var.a = jsonReader.nextInt();
                                            nb0Var.e = (byte) (nb0Var.e | 1);
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                oa0Var.i = nb0Var.a();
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
                                                i3g.j("Null identifier");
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
                                                i3g.j("Null version");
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
                                    oa0Var.g = new qa0(str7, str2, str3, str4, str5, str6);
                                    break;
                                } else {
                                    StringBuilder sb = new StringBuilder();
                                    if (str7 == null) {
                                        sb.append(" identifier");
                                    }
                                    if (str2 == null) {
                                        sb.append(" version");
                                    }
                                    rfe.b(eu2.o("Missing required properties:", sb));
                                    return null;
                                }
                            case '\b':
                                jsonReader.beginObject();
                                String str8 = null;
                                while (jsonReader.hasNext()) {
                                    if (jsonReader.nextName().equals("identifier")) {
                                        str8 = jsonReader.nextString();
                                        if (str8 == null) {
                                            i3g.j("Null identifier");
                                            return null;
                                        }
                                    } else {
                                        jsonReader.skipValue();
                                    }
                                }
                                jsonReader.endObject();
                                if (str8 == null) {
                                    rfe.b("Missing required properties: identifier");
                                    return null;
                                }
                                oa0Var.h = new pb0(str8);
                                break;
                            case '\t':
                                String nextString11 = jsonReader.nextString();
                                if (nextString11 == null) {
                                    i3g.j("Null generator");
                                    return null;
                                }
                                oa0Var.a = nextString11;
                                break;
                            case '\n':
                                oa0Var.f = jsonReader.nextBoolean();
                                oa0Var.m = (byte) (oa0Var.m | 2);
                                break;
                            case 11:
                                oa0Var.l = jsonReader.nextInt();
                                oa0Var.m = (byte) (oa0Var.m | 4);
                                break;
                            default:
                                jsonReader.skipValue();
                                break;
                        }
                    }
                    jsonReader.endObject();
                    da0Var.j = oa0Var.a();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return da0Var.a();
    }

    public static ea0 j(String str) {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                ea0 i = i(jsonReader);
                jsonReader.close();
                return i;
            } finally {
            }
        } catch (IllegalStateException e) {
            throw new IOException(e);
        }
    }
}
