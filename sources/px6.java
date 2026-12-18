// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class px6 extends d16 {
    public static final Pattern e = Pattern.compile("\\$([^\\s\\$][^\\$]*?)(?<!\\s)\\$(?![0-9])");

    @Override // d16
    public final bv6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        r66 r66Var = new r66();
        r66Var.g = xv2.n(1, 1, a);
        return r66Var;
    }

    @Override // d16
    public final char c() {
        return '$';
    }
}
