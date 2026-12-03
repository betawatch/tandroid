// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class e64 extends rt5 {
    public static final Pattern e = Pattern.compile("^&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);

    @Override // rt5
    public final zm6 b() {
        String a = a(e);
        if (a != null) {
            return e(zl5.a(a));
        }
        return null;
    }

    @Override // rt5
    public final char c() {
        return '&';
    }
}
