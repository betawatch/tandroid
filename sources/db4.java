// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class db4 extends k26 {
    public static final Pattern e = Pattern.compile("^&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);

    @Override // k26
    public final lw6 b() {
        String a = a(e);
        if (a != null) {
            return e(ou5.a(a));
        }
        return null;
    }

    @Override // k26
    public final char c() {
        return '&';
    }
}
