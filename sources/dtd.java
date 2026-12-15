// default package

import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class dtd {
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
        if (!ief.c(newPullParser, "x:xmpmeta")) {
            throw s68.a("Couldn't find xmp metadata", null);
        }
        uu5 uu5Var = wu5.b;
        fi9 fi9Var = fi9.e;
        long j = -9223372036854775807L;
        loop0: while (true) {
            newPullParser.next();
            byte b2 = 4;
            if (ief.c(newPullParser, "rdf:Description")) {
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 >= 4) {
                        break loop0;
                    }
                    String a2 = ief.a(newPullParser, a[i2]);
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
                            String a3 = ief.a(newPullParser, b[i3]);
                            if (a3 != null) {
                                j = Long.parseLong(a3);
                            } else {
                                i3++;
                            }
                        }
                        j = -9223372036854775807L;
                        while (true) {
                            if (i >= 2) {
                                uu5 uu5Var2 = wu5.b;
                                fi9Var = fi9.e;
                                break;
                            }
                            String a4 = ief.a(newPullParser, c[i]);
                            if (a4 != null) {
                                fi9Var = wu5.v(new vn7("image/jpeg", "Primary", 0L, 0L), new vn7("video/mp4", "MotionPhoto", Long.parseLong(a4), 0L));
                                break;
                            }
                            i++;
                        }
                    }
                }
            } else if (ief.c(newPullParser, "Container:Directory")) {
                fi9Var = b(newPullParser, "Container", "Item");
            } else if (ief.c(newPullParser, "GContainer:Directory")) {
                fi9Var = b(newPullParser, "GContainer", "GContainerItem");
            }
            if (ief.b(newPullParser, "x:xmpmeta")) {
                if (!fi9Var.isEmpty()) {
                    return new jj2(j, fi9Var, b2);
                }
            }
        }
        return null;
    }

    public static fi9 b(XmlPullParser xmlPullParser, String str, String str2) {
        tu5 p = wu5.p();
        String concat = str.concat(":Item");
        String concat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (ief.c(xmlPullParser, concat)) {
                String concat3 = str2.concat(":Mime");
                String concat4 = str2.concat(":Semantic");
                String concat5 = str2.concat(":Length");
                String concat6 = str2.concat(":Padding");
                String a2 = ief.a(xmlPullParser, concat3);
                String a3 = ief.a(xmlPullParser, concat4);
                String a4 = ief.a(xmlPullParser, concat5);
                String a5 = ief.a(xmlPullParser, concat6);
                if (a2 == null || a3 == null) {
                    return fi9.e;
                }
                p.c(new vn7(a2, a3, a4 != null ? Long.parseLong(a4) : 0L, a5 != null ? Long.parseLong(a5) : 0L));
            }
        } while (!ief.b(xmlPullParser, concat2));
        return p.f();
    }
}
