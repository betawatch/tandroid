// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class j54 extends ws5 {
    public static final Pattern e = Pattern.compile("^&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);

    @Override // ws5
    public final fm6 b() {
        String a = a(e);
        if (a != null) {
            return e(el5.a(a));
        }
        return null;
    }

    @Override // ws5
    public final char c() {
        return '&';
    }
}
