// default package

import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class gpd {
    public static final String[] a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
    public static final String[] b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
    public static final String[] c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    /* JADX WARN: Code restructure failed: missing block: B:22:0x005e, code lost:
    
        if (r6 == (-1)) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static oi2 a(String str) {
        XmlPullParser newPullParser = XmlPullParserFactory.newInstance().newPullParser();
        newPullParser.setInput(new StringReader(str));
        newPullParser.next();
        if (!faf.c(newPullParser, "x:xmpmeta")) {
            throw g38.a("Couldn't find xmp metadata", null);
        }
        hs5 hs5Var = js5.b;
        te9 te9Var = te9.e;
        long j = -9223372036854775807L;
        loop0: while (true) {
            newPullParser.next();
            if (faf.c(newPullParser, "rdf:Description")) {
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 >= 4) {
                        break loop0;
                    }
                    String a2 = faf.a(newPullParser, a[i2]);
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
                            String a3 = faf.a(newPullParser, b[i3]);
                            if (a3 != null) {
                                j = Long.parseLong(a3);
                            } else {
                                i3++;
                            }
                        }
                        j = -9223372036854775807L;
                        while (true) {
                            if (i >= 2) {
                                hs5 hs5Var2 = js5.b;
                                te9Var = te9.e;
                                break;
                            }
                            String a4 = faf.a(newPullParser, c[i]);
                            if (a4 != null) {
                                te9Var = js5.v(new ol7("image/jpeg", "Primary", 0L, 0L), new ol7("video/mp4", "MotionPhoto", Long.parseLong(a4), 0L));
                                break;
                            }
                            i++;
                        }
                    }
                }
            } else if (faf.c(newPullParser, "Container:Directory")) {
                te9Var = b(newPullParser, "Container", "Item");
            } else if (faf.c(newPullParser, "GContainer:Directory")) {
                te9Var = b(newPullParser, "GContainer", "GContainerItem");
            }
            if (faf.b(newPullParser, "x:xmpmeta")) {
                if (!te9Var.isEmpty()) {
                    return new oi2(j, (Object) te9Var, (byte) 3);
                }
            }
        }
        return null;
    }

    public static te9 b(XmlPullParser xmlPullParser, String str, String str2) {
        gs5 p = js5.p();
        String concat = str.concat(":Item");
        String concat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (faf.c(xmlPullParser, concat)) {
                String concat3 = str2.concat(":Mime");
                String concat4 = str2.concat(":Semantic");
                String concat5 = str2.concat(":Length");
                String concat6 = str2.concat(":Padding");
                String a2 = faf.a(xmlPullParser, concat3);
                String a3 = faf.a(xmlPullParser, concat4);
                String a4 = faf.a(xmlPullParser, concat5);
                String a5 = faf.a(xmlPullParser, concat6);
                if (a2 == null || a3 == null) {
                    return te9.e;
                }
                p.c(new ol7(a2, a3, a4 != null ? Long.parseLong(a4) : 0L, a5 != null ? Long.parseLong(a5) : 0L));
            }
        } while (!faf.b(xmlPullParser, concat2));
        return p.f();
    }
}
