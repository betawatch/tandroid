// default package

import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class ntd {
    public static final String[] a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
    public static final String[] b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
    public static final String[] c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005e, code lost:
    
        if (r6 == (-1)) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static jj2 a(String str) {
        XmlPullParser newPullParser = XmlPullParserFactory.newInstance().newPullParser();
        newPullParser.setInput(new StringReader(str));
        newPullParser.next();
        if (!sef.c(newPullParser, "x:xmpmeta")) {
            throw v68.a("Couldn't find xmp metadata", null);
        }
        wu5 wu5Var = yu5.b;
        ii9 ii9Var = ii9.e;
        long j = -9223372036854775807L;
        loop0: while (true) {
            newPullParser.next();
            byte b2 = 4;
            if (sef.c(newPullParser, "rdf:Description")) {
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 >= 4) {
                        break loop0;
                    }
                    String a2 = sef.a(newPullParser, a[i2]);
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
                            String a3 = sef.a(newPullParser, b[i3]);
                            if (a3 != null) {
                                j = Long.parseLong(a3);
                            } else {
                                i3++;
                            }
                        }
                        j = -9223372036854775807L;
                        while (true) {
                            if (i >= 2) {
                                wu5 wu5Var2 = yu5.b;
                                ii9Var = ii9.e;
                                break;
                            }
                            String a4 = sef.a(newPullParser, c[i]);
                            if (a4 != null) {
                                ii9Var = yu5.v(new yn7("image/jpeg", "Primary", 0L, 0L), new yn7("video/mp4", "MotionPhoto", Long.parseLong(a4), 0L));
                                break;
                            }
                            i++;
                        }
                    }
                }
            } else if (sef.c(newPullParser, "Container:Directory")) {
                ii9Var = b(newPullParser, "Container", "Item");
            } else if (sef.c(newPullParser, "GContainer:Directory")) {
                ii9Var = b(newPullParser, "GContainer", "GContainerItem");
            }
            if (sef.b(newPullParser, "x:xmpmeta")) {
                if (!ii9Var.isEmpty()) {
                    return new jj2(j, ii9Var, b2);
                }
            }
        }
        return null;
    }

    public static ii9 b(XmlPullParser xmlPullParser, String str, String str2) {
        vu5 p = yu5.p();
        String concat = str.concat(":Item");
        String concat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (sef.c(xmlPullParser, concat)) {
                String concat3 = str2.concat(":Mime");
                String concat4 = str2.concat(":Semantic");
                String concat5 = str2.concat(":Length");
                String concat6 = str2.concat(":Padding");
                String a2 = sef.a(xmlPullParser, concat3);
                String a3 = sef.a(xmlPullParser, concat4);
                String a4 = sef.a(xmlPullParser, concat5);
                String a5 = sef.a(xmlPullParser, concat6);
                if (a2 == null || a3 == null) {
                    return ii9.e;
                }
                p.c(new yn7(a2, a3, a4 != null ? Long.parseLong(a4) : 0L, a5 != null ? Long.parseLong(a5) : 0L));
            }
        } while (!sef.b(xmlPullParser, concat2));
        return p.f();
    }
}
