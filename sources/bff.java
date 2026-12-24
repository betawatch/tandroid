// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class bff {
    public static boolean a(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt != '\t' && charAt != ' ' && charAt != '\"' && charAt != ',' && charAt != '/' && charAt != '{' && charAt != '}' && charAt != '(' && charAt != ')') {
                switch (charAt) {
                    case xw7.u0 /* 58 */:
                    case xw7.v0 /* 59 */:
                    case xw7.w0 /* 60 */:
                    case xw7.x0 /* 61 */:
                    case xw7.y0 /* 62 */:
                    case xw7.z0 /* 63 */:
                    case '@':
                        break;
                    default:
                        switch (charAt) {
                            case xw7.b1 /* 91 */:
                            case xw7.c1 /* 92 */:
                            case xw7.d1 /* 93 */:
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
