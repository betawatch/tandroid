// default package

import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class mrd {
    public static final String[] a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
    public static final String[] b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
    public static final String[] c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    /* JADX WARN: Code restructure failed: missing block: B:22:0x005e, code lost:
    
        if (r6 == (-1)) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static xi2 a(String str) {
        XmlPullParser newPullParser = XmlPullParserFactory.newInstance().newPullParser();
        newPullParser.setInput(new StringReader(str));
        newPullParser.next();
        if (!pcf.c(newPullParser, "x:xmpmeta")) {
            throw r58.a("Couldn't find xmp metadata", null);
        }
        zt5 zt5Var = bu5.b;
        dh9 dh9Var = dh9.e;
        long j = -9223372036854775807L;
        loop0: while (true) {
            newPullParser.next();
            if (pcf.c(newPullParser, "rdf:Description")) {
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 >= 4) {
                        break loop0;
                    }
                    String a2 = pcf.a(newPullParser, a[i2]);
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
                            String a3 = pcf.a(newPullParser, b[i3]);
                            if (a3 != null) {
                                j = Long.parseLong(a3);
                            } else {
                                i3++;
                            }
                        }
                        j = -9223372036854775807L;
                        while (true) {
                            if (i >= 2) {
                                zt5 zt5Var2 = bu5.b;
                                dh9Var = dh9.e;
                                break;
                            }
                            String a4 = pcf.a(newPullParser, c[i]);
                            if (a4 != null) {
                                dh9Var = bu5.v(new ym7("image/jpeg", "Primary", 0L, 0L), new ym7("video/mp4", "MotionPhoto", Long.parseLong(a4), 0L));
                                break;
                            }
                            i++;
                        }
                    }
                }
            } else if (pcf.c(newPullParser, "Container:Directory")) {
                dh9Var = b(newPullParser, "Container", "Item");
            } else if (pcf.c(newPullParser, "GContainer:Directory")) {
                dh9Var = b(newPullParser, "GContainer", "GContainerItem");
            }
            if (pcf.b(newPullParser, "x:xmpmeta")) {
                if (!dh9Var.isEmpty()) {
                    return new xi2(j, (Object) dh9Var, (byte) 3);
                }
            }
        }
        return null;
    }

    public static dh9 b(XmlPullParser xmlPullParser, String str, String str2) {
        yt5 p = bu5.p();
        String concat = str.concat(":Item");
        String concat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (pcf.c(xmlPullParser, concat)) {
                String concat3 = str2.concat(":Mime");
                String concat4 = str2.concat(":Semantic");
                String concat5 = str2.concat(":Length");
                String concat6 = str2.concat(":Padding");
                String a2 = pcf.a(xmlPullParser, concat3);
                String a3 = pcf.a(xmlPullParser, concat4);
                String a4 = pcf.a(xmlPullParser, concat5);
                String a5 = pcf.a(xmlPullParser, concat6);
                if (a2 == null || a3 == null) {
                    return dh9.e;
                }
                p.c(new ym7(a2, a3, a4 != null ? Long.parseLong(a4) : 0L, a5 != null ? Long.parseLong(a5) : 0L));
            }
        } while (!pcf.b(xmlPullParser, concat2));
        return p.f();
    }
}
