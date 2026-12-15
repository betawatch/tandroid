// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class tr6 extends gw5 {
    public static final Pattern e = Pattern.compile("\\$([^\\s\\$][^\\$]*?)(?<!\\s)\\$(?![0-9])");

    @Override // gw5
    public final sp6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        k16 k16Var = new k16();
        k16Var.g = zu2.l(1, 1, a);
        return k16Var;
    }

    @Override // gw5
    public final char c() {
        return '$';
    }
}
