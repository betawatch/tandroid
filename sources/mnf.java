// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class mnf {
    public static boolean a(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt != '\t' && charAt != ' ' && charAt != '\"' && charAt != ',' && charAt != '/' && charAt != '{' && charAt != '}' && charAt != '(' && charAt != ')') {
                switch (charAt) {
                    case v18.u0 /* 58 */:
                    case v18.v0 /* 59 */:
                    case v18.w0 /* 60 */:
                    case v18.x0 /* 61 */:
                    case v18.y0 /* 62 */:
                    case v18.z0 /* 63 */:
                    case '@':
                        break;
                    default:
                        switch (charAt) {
                            case v18.b1 /* 91 */:
                            case v18.c1 /* 92 */:
                            case v18.d1 /* 93 */:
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
