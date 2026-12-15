// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class b74 extends gw5 {
    public static final Pattern e = Pattern.compile("^&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);

    @Override // gw5
    public final sp6 b() {
        String a = a(e);
        if (a != null) {
            return e(no5.a(a));
        }
        return null;
    }

    @Override // gw5
    public final char c() {
        return '&';
    }
}
