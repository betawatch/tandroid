// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class h64 extends fu5 {
    public static final Pattern e = Pattern.compile("^&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);

    @Override // fu5
    public final pn6 b() {
        String a = a(e);
        if (a != null) {
            return e(mm5.a(a));
        }
        return null;
    }

    @Override // fu5
    public final char c() {
        return '&';
    }
}
