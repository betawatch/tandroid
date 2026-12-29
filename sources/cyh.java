// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class cyh {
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
                    case ex7.u0 /* 58 */:
                    case ex7.v0 /* 59 */:
                    case ex7.w0 /* 60 */:
                    case ex7.x0 /* 61 */:
                    case ex7.y0 /* 62 */:
                    case ex7.z0 /* 63 */:
                    case '@':
                        return true;
                    default:
                        switch (charAt) {
                            case ex7.b1 /* 91 */:
                            case ex7.c1 /* 92 */:
                            case ex7.d1 /* 93 */:
                            case ex7.e1 /* 94 */:
                            case ex7.f1 /* 95 */:
                            case '`':
                                return true;
                            default:
                                switch (charAt) {
                                    case '{':
                                    case ex7.H1 /* 124 */:
                                    case ex7.I1 /* 125 */:
                                    case ex7.J1 /* 126 */:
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
