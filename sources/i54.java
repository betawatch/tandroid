// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class i54 extends vs5 {
    public static final Pattern e = Pattern.compile("^&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);

    @Override // vs5
    public final em6 b() {
        String a = a(e);
        if (a != null) {
            return e(dl5.a(a));
        }
        return null;
    }

    @Override // vs5
    public final char c() {
        return '&';
    }
}
