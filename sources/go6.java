// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class go6 extends ws5 {
    public static final Pattern e = Pattern.compile("\\$([^\\s\\$][^\\$]*?)(?<!\\s)\\$(?![0-9])");

    @Override // ws5
    public final fm6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        zx5 zx5Var = new zx5();
        zx5Var.g = et2.m(1, 1, a);
        return zx5Var;
    }

    @Override // ws5
    public final char c() {
        return '$';
    }
}
