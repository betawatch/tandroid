// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class k44 extends vq5 {
    public static final Pattern e = Pattern.compile("^&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);

    @Override // vq5
    public final dk6 b() {
        String a = a(e);
        if (a != null) {
            return e(cj5.a(a));
        }
        return null;
    }

    @Override // vq5
    public final char c() {
        return '&';
    }
}
