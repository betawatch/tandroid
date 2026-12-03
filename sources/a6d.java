// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class a6d {
    public static final Pattern c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");
    public static final Pattern d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");
    public final c38 a = new c38();
    public final StringBuilder b = new StringBuilder();

    public static String a(c38 c38Var, StringBuilder sb) {
        boolean z = false;
        sb.setLength(0);
        int i = c38Var.b;
        int i2 = c38Var.c;
        while (i < i2 && !z) {
            char c2 = (char) c38Var.a[i];
            if ((c2 < 'A' || c2 > 'Z') && ((c2 < 'a' || c2 > 'z') && !((c2 >= '0' && c2 <= '9') || c2 == '#' || c2 == '-' || c2 == '.' || c2 == '_'))) {
                z = true;
            } else {
                i++;
                sb.append(c2);
            }
        }
        c38Var.O(i - c38Var.b);
        return sb.toString();
    }

    public static String b(c38 c38Var, StringBuilder sb) {
        c(c38Var);
        if (c38Var.a() == 0) {
            return null;
        }
        String a = a(c38Var, sb);
        return !a.isEmpty() ? a : String.valueOf((char) c38Var.A());
    }

    public static void c(c38 c38Var) {
        while (true) {
            for (boolean z = true; c38Var.a() > 0 && z; z = false) {
                int i = c38Var.b;
                byte[] bArr = c38Var.a;
                byte b = bArr[i];
                char c2 = (char) b;
                if (c2 == '\t' || c2 == '\n' || c2 == '\f' || c2 == '\r' || c2 == ' ') {
                    c38Var.O(1);
                } else {
                    int i2 = c38Var.c;
                    int i3 = i + 2;
                    if (i3 <= i2) {
                        int i4 = i + 1;
                        if (b == 47 && bArr[i4] == 42) {
                            while (true) {
                                int i5 = i3 + 1;
                                if (i5 >= i2) {
                                    break;
                                }
                                if (((char) bArr[i3]) == '*' && ((char) bArr[i5]) == '/') {
                                    i3 += 2;
                                    i2 = i3;
                                } else {
                                    i3 = i5;
                                }
                            }
                            c38Var.O(i2 - c38Var.b);
                        }
                    }
                }
            }
            return;
        }
    }
}
