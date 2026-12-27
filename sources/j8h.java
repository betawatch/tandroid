// default package

import android.content.Context;
import android.net.Uri;
import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class j8h {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0142, code lost:
    
        if (r4.equals("bmp") == false) goto L89;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String a(Context context, x57 x57Var) {
        s57 s57Var = x57Var.b;
        if (s57Var == null) {
            return null;
        }
        String str = s57Var.b;
        Uri uri = s57Var.a;
        if (str == null) {
            if (Objects.equals(uri.getScheme(), "content")) {
                return context.getContentResolver().getType(uri);
            }
            String path = uri.getPath();
            if (path == null) {
                return null;
            }
            int lastIndexOf = path.lastIndexOf(".");
            if (lastIndexOf >= 0) {
                char c = 1;
                if (lastIndexOf < path.length() - 1) {
                    String c2 = jyf.c(path.substring(lastIndexOf + 1));
                    c2.getClass();
                    switch (c2.hashCode()) {
                        case 96870:
                            if (c2.equals("arw")) {
                                c = 0;
                                break;
                            }
                            c = 65535;
                            break;
                        case 97669:
                            break;
                        case 98723:
                            if (c2.equals("cr2")) {
                                c = 2;
                                break;
                            }
                            c = 65535;
                            break;
                        case 99453:
                            if (c2.equals("dib")) {
                                c = 3;
                                break;
                            }
                            c = 65535;
                            break;
                        case 102340:
                            if (c2.equals("gif")) {
                                c = 4;
                                break;
                            }
                            c = 65535;
                            break;
                        case 104085:
                            if (c2.equals("ico")) {
                                c = 5;
                                break;
                            }
                            c = 65535;
                            break;
                        case 104430:
                            if (c2.equals("k25")) {
                                c = 6;
                                break;
                            }
                            c = 65535;
                            break;
                        case 105133:
                            if (c2.equals("jfi")) {
                                c = 7;
                                break;
                            }
                            c = 65535;
                            break;
                        case 105223:
                            if (c2.equals("jif")) {
                                c = '\b';
                                break;
                            }
                            c = 65535;
                            break;
                        case 105439:
                            if (c2.equals("jpe")) {
                                c = '\t';
                                break;
                            }
                            c = 65535;
                            break;
                        case 105441:
                            if (c2.equals("jpg")) {
                                c = '\n';
                                break;
                            }
                            c = 65535;
                            break;
                        case 111145:
                            if (c2.equals("png")) {
                                c = 11;
                                break;
                            }
                            c = 65535;
                            break;
                        case 112680:
                            if (c2.equals("raw")) {
                                c = '\f';
                                break;
                            }
                            c = 65535;
                            break;
                        case 114276:
                            if (c2.equals("svg")) {
                                c = '\r';
                                break;
                            }
                            c = 65535;
                            break;
                        case 114833:
                            if (c2.equals("tif")) {
                                c = 14;
                                break;
                            }
                            c = 65535;
                            break;
                        case 3006482:
                            if (c2.equals("avif")) {
                                c = 15;
                                break;
                            }
                            c = 65535;
                            break;
                        case 3198679:
                            if (c2.equals("heic")) {
                                c = 16;
                                break;
                            }
                            c = 65535;
                            break;
                        case 3198682:
                            if (c2.equals("heif")) {
                                c = 17;
                                break;
                            }
                            c = 65535;
                            break;
                        case 3259225:
                            if (c2.equals("jfif")) {
                                c = 18;
                                break;
                            }
                            c = 65535;
                            break;
                        case 3268712:
                            if (c2.equals("jpeg")) {
                                c = 19;
                                break;
                            }
                            c = 65535;
                            break;
                        case 3542678:
                            if (c2.equals("svgz")) {
                                c = 20;
                                break;
                            }
                            c = 65535;
                            break;
                        case 3559925:
                            if (c2.equals("tiff")) {
                                c = 21;
                                break;
                            }
                            c = 65535;
                            break;
                        case 3645340:
                            if (c2.equals("webp")) {
                                c = 22;
                                break;
                            }
                            c = 65535;
                            break;
                        default:
                            c = 65535;
                            break;
                    }
                    switch (c) {
                        case 0:
                        case 2:
                        case 6:
                        case '\f':
                            return "image/raw";
                        case 1:
                        case 3:
                            return "image/bmp";
                        case 4:
                            return "image/gif";
                        case 5:
                            return "image/x-icon";
                        case 7:
                        case '\b':
                        case '\t':
                        case '\n':
                        case 18:
                        case 19:
                            return "image/jpeg";
                        case 11:
                            return "image/png";
                        case '\r':
                        case 20:
                            return "image/svg+xml";
                        case 14:
                        case 21:
                            return "image/tiff";
                        case 15:
                            return "image/avif";
                        case 16:
                            return "image/heic";
                        case 17:
                            return "image/heif";
                        case 22:
                            return "image/webp";
                        default:
                            return null;
                    }
                }
            }
        }
        return str;
    }

    public static int b(String str) {
        int h = ht7.h(str);
        if (h == 4) {
            return 2;
        }
        return h;
    }

    public static float c(bx4 bx4Var, r06 r06Var) {
        int i;
        int i2;
        int i3 = bx4Var.G;
        int i4 = bx4Var.B;
        int i5 = bx4Var.A;
        if (i3 % q28.J2 == 0) {
            i2 = i5;
            i = i4;
        } else {
            i = i5;
            i2 = i4;
        }
        float f = 0.0f;
        for (int i6 = 0; i6 < r06Var.size(); i6++) {
            q14 q14Var = (q14) r06Var.get(i6);
            if (!(q14Var instanceof f95)) {
                return -1.0f;
            }
            f95 f95Var = (f95) q14Var;
            if (q14Var instanceof uaa) {
                float f2 = ((uaa) q14Var).a;
                if (f2 % 90.0f != 0.0f) {
                    return -1.0f;
                }
                f += f2;
                if (f % 180.0f == 0.0f) {
                    i2 = i5;
                    i = i4;
                } else {
                    i = i5;
                    i2 = i4;
                }
            } else if (!f95Var.d(i2, i)) {
                return -1.0f;
            }
        }
        float f3 = f % 360.0f;
        if (f3 % 90.0f == 0.0f) {
            return f3;
        }
        return -1.0f;
    }
}
