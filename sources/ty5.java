// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ty5 extends rt5 {
    public static final Pattern e = Pattern.compile("(\\${2})([\\s\\S]+?)\\1");

    @Override // rt5
    public final zm6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        uy5 uy5Var = new uy5();
        uy5Var.g = zt2.m(2, 2, a);
        return uy5Var;
    }

    @Override // rt5
    public final char c() {
        return '$';
    }
}
