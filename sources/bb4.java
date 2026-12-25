// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class bb4 extends g26 {
    public static final Pattern e = Pattern.compile("^&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);

    @Override // g26
    public final iw6 b() {
        String a = a(e);
        if (a != null) {
            return e(ku5.a(a));
        }
        return null;
    }

    @Override // g26
    public final char c() {
        return '&';
    }
}
