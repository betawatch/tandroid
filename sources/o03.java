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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class o03 {
    public static final bj4 a;

    static {
        zy5 zy5Var = new zy5();
        t50 t50Var = t50.a;
        zy5Var.a(m03.class, t50Var);
        zy5Var.a(c80.class, t50Var);
        b60 b60Var = b60.a;
        zy5Var.a(l03.class, b60Var);
        zy5Var.a(n80.class, b60Var);
        y50 y50Var = y50.a;
        zy5Var.a(tz2.class, y50Var);
        zy5Var.a(o80.class, y50Var);
        z50 z50Var = z50.a;
        zy5Var.a(sz2.class, z50Var);
        zy5Var.a(p80.class, z50Var);
        r60 r60Var = r60.a;
        zy5Var.a(k03.class, r60Var);
        zy5Var.a(n90.class, r60Var);
        q60 q60Var = q60.a;
        zy5Var.a(j03.class, q60Var);
        zy5Var.a(m90.class, q60Var);
        a60 a60Var = a60.a;
        zy5Var.a(uz2.class, a60Var);
        zy5Var.a(r80.class, a60Var);
        l60 l60Var = l60.a;
        zy5Var.a(i03.class, l60Var);
        zy5Var.a(t80.class, l60Var);
        c60 c60Var = c60.a;
        zy5Var.a(c03.class, c60Var);
        zy5Var.a(v80.class, c60Var);
        e60 e60Var = e60.a;
        zy5Var.a(a03.class, e60Var);
        zy5Var.a(w80.class, e60Var);
        h60 h60Var = h60.a;
        zy5Var.a(zz2.class, h60Var);
        zy5Var.a(a90.class, h60Var);
        i60 i60Var = i60.a;
        zy5Var.a(yz2.class, i60Var);
        zy5Var.a(c90.class, i60Var);
        f60 f60Var = f60.a;
        zy5Var.a(wz2.class, f60Var);
        zy5Var.a(y80.class, f60Var);
        r50 r50Var = r50.a;
        zy5Var.a(mz2.class, r50Var);
        zy5Var.a(f80.class, r50Var);
        q50 q50Var = q50.a;
        zy5Var.a(lz2.class, q50Var);
        zy5Var.a(g80.class, q50Var);
        w50 w50Var = w50.a;
        zy5Var.a(rz2.class, w50Var);
        zy5Var.a(k80.class, w50Var);
        x50 x50Var = x50.a;
        zy5Var.a(qz2.class, x50Var);
        zy5Var.a(l80.class, x50Var);
        g60 g60Var = g60.a;
        zy5Var.a(xz2.class, g60Var);
        zy5Var.a(z80.class, g60Var);
        d60 d60Var = d60.a;
        zy5Var.a(vz2.class, d60Var);
        zy5Var.a(x80.class, d60Var);
        s50 s50Var = s50.a;
        zy5Var.a(nz2.class, s50Var);
        zy5Var.a(h80.class, s50Var);
        j60 j60Var = j60.a;
        zy5Var.a(b03.class, j60Var);
        zy5Var.a(d90.class, j60Var);
        k60 k60Var = k60.a;
        zy5Var.a(d03.class, k60Var);
        zy5Var.a(f90.class, k60Var);
        m60 m60Var = m60.a;
        zy5Var.a(e03.class, m60Var);
        zy5Var.a(g90.class, m60Var);
        p60 p60Var = p60.a;
        zy5Var.a(h03.class, p60Var);
        zy5Var.a(k90.class, p60Var);
        n60 n60Var = n60.a;
        zy5Var.a(g03.class, n60Var);
        zy5Var.a(i90.class, n60Var);
        o60 o60Var = o60.a;
        zy5Var.a(f03.class, o60Var);
        zy5Var.a(j90.class, o60Var);
        u50 u50Var = u50.a;
        zy5Var.a(pz2.class, u50Var);
        zy5Var.a(i80.class, u50Var);
        v50 v50Var = v50.a;
        zy5Var.a(oz2.class, v50Var);
        zy5Var.a(j80.class, v50Var);
        zy5Var.d = true;
        a = new bj4((Object) zy5Var, (byte) 10);
    }

    public static f80 a(JsonReader jsonReader) {
        e80 e80Var = new e80();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            switch (nextName) {
                case "buildIdMappingForArch":
                    e80Var.i = b(jsonReader, new ru2((byte) 4));
                    break;
                case "pid":
                    e80Var.a = jsonReader.nextInt();
                    e80Var.j = (byte) (e80Var.j | 1);
                    break;
                case "pss":
                    e80Var.e = jsonReader.nextLong();
                    e80Var.j = (byte) (e80Var.j | 8);
                    break;
                case "rss":
                    e80Var.f = jsonReader.nextLong();
                    e80Var.j = (byte) (e80Var.j | 16);
                    break;
                case "timestamp":
                    e80Var.g = jsonReader.nextLong();
                    e80Var.j = (byte) (e80Var.j | 32);
                    break;
                case "processName":
                    String nextString = jsonReader.nextString();
                    if (nextString == null) {
                        p4d.j("Null processName");
                        return null;
                    }
                    e80Var.b = nextString;
                    break;
                case "reasonCode":
                    e80Var.c = jsonReader.nextInt();
                    e80Var.j = (byte) (e80Var.j | 2);
                    break;
                case "traceFile":
                    e80Var.h = jsonReader.nextString();
                    break;
                case "importance":
                    e80Var.d = jsonReader.nextInt();
                    e80Var.j = (byte) (e80Var.j | 4);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return e80Var.a();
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
    
        llb.g(ls2.n("Missing required properties:", r2));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List b(JsonReader jsonReader, ru2 ru2Var) {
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
            switch (ru2Var.a) {
                case 4:
                    jsonReader.beginObject();
                    String str = null;
                    String str2 = null;
                    String str3 = null;
                    while (true) {
                        if (!jsonReader.hasNext()) {
                            jsonReader.endObject();
                            if (str != null && str2 != null && str3 != null) {
                                obj2 = new g80(str, str2, str3);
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
                                llb.g(ls2.n("Missing required properties:", sb));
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
                                        p4d.j("Null libraryName");
                                        break;
                                    }
                                case 1:
                                    str = jsonReader.nextString();
                                    if (str == null) {
                                        p4d.j("Null arch");
                                        break;
                                    }
                                case 2:
                                    str3 = jsonReader.nextString();
                                    if (str3 == null) {
                                        p4d.j("Null buildId");
                                        break;
                                    }
                                default:
                                    jsonReader.skipValue();
                            }
                        }
                    }
                case 5:
                    jsonReader.beginObject();
                    String str4 = null;
                    byte[] bArr = null;
                    while (true) {
                        if (!jsonReader.hasNext()) {
                            jsonReader.endObject();
                            if (str4 != null && bArr != null) {
                                obj2 = new j80(str4, bArr);
                                break;
                            } else {
                                StringBuilder sb2 = new StringBuilder();
                                if (str4 == null) {
                                    sb2.append(" filename");
                                }
                                if (bArr == null) {
                                    sb2.append(" contents");
                                }
                                llb.g(ls2.n("Missing required properties:", sb2));
                                break;
                            }
                        } else {
                            String nextName2 = jsonReader.nextName();
                            nextName2.getClass();
                            if (nextName2.equals("filename")) {
                                str4 = jsonReader.nextString();
                                if (str4 == null) {
                                    p4d.j("Null filename");
                                    break;
                                }
                            } else if (nextName2.equals("contents")) {
                                bArr = Base64.decode(jsonReader.nextString(), 2);
                                if (bArr == null) {
                                    p4d.j("Null contents");
                                    break;
                                }
                            } else {
                                jsonReader.skipValue();
                            }
                        }
                    }
                case 6:
                    h90 h90Var = new h90();
                    jsonReader.beginObject();
                    while (true) {
                        if (!jsonReader.hasNext()) {
                            jsonReader.endObject();
                            obj2 = h90Var.a();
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
                                        p4d.j("Null parameterKey");
                                        break;
                                    } else {
                                        h90Var.b = nextString;
                                    }
                                case 1:
                                    h90Var.d = jsonReader.nextLong();
                                    h90Var.e = (byte) (h90Var.e | 1);
                                case 2:
                                    jsonReader.beginObject();
                                    String str5 = null;
                                    String str6 = null;
                                    while (true) {
                                        if (!jsonReader.hasNext()) {
                                            jsonReader.endObject();
                                            if (str5 != null && str6 != null) {
                                                h90Var.a = new j90(str5, str6);
                                                break;
                                            }
                                        } else {
                                            String nextName4 = jsonReader.nextName();
                                            nextName4.getClass();
                                            if (nextName4.equals("variantId")) {
                                                str6 = jsonReader.nextString();
                                                if (str6 == null) {
                                                    p4d.j("Null variantId");
                                                    break;
                                                }
                                            } else if (nextName4.equals("rolloutId")) {
                                                str5 = jsonReader.nextString();
                                                if (str5 == null) {
                                                    p4d.j("Null rolloutId");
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
                                        p4d.j("Null parameterValue");
                                        break;
                                    } else {
                                        h90Var.c = nextString2;
                                    }
                                default:
                                    jsonReader.skipValue();
                            }
                        }
                    }
                    break;
                case 7:
                    jsonReader.beginObject();
                    byte b = 0;
                    int i = 0;
                    String str7 = null;
                    List list = null;
                    while (true) {
                        if (!jsonReader.hasNext()) {
                            jsonReader.endObject();
                            if (b == 1 && str7 != null && list != null) {
                                obj2 = new a90(str7, i, list);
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
                                llb.g(ls2.n("Missing required properties:", sb3));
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
                                    list = b(jsonReader, new ru2((byte) 9));
                                    if (list == null) {
                                        p4d.j("Null frames");
                                        break;
                                    }
                                case 1:
                                    str7 = jsonReader.nextString();
                                    if (str7 == null) {
                                        p4d.j("Null name");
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
                case 8:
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
                                obj2 = new x80(str8, str9, j, j2);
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
                                llb.g(ls2.n("Missing required properties:", sb4));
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
                                        p4d.j("Null name");
                                        break;
                                    }
                                case 1:
                                    b2 = (byte) (b2 | 2);
                                    j2 = jsonReader.nextLong();
                                case 2:
                                    str9 = new String(Base64.decode(jsonReader.nextString(), 2), m03.a);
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

    public static h80 c(JsonReader jsonReader) {
        jsonReader.beginObject();
        String str = null;
        String str2 = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            if (nextName.equals("key")) {
                str = jsonReader.nextString();
                if (str == null) {
                    p4d.j("Null key");
                    return null;
                }
            } else if (nextName.equals("value")) {
                str2 = jsonReader.nextString();
                if (str2 == null) {
                    p4d.j("Null value");
                    return null;
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        if (str != null && str2 != null) {
            return new h80(str, str2);
        }
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            sb.append(" key");
        }
        if (str2 == null) {
            sb.append(" value");
        }
        llb.g(ls2.n("Missing required properties:", sb));
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static t80 d(JsonReader jsonReader) {
        char c;
        char c2;
        char c3;
        byte b;
        char c4;
        byte b2;
        char c5;
        s80 s80Var = new s80();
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
            byte b3 = 8;
            switch (c) {
                case 0:
                    e90 e90Var = new e90();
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
                                e90Var.a = Double.valueOf(jsonReader.nextDouble());
                                break;
                            case 1:
                                e90Var.b = jsonReader.nextInt();
                                e90Var.g = (byte) (e90Var.g | 1);
                                break;
                            case 2:
                                e90Var.d = jsonReader.nextInt();
                                e90Var.g = (byte) (e90Var.g | 4);
                                break;
                            case 3:
                                e90Var.f = jsonReader.nextLong();
                                e90Var.g = (byte) (e90Var.g | 16);
                                break;
                            case 4:
                                e90Var.e = jsonReader.nextLong();
                                e90Var.g = (byte) (e90Var.g | 8);
                                break;
                            case 5:
                                e90Var.c = jsonReader.nextBoolean();
                                e90Var.g = (byte) (e90Var.g | 2);
                                break;
                            default:
                                jsonReader.skipValue();
                                break;
                        }
                    }
                    jsonReader.endObject();
                    s80Var.d = e90Var.a();
                    break;
                case 1:
                    jsonReader.beginObject();
                    List list = null;
                    while (jsonReader.hasNext()) {
                        String nextName3 = jsonReader.nextName();
                        nextName3.getClass();
                        if (nextName3.equals("assignments")) {
                            list = b(jsonReader, new ru2((byte) 6));
                            if (list == null) {
                                p4d.j("Null rolloutAssignments");
                                return null;
                            }
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    if (list == null) {
                        llb.g("Missing required properties: rolloutAssignments");
                        return null;
                    }
                    s80Var.f = new k90(list);
                    break;
                case 2:
                    jsonReader.beginObject();
                    boolean z = false;
                    int i = 0;
                    w80 w80Var = null;
                    List list2 = null;
                    List list3 = null;
                    Boolean bool = null;
                    d90 d90Var = null;
                    List list4 = null;
                    while (jsonReader.hasNext()) {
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
                                b = b3;
                                ArrayList arrayList = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    arrayList.add(g(jsonReader));
                                }
                                jsonReader.endArray();
                                list4 = DesugarCollections.unmodifiableList(arrayList);
                                b3 = b;
                            case 1:
                                b = b3;
                                bool = Boolean.valueOf(jsonReader.nextBoolean());
                                b3 = b;
                            case 2:
                                jsonReader.beginObject();
                                List list5 = null;
                                y80 y80Var = null;
                                f80 f80Var = null;
                                k80 k80Var = null;
                                z80 z80Var = null;
                                List list6 = null;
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
                                            b2 = b3;
                                            f80Var = a(jsonReader);
                                            b3 = b2;
                                        case 1:
                                            b2 = b3;
                                            list5 = b(jsonReader, new ru2((byte) 7));
                                            b3 = b2;
                                        case 2:
                                            jsonReader.beginObject();
                                            long j = 0;
                                            b2 = b3;
                                            byte b4 = 0;
                                            String str = null;
                                            String str2 = null;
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
                                                        b4 = (byte) (b4 | 1);
                                                        j = jsonReader.nextLong();
                                                        break;
                                                    case 1:
                                                        str2 = jsonReader.nextString();
                                                        if (str2 != null) {
                                                            break;
                                                        } else {
                                                            p4d.j("Null code");
                                                            break;
                                                        }
                                                    case 2:
                                                        str = jsonReader.nextString();
                                                        if (str != null) {
                                                            break;
                                                        } else {
                                                            p4d.j("Null name");
                                                            break;
                                                        }
                                                    default:
                                                        jsonReader.skipValue();
                                                        break;
                                                }
                                            }
                                            jsonReader.endObject();
                                            if (b4 != 1 || str == null || str2 == null) {
                                                StringBuilder sb = new StringBuilder();
                                                if (str == null) {
                                                    sb.append(" name");
                                                }
                                                if (str2 == null) {
                                                    sb.append(" code");
                                                }
                                                if ((b4 & 1) == 0) {
                                                    sb.append(" address");
                                                }
                                                llb.g(ls2.n("Missing required properties:", sb));
                                                break;
                                            } else {
                                                z80Var = new z80(j, str, str2);
                                                b3 = b2;
                                            }
                                            break;
                                        case 3:
                                            list6 = b(jsonReader, new ru2(b3));
                                            if (list6 == null) {
                                                p4d.j("Null binaries");
                                                break;
                                            }
                                            b2 = b3;
                                            b3 = b2;
                                        case 4:
                                            k80Var = h(jsonReader);
                                            b2 = b3;
                                            b3 = b2;
                                        case 5:
                                            y80Var = e(jsonReader);
                                            b2 = b3;
                                            b3 = b2;
                                        default:
                                            jsonReader.skipValue();
                                            b2 = b3;
                                            b3 = b2;
                                    }
                                }
                                b = b3;
                                jsonReader.endObject();
                                if (z80Var == null || list6 == null) {
                                    StringBuilder sb2 = new StringBuilder();
                                    if (z80Var == null) {
                                        sb2.append(" signal");
                                    }
                                    if (list6 == null) {
                                        sb2.append(" binaries");
                                    }
                                    llb.g(ls2.n("Missing required properties:", sb2));
                                    break;
                                } else {
                                    w80Var = new w80(list5, y80Var, f80Var, k80Var, z80Var, list6);
                                    b3 = b;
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
                                b = b3;
                                b3 = b;
                            case 4:
                                ArrayList arrayList3 = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    arrayList3.add(c(jsonReader));
                                }
                                jsonReader.endArray();
                                list2 = DesugarCollections.unmodifiableList(arrayList3);
                                b = b3;
                                b3 = b;
                            case 5:
                                i = jsonReader.nextInt();
                                b = b3;
                                z = true;
                                b3 = b;
                            case 6:
                                d90Var = g(jsonReader);
                                b = b3;
                                b3 = b;
                            default:
                                jsonReader.skipValue();
                                b = b3;
                                b3 = b;
                        }
                        return null;
                        break;
                    }
                    jsonReader.endObject();
                    if (z && w80Var != null) {
                        s80Var.c = new v80(w80Var, list2, list3, bool, d90Var, list4, i);
                        break;
                    } else {
                        StringBuilder sb3 = new StringBuilder();
                        if (w80Var == null) {
                            sb3.append(" execution");
                        }
                        if (!z) {
                            sb3.append(" uiOrientation");
                        }
                        llb.g(ls2.n("Missing required properties:", sb3));
                        return null;
                    }
                case 3:
                    jsonReader.beginObject();
                    String str3 = null;
                    while (jsonReader.hasNext()) {
                        if (jsonReader.nextName().equals("content")) {
                            str3 = jsonReader.nextString();
                            if (str3 == null) {
                                p4d.j("Null content");
                                return null;
                            }
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    if (str3 == null) {
                        llb.g("Missing required properties: content");
                        return null;
                    }
                    s80Var.e = new g90(str3);
                    break;
                case 4:
                    String nextString = jsonReader.nextString();
                    if (nextString == null) {
                        p4d.j("Null type");
                        return null;
                    }
                    s80Var.b = nextString;
                    break;
                case 5:
                    s80Var.a = jsonReader.nextLong();
                    s80Var.g = (byte) (s80Var.g | 1);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return s80Var.a();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0046, code lost:
    
        if (r3.equals("reason") == false) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static y80 e(JsonReader jsonReader) {
        jsonReader.beginObject();
        byte b = 0;
        int i = 0;
        String str = null;
        String str2 = null;
        List list = null;
        y80 y80Var = null;
        while (true) {
            char c = 1;
            if (!jsonReader.hasNext()) {
                jsonReader.endObject();
                if (b == 1 && str != null && list != null) {
                    return new y80(str, str2, list, y80Var, i);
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
                llb.g(ls2.n("Missing required properties:", sb));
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
                    list = b(jsonReader, new ru2((byte) 9));
                    if (list != null) {
                        break;
                    } else {
                        p4d.j("Null frames");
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
                        p4d.j("Null type");
                        return null;
                    }
                case 3:
                    y80Var = e(jsonReader);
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

    public static c90 f(JsonReader jsonReader) {
        b90 b90Var = new b90();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            switch (nextName) {
                case "offset":
                    b90Var.d = jsonReader.nextLong();
                    b90Var.f = (byte) (b90Var.f | 2);
                    break;
                case "symbol":
                    String nextString = jsonReader.nextString();
                    if (nextString == null) {
                        p4d.j("Null symbol");
                        return null;
                    }
                    b90Var.b = nextString;
                    break;
                case "pc":
                    b90Var.a = jsonReader.nextLong();
                    b90Var.f = (byte) (b90Var.f | 1);
                    break;
                case "file":
                    b90Var.c = jsonReader.nextString();
                    break;
                case "importance":
                    b90Var.e = jsonReader.nextInt();
                    b90Var.f = (byte) (b90Var.f | 4);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return b90Var.a();
    }

    public static d90 g(JsonReader jsonReader) {
        cg5 cg5Var = new cg5();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            switch (nextName) {
                case "pid":
                    cg5Var.a = jsonReader.nextInt();
                    cg5Var.d = (byte) (cg5Var.d | 1);
                    break;
                case "processName":
                    String nextString = jsonReader.nextString();
                    if (nextString == null) {
                        p4d.j("Null processName");
                        return null;
                    }
                    cg5Var.e = nextString;
                    break;
                case "defaultProcess":
                    cg5Var.c = jsonReader.nextBoolean();
                    cg5Var.d = (byte) (cg5Var.d | 4);
                    break;
                case "importance":
                    cg5Var.b = jsonReader.nextInt();
                    cg5Var.d = (byte) (cg5Var.d | 2);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return cg5Var.a();
    }

    public static k80 h(JsonReader jsonReader) {
        jsonReader.beginObject();
        l80 l80Var = null;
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
                    llb.g("Missing required properties: trigger");
                    return null;
                }
                l80Var = new l80(i);
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        if (l80Var != null) {
            return new k80(l80Var);
        }
        llb.g("Missing required properties: profilingTrigger");
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static c80 i(JsonReader jsonReader) {
        char c;
        char c2;
        char c3;
        boolean z;
        boolean z2;
        Charset charset = m03.a;
        b80 b80Var = new b80();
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
                            list = b(jsonReader, new ru2((byte) 5));
                            if (list == null) {
                                p4d.j("Null files");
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
                        llb.g("Missing required properties: files");
                        return null;
                    }
                    b80Var.k = new i80(str, list);
                    break;
                case 1:
                    String nextString = jsonReader.nextString();
                    if (nextString == null) {
                        p4d.j("Null sdkVersion");
                        return null;
                    }
                    b80Var.a = nextString;
                    break;
                case 2:
                    b80Var.g = jsonReader.nextString();
                    break;
                case 3:
                    b80Var.l = a(jsonReader);
                    break;
                case 4:
                    String nextString2 = jsonReader.nextString();
                    if (nextString2 == null) {
                        p4d.j("Null buildVersion");
                        return null;
                    }
                    b80Var.h = nextString2;
                    break;
                case 5:
                    b80Var.f = jsonReader.nextString();
                    break;
                case 6:
                    String nextString3 = jsonReader.nextString();
                    if (nextString3 == null) {
                        p4d.j("Null gmpAppId");
                        return null;
                    }
                    b80Var.b = nextString3;
                    break;
                case 7:
                    String nextString4 = jsonReader.nextString();
                    if (nextString4 == null) {
                        p4d.j("Null installationUuid");
                        return null;
                    }
                    b80Var.d = nextString4;
                    break;
                case '\b':
                    b80Var.e = jsonReader.nextString();
                    break;
                case '\t':
                    b80Var.c = jsonReader.nextInt();
                    b80Var.m = (byte) (b80Var.m | 1);
                    break;
                case '\n':
                    String nextString5 = jsonReader.nextString();
                    if (nextString5 == null) {
                        p4d.j("Null displayVersion");
                        return null;
                    }
                    b80Var.i = nextString5;
                    break;
                case 11:
                    m80 m80Var = new m80();
                    m80Var.f = false;
                    m80Var.m = (byte) (m80Var.m | 2);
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
                                m80Var.d = jsonReader.nextLong();
                                m80Var.m = (byte) (m80Var.m | 1);
                                break;
                            case 1:
                                m80Var.c = jsonReader.nextString();
                                break;
                            case 2:
                                m80Var.b = new String(Base64.decode(jsonReader.nextString(), 2), m03.a);
                                break;
                            case 3:
                                m80Var.e = Long.valueOf(jsonReader.nextLong());
                                break;
                            case 4:
                                q80 q80Var = new q80();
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
                                            q80Var.f = jsonReader.nextBoolean();
                                            q80Var.j = (byte) (q80Var.j | 16);
                                            break;
                                        case 1:
                                            String nextString6 = jsonReader.nextString();
                                            if (nextString6 == null) {
                                                p4d.j("Null manufacturer");
                                                return null;
                                            }
                                            q80Var.h = nextString6;
                                            break;
                                        case 2:
                                            q80Var.d = jsonReader.nextLong();
                                            q80Var.j = (byte) (q80Var.j | 4);
                                            break;
                                        case 3:
                                            q80Var.a = jsonReader.nextInt();
                                            q80Var.j = (byte) (q80Var.j | 1);
                                            break;
                                        case 4:
                                            q80Var.e = jsonReader.nextLong();
                                            q80Var.j = (byte) (q80Var.j | 8);
                                            break;
                                        case 5:
                                            q80Var.c = jsonReader.nextInt();
                                            q80Var.j = (byte) (q80Var.j | 2);
                                            break;
                                        case 6:
                                            String nextString7 = jsonReader.nextString();
                                            if (nextString7 == null) {
                                                p4d.j("Null model");
                                                return null;
                                            }
                                            q80Var.b = nextString7;
                                            break;
                                        case 7:
                                            q80Var.g = jsonReader.nextInt();
                                            q80Var.j = (byte) (q80Var.j | 32);
                                            break;
                                        case '\b':
                                            String nextString8 = jsonReader.nextString();
                                            if (nextString8 == null) {
                                                p4d.j("Null modelClass");
                                                return null;
                                            }
                                            q80Var.i = nextString8;
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                m80Var.j = q80Var.a();
                                break;
                            case 5:
                                ArrayList arrayList = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    arrayList.add(d(jsonReader));
                                }
                                jsonReader.endArray();
                                m80Var.k = DesugarCollections.unmodifiableList(arrayList);
                                break;
                            case 6:
                                l90 l90Var = new l90();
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
                                                p4d.j("Null buildVersion");
                                                return null;
                                            }
                                            l90Var.c = nextString9;
                                            break;
                                        case true:
                                            l90Var.d = jsonReader.nextBoolean();
                                            l90Var.e = (byte) (l90Var.e | 2);
                                            break;
                                        case true:
                                            String nextString10 = jsonReader.nextString();
                                            if (nextString10 == null) {
                                                p4d.j("Null version");
                                                return null;
                                            }
                                            l90Var.b = nextString10;
                                            break;
                                        case true:
                                            l90Var.a = jsonReader.nextInt();
                                            l90Var.e = (byte) (l90Var.e | 1);
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                m80Var.i = l90Var.a();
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
                                                z2 = false;
                                                break;
                                            }
                                            z2 = -1;
                                            break;
                                        case -519438642:
                                            if (nextName6.equals("developmentPlatform")) {
                                                z2 = true;
                                                break;
                                            }
                                            z2 = -1;
                                            break;
                                        case 213652010:
                                            if (nextName6.equals("developmentPlatformVersion")) {
                                                z2 = 2;
                                                break;
                                            }
                                            z2 = -1;
                                            break;
                                        case 351608024:
                                            if (nextName6.equals("version")) {
                                                z2 = 3;
                                                break;
                                            }
                                            z2 = -1;
                                            break;
                                        case 719853845:
                                            if (nextName6.equals("installationUuid")) {
                                                z2 = 4;
                                                break;
                                            }
                                            z2 = -1;
                                            break;
                                        case 1975623094:
                                            if (nextName6.equals("displayVersion")) {
                                                z2 = 5;
                                                break;
                                            }
                                            z2 = -1;
                                            break;
                                        default:
                                            z2 = -1;
                                            break;
                                    }
                                    switch (z2) {
                                        case false:
                                            str7 = jsonReader.nextString();
                                            if (str7 != null) {
                                                break;
                                            } else {
                                                p4d.j("Null identifier");
                                                return null;
                                            }
                                        case true:
                                            str5 = jsonReader.nextString();
                                            break;
                                        case true:
                                            str6 = jsonReader.nextString();
                                            break;
                                        case true:
                                            str2 = jsonReader.nextString();
                                            if (str2 != null) {
                                                break;
                                            } else {
                                                p4d.j("Null version");
                                                return null;
                                            }
                                        case true:
                                            str4 = jsonReader.nextString();
                                            break;
                                        case true:
                                            str3 = jsonReader.nextString();
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                if (str7 != null && str2 != null) {
                                    m80Var.g = new o80(str7, str2, str3, str4, str5, str6);
                                    break;
                                } else {
                                    StringBuilder sb = new StringBuilder();
                                    if (str7 == null) {
                                        sb.append(" identifier");
                                    }
                                    if (str2 == null) {
                                        sb.append(" version");
                                    }
                                    llb.g(ls2.n("Missing required properties:", sb));
                                    return null;
                                }
                            case '\b':
                                jsonReader.beginObject();
                                String str8 = null;
                                while (jsonReader.hasNext()) {
                                    if (jsonReader.nextName().equals("identifier")) {
                                        str8 = jsonReader.nextString();
                                        if (str8 == null) {
                                            p4d.j("Null identifier");
                                            return null;
                                        }
                                    } else {
                                        jsonReader.skipValue();
                                    }
                                }
                                jsonReader.endObject();
                                if (str8 == null) {
                                    llb.g("Missing required properties: identifier");
                                    return null;
                                }
                                m80Var.h = new n90(str8);
                                break;
                            case '\t':
                                String nextString11 = jsonReader.nextString();
                                if (nextString11 == null) {
                                    p4d.j("Null generator");
                                    return null;
                                }
                                m80Var.a = nextString11;
                                break;
                            case '\n':
                                m80Var.f = jsonReader.nextBoolean();
                                m80Var.m = (byte) (m80Var.m | 2);
                                break;
                            case 11:
                                m80Var.l = jsonReader.nextInt();
                                m80Var.m = (byte) (m80Var.m | 4);
                                break;
                            default:
                                jsonReader.skipValue();
                                break;
                        }
                    }
                    jsonReader.endObject();
                    b80Var.j = m80Var.a();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return b80Var.a();
    }

    public static c80 j(String str) {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                c80 i = i(jsonReader);
                jsonReader.close();
                return i;
            } finally {
            }
        } catch (IllegalStateException e) {
            throw new IOException(e);
        }
    }
}
