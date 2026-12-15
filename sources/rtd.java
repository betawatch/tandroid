// default package

import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class rtd {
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
        if (!wef.c(newPullParser, "x:xmpmeta")) {
            throw y68.a("Couldn't find xmp metadata", null);
        }
        zu5 zu5Var = bv5.b;
        li9 li9Var = li9.e;
        long j = -9223372036854775807L;
        loop0: while (true) {
            newPullParser.next();
            byte b2 = 4;
            if (wef.c(newPullParser, "rdf:Description")) {
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 >= 4) {
                        break loop0;
                    }
                    String a2 = wef.a(newPullParser, a[i2]);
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
                            String a3 = wef.a(newPullParser, b[i3]);
                            if (a3 != null) {
                                j = Long.parseLong(a3);
                            } else {
                                i3++;
                            }
                        }
                        j = -9223372036854775807L;
                        while (true) {
                            if (i >= 2) {
                                zu5 zu5Var2 = bv5.b;
                                li9Var = li9.e;
                                break;
                            }
                            String a4 = wef.a(newPullParser, c[i]);
                            if (a4 != null) {
                                li9Var = bv5.v(new bo7("image/jpeg", "Primary", 0L, 0L), new bo7("video/mp4", "MotionPhoto", Long.parseLong(a4), 0L));
                                break;
                            }
                            i++;
                        }
                    }
                }
            } else if (wef.c(newPullParser, "Container:Directory")) {
                li9Var = b(newPullParser, "Container", "Item");
            } else if (wef.c(newPullParser, "GContainer:Directory")) {
                li9Var = b(newPullParser, "GContainer", "GContainerItem");
            }
            if (wef.b(newPullParser, "x:xmpmeta")) {
                if (!li9Var.isEmpty()) {
                    return new jj2(j, li9Var, b2);
                }
            }
        }
        return null;
    }

    public static li9 b(XmlPullParser xmlPullParser, String str, String str2) {
        yu5 p = bv5.p();
        String concat = str.concat(":Item");
        String concat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (wef.c(xmlPullParser, concat)) {
                String concat3 = str2.concat(":Mime");
                String concat4 = str2.concat(":Semantic");
                String concat5 = str2.concat(":Length");
                String concat6 = str2.concat(":Padding");
                String a2 = wef.a(xmlPullParser, concat3);
                String a3 = wef.a(xmlPullParser, concat4);
                String a4 = wef.a(xmlPullParser, concat5);
                String a5 = wef.a(xmlPullParser, concat6);
                if (a2 == null || a3 == null) {
                    return li9.e;
                }
                p.c(new bo7(a2, a3, a4 != null ? Long.parseLong(a4) : 0L, a5 != null ? Long.parseLong(a5) : 0L));
            }
        } while (!wef.b(xmlPullParser, concat2));
        return p.f();
    }
}
