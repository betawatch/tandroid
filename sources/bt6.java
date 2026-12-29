// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class bt6 extends ow5 {
    public static final Pattern e = Pattern.compile("\\$([^\\s\\$][^\\$]*?)(?<!\\s)\\$(?![0-9])");

    @Override // ow5
    public final rq6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        a26 a26Var = new a26();
        a26Var.g = eu2.n(1, 1, a);
        return a26Var;
    }

    @Override // ow5
    public final char c() {
        return '$';
    }
}
