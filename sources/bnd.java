// default package

import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class bnd {
    public static final String[] a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
    public static final String[] b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
    public static final String[] c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    /* JADX WARN: Code restructure failed: missing block: B:22:0x005f, code lost:
    
        if (r6 == (-1)) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ih2 a(String str) {
        XmlPullParser newPullParser = XmlPullParserFactory.newInstance().newPullParser();
        newPullParser.setInput(new StringReader(str));
        newPullParser.next();
        if (!a8f.c(newPullParser, "x:xmpmeta")) {
            throw l18.a("Couldn't find xmp metadata", null);
        }
        qq5 qq5Var = sq5.b;
        yc9 yc9Var = yc9.e;
        long j = -9223372036854775807L;
        loop0: while (true) {
            newPullParser.next();
            byte b2 = 2;
            if (a8f.c(newPullParser, "rdf:Description")) {
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 >= 4) {
                        break loop0;
                    }
                    String a2 = a8f.a(newPullParser, a[i2]);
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
                            String a3 = a8f.a(newPullParser, b[i3]);
                            if (a3 != null) {
                                j = Long.parseLong(a3);
                            } else {
                                i3++;
                            }
                        }
                        j = -9223372036854775807L;
                        while (true) {
                            if (i >= 2) {
                                qq5 qq5Var2 = sq5.b;
                                yc9Var = yc9.e;
                                break;
                            }
                            String a4 = a8f.a(newPullParser, c[i]);
                            if (a4 != null) {
                                yc9Var = sq5.v(new xj7("image/jpeg", "Primary", 0L, 0L), new xj7("video/mp4", "MotionPhoto", Long.parseLong(a4), 0L));
                                break;
                            }
                            i++;
                        }
                    }
                }
            } else if (a8f.c(newPullParser, "Container:Directory")) {
                yc9Var = b(newPullParser, "Container", "Item");
            } else if (a8f.c(newPullParser, "GContainer:Directory")) {
                yc9Var = b(newPullParser, "GContainer", "GContainerItem");
            }
            if (a8f.b(newPullParser, "x:xmpmeta")) {
                if (!yc9Var.isEmpty()) {
                    return new ih2(j, yc9Var, b2);
                }
            }
        }
        return null;
    }

    public static yc9 b(XmlPullParser xmlPullParser, String str, String str2) {
        pq5 p = sq5.p();
        String concat = str.concat(":Item");
        String concat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (a8f.c(xmlPullParser, concat)) {
                String concat3 = str2.concat(":Mime");
                String concat4 = str2.concat(":Semantic");
                String concat5 = str2.concat(":Length");
                String concat6 = str2.concat(":Padding");
                String a2 = a8f.a(xmlPullParser, concat3);
                String a3 = a8f.a(xmlPullParser, concat4);
                String a4 = a8f.a(xmlPullParser, concat5);
                String a5 = a8f.a(xmlPullParser, concat6);
                if (a2 == null || a3 == null) {
                    return yc9.e;
                }
                p.c(new xj7(a2, a3, a4 != null ? Long.parseLong(a4) : 0L, a5 != null ? Long.parseLong(a5) : 0L));
            }
        } while (!a8f.b(xmlPullParser, concat2));
        return p.f();
    }
}
