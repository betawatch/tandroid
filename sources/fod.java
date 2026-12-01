// default package

import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class fod {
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
        if (!e9f.c(newPullParser, "x:xmpmeta")) {
            throw p28.a("Couldn't find xmp metadata", null);
        }
        nr5 nr5Var = pr5.b;
        ce9 ce9Var = ce9.e;
        long j = -9223372036854775807L;
        loop0: while (true) {
            newPullParser.next();
            if (e9f.c(newPullParser, "rdf:Description")) {
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 >= 4) {
                        break loop0;
                    }
                    String a2 = e9f.a(newPullParser, a[i2]);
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
                            String a3 = e9f.a(newPullParser, b[i3]);
                            if (a3 != null) {
                                j = Long.parseLong(a3);
                            } else {
                                i3++;
                            }
                        }
                        j = -9223372036854775807L;
                        while (true) {
                            if (i >= 2) {
                                nr5 nr5Var2 = pr5.b;
                                ce9Var = ce9.e;
                                break;
                            }
                            String a4 = e9f.a(newPullParser, c[i]);
                            if (a4 != null) {
                                ce9Var = pr5.v(new yk7("image/jpeg", "Primary", 0L, 0L), new yk7("video/mp4", "MotionPhoto", Long.parseLong(a4), 0L));
                                break;
                            }
                            i++;
                        }
                    }
                }
            } else if (e9f.c(newPullParser, "Container:Directory")) {
                ce9Var = b(newPullParser, "Container", "Item");
            } else if (e9f.c(newPullParser, "GContainer:Directory")) {
                ce9Var = b(newPullParser, "GContainer", "GContainerItem");
            }
            if (e9f.b(newPullParser, "x:xmpmeta")) {
                if (!ce9Var.isEmpty()) {
                    return new bi2(j, (Object) ce9Var, (byte) 3);
                }
            }
        }
        return null;
    }

    public static ce9 b(XmlPullParser xmlPullParser, String str, String str2) {
        mr5 p = pr5.p();
        String concat = str.concat(":Item");
        String concat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (e9f.c(xmlPullParser, concat)) {
                String concat3 = str2.concat(":Mime");
                String concat4 = str2.concat(":Semantic");
                String concat5 = str2.concat(":Length");
                String concat6 = str2.concat(":Padding");
                String a2 = e9f.a(xmlPullParser, concat3);
                String a3 = e9f.a(xmlPullParser, concat4);
                String a4 = e9f.a(xmlPullParser, concat5);
                String a5 = e9f.a(xmlPullParser, concat6);
                if (a2 == null || a3 == null) {
                    return ce9.e;
                }
                p.c(new yk7(a2, a3, a4 != null ? Long.parseLong(a4) : 0L, a5 != null ? Long.parseLong(a5) : 0L));
            }
        } while (!e9f.b(xmlPullParser, concat2));
        return p.f();
    }
}
