// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class e6f {
    public static boolean a(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt != '\t' && charAt != ' ' && charAt != '\"' && charAt != ',' && charAt != '/' && charAt != '{' && charAt != '}' && charAt != '(' && charAt != ')') {
                switch (charAt) {
                    case or7.u0 /* 58 */:
                    case or7.v0 /* 59 */:
                    case or7.w0 /* 60 */:
                    case or7.x0 /* 61 */:
                    case or7.y0 /* 62 */:
                    case or7.z0 /* 63 */:
                    case '@':
                        break;
                    default:
                        switch (charAt) {
                            case or7.b1 /* 91 */:
                            case or7.c1 /* 92 */:
                            case or7.d1 /* 93 */:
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
