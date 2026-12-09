// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class l64 extends jv5 {
    public static final Pattern e = Pattern.compile("^&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);

    @Override // jv5
    public final vo6 b() {
        String a = a(e);
        if (a != null) {
            return e(qn5.a(a));
        }
        return null;
    }

    @Override // jv5
    public final char c() {
        return '&';
    }
}
