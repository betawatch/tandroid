// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class in6 extends zr5 {
    public static final Pattern e = Pattern.compile("\\$([^\\s\\$][^\\$]*?)(?<!\\s)\\$(?![0-9])");

    @Override // zr5
    public final hl6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        ax5 ax5Var = new ax5();
        ax5Var.g = ls2.m(1, 1, a);
        return ax5Var;
    }

    @Override // zr5
    public final char c() {
        return '$';
    }
}
