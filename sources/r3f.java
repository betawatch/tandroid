// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class r3f {
    public static boolean a(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt != '\t' && charAt != ' ' && charAt != '\"' && charAt != ',' && charAt != '/' && charAt != '{' && charAt != '}' && charAt != '(' && charAt != ')') {
                switch (charAt) {
                    case op7.u0 /* 58 */:
                    case op7.v0 /* 59 */:
                    case op7.w0 /* 60 */:
                    case op7.x0 /* 61 */:
                    case op7.y0 /* 62 */:
                    case op7.z0 /* 63 */:
                    case '@':
                        break;
                    default:
                        switch (charAt) {
                            case op7.b1 /* 91 */:
                            case op7.c1 /* 92 */:
                            case op7.d1 /* 93 */:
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
