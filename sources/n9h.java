// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class n9h {
    public static boolean a(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt != '\t' && charAt != ' ' && charAt != '\"' && charAt != ',' && charAt != '/' && charAt != '{' && charAt != '}' && charAt != '(' && charAt != ')') {
                switch (charAt) {
                    case e38.u0 /* 58 */:
                    case e38.v0 /* 59 */:
                    case e38.w0 /* 60 */:
                    case e38.x0 /* 61 */:
                    case e38.y0 /* 62 */:
                    case e38.z0 /* 63 */:
                    case '@':
                        break;
                    default:
                        switch (charAt) {
                            case e38.b1 /* 91 */:
                            case e38.c1 /* 92 */:
                            case e38.d1 /* 93 */:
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
