// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class m06 extends jv5 {
    public static final Pattern e = Pattern.compile("(\\${2})([\\s\\S]+?)\\1");

    @Override // jv5
    public final vo6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        n06 n06Var = new n06();
        n06Var.g = lu2.m(2, 2, a);
        return n06Var;
    }

    @Override // jv5
    public final char c() {
        return '$';
    }
}
