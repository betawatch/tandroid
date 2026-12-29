// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class i74 extends ow5 {
    public static final Pattern e = Pattern.compile("^&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);

    @Override // ow5
    public final rq6 b() {
        String a = a(e);
        if (a != null) {
            return e(so5.a(a));
        }
        return null;
    }

    @Override // ow5
    public final char c() {
        return '&';
    }
}
