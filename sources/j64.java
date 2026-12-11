// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class j64 extends iv5 {
    public static final Pattern e = Pattern.compile("^&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);

    @Override // iv5
    public final uo6 b() {
        String a = a(e);
        if (a != null) {
            return e(pn5.a(a));
        }
        return null;
    }

    @Override // iv5
    public final char c() {
        return '&';
    }
}
