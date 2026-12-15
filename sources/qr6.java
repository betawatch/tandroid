// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class qr6 extends dw5 {
    public static final Pattern e = Pattern.compile("\\$([^\\s\\$][^\\$]*?)(?<!\\s)\\$(?![0-9])");

    @Override // dw5
    public final pp6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        h16 h16Var = new h16();
        h16Var.g = zu2.l(1, 1, a);
        return h16Var;
    }

    @Override // dw5
    public final char c() {
        return '$';
    }
}
