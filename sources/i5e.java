// default package

import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class i5e {
    public static final String[] a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
    public static final String[] b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
    public static final String[] c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005e, code lost:
    
        if (r6 == (-1)) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static nl2 a(String str) {
        XmlPullParser newPullParser = XmlPullParserFactory.newInstance().newPullParser();
        newPullParser.setInput(new StringReader(str));
        newPullParser.next();
        if (!xqf.c(newPullParser, "x:xmpmeta")) {
            throw be8.a("Couldn't find xmp metadata", null);
        }
        zv4 zv4Var = x06.b;
        zp9 zp9Var = zp9.e;
        long j = -9223372036854775807L;
        loop0: while (true) {
            newPullParser.next();
            byte b2 = 4;
            if (xqf.c(newPullParser, "rdf:Description")) {
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 >= 4) {
                        break loop0;
                    }
                    String a2 = xqf.a(newPullParser, a[i2]);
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
                            String a3 = xqf.a(newPullParser, b[i3]);
                            if (a3 != null) {
                                j = Long.parseLong(a3);
                            } else {
                                i3++;
                            }
                        }
                        j = -9223372036854775807L;
                        while (true) {
                            if (i >= 2) {
                                zv4 zv4Var2 = x06.b;
                                zp9Var = zp9.e;
                                break;
                            }
                            String a4 = xqf.a(newPullParser, c[i]);
                            if (a4 != null) {
                                zp9Var = x06.v(new qu7("image/jpeg", "Primary", 0L, 0L), new qu7("video/mp4", "MotionPhoto", Long.parseLong(a4), 0L));
                                break;
                            }
                            i++;
                        }
                    }
                }
            } else if (xqf.c(newPullParser, "Container:Directory")) {
                zp9Var = b(newPullParser, "Container", "Item");
            } else if (xqf.c(newPullParser, "GContainer:Directory")) {
                zp9Var = b(newPullParser, "GContainer", "GContainerItem");
            }
            if (xqf.b(newPullParser, "x:xmpmeta")) {
                if (!zp9Var.isEmpty()) {
                    return new nl2(j, zp9Var, b2);
                }
            }
        }
        return null;
    }

    public static zp9 b(XmlPullParser xmlPullParser, String str, String str2) {
        v06 p = x06.p();
        String concat = str.concat(":Item");
        String concat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (xqf.c(xmlPullParser, concat)) {
                String concat3 = str2.concat(":Mime");
                String concat4 = str2.concat(":Semantic");
                String concat5 = str2.concat(":Length");
                String concat6 = str2.concat(":Padding");
                String a2 = xqf.a(xmlPullParser, concat3);
                String a3 = xqf.a(xmlPullParser, concat4);
                String a4 = xqf.a(xmlPullParser, concat5);
                String a5 = xqf.a(xmlPullParser, concat6);
                if (a2 == null || a3 == null) {
                    return zp9.e;
                }
                p.c(new qu7(a2, a3, a4 != null ? Long.parseLong(a4) : 0L, a5 != null ? Long.parseLong(a5) : 0L));
            }
        } while (!xqf.b(xmlPullParser, concat2));
        return p.g();
    }
}
