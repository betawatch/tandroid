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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class c53 {
    public static final ei3 a;

    static {
        w96 w96Var = new w96();
        n80 n80Var = n80.a;
        w96Var.c(a53.class, n80Var);
        w96Var.c(wa0.class, n80Var);
        v80 v80Var = v80.a;
        w96Var.c(z43.class, v80Var);
        w96Var.c(hb0.class, v80Var);
        s80 s80Var = s80.a;
        w96Var.c(h43.class, s80Var);
        w96Var.c(ib0.class, s80Var);
        t80 t80Var = t80.a;
        w96Var.c(g43.class, t80Var);
        w96Var.c(jb0.class, t80Var);
        l90 l90Var = l90.a;
        w96Var.c(y43.class, l90Var);
        w96Var.c(hc0.class, l90Var);
        k90 k90Var = k90.a;
        w96Var.c(x43.class, k90Var);
        w96Var.c(gc0.class, k90Var);
        u80 u80Var = u80.a;
        w96Var.c(i43.class, u80Var);
        w96Var.c(lb0.class, u80Var);
        f90 f90Var = f90.a;
        w96Var.c(w43.class, f90Var);
        w96Var.c(nb0.class, f90Var);
        w80 w80Var = w80.a;
        w96Var.c(q43.class, w80Var);
        w96Var.c(pb0.class, w80Var);
        y80 y80Var = y80.a;
        w96Var.c(o43.class, y80Var);
        w96Var.c(qb0.class, y80Var);
        b90 b90Var = b90.a;
        w96Var.c(n43.class, b90Var);
        w96Var.c(ub0.class, b90Var);
        c90 c90Var = c90.a;
        w96Var.c(m43.class, c90Var);
        w96Var.c(wb0.class, c90Var);
        z80 z80Var = z80.a;
        w96Var.c(k43.class, z80Var);
        w96Var.c(sb0.class, z80Var);
        l80 l80Var = l80.a;
        w96Var.c(a43.class, l80Var);
        w96Var.c(za0.class, l80Var);
        k80 k80Var = k80.a;
        w96Var.c(z33.class, k80Var);
        w96Var.c(ab0.class, k80Var);
        q80 q80Var = q80.a;
        w96Var.c(f43.class, q80Var);
        w96Var.c(eb0.class, q80Var);
        r80 r80Var = r80.a;
        w96Var.c(e43.class, r80Var);
        w96Var.c(fb0.class, r80Var);
        a90 a90Var = a90.a;
        w96Var.c(l43.class, a90Var);
        w96Var.c(tb0.class, a90Var);
        x80 x80Var = x80.a;
        w96Var.c(j43.class, x80Var);
        w96Var.c(rb0.class, x80Var);
        m80 m80Var = m80.a;
        w96Var.c(b43.class, m80Var);
        w96Var.c(bb0.class, m80Var);
        d90 d90Var = d90.a;
        w96Var.c(p43.class, d90Var);
        w96Var.c(xb0.class, d90Var);
        e90 e90Var = e90.a;
        w96Var.c(r43.class, e90Var);
        w96Var.c(zb0.class, e90Var);
        g90 g90Var = g90.a;
        w96Var.c(s43.class, g90Var);
        w96Var.c(ac0.class, g90Var);
        j90 j90Var = j90.a;
        w96Var.c(v43.class, j90Var);
        w96Var.c(ec0.class, j90Var);
        h90 h90Var = h90.a;
        w96Var.c(u43.class, h90Var);
        w96Var.c(cc0.class, h90Var);
        i90 i90Var = i90.a;
        w96Var.c(t43.class, i90Var);
        w96Var.c(dc0.class, i90Var);
        o80 o80Var = o80.a;
        w96Var.c(d43.class, o80Var);
        w96Var.c(cb0.class, o80Var);
        p80 p80Var = p80.a;
        w96Var.c(c43.class, p80Var);
        w96Var.c(db0.class, p80Var);
        w96Var.d = true;
        a = new ei3(w96Var);
    }

    public static za0 a(JsonReader jsonReader) {
        ya0 ya0Var = new ya0();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            switch (nextName) {
                case "buildIdMappingForArch":
                    ya0Var.i = b(jsonReader, new gs2((byte) 7));
                    break;
                case "pid":
                    ya0Var.a = jsonReader.nextInt();
                    ya0Var.j = (byte) (ya0Var.j | 1);
                    break;
                case "pss":
                    ya0Var.e = jsonReader.nextLong();
                    ya0Var.j = (byte) (ya0Var.j | 8);
                    break;
                case "rss":
                    ya0Var.f = jsonReader.nextLong();
                    ya0Var.j = (byte) (ya0Var.j | 16);
                    break;
                case "timestamp":
                    ya0Var.g = jsonReader.nextLong();
                    ya0Var.j = (byte) (ya0Var.j | 32);
                    break;
                case "processName":
                    String nextString = jsonReader.nextString();
                    if (nextString == null) {
                        uod.j("Null processName");
                        return null;
                    }
                    ya0Var.b = nextString;
                    break;
                case "reasonCode":
                    ya0Var.c = jsonReader.nextInt();
                    ya0Var.j = (byte) (ya0Var.j | 2);
                    break;
                case "traceFile":
                    ya0Var.h = jsonReader.nextString();
                    break;
                case "importance":
                    ya0Var.d = jsonReader.nextInt();
                    ya0Var.j = (byte) (ya0Var.j | 4);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return ya0Var.a();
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
    
        w5c.h(ax2.o("Missing required properties:", r2));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List b(JsonReader jsonReader, gs2 gs2Var) {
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
            switch (gs2Var.a) {
                case 7:
                    jsonReader.beginObject();
                    String str = null;
                    String str2 = null;
                    String str3 = null;
                    while (true) {
                        if (!jsonReader.hasNext()) {
                            jsonReader.endObject();
                            if (str != null && str2 != null && str3 != null) {
                                obj2 = new ab0(str, str2, str3);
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
                                w5c.h(ax2.o("Missing required properties:", sb));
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
                                        uod.j("Null libraryName");
                                        break;
                                    }
                                case 1:
                                    str = jsonReader.nextString();
                                    if (str == null) {
                                        uod.j("Null arch");
                                        break;
                                    }
                                case 2:
                                    str3 = jsonReader.nextString();
                                    if (str3 == null) {
                                        uod.j("Null buildId");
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
                                obj2 = new db0(str4, bArr);
                                break;
                            } else {
                                StringBuilder sb2 = new StringBuilder();
                                if (str4 == null) {
                                    sb2.append(" filename");
                                }
                                if (bArr == null) {
                                    sb2.append(" contents");
                                }
                                w5c.h(ax2.o("Missing required properties:", sb2));
                                break;
                            }
                        } else {
                            String nextName2 = jsonReader.nextName();
                            nextName2.getClass();
                            if (nextName2.equals("filename")) {
                                str4 = jsonReader.nextString();
                                if (str4 == null) {
                                    uod.j("Null filename");
                                    break;
                                }
                            } else if (nextName2.equals("contents")) {
                                bArr = Base64.decode(jsonReader.nextString(), 2);
                                if (bArr == null) {
                                    uod.j("Null contents");
                                    break;
                                }
                            } else {
                                jsonReader.skipValue();
                            }
                        }
                    }
                case 9:
                    bc0 bc0Var = new bc0();
                    jsonReader.beginObject();
                    while (true) {
                        if (!jsonReader.hasNext()) {
                            jsonReader.endObject();
                            obj2 = bc0Var.a();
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
                                        uod.j("Null parameterKey");
                                        break;
                                    } else {
                                        bc0Var.b = nextString;
                                    }
                                case 1:
                                    bc0Var.d = jsonReader.nextLong();
                                    bc0Var.e = (byte) (bc0Var.e | 1);
                                case 2:
                                    jsonReader.beginObject();
                                    String str5 = null;
                                    String str6 = null;
                                    while (true) {
                                        if (!jsonReader.hasNext()) {
                                            jsonReader.endObject();
                                            if (str5 != null && str6 != null) {
                                                bc0Var.a = new dc0(str5, str6);
                                                break;
                                            }
                                        } else {
                                            String nextName4 = jsonReader.nextName();
                                            nextName4.getClass();
                                            if (nextName4.equals("variantId")) {
                                                str6 = jsonReader.nextString();
                                                if (str6 == null) {
                                                    uod.j("Null variantId");
                                                    break;
                                                }
                                            } else if (nextName4.equals("rolloutId")) {
                                                str5 = jsonReader.nextString();
                                                if (str5 == null) {
                                                    uod.j("Null rolloutId");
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
                                        uod.j("Null parameterValue");
                                        break;
                                    } else {
                                        bc0Var.c = nextString2;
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
                                obj2 = new ub0(str7, i, list);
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
                                w5c.h(ax2.o("Missing required properties:", sb3));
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
                                    list = b(jsonReader, new gs2((byte) 12));
                                    if (list == null) {
                                        uod.j("Null frames");
                                        break;
                                    }
                                case 1:
                                    str7 = jsonReader.nextString();
                                    if (str7 == null) {
                                        uod.j("Null name");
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
                                obj2 = new rb0(str8, str9, j, j2);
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
                                w5c.h(ax2.o("Missing required properties:", sb4));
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
                                        uod.j("Null name");
                                        break;
                                    }
                                case 1:
                                    b2 = (byte) (b2 | 2);
                                    j2 = jsonReader.nextLong();
                                case 2:
                                    str9 = new String(Base64.decode(jsonReader.nextString(), 2), a53.a);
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

    public static bb0 c(JsonReader jsonReader) {
        jsonReader.beginObject();
        String str = null;
        String str2 = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            if (nextName.equals("key")) {
                str = jsonReader.nextString();
                if (str == null) {
                    uod.j("Null key");
                    return null;
                }
            } else if (nextName.equals("value")) {
                str2 = jsonReader.nextString();
                if (str2 == null) {
                    uod.j("Null value");
                    return null;
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        if (str != null && str2 != null) {
            return new bb0(str, str2);
        }
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            sb.append(" key");
        }
        if (str2 == null) {
            sb.append(" value");
        }
        w5c.h(ax2.o("Missing required properties:", sb));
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
    
        w5c.h(ax2.o("Missing required properties:", r0));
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
    
        w5c.h(ax2.o("Missing required properties:", r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x02db, code lost:
    
        return r19;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v1, types: [nb0] */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1, types: [sb0] */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r23v3, types: [sb0] */
    /* JADX WARN: Type inference failed for: r25v0 */
    /* JADX WARN: Type inference failed for: r25v1, types: [f43] */
    /* JADX WARN: Type inference failed for: r25v2, types: [eb0] */
    /* JADX WARN: Type inference failed for: r25v3 */
    /* JADX WARN: Type inference failed for: r27v0 */
    /* JADX WARN: Type inference failed for: r27v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r27v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r27v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static nb0 d(JsonReader jsonReader) {
        char c;
        char c2;
        char c3;
        char c4;
        char c5;
        mb0 mb0Var = new mb0();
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
                    yb0 yb0Var = new yb0();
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
                                yb0Var.a = Double.valueOf(jsonReader.nextDouble());
                                break;
                            case 1:
                                yb0Var.b = jsonReader.nextInt();
                                yb0Var.g = (byte) (yb0Var.g | 1);
                                break;
                            case 2:
                                yb0Var.d = jsonReader.nextInt();
                                yb0Var.g = (byte) (yb0Var.g | 4);
                                break;
                            case 3:
                                yb0Var.f = jsonReader.nextLong();
                                yb0Var.g = (byte) (yb0Var.g | 16);
                                break;
                            case 4:
                                yb0Var.e = jsonReader.nextLong();
                                yb0Var.g = (byte) (yb0Var.g | 8);
                                break;
                            case 5:
                                yb0Var.c = jsonReader.nextBoolean();
                                yb0Var.g = (byte) (yb0Var.g | 2);
                                break;
                            default:
                                jsonReader.skipValue();
                                break;
                        }
                    }
                    jsonReader.endObject();
                    mb0Var.e = yb0Var.a();
                    break;
                case 1:
                    jsonReader.beginObject();
                    List list = null;
                    while (jsonReader.hasNext()) {
                        String nextName3 = jsonReader.nextName();
                        nextName3.getClass();
                        if (nextName3.equals("assignments")) {
                            list = b(jsonReader, new gs2((byte) 9));
                            if (list == null) {
                                uod.j("Null rolloutAssignments");
                                return null;
                            }
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    if (list == null) {
                        w5c.h("Missing required properties: rolloutAssignments");
                        return null;
                    }
                    mb0Var.g = new ec0(list);
                    break;
                case 2:
                    jsonReader.beginObject();
                    qb0 qb0Var = null;
                    List list2 = null;
                    List list3 = null;
                    Boolean bool = null;
                    xb0 xb0Var = null;
                    List list4 = null;
                    boolean z = false;
                    int i = 0;
                    while (true) {
                        ?? r19 = obj;
                        if (!jsonReader.hasNext()) {
                            jsonReader.endObject();
                            if (z && qb0Var != null) {
                                mb0Var.d = new pb0(qb0Var, list2, list3, bool, xb0Var, list4, i);
                                break;
                            } else {
                                StringBuilder sb = new StringBuilder();
                                if (qb0Var == null) {
                                    sb.append(" execution");
                                }
                                if (!z) {
                                    sb.append(" uiOrientation");
                                }
                                w5c.h(ax2.o("Missing required properties:", sb));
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
                                    za0 za0Var = r23;
                                    ?? r25 = za0Var;
                                    tb0 tb0Var = r25;
                                    ?? r27 = tb0Var;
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
                                                za0Var = a(jsonReader);
                                                break;
                                            case 1:
                                                list5 = b(jsonReader, new gs2((byte) 10));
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
                                                                uod.j("Null code");
                                                                return r19;
                                                            }
                                                        case 2:
                                                            str = jsonReader.nextString();
                                                            if (str != null) {
                                                                break;
                                                            } else {
                                                                uod.j("Null name");
                                                                return r19;
                                                            }
                                                        default:
                                                            jsonReader.skipValue();
                                                            break;
                                                    }
                                                }
                                                jsonReader.endObject();
                                                if (b == 1 && str != null && str2 != null) {
                                                    tb0Var = new tb0(j, str, str2);
                                                    break;
                                                }
                                                break;
                                            case 3:
                                                r27 = b(jsonReader, new gs2((byte) 11));
                                                if (r27 != 0) {
                                                    break;
                                                } else {
                                                    uod.j("Null binaries");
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
                                    if (tb0Var != null && r27 != 0) {
                                        qb0Var = new qb0(list5, r23, za0Var, r25, tb0Var, r27);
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
                                    xb0Var = g(jsonReader);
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
                                uod.j("Null content");
                                return null;
                            }
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    if (str3 == null) {
                        w5c.h("Missing required properties: content");
                        return null;
                    }
                    mb0Var.f = new ac0(str3);
                    break;
                case 4:
                    String nextString = jsonReader.nextString();
                    if (nextString == null) {
                        uod.j("Null type");
                        return null;
                    }
                    mb0Var.c = nextString;
                    break;
                case 5:
                    mb0Var.b = jsonReader.nextLong();
                    mb0Var.a = (byte) (mb0Var.a | 1);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return mb0Var.a();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0046, code lost:
    
        if (r3.equals("reason") == false) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static sb0 e(JsonReader jsonReader) {
        jsonReader.beginObject();
        byte b = 0;
        int i = 0;
        String str = null;
        String str2 = null;
        List list = null;
        sb0 sb0Var = null;
        while (true) {
            char c = 1;
            if (!jsonReader.hasNext()) {
                jsonReader.endObject();
                if (b == 1 && str != null && list != null) {
                    return new sb0(str, str2, list, sb0Var, i);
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
                w5c.h(ax2.o("Missing required properties:", sb));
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
                    list = b(jsonReader, new gs2((byte) 12));
                    if (list != null) {
                        break;
                    } else {
                        uod.j("Null frames");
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
                        uod.j("Null type");
                        return null;
                    }
                case 3:
                    sb0Var = e(jsonReader);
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

    public static wb0 f(JsonReader jsonReader) {
        vb0 vb0Var = new vb0();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            switch (nextName) {
                case "offset":
                    vb0Var.d = jsonReader.nextLong();
                    vb0Var.f = (byte) (vb0Var.f | 2);
                    break;
                case "symbol":
                    String nextString = jsonReader.nextString();
                    if (nextString == null) {
                        uod.j("Null symbol");
                        return null;
                    }
                    vb0Var.b = nextString;
                    break;
                case "pc":
                    vb0Var.a = jsonReader.nextLong();
                    vb0Var.f = (byte) (vb0Var.f | 1);
                    break;
                case "file":
                    vb0Var.c = jsonReader.nextString();
                    break;
                case "importance":
                    vb0Var.e = jsonReader.nextInt();
                    vb0Var.f = (byte) (vb0Var.f | 4);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return vb0Var.a();
    }

    public static xb0 g(JsonReader jsonReader) {
        lq5 lq5Var = new lq5();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            switch (nextName) {
                case "pid":
                    lq5Var.a = jsonReader.nextInt();
                    lq5Var.d = (byte) (lq5Var.d | 1);
                    break;
                case "processName":
                    String nextString = jsonReader.nextString();
                    if (nextString == null) {
                        uod.j("Null processName");
                        return null;
                    }
                    lq5Var.e = nextString;
                    break;
                case "defaultProcess":
                    lq5Var.c = jsonReader.nextBoolean();
                    lq5Var.d = (byte) (lq5Var.d | 4);
                    break;
                case "importance":
                    lq5Var.b = jsonReader.nextInt();
                    lq5Var.d = (byte) (lq5Var.d | 2);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return lq5Var.a();
    }

    public static eb0 h(JsonReader jsonReader) {
        jsonReader.beginObject();
        fb0 fb0Var = null;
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
                    w5c.h("Missing required properties: trigger");
                    return null;
                }
                fb0Var = new fb0(i);
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        if (fb0Var != null) {
            return new eb0(fb0Var);
        }
        w5c.h("Missing required properties: profilingTrigger");
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static wa0 i(JsonReader jsonReader) {
        char c;
        char c2;
        char c3;
        boolean z;
        char c4;
        Charset charset = a53.a;
        va0 va0Var = new va0();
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
                            list = b(jsonReader, new gs2((byte) 8));
                            if (list == null) {
                                uod.j("Null files");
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
                        w5c.h("Missing required properties: files");
                        return null;
                    }
                    va0Var.k = new cb0(str, list);
                    break;
                case 1:
                    String nextString = jsonReader.nextString();
                    if (nextString == null) {
                        uod.j("Null sdkVersion");
                        return null;
                    }
                    va0Var.a = nextString;
                    break;
                case 2:
                    va0Var.g = jsonReader.nextString();
                    break;
                case 3:
                    va0Var.l = a(jsonReader);
                    break;
                case 4:
                    String nextString2 = jsonReader.nextString();
                    if (nextString2 == null) {
                        uod.j("Null buildVersion");
                        return null;
                    }
                    va0Var.h = nextString2;
                    break;
                case 5:
                    va0Var.f = jsonReader.nextString();
                    break;
                case 6:
                    String nextString3 = jsonReader.nextString();
                    if (nextString3 == null) {
                        uod.j("Null gmpAppId");
                        return null;
                    }
                    va0Var.b = nextString3;
                    break;
                case 7:
                    String nextString4 = jsonReader.nextString();
                    if (nextString4 == null) {
                        uod.j("Null installationUuid");
                        return null;
                    }
                    va0Var.d = nextString4;
                    break;
                case '\b':
                    va0Var.e = jsonReader.nextString();
                    break;
                case '\t':
                    va0Var.c = jsonReader.nextInt();
                    va0Var.m = (byte) (va0Var.m | 1);
                    break;
                case '\n':
                    String nextString5 = jsonReader.nextString();
                    if (nextString5 == null) {
                        uod.j("Null displayVersion");
                        return null;
                    }
                    va0Var.i = nextString5;
                    break;
                case 11:
                    gb0 gb0Var = new gb0();
                    gb0Var.f = false;
                    gb0Var.m = (byte) (gb0Var.m | 2);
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
                                gb0Var.d = jsonReader.nextLong();
                                gb0Var.m = (byte) (gb0Var.m | 1);
                                break;
                            case 1:
                                gb0Var.c = jsonReader.nextString();
                                break;
                            case 2:
                                gb0Var.b = new String(Base64.decode(jsonReader.nextString(), 2), a53.a);
                                break;
                            case 3:
                                gb0Var.e = Long.valueOf(jsonReader.nextLong());
                                break;
                            case 4:
                                kb0 kb0Var = new kb0();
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
                                            kb0Var.f = jsonReader.nextBoolean();
                                            kb0Var.j = (byte) (kb0Var.j | 16);
                                            break;
                                        case 1:
                                            String nextString6 = jsonReader.nextString();
                                            if (nextString6 == null) {
                                                uod.j("Null manufacturer");
                                                return null;
                                            }
                                            kb0Var.h = nextString6;
                                            break;
                                        case 2:
                                            kb0Var.d = jsonReader.nextLong();
                                            kb0Var.j = (byte) (kb0Var.j | 4);
                                            break;
                                        case 3:
                                            kb0Var.a = jsonReader.nextInt();
                                            kb0Var.j = (byte) (kb0Var.j | 1);
                                            break;
                                        case 4:
                                            kb0Var.e = jsonReader.nextLong();
                                            kb0Var.j = (byte) (kb0Var.j | 8);
                                            break;
                                        case 5:
                                            kb0Var.c = jsonReader.nextInt();
                                            kb0Var.j = (byte) (kb0Var.j | 2);
                                            break;
                                        case 6:
                                            String nextString7 = jsonReader.nextString();
                                            if (nextString7 == null) {
                                                uod.j("Null model");
                                                return null;
                                            }
                                            kb0Var.b = nextString7;
                                            break;
                                        case 7:
                                            kb0Var.g = jsonReader.nextInt();
                                            kb0Var.j = (byte) (kb0Var.j | 32);
                                            break;
                                        case '\b':
                                            String nextString8 = jsonReader.nextString();
                                            if (nextString8 == null) {
                                                uod.j("Null modelClass");
                                                return null;
                                            }
                                            kb0Var.i = nextString8;
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                gb0Var.j = kb0Var.a();
                                break;
                            case 5:
                                ArrayList arrayList = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    arrayList.add(d(jsonReader));
                                }
                                jsonReader.endArray();
                                gb0Var.k = DesugarCollections.unmodifiableList(arrayList);
                                break;
                            case 6:
                                fc0 fc0Var = new fc0();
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
                                                uod.j("Null buildVersion");
                                                return null;
                                            }
                                            fc0Var.c = nextString9;
                                            break;
                                        case true:
                                            fc0Var.d = jsonReader.nextBoolean();
                                            fc0Var.e = (byte) (fc0Var.e | 2);
                                            break;
                                        case true:
                                            String nextString10 = jsonReader.nextString();
                                            if (nextString10 == null) {
                                                uod.j("Null version");
                                                return null;
                                            }
                                            fc0Var.b = nextString10;
                                            break;
                                        case true:
                                            fc0Var.a = jsonReader.nextInt();
                                            fc0Var.e = (byte) (fc0Var.e | 1);
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                gb0Var.i = fc0Var.a();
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
                                                uod.j("Null identifier");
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
                                                uod.j("Null version");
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
                                    gb0Var.g = new ib0(str7, str2, str3, str4, str5, str6);
                                    break;
                                } else {
                                    StringBuilder sb = new StringBuilder();
                                    if (str7 == null) {
                                        sb.append(" identifier");
                                    }
                                    if (str2 == null) {
                                        sb.append(" version");
                                    }
                                    w5c.h(ax2.o("Missing required properties:", sb));
                                    return null;
                                }
                            case '\b':
                                jsonReader.beginObject();
                                String str8 = null;
                                while (jsonReader.hasNext()) {
                                    if (jsonReader.nextName().equals("identifier")) {
                                        str8 = jsonReader.nextString();
                                        if (str8 == null) {
                                            uod.j("Null identifier");
                                            return null;
                                        }
                                    } else {
                                        jsonReader.skipValue();
                                    }
                                }
                                jsonReader.endObject();
                                if (str8 == null) {
                                    w5c.h("Missing required properties: identifier");
                                    return null;
                                }
                                gb0Var.h = new hc0(str8);
                                break;
                            case '\t':
                                String nextString11 = jsonReader.nextString();
                                if (nextString11 == null) {
                                    uod.j("Null generator");
                                    return null;
                                }
                                gb0Var.a = nextString11;
                                break;
                            case '\n':
                                gb0Var.f = jsonReader.nextBoolean();
                                gb0Var.m = (byte) (gb0Var.m | 2);
                                break;
                            case 11:
                                gb0Var.l = jsonReader.nextInt();
                                gb0Var.m = (byte) (gb0Var.m | 4);
                                break;
                            default:
                                jsonReader.skipValue();
                                break;
                        }
                    }
                    jsonReader.endObject();
                    va0Var.j = gb0Var.a();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return va0Var.a();
    }

    public static wa0 j(String str) {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                wa0 i = i(jsonReader);
                jsonReader.close();
                return i;
            } finally {
            }
        } catch (IllegalStateException e) {
            throw new IOException(e);
        }
    }
}
