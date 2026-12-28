// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ur6 extends mw5 {
    public static final Pattern e = Pattern.compile("\\$([^\\s\\$][^\\$]*?)(?<!\\s)\\$(?![0-9])");

    @Override // mw5
    public final wp6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        z16 z16Var = new z16();
        z16Var.g = du2.n(1, 1, a);
        return z16Var;
    }

    @Override // mw5
    public final char c() {
        return '$';
    }
}
