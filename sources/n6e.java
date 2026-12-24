// default package

import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class n6e {
    public static final String[] a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
    public static final String[] b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
    public static final String[] c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005e, code lost:
    
        if (r6 == (-1)) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static pl2 a(String str) {
        XmlPullParser newPullParser = XmlPullParserFactory.newInstance().newPullParser();
        newPullParser.setInput(new StringReader(str));
        newPullParser.next();
        if (!fsf.c(newPullParser, "x:xmpmeta")) {
            throw bf8.a("Couldn't find xmp metadata", null);
        }
        bw4 bw4Var = b16.b;
        zq9 zq9Var = zq9.e;
        long j = -9223372036854775807L;
        loop0: while (true) {
            newPullParser.next();
            byte b2 = 4;
            if (fsf.c(newPullParser, "rdf:Description")) {
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 >= 4) {
                        break loop0;
                    }
                    String a2 = fsf.a(newPullParser, a[i2]);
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
                            String a3 = fsf.a(newPullParser, b[i3]);
                            if (a3 != null) {
                                j = Long.parseLong(a3);
                            } else {
                                i3++;
                            }
                        }
                        j = -9223372036854775807L;
                        while (true) {
                            if (i >= 2) {
                                bw4 bw4Var2 = b16.b;
                                zq9Var = zq9.e;
                                break;
                            }
                            String a4 = fsf.a(newPullParser, c[i]);
                            if (a4 != null) {
                                zq9Var = b16.v(new ev7("image/jpeg", "Primary", 0L, 0L), new ev7("video/mp4", "MotionPhoto", Long.parseLong(a4), 0L));
                                break;
                            }
                            i++;
                        }
                    }
                }
            } else if (fsf.c(newPullParser, "Container:Directory")) {
                zq9Var = b(newPullParser, "Container", "Item");
            } else if (fsf.c(newPullParser, "GContainer:Directory")) {
                zq9Var = b(newPullParser, "GContainer", "GContainerItem");
            }
            if (fsf.b(newPullParser, "x:xmpmeta")) {
                if (!zq9Var.isEmpty()) {
                    return new pl2(j, zq9Var, b2);
                }
            }
        }
        return null;
    }

    public static zq9 b(XmlPullParser xmlPullParser, String str, String str2) {
        z06 p = b16.p();
        String concat = str.concat(":Item");
        String concat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (fsf.c(xmlPullParser, concat)) {
                String concat3 = str2.concat(":Mime");
                String concat4 = str2.concat(":Semantic");
                String concat5 = str2.concat(":Length");
                String concat6 = str2.concat(":Padding");
                String a2 = fsf.a(xmlPullParser, concat3);
                String a3 = fsf.a(xmlPullParser, concat4);
                String a4 = fsf.a(xmlPullParser, concat5);
                String a5 = fsf.a(xmlPullParser, concat6);
                if (a2 == null || a3 == null) {
                    return zq9.e;
                }
                p.c(new ev7(a2, a3, a4 != null ? Long.parseLong(a4) : 0L, a5 != null ? Long.parseLong(a5) : 0L));
            }
        } while (!fsf.b(xmlPullParser, concat2));
        return p.g();
    }
}
