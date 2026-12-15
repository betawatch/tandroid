// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class sr6 extends fw5 {
    public static final Pattern e = Pattern.compile("\\$([^\\s\\$][^\\$]*?)(?<!\\s)\\$(?![0-9])");

    @Override // fw5
    public final rp6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        j16 j16Var = new j16();
        j16Var.g = zu2.l(1, 1, a);
        return j16Var;
    }

    @Override // fw5
    public final char c() {
        return '$';
    }
}
