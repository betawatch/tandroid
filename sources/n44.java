// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class n44 extends zr5 {
    public static final Pattern e = Pattern.compile("^&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);

    @Override // zr5
    public final hl6 b() {
        String a = a(e);
        if (a != null) {
            return e(gk5.a(a));
        }
        return null;
    }

    @Override // zr5
    public final char c() {
        return '&';
    }
}
