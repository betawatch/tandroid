// default package

import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class tld {
    public static final String[] a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
    public static final String[] b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
    public static final String[] c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    /* JADX WARN: Code restructure failed: missing block: B:22:0x005f, code lost:
    
        if (r6 == (-1)) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static gi2 a(String str) {
        XmlPullParser newPullParser = XmlPullParserFactory.newInstance().newPullParser();
        newPullParser.setInput(new StringReader(str));
        newPullParser.next();
        if (!r6f.c(newPullParser, "x:xmpmeta")) {
            throw q08.a("Couldn't find xmp metadata", null);
        }
        iq5 iq5Var = kq5.b;
        bc9 bc9Var = bc9.e;
        long j = -9223372036854775807L;
        loop0: while (true) {
            newPullParser.next();
            byte b2 = 2;
            if (r6f.c(newPullParser, "rdf:Description")) {
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 >= 4) {
                        break loop0;
                    }
                    String a2 = r6f.a(newPullParser, a[i2]);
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
                            String a3 = r6f.a(newPullParser, b[i3]);
                            if (a3 != null) {
                                j = Long.parseLong(a3);
                            } else {
                                i3++;
                            }
                        }
                        j = -9223372036854775807L;
                        while (true) {
                            if (i >= 2) {
                                iq5 iq5Var2 = kq5.b;
                                bc9Var = bc9.e;
                                break;
                            }
                            String a4 = r6f.a(newPullParser, c[i]);
                            if (a4 != null) {
                                bc9Var = kq5.v(new qj7("image/jpeg", "Primary", 0L, 0L), new qj7("video/mp4", "MotionPhoto", Long.parseLong(a4), 0L));
                                break;
                            }
                            i++;
                        }
                    }
                }
            } else if (r6f.c(newPullParser, "Container:Directory")) {
                bc9Var = b(newPullParser, "Container", "Item");
            } else if (r6f.c(newPullParser, "GContainer:Directory")) {
                bc9Var = b(newPullParser, "GContainer", "GContainerItem");
            }
            if (r6f.b(newPullParser, "x:xmpmeta")) {
                if (!bc9Var.isEmpty()) {
                    return new gi2(j, bc9Var, b2);
                }
            }
        }
        return null;
    }

    public static bc9 b(XmlPullParser xmlPullParser, String str, String str2) {
        hq5 p = kq5.p();
        String concat = str.concat(":Item");
        String concat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (r6f.c(xmlPullParser, concat)) {
                String concat3 = str2.concat(":Mime");
                String concat4 = str2.concat(":Semantic");
                String concat5 = str2.concat(":Length");
                String concat6 = str2.concat(":Padding");
                String a2 = r6f.a(xmlPullParser, concat3);
                String a3 = r6f.a(xmlPullParser, concat4);
                String a4 = r6f.a(xmlPullParser, concat5);
                String a5 = r6f.a(xmlPullParser, concat6);
                if (a2 == null || a3 == null) {
                    return bc9.e;
                }
                p.c(new qj7(a2, a3, a4 != null ? Long.parseLong(a4) : 0L, a5 != null ? Long.parseLong(a5) : 0L));
            }
        } while (!r6f.b(xmlPullParser, concat2));
        return p.f();
    }
}
