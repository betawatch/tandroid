// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class ckf {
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
                    case j38.u0 /* 58 */:
                    case j38.v0 /* 59 */:
                    case j38.w0 /* 60 */:
                    case j38.x0 /* 61 */:
                    case j38.y0 /* 62 */:
                    case j38.z0 /* 63 */:
                    case '@':
                        return true;
                    default:
                        switch (charAt) {
                            case j38.b1 /* 91 */:
                            case j38.c1 /* 92 */:
                            case j38.d1 /* 93 */:
                            case j38.e1 /* 94 */:
                            case j38.f1 /* 95 */:
                            case '`':
                                return true;
                            default:
                                switch (charAt) {
                                    case '{':
                                    case j38.H1 /* 124 */:
                                    case j38.I1 /* 125 */:
                                    case j38.J1 /* 126 */:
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
