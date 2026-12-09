// default package

import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class srd {
    public static final String[] a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
    public static final String[] b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
    public static final String[] c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    /* JADX WARN: Code restructure failed: missing block: B:22:0x005e, code lost:
    
        if (r6 == (-1)) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static xi2 a(String str) {
        XmlPullParser newPullParser = XmlPullParserFactory.newInstance().newPullParser();
        newPullParser.setInput(new StringReader(str));
        newPullParser.next();
        if (!xcf.c(newPullParser, "x:xmpmeta")) {
            throw c68.a("Couldn't find xmp metadata", null);
        }
        au5 au5Var = cu5.b;
        mh9 mh9Var = mh9.e;
        long j = -9223372036854775807L;
        loop0: while (true) {
            newPullParser.next();
            if (xcf.c(newPullParser, "rdf:Description")) {
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 >= 4) {
                        break loop0;
                    }
                    String a2 = xcf.a(newPullParser, a[i2]);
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
                            String a3 = xcf.a(newPullParser, b[i3]);
                            if (a3 != null) {
                                j = Long.parseLong(a3);
                            } else {
                                i3++;
                            }
                        }
                        j = -9223372036854775807L;
                        while (true) {
                            if (i >= 2) {
                                au5 au5Var2 = cu5.b;
                                mh9Var = mh9.e;
                                break;
                            }
                            String a4 = xcf.a(newPullParser, c[i]);
                            if (a4 != null) {
                                mh9Var = cu5.v(new ln7("image/jpeg", "Primary", 0L, 0L), new ln7("video/mp4", "MotionPhoto", Long.parseLong(a4), 0L));
                                break;
                            }
                            i++;
                        }
                    }
                }
            } else if (xcf.c(newPullParser, "Container:Directory")) {
                mh9Var = b(newPullParser, "Container", "Item");
            } else if (xcf.c(newPullParser, "GContainer:Directory")) {
                mh9Var = b(newPullParser, "GContainer", "GContainerItem");
            }
            if (xcf.b(newPullParser, "x:xmpmeta")) {
                if (!mh9Var.isEmpty()) {
                    return new xi2(j, (Object) mh9Var, (byte) 3);
                }
            }
        }
        return null;
    }

    public static mh9 b(XmlPullParser xmlPullParser, String str, String str2) {
        zt5 p = cu5.p();
        String concat = str.concat(":Item");
        String concat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (xcf.c(xmlPullParser, concat)) {
                String concat3 = str2.concat(":Mime");
                String concat4 = str2.concat(":Semantic");
                String concat5 = str2.concat(":Length");
                String concat6 = str2.concat(":Padding");
                String a2 = xcf.a(xmlPullParser, concat3);
                String a3 = xcf.a(xmlPullParser, concat4);
                String a4 = xcf.a(xmlPullParser, concat5);
                String a5 = xcf.a(xmlPullParser, concat6);
                if (a2 == null || a3 == null) {
                    return mh9.e;
                }
                p.c(new ln7(a2, a3, a4 != null ? Long.parseLong(a4) : 0L, a5 != null ? Long.parseLong(a5) : 0L));
            }
        } while (!xcf.b(xmlPullParser, concat2));
        return p.f();
    }
}
