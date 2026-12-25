// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class uif {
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
                    case v28.u0 /* 58 */:
                    case v28.v0 /* 59 */:
                    case v28.w0 /* 60 */:
                    case v28.x0 /* 61 */:
                    case v28.y0 /* 62 */:
                    case v28.z0 /* 63 */:
                    case '@':
                        return true;
                    default:
                        switch (charAt) {
                            case v28.b1 /* 91 */:
                            case v28.c1 /* 92 */:
                            case v28.d1 /* 93 */:
                            case v28.e1 /* 94 */:
                            case v28.f1 /* 95 */:
                            case '`':
                                return true;
                            default:
                                switch (charAt) {
                                    case '{':
                                    case v28.H1 /* 124 */:
                                    case v28.I1 /* 125 */:
                                    case v28.J1 /* 126 */:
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
