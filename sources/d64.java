// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class d64 extends qt5 {
    public static final Pattern e = Pattern.compile("^&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);

    @Override // qt5
    public final ym6 b() {
        String a = a(e);
        if (a != null) {
            return e(yl5.a(a));
        }
        return null;
    }

    @Override // qt5
    public final char c() {
        return '&';
    }
}
