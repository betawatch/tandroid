// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ey6 extends a26 {
    public static final Pattern e = Pattern.compile("\\$([^\\s\\$][^\\$]*?)(?<!\\s)\\$(?![0-9])");

    @Override // a26
    public final cw6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        p76 p76Var = new p76();
        p76Var.g = rw2.n(1, 1, a);
        return p76Var;
    }

    @Override // a26
    public final char c() {
        return '$';
    }
}
