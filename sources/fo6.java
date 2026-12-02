// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class fo6 extends vs5 {
    public static final Pattern e = Pattern.compile("\\$([^\\s\\$][^\\$]*?)(?<!\\s)\\$(?![0-9])");

    @Override // vs5
    public final em6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        yx5 yx5Var = new yx5();
        yx5Var.g = et2.m(1, 1, a);
        return yx5Var;
    }

    @Override // vs5
    public final char c() {
        return '$';
    }
}
