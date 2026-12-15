// default package

import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class ptd {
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
        if (!uef.c(newPullParser, "x:xmpmeta")) {
            throw w68.a("Couldn't find xmp metadata", null);
        }
        xu5 xu5Var = zu5.b;
        ji9 ji9Var = ji9.e;
        long j = -9223372036854775807L;
        loop0: while (true) {
            newPullParser.next();
            byte b2 = 4;
            if (uef.c(newPullParser, "rdf:Description")) {
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 >= 4) {
                        break loop0;
                    }
                    String a2 = uef.a(newPullParser, a[i2]);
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
                            String a3 = uef.a(newPullParser, b[i3]);
                            if (a3 != null) {
                                j = Long.parseLong(a3);
                            } else {
                                i3++;
                            }
                        }
                        j = -9223372036854775807L;
                        while (true) {
                            if (i >= 2) {
                                xu5 xu5Var2 = zu5.b;
                                ji9Var = ji9.e;
                                break;
                            }
                            String a4 = uef.a(newPullParser, c[i]);
                            if (a4 != null) {
                                ji9Var = zu5.v(new zn7("image/jpeg", "Primary", 0L, 0L), new zn7("video/mp4", "MotionPhoto", Long.parseLong(a4), 0L));
                                break;
                            }
                            i++;
                        }
                    }
                }
            } else if (uef.c(newPullParser, "Container:Directory")) {
                ji9Var = b(newPullParser, "Container", "Item");
            } else if (uef.c(newPullParser, "GContainer:Directory")) {
                ji9Var = b(newPullParser, "GContainer", "GContainerItem");
            }
            if (uef.b(newPullParser, "x:xmpmeta")) {
                if (!ji9Var.isEmpty()) {
                    return new jj2(j, ji9Var, b2);
                }
            }
        }
        return null;
    }

    public static ji9 b(XmlPullParser xmlPullParser, String str, String str2) {
        wu5 p = zu5.p();
        String concat = str.concat(":Item");
        String concat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (uef.c(xmlPullParser, concat)) {
                String concat3 = str2.concat(":Mime");
                String concat4 = str2.concat(":Semantic");
                String concat5 = str2.concat(":Length");
                String concat6 = str2.concat(":Padding");
                String a2 = uef.a(xmlPullParser, concat3);
                String a3 = uef.a(xmlPullParser, concat4);
                String a4 = uef.a(xmlPullParser, concat5);
                String a5 = uef.a(xmlPullParser, concat6);
                if (a2 == null || a3 == null) {
                    return ji9.e;
                }
                p.c(new zn7(a2, a3, a4 != null ? Long.parseLong(a4) : 0L, a5 != null ? Long.parseLong(a5) : 0L));
            }
        } while (!uef.b(xmlPullParser, concat2));
        return p.f();
    }
}
