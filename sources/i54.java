// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
