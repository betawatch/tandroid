// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class b4i {
    public static boolean a(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt != '\t' && charAt != ' ' && charAt != '\"' && charAt != ',' && charAt != '/' && charAt != '{' && charAt != '}' && charAt != '(' && charAt != ')') {
                switch (charAt) {
                    case ex7.u0 /* 58 */:
                    case ex7.v0 /* 59 */:
                    case ex7.w0 /* 60 */:
                    case ex7.x0 /* 61 */:
                    case ex7.y0 /* 62 */:
                    case ex7.z0 /* 63 */:
                    case '@':
                        break;
                    default:
                        switch (charAt) {
                            case ex7.b1 /* 91 */:
                            case ex7.c1 /* 92 */:
                            case ex7.d1 /* 93 */:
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
