// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ry5 extends pt5 {
    public static final Pattern e = Pattern.compile("(\\${2})([\\s\\S]+?)\\1");

    @Override // pt5
    public final xm6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        sy5 sy5Var = new sy5();
        sy5Var.g = wt2.n(2, 2, a);
        return sy5Var;
    }

    @Override // pt5
    public final char c() {
        return '$';
    }
}
