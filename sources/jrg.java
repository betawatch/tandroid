// default package

import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class jrg {
    public static final String[] a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
    public static final String[] b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
    public static final String[] c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005e, code lost:
    
        if (r6 == (-1)) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static mg2 a(String str) {
        XmlPullParser newPullParser = XmlPullParserFactory.newInstance().newPullParser();
        newPullParser.setInput(new StringReader(str));
        newPullParser.next();
        if (!ggi.c(newPullParser, "x:xmpmeta")) {
            throw u18.a("Couldn't find xmp metadata", null);
        }
        sn4 sn4Var = xp5.b;
        da9 da9Var = da9.e;
        long j = -9223372036854775807L;
        loop0: while (true) {
            newPullParser.next();
            byte b2 = 4;
            if (ggi.c(newPullParser, "rdf:Description")) {
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 >= 4) {
                        break loop0;
                    }
                    String a2 = ggi.a(newPullParser, a[i2]);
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
                            String a3 = ggi.a(newPullParser, b[i3]);
                            if (a3 != null) {
                                j = Long.parseLong(a3);
                            } else {
                                i3++;
                            }
                        }
                        j = -9223372036854775807L;
                        while (true) {
                            if (i >= 2) {
                                sn4 sn4Var2 = xp5.b;
                                da9Var = da9.e;
                                break;
                            }
                            String a4 = ggi.a(newPullParser, c[i]);
                            if (a4 != null) {
                                da9Var = xp5.v(new hi7("image/jpeg", "Primary", 0L, 0L), new hi7("video/mp4", "MotionPhoto", Long.parseLong(a4), 0L));
                                break;
                            }
                            i++;
                        }
                    }
                }
            } else if (ggi.c(newPullParser, "Container:Directory")) {
                da9Var = b(newPullParser, "Container", "Item");
            } else if (ggi.c(newPullParser, "GContainer:Directory")) {
                da9Var = b(newPullParser, "GContainer", "GContainerItem");
            }
            if (ggi.b(newPullParser, "x:xmpmeta")) {
                if (!da9Var.isEmpty()) {
                    return new mg2(j, da9Var, b2);
                }
            }
        }
        return null;
    }

    public static da9 b(XmlPullParser xmlPullParser, String str, String str2) {
        vp5 p = xp5.p();
        String concat = str.concat(":Item");
        String concat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (ggi.c(xmlPullParser, concat)) {
                String concat3 = str2.concat(":Mime");
                String concat4 = str2.concat(":Semantic");
                String concat5 = str2.concat(":Length");
                String concat6 = str2.concat(":Padding");
                String a2 = ggi.a(xmlPullParser, concat3);
                String a3 = ggi.a(xmlPullParser, concat4);
                String a4 = ggi.a(xmlPullParser, concat5);
                String a5 = ggi.a(xmlPullParser, concat6);
                if (a2 == null || a3 == null) {
                    return da9.e;
                }
                p.c(new hi7(a2, a3, a4 != null ? Long.parseLong(a4) : 0L, a5 != null ? Long.parseLong(a5) : 0L));
            }
        } while (!ggi.b(xmlPullParser, concat2));
        return p.g();
    }
}
