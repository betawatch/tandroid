// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class iy7 {
    public static final Pattern c = Pattern.compile("[ |\t]*([^/^ ^;^,]+/[^ ^;^,]+)", 2);
    public static final Pattern d = Pattern.compile("[ |\t]*(charset)[ |\t]*=[ |\t]*['|\"]?([^\"^'^;^,]*)['|\"]?", 2);
    public static final Pattern e = Pattern.compile("[ |\t]*(boundary)[ |\t]*=[ |\t]*['|\"]?([^\"^'^;^,]*)['|\"]?", 2);
    public final String a;
    public final String b;

    public iy7(String str) {
        String str2;
        this.a = str;
        str2 = "";
        if (str != null) {
            Matcher matcher = c.matcher(str);
            str2 = matcher.find() ? matcher.group(1) : "";
            Matcher matcher2 = d.matcher(str);
            this.b = matcher2.find() ? matcher2.group(2) : null;
        } else {
            this.b = "UTF-8";
        }
        if ("multipart/form-data".equalsIgnoreCase(str2)) {
            Matcher matcher3 = e.matcher(str);
            if (matcher3.find()) {
                matcher3.group(2);
            }
        }
    }
}
