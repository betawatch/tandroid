// default package

import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class fpd {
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
        if (!eaf.c(newPullParser, "x:xmpmeta")) {
            throw f38.a("Couldn't find xmp metadata", null);
        }
        gs5 gs5Var = is5.b;
        se9 se9Var = se9.e;
        long j = -9223372036854775807L;
        loop0: while (true) {
            newPullParser.next();
            if (eaf.c(newPullParser, "rdf:Description")) {
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 >= 4) {
                        break loop0;
                    }
                    String a2 = eaf.a(newPullParser, a[i2]);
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
                            String a3 = eaf.a(newPullParser, b[i3]);
                            if (a3 != null) {
                                j = Long.parseLong(a3);
                            } else {
                                i3++;
                            }
                        }
                        j = -9223372036854775807L;
                        while (true) {
                            if (i >= 2) {
                                gs5 gs5Var2 = is5.b;
                                se9Var = se9.e;
                                break;
                            }
                            String a4 = eaf.a(newPullParser, c[i]);
                            if (a4 != null) {
                                se9Var = is5.v(new nl7("image/jpeg", "Primary", 0L, 0L), new nl7("video/mp4", "MotionPhoto", Long.parseLong(a4), 0L));
                                break;
                            }
                            i++;
                        }
                    }
                }
            } else if (eaf.c(newPullParser, "Container:Directory")) {
                se9Var = b(newPullParser, "Container", "Item");
            } else if (eaf.c(newPullParser, "GContainer:Directory")) {
                se9Var = b(newPullParser, "GContainer", "GContainerItem");
            }
            if (eaf.b(newPullParser, "x:xmpmeta")) {
                if (!se9Var.isEmpty()) {
                    return new oi2(j, (Object) se9Var, (byte) 3);
                }
            }
        }
        return null;
    }

    public static se9 b(XmlPullParser xmlPullParser, String str, String str2) {
        fs5 p = is5.p();
        String concat = str.concat(":Item");
        String concat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (eaf.c(xmlPullParser, concat)) {
                String concat3 = str2.concat(":Mime");
                String concat4 = str2.concat(":Semantic");
                String concat5 = str2.concat(":Length");
                String concat6 = str2.concat(":Padding");
                String a2 = eaf.a(xmlPullParser, concat3);
                String a3 = eaf.a(xmlPullParser, concat4);
                String a4 = eaf.a(xmlPullParser, concat5);
                String a5 = eaf.a(xmlPullParser, concat6);
                if (a2 == null || a3 == null) {
                    return se9.e;
                }
                p.c(new nl7(a2, a3, a4 != null ? Long.parseLong(a4) : 0L, a5 != null ? Long.parseLong(a5) : 0L));
            }
        } while (!eaf.b(xmlPullParser, concat2));
        return p.f();
    }
}
