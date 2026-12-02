// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class d7f {
    public static boolean a(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt != '\t' && charAt != ' ' && charAt != '\"' && charAt != ',' && charAt != '/' && charAt != '{' && charAt != '}' && charAt != '(' && charAt != ')') {
                switch (charAt) {
                    case es7.u0 /* 58 */:
                    case es7.v0 /* 59 */:
                    case es7.w0 /* 60 */:
                    case es7.x0 /* 61 */:
                    case es7.y0 /* 62 */:
                    case es7.z0 /* 63 */:
                    case '@':
                        break;
                    default:
                        switch (charAt) {
                            case es7.b1 /* 91 */:
                            case es7.c1 /* 92 */:
                            case es7.d1 /* 93 */:
                                break;
                            default:
                        }
                }
            }
            return false;
        }
        return true;
    }
}
