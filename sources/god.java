// default package

import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class god {
    public static final String[] a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
    public static final String[] b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
    public static final String[] c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    /* JADX WARN: Code restructure failed: missing block: B:22:0x005e, code lost:
    
        if (r6 == (-1)) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static bi2 a(String str) {
        XmlPullParser newPullParser = XmlPullParserFactory.newInstance().newPullParser();
        newPullParser.setInput(new StringReader(str));
        newPullParser.next();
        if (!f9f.c(newPullParser, "x:xmpmeta")) {
            throw q28.a("Couldn't find xmp metadata", null);
        }
        mr5 mr5Var = or5.b;
        de9 de9Var = de9.e;
        long j = -9223372036854775807L;
        loop0: while (true) {
            newPullParser.next();
            if (f9f.c(newPullParser, "rdf:Description")) {
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 >= 4) {
                        break loop0;
                    }
                    String a2 = f9f.a(newPullParser, a[i2]);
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
                            String a3 = f9f.a(newPullParser, b[i3]);
                            if (a3 != null) {
                                j = Long.parseLong(a3);
                            } else {
                                i3++;
                            }
                        }
                        j = -9223372036854775807L;
                        while (true) {
                            if (i >= 2) {
                                mr5 mr5Var2 = or5.b;
                                de9Var = de9.e;
                                break;
                            }
                            String a4 = f9f.a(newPullParser, c[i]);
                            if (a4 != null) {
                                de9Var = or5.v(new yk7("image/jpeg", "Primary", 0L, 0L), new yk7("video/mp4", "MotionPhoto", Long.parseLong(a4), 0L));
                                break;
                            }
                            i++;
                        }
                    }
                }
            } else if (f9f.c(newPullParser, "Container:Directory")) {
                de9Var = b(newPullParser, "Container", "Item");
            } else if (f9f.c(newPullParser, "GContainer:Directory")) {
                de9Var = b(newPullParser, "GContainer", "GContainerItem");
            }
            if (f9f.b(newPullParser, "x:xmpmeta")) {
                if (!de9Var.isEmpty()) {
                    return new bi2(j, (Object) de9Var, (byte) 3);
                }
            }
        }
        return null;
    }

    public static de9 b(XmlPullParser xmlPullParser, String str, String str2) {
        lr5 p = or5.p();
        String concat = str.concat(":Item");
        String concat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (f9f.c(xmlPullParser, concat)) {
                String concat3 = str2.concat(":Mime");
                String concat4 = str2.concat(":Semantic");
                String concat5 = str2.concat(":Length");
                String concat6 = str2.concat(":Padding");
                String a2 = f9f.a(xmlPullParser, concat3);
                String a3 = f9f.a(xmlPullParser, concat4);
                String a4 = f9f.a(xmlPullParser, concat5);
                String a5 = f9f.a(xmlPullParser, concat6);
                if (a2 == null || a3 == null) {
                    return de9.e;
                }
                p.c(new yk7(a2, a3, a4 != null ? Long.parseLong(a4) : 0L, a5 != null ? Long.parseLong(a5) : 0L));
            }
        } while (!f9f.b(xmlPullParser, concat2));
        return p.f();
    }
}
