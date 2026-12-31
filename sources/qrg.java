// default package

import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class qrg {
    public static final String[] a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
    public static final String[] b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
    public static final String[] c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005e, code lost:
    
        if (r6 == (-1)) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static hh2 a(String str) {
        XmlPullParser newPullParser = XmlPullParserFactory.newInstance().newPullParser();
        newPullParser.setInput(new StringReader(str));
        newPullParser.next();
        if (!ffi.c(newPullParser, "x:xmpmeta")) {
            throw k48.a("Couldn't find xmp metadata", null);
        }
        mp4 mp4Var = vr5.b;
        wd9 wd9Var = wd9.e;
        long j = -9223372036854775807L;
        loop0: while (true) {
            newPullParser.next();
            byte b2 = 4;
            if (ffi.c(newPullParser, "rdf:Description")) {
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 >= 4) {
                        break loop0;
                    }
                    String a2 = ffi.a(newPullParser, a[i2]);
                    if (a2 == null) {
                        i2++;
                    } else {
                        if (Integer.parseInt(a2) != 1) {
                            break;
                        }
                        int i3 = 0;
                        while (true) {
                            if (i3 >= 4) {
                                break;
                            }
                            String a3 = ffi.a(newPullParser, b[i3]);
                            if (a3 != null) {
                                j = Long.parseLong(a3);
                            } else {
                                i3++;
                            }
                        }
                        j = -9223372036854775807L;
                        while (true) {
                            if (i >= 2) {
                                mp4 mp4Var2 = vr5.b;
                                wd9Var = wd9.e;
                                break;
                            }
                            String a4 = ffi.a(newPullParser, c[i]);
                            if (a4 != null) {
                                wd9Var = vr5.v(new wk7("image/jpeg", "Primary", 0L, 0L), new wk7("video/mp4", "MotionPhoto", Long.parseLong(a4), 0L));
                                break;
                            }
                            i++;
                        }
                    }
                }
            } else if (ffi.c(newPullParser, "Container:Directory")) {
                wd9Var = b(newPullParser, "Container", "Item");
            } else if (ffi.c(newPullParser, "GContainer:Directory")) {
                wd9Var = b(newPullParser, "GContainer", "GContainerItem");
            }
            if (ffi.b(newPullParser, "x:xmpmeta")) {
                if (!wd9Var.isEmpty()) {
                    return new hh2(j, wd9Var, b2);
                }
            }
        }
        return null;
    }

    public static wd9 b(XmlPullParser xmlPullParser, String str, String str2) {
        tr5 p = vr5.p();
        String concat = str.concat(":Item");
        String concat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (ffi.c(xmlPullParser, concat)) {
                String concat3 = str2.concat(":Mime");
                String concat4 = str2.concat(":Semantic");
                String concat5 = str2.concat(":Length");
                String concat6 = str2.concat(":Padding");
                String a2 = ffi.a(xmlPullParser, concat3);
                String a3 = ffi.a(xmlPullParser, concat4);
                String a4 = ffi.a(xmlPullParser, concat5);
                String a5 = ffi.a(xmlPullParser, concat6);
                if (a2 == null || a3 == null) {
                    return wd9.e;
                }
                p.c(new wk7(a2, a3, a4 != null ? Long.parseLong(a4) : 0L, a5 != null ? Long.parseLong(a5) : 0L));
            }
        } while (!ffi.b(xmlPullParser, concat2));
        return p.g();
    }
}
