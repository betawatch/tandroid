// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class j54 extends et5 {
    public static final Pattern e = Pattern.compile("^&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);

    @Override // et5
    public final an6 b() {
        String a = a(e);
        if (a != null) {
            return e(ol5.a(a));
        }
        return null;
    }

    @Override // et5
    public final char c() {
        return '&';
    }
}
