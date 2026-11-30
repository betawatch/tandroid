// default package

import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class gld {
    public static final String[] a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
    public static final String[] b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
    public static final String[] c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    /* JADX WARN: Code restructure failed: missing block: B:22:0x005e, code lost:
    
        if (r6 == (-1)) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static hh2 a(String str) {
        XmlPullParser newPullParser = XmlPullParserFactory.newInstance().newPullParser();
        newPullParser.setInput(new StringReader(str));
        newPullParser.next();
        if (!f6f.c(newPullParser, "x:xmpmeta")) {
            throw e08.a("Couldn't find xmp metadata", null);
        }
        mp5 mp5Var = op5.b;
        rb9 rb9Var = rb9.e;
        long j = -9223372036854775807L;
        loop0: while (true) {
            newPullParser.next();
            if (f6f.c(newPullParser, "rdf:Description")) {
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 >= 4) {
                        break loop0;
                    }
                    String a2 = f6f.a(newPullParser, a[i2]);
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
                            String a3 = f6f.a(newPullParser, b[i3]);
                            if (a3 != null) {
                                j = Long.parseLong(a3);
                            } else {
                                i3++;
                            }
                        }
                        j = -9223372036854775807L;
                        while (true) {
                            if (i >= 2) {
                                mp5 mp5Var2 = op5.b;
                                rb9Var = rb9.e;
                                break;
                            }
                            String a4 = f6f.a(newPullParser, c[i]);
                            if (a4 != null) {
                                rb9Var = op5.v(new ui7("image/jpeg", "Primary", 0L, 0L), new ui7("video/mp4", "MotionPhoto", Long.parseLong(a4), 0L));
                                break;
                            }
                            i++;
                        }
                    }
                }
            } else if (f6f.c(newPullParser, "Container:Directory")) {
                rb9Var = b(newPullParser, "Container", "Item");
            } else if (f6f.c(newPullParser, "GContainer:Directory")) {
                rb9Var = b(newPullParser, "GContainer", "GContainerItem");
            }
            if (f6f.b(newPullParser, "x:xmpmeta")) {
                if (!rb9Var.isEmpty()) {
                    return new hh2(j, (Object) rb9Var, (byte) 3);
                }
            }
        }
        return null;
    }

    public static rb9 b(XmlPullParser xmlPullParser, String str, String str2) {
        lp5 p = op5.p();
        String concat = str.concat(":Item");
        String concat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (f6f.c(xmlPullParser, concat)) {
                String concat3 = str2.concat(":Mime");
                String concat4 = str2.concat(":Semantic");
                String concat5 = str2.concat(":Length");
                String concat6 = str2.concat(":Padding");
                String a2 = f6f.a(xmlPullParser, concat3);
                String a3 = f6f.a(xmlPullParser, concat4);
                String a4 = f6f.a(xmlPullParser, concat5);
                String a5 = f6f.a(xmlPullParser, concat6);
                if (a2 == null || a3 == null) {
                    return rb9.e;
                }
                p.c(new ui7(a2, a3, a4 != null ? Long.parseLong(a4) : 0L, a5 != null ? Long.parseLong(a5) : 0L));
            }
        } while (!f6f.b(xmlPullParser, concat2));
        return p.f();
    }
}
