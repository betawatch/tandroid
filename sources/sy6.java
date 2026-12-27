// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class sy6 extends c26 {
    public static final Pattern e = Pattern.compile("\\$([^\\s\\$][^\\$]*?)(?<!\\s)\\$(?![0-9])");

    @Override // c26
    public final ew6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        r76 r76Var = new r76();
        r76Var.g = sw2.n(1, 1, a);
        return r76Var;
    }

    @Override // c26
    public final char c() {
        return '$';
    }
}
