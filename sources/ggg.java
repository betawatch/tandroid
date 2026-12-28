// default package

import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class ggg {
    public static final String[] a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
    public static final String[] b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
    public static final String[] c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005e, code lost:
    
        if (r6 == (-1)) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ti2 a(String str) {
        XmlPullParser newPullParser = XmlPullParserFactory.newInstance().newPullParser();
        newPullParser.setInput(new StringReader(str));
        newPullParser.next();
        if (!w2i.c(newPullParser, "x:xmpmeta")) {
            throw c78.a("Couldn't find xmp metadata", null);
        }
        xr4 xr4Var = dv5.b;
        oh9 oh9Var = oh9.e;
        long j = -9223372036854775807L;
        loop0: while (true) {
            newPullParser.next();
            byte b2 = 4;
            if (w2i.c(newPullParser, "rdf:Description")) {
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 >= 4) {
                        break loop0;
                    }
                    String a2 = w2i.a(newPullParser, a[i2]);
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
                            String a3 = w2i.a(newPullParser, b[i3]);
                            if (a3 != null) {
                                j = Long.parseLong(a3);
                            } else {
                                i3++;
                            }
                        }
                        j = -9223372036854775807L;
                        while (true) {
                            if (i >= 2) {
                                xr4 xr4Var2 = dv5.b;
                                oh9Var = oh9.e;
                                break;
                            }
                            String a4 = w2i.a(newPullParser, c[i]);
                            if (a4 != null) {
                                oh9Var = dv5.v(new xn7("image/jpeg", "Primary", 0L, 0L), new xn7("video/mp4", "MotionPhoto", Long.parseLong(a4), 0L));
                                break;
                            }
                            i++;
                        }
                    }
                }
            } else if (w2i.c(newPullParser, "Container:Directory")) {
                oh9Var = b(newPullParser, "Container", "Item");
            } else if (w2i.c(newPullParser, "GContainer:Directory")) {
                oh9Var = b(newPullParser, "GContainer", "GContainerItem");
            }
            if (w2i.b(newPullParser, "x:xmpmeta")) {
                if (!oh9Var.isEmpty()) {
                    return new ti2(j, oh9Var, b2);
                }
            }
        }
        return null;
    }

    public static oh9 b(XmlPullParser xmlPullParser, String str, String str2) {
        bv5 p = dv5.p();
        String concat = str.concat(":Item");
        String concat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (w2i.c(xmlPullParser, concat)) {
                String concat3 = str2.concat(":Mime");
                String concat4 = str2.concat(":Semantic");
                String concat5 = str2.concat(":Length");
                String concat6 = str2.concat(":Padding");
                String a2 = w2i.a(xmlPullParser, concat3);
                String a3 = w2i.a(xmlPullParser, concat4);
                String a4 = w2i.a(xmlPullParser, concat5);
                String a5 = w2i.a(xmlPullParser, concat6);
                if (a2 == null || a3 == null) {
                    return oh9.e;
                }
                p.c(new xn7(a2, a3, a4 != null ? Long.parseLong(a4) : 0L, a5 != null ? Long.parseLong(a5) : 0L));
            }
        } while (!w2i.b(xmlPullParser, concat2));
        return p.g();
    }
}
