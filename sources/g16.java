// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class g16 extends dw5 {
    public static final Pattern e = Pattern.compile("(\\${2})([\\s\\S]+?)\\1");

    @Override // dw5
    public final pp6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        h16 h16Var = new h16();
        h16Var.g = zu2.l(2, 2, a);
        return h16Var;
    }

    @Override // dw5
    public final char c() {
        return '$';
    }
}
