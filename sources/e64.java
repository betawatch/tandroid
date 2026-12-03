// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class e64 extends rt5 {
    public static final Pattern e = Pattern.compile("^&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);

    @Override // rt5
    public final zm6 b() {
        String a = a(e);
        if (a != null) {
            return e(zl5.a(a));
        }
        return null;
    }

    @Override // rt5
    public final char c() {
        return '&';
    }
}
