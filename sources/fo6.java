// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
