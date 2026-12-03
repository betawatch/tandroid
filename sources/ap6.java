// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ap6 extends rt5 {
    public static final Pattern e = Pattern.compile("\\$([^\\s\\$][^\\$]*?)(?<!\\s)\\$(?![0-9])");

    @Override // rt5
    public final zm6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        uy5 uy5Var = new uy5();
        uy5Var.g = zt2.m(1, 1, a);
        return uy5Var;
    }

    @Override // rt5
    public final char c() {
        return '$';
    }
}
