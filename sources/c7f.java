// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class c7f {
    public static boolean a(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt != '\t' && charAt != ' ' && charAt != '\"' && charAt != ',' && charAt != '/' && charAt != '{' && charAt != '}' && charAt != '(' && charAt != ')') {
                switch (charAt) {
                    case ds7.u0 /* 58 */:
                    case ds7.v0 /* 59 */:
                    case ds7.w0 /* 60 */:
                    case ds7.x0 /* 61 */:
                    case ds7.y0 /* 62 */:
                    case ds7.z0 /* 63 */:
                    case '@':
                        break;
                    default:
                        switch (charAt) {
                            case ds7.b1 /* 91 */:
                            case ds7.c1 /* 92 */:
                            case ds7.d1 /* 93 */:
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
