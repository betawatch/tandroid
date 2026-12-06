// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class qp6 extends fu5 {
    public static final Pattern e = Pattern.compile("\\$([^\\s\\$][^\\$]*?)(?<!\\s)\\$(?![0-9])");

    @Override // fu5
    public final pn6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        jz5 jz5Var = new jz5();
        jz5Var.g = gu2.m(1, 1, a);
        return jz5Var;
    }

    @Override // fu5
    public final char c() {
        return '$';
    }
}
