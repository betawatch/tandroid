// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class b74 extends iw5 {
    public static final Pattern e = Pattern.compile("^&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);

    @Override // iw5
    public final up6 b() {
        String a = a(e);
        if (a != null) {
            return e(po5.a(a));
        }
        return null;
    }

    @Override // iw5
    public final char c() {
        return '&';
    }
}
