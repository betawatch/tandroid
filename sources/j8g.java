// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class j8g {
    public static final Pattern c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");
    public static final Pattern d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");
    public final r18 a = new r18();
    public final StringBuilder b = new StringBuilder();

    public static String a(r18 r18Var, StringBuilder sb) {
        boolean z = false;
        sb.setLength(0);
        int i = r18Var.b;
        int i2 = r18Var.c;
        while (i < i2 && !z) {
            char c2 = (char) r18Var.a[i];
            if ((c2 < 'A' || c2 > 'Z') && ((c2 < 'a' || c2 > 'z') && !((c2 >= '0' && c2 <= '9') || c2 == '#' || c2 == '-' || c2 == '.' || c2 == '_'))) {
                z = true;
            } else {
                i++;
                sb.append(c2);
            }
        }
        r18Var.O(i - r18Var.b);
        return sb.toString();
    }

    public static String b(r18 r18Var, StringBuilder sb) {
        c(r18Var);
        if (r18Var.a() == 0) {
            return null;
        }
        String a = a(r18Var, sb);
        return !a.isEmpty() ? a : String.valueOf((char) r18Var.A());
    }

    public static void c(r18 r18Var) {
        while (true) {
            for (boolean z = true; r18Var.a() > 0 && z; z = false) {
                int i = r18Var.b;
                byte[] bArr = r18Var.a;
                byte b = bArr[i];
                char c2 = (char) b;
                if (c2 == '\t' || c2 == '\n' || c2 == '\f' || c2 == '\r' || c2 == ' ') {
                    r18Var.O(1);
                } else {
                    int i2 = r18Var.c;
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
                            r18Var.O(i2 - r18Var.b);
                        }
                    }
                }
            }
            return;
        }
    }
}
