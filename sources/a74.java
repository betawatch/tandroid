// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class a74 extends fw5 {
    public static final Pattern e = Pattern.compile("^&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);

    @Override // fw5
    public final rp6 b() {
        String a = a(e);
        if (a != null) {
            return e(mo5.a(a));
        }
        return null;
    }

    @Override // fw5
    public final char c() {
        return '&';
    }
}
