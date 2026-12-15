// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class i16 extends fw5 {
    public static final Pattern e = Pattern.compile("(\\${2})([\\s\\S]+?)\\1");

    @Override // fw5
    public final rp6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        j16 j16Var = new j16();
        j16Var.g = zu2.l(2, 2, a);
        return j16Var;
    }

    @Override // fw5
    public final char c() {
        return '$';
    }
}
