// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class gp6 extends et5 {
    public static final Pattern e = Pattern.compile("\\$([^\\s\\$][^\\$]*?)(?<!\\s)\\$(?![0-9])");

    @Override // et5
    public final an6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        py5 py5Var = new py5();
        py5Var.g = os2.n(1, 1, a);
        return py5Var;
    }

    @Override // et5
    public final char c() {
        return '$';
    }
}
