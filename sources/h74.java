// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class h74 extends mw5 {
    public static final Pattern e = Pattern.compile("^&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);

    @Override // mw5
    public final wp6 b() {
        String a = a(e);
        if (a != null) {
            return e(qo5.a(a));
        }
        return null;
    }

    @Override // mw5
    public final char c() {
        return '&';
    }
}
