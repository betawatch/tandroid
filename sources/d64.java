// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class d64 extends pt5 {
    public static final Pattern e = Pattern.compile("^&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);

    @Override // pt5
    public final xm6 b() {
        String a = a(e);
        if (a != null) {
            return e(xl5.a(a));
        }
        return null;
    }

    @Override // pt5
    public final char c() {
        return '&';
    }
}
