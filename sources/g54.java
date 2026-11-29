// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class g54 extends rr5 {
    public static final Pattern e = Pattern.compile("^&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);

    @Override // rr5
    public final yk6 b() {
        String a = a(e);
        if (a != null) {
            return e(xj5.a(a));
        }
        return null;
    }

    @Override // rr5
    public final char c() {
        return '&';
    }
}
