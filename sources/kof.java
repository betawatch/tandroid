// default package

import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class kof {
    public static final String[] a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
    public static final String[] b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
    public static final String[] c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005e, code lost:
    
        if (r6 == (-1)) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static fl2 a(String str) {
        XmlPullParser newPullParser = XmlPullParserFactory.newInstance().newPullParser();
        newPullParser.setInput(new StringReader(str));
        newPullParser.next();
        if (!pah.c(newPullParser, "x:xmpmeta")) {
            throw wd8.a("Couldn't find xmp metadata", null);
        }
        uv4 uv4Var = r06.b;
        up9 up9Var = up9.e;
        long j = -9223372036854775807L;
        loop0: while (true) {
            newPullParser.next();
            byte b2 = 4;
            if (pah.c(newPullParser, "rdf:Description")) {
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 >= 4) {
                        break loop0;
                    }
                    String a2 = pah.a(newPullParser, a[i2]);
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
                            String a3 = pah.a(newPullParser, b[i3]);
                            if (a3 != null) {
                                j = Long.parseLong(a3);
                            } else {
                                i3++;
                            }
                        }
                        j = -9223372036854775807L;
                        while (true) {
                            if (i >= 2) {
                                uv4 uv4Var2 = r06.b;
                                up9Var = up9.e;
                                break;
                            }
                            String a4 = pah.a(newPullParser, c[i]);
                            if (a4 != null) {
                                up9Var = r06.v(new mu7("image/jpeg", "Primary", 0L, 0L), new mu7("video/mp4", "MotionPhoto", Long.parseLong(a4), 0L));
                                break;
                            }
                            i++;
                        }
                    }
                }
            } else if (pah.c(newPullParser, "Container:Directory")) {
                up9Var = b(newPullParser, "Container", "Item");
            } else if (pah.c(newPullParser, "GContainer:Directory")) {
                up9Var = b(newPullParser, "GContainer", "GContainerItem");
            }
            if (pah.b(newPullParser, "x:xmpmeta")) {
                if (!up9Var.isEmpty()) {
                    return new fl2(j, up9Var, b2);
                }
            }
        }
        return null;
    }

    public static up9 b(XmlPullParser xmlPullParser, String str, String str2) {
        p06 p = r06.p();
        String concat = str.concat(":Item");
        String concat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (pah.c(xmlPullParser, concat)) {
                String concat3 = str2.concat(":Mime");
                String concat4 = str2.concat(":Semantic");
                String concat5 = str2.concat(":Length");
                String concat6 = str2.concat(":Padding");
                String a2 = pah.a(xmlPullParser, concat3);
                String a3 = pah.a(xmlPullParser, concat4);
                String a4 = pah.a(xmlPullParser, concat5);
                String a5 = pah.a(xmlPullParser, concat6);
                if (a2 == null || a3 == null) {
                    return up9.e;
                }
                p.c(new mu7(a2, a3, a4 != null ? Long.parseLong(a4) : 0L, a5 != null ? Long.parseLong(a5) : 0L));
            }
        } while (!pah.b(xmlPullParser, concat2));
        return p.g();
    }
}
