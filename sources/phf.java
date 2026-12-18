// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class phf {
    public static boolean a(int i, CharSequence charSequence) {
        if (i >= charSequence.length()) {
            return false;
        }
        char charAt = charSequence.charAt(i);
        switch (charAt) {
            case '!':
            case '\"':
            case '#':
            case '$':
            case '%':
            case '&':
            case '\'':
            case '(':
            case ')':
            case '*':
            case '+':
            case ',':
            case '-':
            case '.':
            case '/':
                return true;
            default:
                switch (charAt) {
                    case v18.u0 /* 58 */:
                    case v18.v0 /* 59 */:
                    case v18.w0 /* 60 */:
                    case v18.x0 /* 61 */:
                    case v18.y0 /* 62 */:
                    case v18.z0 /* 63 */:
                    case '@':
                        return true;
                    default:
                        switch (charAt) {
                            case v18.b1 /* 91 */:
                            case v18.c1 /* 92 */:
                            case v18.d1 /* 93 */:
                            case v18.e1 /* 94 */:
                            case v18.f1 /* 95 */:
                            case '`':
                                return true;
                            default:
                                switch (charAt) {
                                    case '{':
                                    case v18.H1 /* 124 */:
                                    case v18.I1 /* 125 */:
                                    case v18.J1 /* 126 */:
                                        return true;
                                    default:
                                        return false;
                                }
                        }
                }
        }
    }

    public static int b(char c, String str, int i, int i2) {
        while (i < i2) {
            if (str.charAt(i) != c) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static int c(int i, int i2, CharSequence charSequence) {
        while (i < i2) {
            char charAt = charSequence.charAt(i);
            if (charAt != '\t' && charAt != ' ') {
                return i;
            }
            i++;
        }
        return i2;
    }
}
