// default package

import java.nio.charset.StandardCharsets;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class h4d {
    public static final Pattern a = Pattern.compile("^NOTE([ \t].*)?$");

    public static boolean a(i18 i18Var) {
        String n = i18Var.n(StandardCharsets.UTF_8);
        return n != null && n.startsWith("WEBVTT");
    }

    public static float b(String str) {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    public static long c(String str) {
        String str2 = egc.a;
        String[] split = str.split("\\.", 2);
        long j = 0;
        for (String str3 : split[0].split(":", -1)) {
            j = (j * 60) + Long.parseLong(str3);
        }
        long j2 = j * 1000;
        if (split.length == 2) {
            String trim = split[1].trim();
            if (trim.length() != 3) {
                wd6.i("Expected 3 decimal places, got: ".concat(trim));
                return 0L;
            }
            j2 += Long.parseLong(trim);
        }
        return j2 * 1000;
    }

    public static void d(i18 i18Var) {
        int i = i18Var.b;
        if (a(i18Var)) {
            return;
        }
        i18Var.N(i);
        throw l18.a("Expected WEBVTT. Got " + i18Var.n(StandardCharsets.UTF_8), null);
    }
}
